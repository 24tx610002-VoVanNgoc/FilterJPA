<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<div class="page-content-wrapper">
    <div class="page-content">
        <div class="row">
            <div class="col-md-12">
                <div class="panel panel-default">
                    <div class="panel-heading">Thêm Video</div>
                    <div class="panel-body">
                        <div class="row">
                            <div class="col-md-6">
                                <h3>Thông tin Video:</h3>

                                <c:url value="/admin-video/create" var="createVideoUrl" />

                                <form role="form" action="${createVideoUrl}" method="post" enctype="multipart/form-data">

                                    <!-- ID Video -->
                                    <div class="form-group">
                                        <label>Mã Video:</label>
                                        <input type="text" class="form-control" name="videoId" placeholder="Nhập mã video" required />
                                    </div>

                                    <!-- Tiêu đề -->
                                    <div class="form-group">
                                        <label>Tiêu đề:</label>
                                        <input type="text" class="form-control" name="title" placeholder="Nhập tiêu đề video" required />
                                    </div>

                                    <!-- Mô tả -->
                                    <div class="form-group">
                                        <label>Mô tả:</label>
                                        <textarea class="form-control" name="description" rows="4" placeholder="Nhập mô tả chi tiết"></textarea>
                                    </div>

                                    <!-- Lượt xem -->
                                    <div class="form-group">
                                        <label>Lượt xem:</label>
                                        <input type="number" class="form-control" name="views" value="0" min="0" />
                                    </div>

                                    <!-- Ảnh đại diện -->
                                    <div class="form-group">
                                        <label>Ảnh đại diện (Poster):</label>
                                        <input type="file" name="posterFile" />
                                    </div>

                                    <!-- Trạng thái -->
                                    <div class="form-group">
                                        <label>Trạng thái:</label>
                                        <select class="form-control" name="active">
                                            <option value="true">Hoạt động</option>
                                            <option value="false">Không hoạt động</option>
                                        </select>
                                    </div>

                                    <!-- Danh mục -->
                                    <div class="form-group">
                                        <label>Danh mục:</label>
                                        <select class="form-control" name="categoryId">
                                            <c:forEach var="cate" items="${categories}">
                                                <option value="${cate.id}">${cate.name}</option>
                                            </c:forEach>
                                        </select>
                                    </div>

                                    <button type="submit" class="btn btn-success">Thêm Video</button>
                                    <button type="reset" class="btn btn-secondary">Thoát</button>

                                </form>
                            </div>
                        </div>
                    </div>
                </div>
                <!-- End Form Elements -->
            </div>
        </div>
    </div>
</div>
