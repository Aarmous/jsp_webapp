package ch07;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/welcome")
public class WelcomeController extends HttpServlet {

  @Override
  protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    if (req.getMethod().equals("GET")) {
      Cookie[] cookies = req.getCookies();
      HttpSession session = req.getSession();
      for (Cookie ck : cookies) {
        if (ck.getName().equals("sessionId")) {
          if (session != null && session.getAttribute("sessionId").toString().equals(ck.getValue())) {
            System.out.println("Login user 확인");
            req.setAttribute("id", session.getAttribute("memberId").toString());
            req.setAttribute("username", session.getAttribute("username").toString());
            req.getRequestDispatcher("/ch07/welcome.jsp").forward(req, resp);
          }


        }
      }
      req.getRequestDispatcher("/ch07/loginForm.jsp").forward(req, resp);
    }
  }

}
