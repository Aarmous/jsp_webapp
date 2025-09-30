<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"
        isELIgnored = "false" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page import = "ch05.Product" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>상품정보 조회</title>
</head>
<body>
    <h1>상품정보 조회</h1>
    <hr>
    <ul>
        <li>상품코드 : <%= ((Product)request.getAttribute("product")).getId() %>, ${product.id}</li>
                        <%-- 이렇게 긴 코드를 EL 공식(${})으로 간단하게 표현 --%>
        <li>상품명 : ${product.name}</li>
        <li>제조사 : ${product.maker}</li>
        <li>가격 : ${product.price}</li>
        <li>등록일 : ${product.date}</li>
    </ul>
</body>
</html>
