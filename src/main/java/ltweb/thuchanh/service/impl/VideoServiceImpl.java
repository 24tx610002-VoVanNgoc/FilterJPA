package ltweb.thuchanh.service.impl;

import java.util.List;
import ltweb.thuchanh.dao.IVideoDao;
import ltweb.thuchanh.dao.impl.VideoDaoImpl;
import ltweb.thuchanh.entity.Video;
import ltweb.thuchanh.service.IVideoService;

public class VideoServiceImpl implements IVideoService {

    private IVideoDao videoDao;

    public VideoServiceImpl() {
        videoDao = new VideoDaoImpl();
    }

    @Override
    public int count() {
        return videoDao.count();
    }

    @Override
    public List<Video> findAll(int page, int pageSize) {
        return videoDao.findAll(page, pageSize);
    }

    @Override
    public List<Video> findByTitle(String title) {
        return videoDao.findByTitle(title);
    }

    @Override
    public List<Video> findAll() {
        return videoDao.findAll();
    }

    @Override
    public Video findById(String videoId) {
        return videoDao.findById(videoId);
    }

    @Override
    public void delete(String videoId) throws Exception {
        videoDao.delete(videoId);
    }

    @Override
    public void update(Video video) {
        videoDao.update(video);
    }

    @Override
    public void insert(Video video) {
        videoDao.insert(video);
    }
}
