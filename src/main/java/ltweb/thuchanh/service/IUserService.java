package ltweb.thuchanh.service;

import java.util.List;
import ltweb.thuchanh.entity.User;

public interface IUserService {
    void insert(User user);
    void update(User user);
    void delete(int id) throws Exception;
    User findById(int id);
    User findByUsername(String username);
    List<User> findAll();
}
