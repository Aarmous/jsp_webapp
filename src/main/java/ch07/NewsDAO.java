package ch07;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class NewsDAO {
  final String JDBC_DRIVER = "com.mysql.cj.jdbc.Driver";
  final String JDBC_URL = "jdbc:mysql://localhost:3306/example?serverTimezone=Asia/Seoul";

  public Connection open() {
    Connection con = null;
    try {
      Class.forName(JDBC_DRIVER);
      con = DriverManager.getConnection(JDBC_URL, "root", "1111");
    } catch (Exception e) {
      e.printStackTrace();
    }
    return con;
  }

  // 뉴스에 대한 C, R, D (등록, 목록, 상세보기, 삭제)
  public void addNews(NewsDTO n) throws Exception {
    Connection con = open();
    String sql = "INSERT INTO news (title, img, date, content) values (?,?,current_timestamp(),?)";
    PreparedStatement pstmt = con.prepareStatement(sql);
    try(con; pstmt) {  // Connection이 AutoCloseable을 implement를 했기에, 이게 close(); 역할을 한다.
      pstmt.setString(1, n.getTitle());
      pstmt.setString(2, n.getImg());
      pstmt.setString(3, n.getContent());
      pstmt.executeUpdate();
    }
  }

  public List<News> findAll() throws Exception {
    Connection con = open();
    List<News> newsList = new ArrayList<>();
    String sql = "SELECT aid, title, img, date_format(date, '%Y-%m-%d %h:%m:%s')as cdate FROM news";
    PreparedStatement pstmt = con.prepareStatement(sql);
    ResultSet rs = pstmt.executeQuery();

    try(con; pstmt; rs) {
      while (rs.next()) {
        News n = new News();
        n.setAid(rs.getInt(1));
        n.setTitle(rs.getString("title"));
        n.setImg(rs.getString("img"));
        n.setDate(rs.getString("cdate"));

        newsList.add(n);
      }
    }
    return newsList;
  }

  public News find(int aid) throws Exception {
    Connection con = open();
    News n = new News();
    String sql = "SELECT aid, title, img, date_format(date, '%Y-%m-%d %H:%i:%s')as cdate, content " +
        "FROM news WHERE aid = ?";
    PreparedStatement pstmt = con.prepareStatement(sql);
    pstmt.setInt(1, aid);
    ResultSet rs = pstmt.executeQuery();

    if (rs == null) {
      throw new SQLException("뉴스 가져오기 에러");
    }
    rs.next();

    try(con; pstmt; rs) {
      n.setAid(rs.getInt(1));
      n.setTitle(rs.getString(2));
      n.setImg(rs.getString(3));
      n.setDate(rs.getString(4));
      n.setContent(rs.getString(5));
    }
    return n;
  }

  public void delNews(int aid) throws Exception {
    Connection con = open();
    String sql = "DELETE FROM news WHERE aid = ?";
    PreparedStatement pstmt = con.prepareStatement(sql);

    try(con; pstmt) {
      pstmt.setInt(1, aid);
      if(pstmt.executeUpdate() == 0){  // 삭제한 건수의 숫자를 반환한다. 0 이면 아무 뉴스도 삭제 못한 상황
        throw new SQLException("뉴스 삭제 에러");
      }
    }
  }
}
