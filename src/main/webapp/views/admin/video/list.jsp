<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<div class="page-content-wrapper">
    <div class="page-content">
        <div class="row">
            <div class="col-md-12">

                <div class="portlet box blue-steel">
                    <div class="portlet-title">
                        <div class="caption">
                            <i class="fa fa-video-camera"></i> Quản lý Video
                        </div>
                        <div class="tools">
                            <a href="javascript:;" class="collapse"> </a>
                            <a href="javascript:;" class="reload"> </a>
                        </div>
                    </div>

                    <div class="portlet-body">
                        <div class="table-toolbar">
                            <!-- Thông báo -->
                            <div class="row">
                                <div class="col">
                                    <c:if test="${not empty message}">
                                        <div class="alert alert-success">${message}</div>
                                    </c:if>
                                    <c:if test="${not empty error}">
                                        <div class="alert alert-danger">${error}</div>
                                    </c:if>
                                </div>
                            </div>

                            <div class="row">
                                <!-- Form CRUD -->
                                <div class="col-md-3">
                                    <form action="#" method="post" enctype="multipart/form-data">
                                        <br>
                                        <div class="form-group">
                                            <label for="videoId">Video ID:</label>
                                            <input type="text" name="videoId" id="videoId"
                                                   value="${video.videoId}" class="form-control" />
                                        </div>

                                        <div class="form-group">
                                            <label for="title">Tiêu đề:</label>
                                            <input type="text" name="title" id="title"
                                                   value="${video.title}" class="form-control" />
                                        </div>

                                        <div class="form-group">
                                            <label for="description">Mô tả:</label>
                                            <textarea name="description" id="description"
                                                      class="form-control" rows="3">${video.description}</textarea>
                                        </div>

                                        <div class="form-group">
                                            <label for="views">Lượt xem:</label>
                                            <input type="number" name="views" id="views"
                                                   value="${video.views}" class="form-control" />
                                        </div>

                                        <div class="form-group">
                                            <label for="categoryId">Danh mục:</label>
                                            <select name="categoryId" id="categoryId" class="form-control">
                                                <c:forEach var="cate" items="${categories}">
                                                    <option value="${cate.id}"
                                                        ${video.category.id == cate.id ? 'selected' : ''}>
                                                        ${cate.name}
                                                    </option>
                                                </c:forEach>
                                            </select>
                                        </div>

                                        <div class="form-group">
                                            <label for="poster">Ảnh poster:</label>
                                            <input type="file" name="poster" id="poster"
                                                   class="form-control" />
                                            <c:if test="${not empty video.poster}">
                                                <img src="<c:url value='/image?fname=video/${video.poster}'/>"
                                                     width="100px" height="70px" class="mt-2" />
                                            </c:if>
                                        </div>

                                        <div class="form-check form-check-inline">
                                            <label for="active">Trạng thái:</label><br>
                                            <input type="radio" name="active" value="true"
                                                ${video.active ? 'checked' : ''}> Hoạt động
                                            <input type="radio" name="active" value="false"
                                                ${!video.active ? 'checked' : ''}> Ẩn
                                        </div>

                                        <br><hr>
                                        <div class="form-group">
                                            <button class="btn green"
                                                    formaction="<c:url value='/admin-video/create'/>">
                                                Create <i class="fa fa-plus"></i>
                                            </button>
                                            <button class="btn btn-warning"
                                                    formaction="<c:url value='/admin-video/update'/>">
                                                Update <i class="fa fa-edit"></i>
                                            </button>
                                            <br><br>
                                            <button class="btn btn-danger"
                                                    formaction="<c:url value='/admin-video/delete'/>">
                                                Delete <i class="fa fa-trash"></i>
                                            </button>
                                            <button class="btn btn-success"
                                                    formaction="<c:url value='/admin-video/reset'/>">
                                                Reset <i class="fa fa-undo"></i>
                                            </button>
                                        </div>
                                    </form>
                                </div>

                                <!-- Danh sách video -->
                                <div class="col-md-9" style="padding-right:25px;">
                                    <div class="row">
                                        <div class="col-md-6"></div>
                                        <div class="col-md-6">
                                            <div class="btn-group pull-right">
                                                <button class="btn dropdown-toggle" data-toggle="dropdown">
                                                    Tools <i class="fa fa-angle-down"></i>
                                                </button>
                                                <ul class="dropdown-menu pull-right">
                                                    <li><a href="#"> Print </a></li>
                                                    <li><a href="#"> Save as PDF </a></li>
                                                    <li><a href="#"> Export to Excel </a></li>
                                                </ul>
                                            </div>
                                        </div>
                                    </div>

                                    <div class="row">
                                        <table class="table table-striped table-bordered table-hover">
                                            <thead>
                                                <tr>
                                                    <th>Poster</th>
                                                    <th>Tiêu đề</th>
                                                    <th>Danh mục</th>
                                                    <th>Lượt xem</th>
                                                    <th>Trạng thái</th>
                                                    <th>Hành động</th>
                                                </tr>
                                            </thead>
                                            <tbody>
                                                <c:forEach var="item" items="${videos}">
                                                    <tr class="odd gradeX">
                                                        <td>
                                                            <c:url value="/image?fname=video/${item.poster}" var="imgUrl" />
                                                            <img width="60px" height="40px" src="${imgUrl}" />
                                                        </td>
                                                        <td>${item.title}</td>
                                                        <td>${item.category.name}</td>
                                                        <td>${item.views}</td>
                                                        <td>
                                                            <c:if test="${item.active}">
                                                                <span class="label label-sm label-success">Hoạt động</span>
                                                            </c:if>
                                                            <c:if test="${!item.active}">
                                                                <span class="label label-sm label-warning">Ẩn</span>
                                                            </c:if>
                                                        </td>
                                                        <td>
                                                            <a href="<c:url value='/admin-video/edit?videoId=${item.videoId}'/>">
                                                                Edit
                                                            </a> |
                                                            <a href="<c:url value='/admin-video/delete?videoId=${item.videoId}'/>">
                                                                Delete
                                                            </a>
                                                        </td>
                                                    </tr>
                                                </c:forEach>
                                            </tbody>
                                        </table>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </div>

                </div> <!-- end portlet -->
            </div>
        </div>
    </div>
</div>
