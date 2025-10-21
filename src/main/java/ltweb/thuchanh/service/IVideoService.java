package ltweb.thuchanh.service;

import java.util.List;
import ltweb.thuchanh.dao.IVideoDao;
import ltweb.thuchanh.dao.impl.VideoDaoImpl;
import ltweb.thuchanh.entity.Video;

public interface IVideoService {

    int count();

    List<Video> findAll(int page, int pageSize);

    List<Video> findByTitle(String title);

    List<Video> findAll();

    Video findById(String videoId);

    void delete(String videoId) throws Exception;

    void update(Video video);

    void insert(Video video);

    IVideoDao videoDao = new VideoDaoImpl();
}
