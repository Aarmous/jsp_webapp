<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" isELIgnored="false" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>News List</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
    <style>
        .news-now {
            width: 100%;
            max-width: 800px;  /* 컨테이너 최대 폭 */
            margin: 0 auto;    /* 가운데 정렬 */
            font-family: Arial, sans-serif;
        }

        /* 상단 카드 2개를 나란히 */
        .main-cards {
            display: flex;
            gap: 10px;  /* 카드 사이 간격 */
            margin-bottom: 15px;
        }

        .main-cards .card {
            flex: 1;  /* 두 카드 동일 폭 */
            border: 1px solid #ddd;
            border-radius: 5px;
            overflow: hidden;
        }

        .main-cards .card img {
            width: 100%;
            display: block;
        }

        .main-cards .card p {
            padding: 8px;
            font-size: 14px;
        }

        /* 아래 뉴스 리스트 */
        .news-list {
            list-style: none;
            padding: 0;
            margin: 0;
        }

        #lis {
            padding: 6px 0;
            border-bottom: 1px solid #eee;
            font-size: 17px;
        }
    </style>
</head>
<body>
    <h1>News List</h1>
    <ul class="list-group">
        <c:forEach var="news" varStatus="status" items="${newsList}">
            <li class="list-group-item list-item-action d-flex justify-content-between align-items-center">
                <a href="/news?action=detail&aid=${news.aid}" class="text-decorations-none">
                    [${status.count}] ${news.title}, ${news.date}
                </a>
                <a href="/news?action=delNews&aid=${news.aid}">
                    <span class="badge bg-secondary">&#10006;</span>
                </a>
            </li>
        </c:forEach>
    </ul>

    <c:if test="${error != null}">
        <div class="alert alert-danger alert-dismissible fade show mt-3">
            error : ${error}
            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
        </div>
    </c:if>

    <button class="btn btn-outline-primary mb-3" type="button" data-bs-toggle="collapse"
            data-bs-target="#addForm" aria-expanded="false" aria-controls="addForm">
        Add News
    </button>

    <div class="collapse" id="addForm">
        <div class="card card-body">
            <form action="/news?action=addNews" method="post" enctype="multipart/form-data">
                <label for="title" class="form-label">Title</label>
                <input type="text" name="title" id="title" class="form-control">
                <label for="file" class="form-label">Image</label>
                <input type="file" name="file" id="file" class="form-control">
                <label for="content" class="form-label">Content</label>
                <input type="text" name="content" id="content" class="form-control">
                <button type="submit" class="btn btn-success mt-3">Save</button>
            </form>
        </div>
    </div>

    <hr>

    <h1>해외축구 NOW</h1>
    <div class="news-now">
        <div class="main-cards">
            <div class="card">
                <a href="/news?action=detail&aid=${newsList[0].aid}" class="text-decorations-none">
                    <img src="${newsList[0].img}" alt="news image">
                    <p>${newsList[0].title}</p>
                </a>
            </div>

            <div class="card">
                <a href="/news?action=detail&aid=${newsList[1].aid}" class="text-decorations-none">
                    <img src="${newsList[1].img}" alt="news image">
                    <p>${newsList[1].title}</p>
                </a>
            </div>
        </div>
    </div>

    <c:forEach var="news" varStatus="status" items="${newsList}">
        <c:if test="${status.index >= 2}">
            <div class="news-now">
                <ul class="news-list">
                    <a href="/news?action=detail&aid=${news.aid}" class="text-decorations-none" id="lis">
                            ${news.title}
                    </a>
                </ul>
            </div>
        </c:if>
    </c:forEach>
</body>
</html>
