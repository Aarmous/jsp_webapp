package ch07;

import org.apache.commons.beanutils.BeanUtils;

import javax.servlet.ServletException;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

//@WebServlet("/loginProcess")
public class LoginControllerCookie extends HttpServlet {
  UserDAO dao;

  @Override
  public void init() throws ServletException {
    dao = new UserDAO();
  }

  @Override
  protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    if (req.getMethod().equals("POST")) {
      UserDTO dto = new UserDTO();
      try {
        BeanUtils.populate(dto, req.getParameterMap());
//        dto.setId(req.getParameter("id"));
//        dto.setPassword("pwd");
      } catch (Exception e) {
        throw new RuntimeException(e);
      }
      User u = dao.find(dto.getId());
      if (u !=null && u.getPassword().equals(dto.getPassword())) {
        Cookie ck = new Cookie("memberId", u.getId());
        // 10분(600초) 동안만 유지
        ck.setMaxAge(60 * 10);
        // localhost:8000번대의 사이트 전체에서 접근 가능하도록 경로 지정
        ck.setPath("/");
        resp.addCookie(ck);
        System.out.println("Login successful");
        resp.sendRedirect("/welcome");
        // welcome.jsp 로 user 정보 보내는 방법
        // 원래 처음 배운건 아래 3줄의 코드 방식인데,
        // 지금 여기에서는 Cookie 를 통해 welcome.jsp 에 user 정보를 보내는 방식으로 한다. 
//        req.setAttribute("user", u);
//        RequestDispatcher rd = req.getRequestDispatcher("/ch07/welcome.jsp");
//        rd.forward(req, resp);
      } else {
        System.out.println("Login failed");
        resp.sendRedirect("ch07/loginForm.jsp");
      }
    }
  }
}
