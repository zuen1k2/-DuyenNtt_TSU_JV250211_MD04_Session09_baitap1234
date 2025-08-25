<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title> Add Seed</title>
</head>
<body>
<h1> Thêm mới hạt giống </h1>
<form action="/seeds/add" method="post">
    <div>
        <label for="seedName"> Tên Hạt Giống </label>
        <input type="text" value="${seed.seedName}" name="seedName" required>
    </div>
    <div>
        <label for="quantity"> Số Lượng </label>
        <input type="number" value="${seed.quantity}" name="quantity" required>
    </div>
    <div>
        <label for="catalog"> Danh Mục </label>
        <select id="catalog" name="catalog.catalogId" required>
            <option value=""> Chọn danh mục </option>
            <c:forEach var="category" items="${categories}">
                <option value="${category.catalogId}" <c:if test="${category.catalogId == seed.catalog.catalogId}">
                        selected </c:if>> ${category.catalogName}
                </option>
            </c:forEach>
        </select>
    </div>
    <button> Thêm Mới</button>
    <c:if test="${not empty error}">
        <div> ${error}</div>
    </c:if>





</form>
</body>
</html>
