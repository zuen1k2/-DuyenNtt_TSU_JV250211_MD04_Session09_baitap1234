<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>list Seed</title>
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css">
    <style>
        a {
            color: black;
        }
        .active {
            color: blue;
        }

    </style>
</head>
<body>
<div>
<h2 class="text-center"> Danh sách hạt giống </h2>
<form action="seeds" method="get" class="mb-3">
    <div class="form-group">
        <input type="text" class="form-control " name="searchName" placeholder="Tìm kiếm tên hạt giống" value="${searchName}"/>
    </div>
    <button type="submit"  class="btn btn-primary"> Tìm kiếm</button>
</form>
    <a href="seeds/add" class="btn btn-success mb-3"> Thêm mới hạt giống</a>

<table class="table table-bordered" >
    <thead class="thead-dark">
    <tr>
        <th>ID</th>
        <th>Tên Hạt Giống</th>
        <th>Số Lượng</th>
        <th>Danh Mục</th>
        <th>Hành Động</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach items="${seeds}" var="seed" varStatus="status">
        <tr>
            <td>${(page-1)*size + status.index + 1}</td>
            <td>${seed.seedName}</td>
            <td>${seed.quantity}</td>
            <td>${seed.catalog.catalogName}</td>
            <td>
                <button>
                <a href="/seeds/edit/${seed.seedId}" class="btn btn-warning" > Sửa</a>
                </button>
                <button>
                    <a href="/seeds/delete/${seed.seedId}" style="color: white" class="btn btn-danger"
                       onclick= "return confirm('Bạn có chắc chắn muốn xóa hạt giống này chứ ?');">
                        Xóa
                    </a>
                </button>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>
    <div class="pagination" style="display: flex ; justify-content: center ; align-items: center ; gap: 20px">
        <c:forEach var="p" items="${pages}">
            <a class="<c:if test="${page == p}">active</c:if> " href="/seeds?page=${p}&size=${size}&searchName=${param.searchName}" class="btn btn-light">${p}</a>
        </c:forEach>
    </div>


<c:if test="${not empty message}">
    <script>
        alert("${message}");
    </script>
</c:if>
</div>


</body>
</html>
