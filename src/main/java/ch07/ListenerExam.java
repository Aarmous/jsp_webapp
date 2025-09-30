package ch07;

import javax.servlet.ServletContextAttributeEvent;
import javax.servlet.ServletContextAttributeListener;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;
import javax.servlet.http.HttpSessionAttributeListener;
import javax.servlet.http.HttpSessionBindingEvent;
import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionListener;

@WebListener
public class ListenerExam implements ServletContextListener, ServletContextAttributeListener,
    HttpSessionListener, HttpSessionAttributeListener {

  // DB 키고 끄는 걸 여기에 적용할 수 있다.
  @Override
  public void contextInitialized(ServletContextEvent sce) {
    sce.getServletContext().log("servlet context 가 시작됨 !!!!!!!!!!!!!!!!!!!!!");
  }

  @Override
  public void contextDestroyed(ServletContextEvent sce) {
    sce.getServletContext().log("servlet context 가 종료됨 !!!!!!!!!!!!!!!!!!!!");
  }

  // ============================

  @Override
  public void attributeAdded(ServletContextAttributeEvent event) {
    event.getServletContext().log("servlet context 속성 추가" + event.getValue());
  }

  @Override
  public void attributeRemoved(ServletContextAttributeEvent event) {
    ServletContextAttributeListener.super.attributeRemoved(event);
  }

  @Override
  public void attributeReplaced(ServletContextAttributeEvent event) {
    ServletContextAttributeListener.super.attributeReplaced(event);
  }

  @Override
  public void attributeAdded(HttpSessionBindingEvent event) {
    event.getSession().getServletContext().log("session의 속성이 추가됨 : " + event.getValue());
  }

  @Override
  public void sessionCreated(HttpSessionEvent se) {
    se.getSession().getServletContext().log("session 생성됨 : " + se.getSession().getId());
  }
}
