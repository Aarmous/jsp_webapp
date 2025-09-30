<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" isELIgnored="false" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>학생 정보</title>
    <style>
        .from-row {
            margin-bottom: 10px;
        }
        .from-row label {
            display: inline-block;
            width: 80px;
            text-align: right;
            margin-right: 10px;
        }
        .from-row input {
            width: 200px;
        }
        button {
            margin-left: 90px;
            padding: 5px 10px;
        }

        table {
            border-collapse: collapse;
            width: 100%;
            text-align: center;
            table-layout: auto;
        }
        th, td {
            border: 2px solid black;
            padding: 5px 15px;
            white-space: nowrap;
        }
        th {
            background-color: bisque;
        }
    </style>
</head>
<body>
    <h1>학생 목록</h1>
    <hr>
    <table>
        <thead>
        <tr>
            <th>번호</th>
            <th>이름</th>
            <th>대학</th>
            <th>생년월일</th>
            <th>이메일</th>
        </tr>
        </thead>
        <tbody>
            <c:forEach var="student" varStatus="status" items="${students}" >
                <tr>
                    <td>${status.count}</td>
                    <td>${student.username}</td>
                    <td>${student.univ}</td>
                    <td>${student.birth}</td>
                    <td>${student.email}</td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
    <hr>

    <h1>학생 추가</h1>
    <hr>
    <form action="/students?action=insert" method="post">
        <div class="from-row">
            <label for="username">이름</label>
            <input type="text" name="username" id="username"><br>
        </div>
        <div class="from-row">
            <label for="univ">대학</label>
            <input type="text" name="univ" id="univ"><br>
        </div>
        <div class="from-row">
            <label for="birth">생년월일</label>
            <input type="text" name="birth" id="birth"><br>
        </div>
        <div class="from-row">
            <label for="email">이메일</label>
            <input type="text" name="email" id="email"><br>
        </div>
        <button type="submit">등록</button>
    </form>
</body>
</html>
