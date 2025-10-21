package ltweb.thuchanh.dao;

import java.util.List;
import ltweb.thuchanh.entity.Video;

public interface IVideoDao {
    // Lấy tất cả video
    List<Video> findAll();

    // Tìm video theo ID
    Video findById(String videoId);

    // Thêm mới video
    void insert(Video video);

    // Cập nhật video
    void update(Video video);

    // Xoá video theo ID
    void delete(String videoId) throws Exception;

    // Đếm tổng số video
    int count();

    // Phân trang (nếu cần)
    List<Video> findAll(int page, int pageSize);

    // Tìm video theo tiêu đề
    List<Video> findByTitle(String title);
}
