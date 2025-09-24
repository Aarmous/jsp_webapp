package ch04;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/calc")
public class CalcServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html; charset=utf-8");

        int n1 = Integer.parseInt(req.getParameter("n1"));
        int n2 = Integer.parseInt(req.getParameter("n2"));
        String op = req.getParameter("op");

        PrintWriter writer = resp.getWriter();

        if(op.equals("+")) {
          writer
              .append("<html><head></head>")
              .append("<body><h2>계산결과</h2><hr>")
              .append(n1 + "+" + n2 + "=" + (n1+n2) + "입니다.")
              .append("</body></html>");
        } else if(op.equals("-")) {
          writer
              .append("<html><head></head>")
              .append("<body><h2>계산결과</h2><hr>")
              .append(n1 + "-" + n2 + "=" + (n1-n2) + "입니다.")
              .append("</body></html>");
        } else if(op.equals("*")) {
          writer
              .append("<html><head></head>")
              .append("<body><h2>계산결과</h2><hr>")
              .append(n1 + "x" + n2 + "=" + (n1*n2) + "입니다.")
              .append("</body></html>");
        } else if(op.equals("/")) {
          writer
              .append("<html><head></head>")
              .append("<body><h2>계산결과</h2><hr>")
              .append(n1 + "÷" + n2 + "=" + (n1/n2) + "입니다.")
              .append("</body></html>");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }
}
