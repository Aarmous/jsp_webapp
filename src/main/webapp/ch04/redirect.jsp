<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Hello JSP</title>
</head>
<body>
    <h3>redirect 방식으로 이동한 페이지</h3>
    1. (request 객체로) 공유받은 정보는
    <%= request.getAttribute("sharedInfo") %><br>
    (redirect 방식에서는 request 객체로 데이터를 건네주지 못한다.)
    <br><br>

    2. (session 객체로) 공유받은 정보는
    <%= session.getAttribute("sharedInfo") %>
</body>
</html>
