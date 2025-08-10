<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Sản phẩm</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        .product-card {
            border: 1px solid #ddd;
            border-radius: 8px;
            padding: 16px;
            text-align: center;
            background-color: #fff;
            height: 100%;
        }
        .product-card img {
            max-width: 100%;
            max-height: 150px;
            object-fit: contain;
            margin-bottom: 10px;
        }
        .admin-panel {
            border-top: 2px solid #ccc;
            margin-top: 40px;
            padding-top: 20px;
        }
    </style>
</head>
<body class="bg-light">
<div class="container py-5">
    <!-- Navigation -->
    <div class="d-flex justify-content-between mb-4">
        <div>
            <a href="index.jsp" class="me-3">Home</a>
            <a href="#">Categories</a>
        </div>
        <form class="d-flex" style="max-width: 400px;">
            <input class="form-control me-2" type="search" placeholder="Search products" aria-label="Search">
        </form>
        <div>
            <a href="#" class="me-3">Cart</a>
            <a href="view/login.jsp">Login</a>
        </div>
    </div>

    <!-- Title -->
    <h2 class="mb-4">Products</h2>

    <!-- Product Grid -->
    <div class="row row-cols-1 row-cols-md-2 row-cols-lg-4 g-4">
        <c:forEach var="p" items="${productList}">
            <div class="col">
                <div class="product-card">
                    <img src="${p.image}" alt="${p.name}">
                    <h5 class="mt-2">${p.name}</h5>
                    <p class="text-muted">$${p.price}</p>
                    <form action="add-to-cart" method="post">
                        <input type="hidden" name="productId" value="${p.id}" />
                        <button type="submit" class="btn btn-outline-primary btn-sm">Add to Cart</button>
                    </form>
                </div>
            </div>
        </c:forEach>
    </div>
</div>
</body>
</html>
