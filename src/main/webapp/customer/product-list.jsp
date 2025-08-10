<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page import="jakarta.servlet.http.HttpSession" %>
<html>
<head>
    <title>Trang chủ khách hàng</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container py-4">
    <!-- Header -->
    <div class="d-flex justify-content-between align-items-center mb-4">
        <h2>Xin chào, ${sessionScope.username}!</h2>
        <a href="${pageContext.request.contextPath}/logout"class="btn btn-outline-danger">Đăng xuất</a>
    </div>

    <h3 class="mb-3">Danh sách sản phẩm</h3>

    <!-- Danh sách sản phẩm dạng card -->
    <div class="row">
        <c:forEach var="p" items="${productList}">
            <div class="col-md-3 mb-4">
                <div class="card h-100">
                    <img src="${p.image}" class="card-img-top" alt="${p.name}" style="height: 200px; object-fit: cover;">
                    <div class="card-body">
                        <h5 class="card-title">${p.name}</h5>
                        <p class="card-text">${p.description}</p>
                        <p class="card-text fw-bold text-success">${p.price} VND</p>
                        <form action="cart-servlet" method="post">
                            <input type="hidden" name="productId" value="${p.id}"/>
                            <button type="submit" class="btn btn-primary w-100">Thêm vào giỏ</button>
                        </form>
                    </div>
                </div>
            </div>
        </c:forEach>
    </div>
</div>
</body>
</html>
