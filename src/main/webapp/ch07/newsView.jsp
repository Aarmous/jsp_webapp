<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" isELIgnored="false" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>뉴스 관리 앱</title>
</head>
<body>
    <div class="container w-75 mt-5 mx-auto">
        <h2>${news.title}</h2>
        <hr>
        <div class="card w-75 mx-auto">
            <img class="card-img-top" src="${news.img}" alt="picture">
            <div class="card-body">
                <h4 class="card-title">Date : ${news.date}</h4>
                <p class="card-text">Content : ${news.content}</p>
            </div>
        </div>

        <c:if test="${error != null}">
            <div class="alert alert-danger alert-dismissible fade show mt-3">
                error : ${error}
                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
            </div>
        </c:if>

        <hr>
        <a href="/news" class="btn-primary">Back</a>
    </div>
</body>
</html>
