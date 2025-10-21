<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<div class="page-content-wrapper">
    <div class="page-content">
        <div class="row">
            <div class="col-md-12">

                <div class="panel panel-default">
                    <div class="panel-heading">Chỉnh sửa Video</div>
                    <div class="panel-body">
                        <div class="row">
                            <div class="col-md-6">
                                <h3>Thông tin Video:</h3>

                                <c:url value="/admin-video/edit" var="editVideoUrl" />
                                <form role="form" action="${editVideoUrl}" method="post" enctype="multipart/form-data">

                                    <!-- ID Video -->
                                    <input type="hidden" name="videoId" value="${video.videoId}" />

                                    <!-- Tiêu đề -->
                                    <div class="form-group">
                                        <label>Tiêu đề:</label>
                                        <input type="text" class="form-control" name="title" value="${video.title}" />
                                    </div>

                                    <!-- Mô tả -->
                                    <div class="form-group">
                                        <label>Mô tả:</label>
                                        <textarea class="form-control" name="description" rows="4">${video.description}</textarea>
                                    </div>

                                    <!-- Lượt xem -->
                                    <div class="form-group">
                                        <label>Lượt xem:</label>
                                        <input type="number" class="form-control" name="views" value="${video.views}" />
                                    </div>

                                    <!-- Ảnh đại diện -->
                                    <div class="form-group">
                                        <c:url value="/image?fname=${video.poster}" var="posterUrl" />
                                        <img class="img-responsive" width="150px" src="${posterUrl}" alt="Poster hiện tại">
                                        <label>Ảnh đại diện (Poster):</label>
                                        <input type="file" name="posterFile" />
                                    </div>

                                    <!-- Trạng thái -->
                                    <div class="form-group">
                                        <label>Trạng thái:</label>
                                        <select class="form-control" name="active">
                                            <option value="true" ${video.active ? 'selected' : ''}>Hoạt động</option>
                                            <option value="false" ${!video.active ? 'selected' : ''}>Không hoạt động</option>
                                        </select>
                                    </div>

                                    <!-- Danh mục -->
                                    <div class="form-group">
                                        <label>Danh mục:</label>
                                        <select class="form-control" name="categoryId">
                                            <c:forEach var="cate" items="${categories}">
                                                <option value="${cate.id}" ${video.category.id == cate.id ? 'selected' : ''}>
                                                    ${cate.name}
                                                </option>
                                            </c:forEach>
                                        </select>
                                    </div>

                                    <button type="submit" class="btn btn-success">Cập nhật</button>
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
