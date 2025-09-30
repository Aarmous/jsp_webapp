package ch07;

import org.apache.commons.beanutils.BeanUtils;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;
import java.io.File;
import java.io.IOException;
import java.util.List;

@WebServlet("/news")
@MultipartConfig(maxFileSize = 1024*1024*2)
public class NewsController extends HttpServlet {
  private NewsDAO dao = null;
  private ServletContext ctx;

  @Override
  public void init() throws ServletException {
    dao = new NewsDAO();
    ctx = getServletContext();
  }

  @Override
  protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    req.setCharacterEncoding("utf-8");
    String action = req.getParameter("action");
    if (action == null) {
      action = "list";
    }
    String path = "/ch07/";
    String view = "";

    switch (action) {
      case "addNews" -> view = addNews(req, resp);
      case "list" -> view = list(req, resp);
      case "detail" -> view = getNews(req, resp);
      case "delNews" -> view = delNews(req, resp);
    }

    // [[ 요청된 리소스 [/ch07/redirect:/news]은(는) 가용하지 않습니다. ]] 이 에러에 대한 처리
    // 메서드들의 반환값이 redirect 로 오는 경우
    if(view.startsWith("redirect:/")){
      // 원래는  view = "redirect:/news?action=list"
      view = view.substring("redirect:".length());
      resp.sendRedirect(view);
    } else {   // 메서드들의 반환값이 redirect 가 아닌 경우 : path(/ch07/)를 붙이면 된다.
      ctx.getRequestDispatcher(path+view).forward(req, resp);
    }
  }

  private String addNews(HttpServletRequest req, HttpServletResponse resp) {
    NewsDTO dto = new NewsDTO();

    try {
      // 이미지 파일 저장 (실제 이미지 파일 & 파일 이름)
      Part file = req.getPart("file");
      String fileName = file.getSubmittedFileName();

      String uploadPath = ctx.getRealPath("uploads");
      File uploadDir = new File(uploadPath);
      if(!uploadDir.exists()) uploadDir.mkdirs();

      // 업로드한 파일 이름 가져오고 저장하기
      if (fileName != null && !fileName.isEmpty()) {
        file.write(uploadPath + "\\" + fileName);
      }

      BeanUtils.populate(dto, req.getParameterMap());
      dto.setImg("\\uploads\\" + fileName);

      dao.addNews(dto);
    } catch (Exception e) {
      e.printStackTrace();
      ctx.log("뉴스 등록 중 Exception 발생");
      req.setAttribute("error", "뉴스 등록이 정상적으로 수행되지 않았습니다.");
      return list(req, resp);
    }
    return "redirect:/news?action=list";  // PRG 패턴 사용
  }

  private String list(HttpServletRequest req, HttpServletResponse resp) {
    try {
      List<News> all = dao.findAll();
      req.setAttribute("newsList", all);
    } catch (Exception e) {
      e.printStackTrace();
      ctx.log("뉴스 목록 가져오기 중 Exception 발생");
      req.setAttribute("error", "뉴스 목록 가져오기가 정상적으로 수행되지 않았습니다.");
    }
    return "/newsList.jsp";
  }

  private String getNews(HttpServletRequest req, HttpServletResponse resp) {
    int aid = Integer.parseInt(req.getParameter("aid"));
    try {
      News n = dao.find(aid);
      req.setAttribute("news", n);
    } catch (Exception e) {
      e.printStackTrace();
      ctx.log("뉴스 상세보기 중 Exception 발생");
      req.setAttribute("error", "뉴스 상세보기가 정상적으로 수행되지 않았습니다.");
    }
    return "/newsView.jsp";
  }

  private String delNews(HttpServletRequest req, HttpServletResponse resp) {
    int aid = Integer.parseInt(req.getParameter("aid"));
    try {
      dao.delNews(aid);
    } catch (Exception e) {
      e.printStackTrace();
      ctx.log("뉴스 삭제 중 Exception 발생");
      req.setAttribute("error", "뉴스 삭제가 정상적으로 수행되지 않았습니다.");
      return list(req, resp);
    }
    return "redirect:/news?action=list";
  }

}
