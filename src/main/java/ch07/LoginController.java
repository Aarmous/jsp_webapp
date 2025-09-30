package ch07;

import org.apache.commons.beanutils.BeanUtils;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/loginProcess")
public class LoginController extends HttpServlet {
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
//        dto.setPassword("password");
      } catch (Exception e) {
        throw new RuntimeException(e);
      }
      User u = dao.find(dto.getId());
      if (u !=null && u.getPassword().equals(dto.getPassword())) {
        // 세션 생성
        HttpSession session = req.getSession(true);
        session.setAttribute("sessionId", session.getId());
        session.setAttribute("memberId", u.getId());
        session.setAttribute("username", u.getUsername());
        session.setMaxInactiveInterval(60 * 10);

        // 세션 정보를 가지는 쿠키 생성 & 이 쿠키에 정보를 실어서 보낸다.
        Cookie ck = new Cookie("sessionId", session.getId());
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
