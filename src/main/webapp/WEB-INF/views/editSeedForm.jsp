<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Edit Form</title>
</head>
<body>
<div >
    <h1>Cập Nhật Hạt Giống</h1>
    <form action="/seeds/edit/${seed.seedId}" method="post">
        <input type="text" name="seedId" id="" value="${seed.seedId}" style="display: none">
        <div >
            <label for="seedName">Tên Hạt Giống</label>
            <input type="text" id="seedName" name="seedName" value="${seed.seedName}" required>
        </div>
        <div >
            <label for="quantity">Số Lượng</label>
            <input type="number"  id="quantity" name="quantity" value="${seed.quantity}" required>
        </div>
        <div>
            <label for="category">Danh Mục</label>
            <select id="catalog" name="catalog.catalogId" required>
                <c:forEach var="category" items="${categories}">
                    <option value="${category.catalogId}"
                            <c:if test="${category.catalogId == seed.catalog.catalogId}">selected
                    </c:if>>${category.catalogName}
                    </option>
                </c:forEach>
            </select>
        </div>
        <button type="submit" >Cập Nhật</button>
        <c:if test="${not empty error}">
            <div>${error}</div>
        </c:if>
    </form>
</div>
</body>
</html>
