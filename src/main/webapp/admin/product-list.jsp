<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Quản lý sản phẩm - Admin</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="p-4 bg-light">

<div class="container">
    <h2 class="mb-4">Quản lý sản phẩm</h2>

    <!-- Nút Thêm và Đăng xuất -->
    <div class="mb-3 d-flex justify-content-between">
        <a href="product-form.jsp" class="btn btn-success">+ Thêm sản phẩm</a>
        <a href="${pageContext.request.contextPath}/logout" class="btn btn-danger">Đăng xuất</a>
    </div>

    <table class="table table-bordered table-hover">
        <thead class="table-primary">
        <tr>
            <th>Ảnh</th>
            <th>Tên sản phẩm</th>
            <th>Giá</th>
            <th>Mô tả</th>
            <th>Danh mục</th>
            <th>Active</th>
            <th>Hành động</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="p" items="${productList}">
            <tr>
                <td><img src="${p.image}" alt="${p.name}" width="60" height="60"/></td>
                <td>${p.name}</td>
                <td>${p.price}</td>
                <td>${p.description}</td>
                <td>${p.categoryId}</td>
                <td>
                    <c:choose>
                        <c:when test="${p.active}">✔</c:when>
                        <c:otherwise>✖</c:otherwise>
                    </c:choose>
                </td>
                <td>
                    <a href="products?action=edit&id=${p.id}" class="btn btn-sm btn-warning">Sửa</a>
                    <form action="products" method="post" style="display:inline;">
                        <input type="hidden" name="action" value="delete"/>
                        <input type="hidden" name="id" value="${p.id}"/>
                        <button type="submit" class="btn btn-sm btn-danger"
                                onclick="return confirm('Xóa sản phẩm này?')">Xóa</button>
                    </form>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</div>

</body>
</html>
