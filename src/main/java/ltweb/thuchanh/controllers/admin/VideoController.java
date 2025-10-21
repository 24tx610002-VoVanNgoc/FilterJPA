package ltweb.thuchanh.controllers.admin;

import java.io.File;
import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.apache.commons.beanutils.BeanUtils;

import ltweb.thuchanh.entity.Video;
import ltweb.thuchanh.entity.Category;
import ltweb.thuchanh.service.IVideoService;
import ltweb.thuchanh.service.impl.VideoServiceImpl;
import ltweb.thuchanh.service.ICategoryService;
import ltweb.thuchanh.service.impl.CategoryServiceImpl;
import ltweb.thuchanh.util.Constant;
import ltweb.thuchanh.util.UploadUtils;

@MultipartConfig
@WebServlet(urlPatterns = {
    "/admin-video",
    "/admin-video/create",
    "/admin-video/update",
    "/admin-video/edit",
    "/admin-video/delete",
    "/admin-video/reset"
})
public class VideoController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private IVideoService videoService = new VideoServiceImpl();
    private ICategoryService categoryService = new CategoryServiceImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String url = request.getRequestURL().toString();
        Video video = null;

        if (url.contains("create")) {
            // Mở form thêm mới
            request.setAttribute("categories", categoryService.findAll());
            request.getRequestDispatcher("/views/admin/video/add.jsp").forward(request, response);
            return;
        } else if (url.contains("delete")) {
            delete(request, response);
            video = new Video();
            request.setAttribute("video", video);
        } else if (url.contains("edit")) {
            edit(request, response);
        } else if (url.contains("reset")) {
            video = new Video();
            request.setAttribute("video", video);
        }

        findAll(request, response);
        request.setAttribute("tag", "video");
        request.getRequestDispatcher("/views/admin/video/list.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String url = request.getRequestURL().toString();

        if (url.contains("create")) {
            insert(request, response);
        } else if (url.contains("update")) {
            update(request, response);
        } else if (url.contains("delete")) {
            delete(request, response);
        } else if (url.contains("reset")) {
            request.setAttribute("video", new Video());
        }

        findAll(request, response);
        request.getRequestDispatcher("/views/admin/video/list.jsp").forward(request, response);
    }

    /** Thêm mới video */
    protected void insert(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            request.setCharacterEncoding("UTF-8");
            response.setCharacterEncoding("UTF-8");

            Video video = new Video();
            BeanUtils.populate(video, request.getParameterMap());

            // Xử lý upload poster
            String fileName = video.getTitle().replaceAll("\\s+", "_") + System.currentTimeMillis();
            video.setPoster(UploadUtils.processUpload("poster", request, Constant.DIR + "\\video\\", fileName));

            // Thiết lập Category
            int categoryId = Integer.parseInt(request.getParameter("categoryId"));
            Category cate = categoryService.findById(categoryId);
            video.setCategory(cate);

            videoService.insert(video);
            request.setAttribute("message", "✅ Đã thêm video thành công!");
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "❌ Lỗi thêm video: " + e.getMessage());
        }
    }

    /** Hiển thị danh sách video */
    protected void findAll(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            List<Video> list = videoService.findAll();
            request.setAttribute("videos", list);
            request.setAttribute("categories", categoryService.findAll());
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "❌ Lỗi tải danh sách video: " + e.getMessage());
        }
    }

    /** Lấy thông tin video để sửa */
    protected void edit(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String videoId = request.getParameter("videoId");
            Video video = videoService.findById(videoId);
            request.setAttribute("video", video);
            request.setAttribute("categories", categoryService.findAll());
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "❌ Lỗi khi chỉnh sửa video: " + e.getMessage());
        }
    }

    /** Xóa video */
    protected void delete(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String videoId = request.getParameter("videoId");
            videoService.delete(videoId);
            request.setAttribute("message", "🗑️ Đã xóa video thành công!");
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "❌ Lỗi xóa video: " + e.getMessage());
        }
    }

    /** Cập nhật video */
    protected void update(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            request.setCharacterEncoding("UTF-8");
            response.setCharacterEncoding("UTF-8");

            Video video = new Video();
            BeanUtils.populate(video, request.getParameterMap());

            Video oldVideo = videoService.findById(request.getParameter("videoId"));

            // Nếu không upload ảnh mới thì giữ ảnh cũ
            if (request.getPart("poster").getSize() == 0) {
                video.setPoster(oldVideo.getPoster());
            } else {
                // Xóa ảnh cũ
                if (oldVideo.getPoster() != null) {
                    File file = new File(Constant.DIR + "\\video\\" + oldVideo.getPoster());
                    if (file.exists()) file.delete();
                }
                String fileName = video.getTitle().replaceAll("\\s+", "_") + System.currentTimeMillis();
                video.setPoster(UploadUtils.processUpload("poster", request, Constant.DIR + "\\video\\", fileName));
            }

            int categoryId = Integer.parseInt(request.getParameter("categoryId"));
            Category cate = categoryService.findById(categoryId);
            video.setCategory(cate);

            videoService.update(video);
            request.setAttribute("video", video);
            request.setAttribute("message", "✅ Cập nhật video thành công!");
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "❌ Lỗi cập nhật video: " + e.getMessage());
        }
    }
}
