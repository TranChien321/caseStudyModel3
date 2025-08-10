<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="org.example.casestudymodel3.model.Product" %>
<%
    Product p = (Product) request.getAttribute("product");
    boolean isEdit = p != null;
%>
<html>
<head>
    <title><%= isEdit ? "Sửa sản phẩm" : "Thêm sản phẩm" %></title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<div class="container mt-5">
    <h2 class="mb-4 text-primary"><%= isEdit ? "Sửa sản phẩm" : "Thêm sản phẩm" %></h2>

    <form action="products" method="post" class="card p-4 shadow-sm">
        <% if(isEdit) { %>
        <input type="hidden" name="action" value="update"/>
        <input type="hidden" name="id" value="<%= p.getId() %>"/>
        <% } else { %>
        <input type="hidden" name="action" value="add"/>
        <% } %>

        <div class="mb-3">
            <label class="form-label">Tên sản phẩm</label>
            <input type="text" name="name" class="form-control" placeholder="Nhập tên sản phẩm"
                   value="<%= isEdit ? p.getName() : "" %>" required/>
        </div>

        <div class="mb-3">
            <label class="form-label">Giá</label>
            <input type="number" step="0.01" name="price" class="form-control" placeholder="Nhập giá"
                   value="<%= isEdit ? p.getPrice() : "" %>" required/>
        </div>

        <div class="mb-3">
            <label class="form-label">Ảnh (URL)</label>
            <input type="text" name="image" class="form-control" placeholder="Nhập link ảnh"
                   value="<%= isEdit ? p.getImage() : "" %>" required/>
        </div>

        <div class="mb-3">
            <label class="form-label">Mô tả</label>
            <textarea name="description" class="form-control" rows="3"
                      placeholder="Nhập mô tả sản phẩm"><%= isEdit ? p.getDescription() : "" %></textarea>
        </div>

        <div class="mb-3">
            <label class="form-label">Danh mục (ID)</label>
            <input type="number" name="categoryId" class="form-control" placeholder="Nhập ID danh mục"
                   value="<%= isEdit ? p.getCategoryId() : "" %>" required/>
        </div>

        <div class="form-check mb-3">
            <input type="checkbox" name="isActive" value="true" class="form-check-input"
                    <%= (isEdit && p.isActive()) ? "checked" : "" %> />
            <label class="form-check-label">Active</label>
        </div>

        <div class="d-flex justify-content-between">
            <a href="products" class="btn btn-secondary">Quay lại</a>
            <button type="submit" class="btn btn-primary">
                <%= isEdit ? "Cập nhật" : "Thêm mới" %>
            </button>
        </div>
    </form>
</div>

</body>
</html>
