package ltweb.thuchanh.service.impl;

import java.util.List;
import ltweb.thuchanh.dao.impl.UserDaoImpl;
import ltweb.thuchanh.entity.User;
import ltweb.thuchanh.service.IUserService;

public class UserServiceImpl implements IUserService {
    private UserDaoImpl userDao = new UserDaoImpl();

    @Override
    public void insert(User user) { userDao.insert(user); }

    @Override
    public void update(User user) { userDao.update(user); }

    @Override
    public void delete(int id) throws Exception { userDao.delete(id); }

    @Override
    public User findById(int id) { return userDao.findById(id); }

    @Override
    public User findByUsername(String username) { return userDao.findByUsername(username); }

    @Override
    public List<User> findAll() { return userDao.findAll(); }
}
