package ltweb.thuchanh.controllers;

import java.io.IOException;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import ltweb.thuchanh.entity.User;
import ltweb.thuchanh.service.IUserService;
import ltweb.thuchanh.service.impl.UserServiceImpl;

@WebServlet(urlPatterns = { "/login", "/register", "/logout" })
public class AuthController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private IUserService userService = new UserServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String uri = req.getRequestURI();
        if (uri.endsWith("/login")) {
            RequestDispatcher rd = req.getRequestDispatcher("/views/web/login.jsp");
            rd.forward(req, resp);
        } else if (uri.endsWith("/register")) {
            RequestDispatcher rd = req.getRequestDispatcher("/views/web/register.jsp");
            rd.forward(req, resp);
        } else if (uri.endsWith("/logout")) {
            HttpSession session = req.getSession(false);
            if (session != null) session.invalidate();
            resp.sendRedirect(req.getContextPath() + "/home");
        } else {
            resp.sendRedirect(req.getContextPath() + "/home");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String uri = req.getRequestURI();
        if (uri.endsWith("/login")) {
            handleLogin(req, resp);
        } else if (uri.endsWith("/register")) {
            handleRegister(req, resp);
        } else {
            resp.sendRedirect(req.getContextPath() + "/home");
        }
    }

    private void handleLogin(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            String username = req.getParameter("username");
            String password = req.getParameter("password");

            User u = userService.findByUsername(username);
            if (u != null) {
                // ✅ So sánh trực tiếp mật khẩu không mã hóa
                if (u.getPassword().equals(password)) {
                    HttpSession session = req.getSession();
                    session.setAttribute("currentUser", u);

                    if ("admin".equalsIgnoreCase(u.getRole())) {
                        resp.sendRedirect(req.getContextPath() + "/admin-category");
                    } else {
                        resp.sendRedirect(req.getContextPath() + "/home");
                    }
                    return;
                }
            }

            req.setAttribute("error", "Tên đăng nhập hoặc mật khẩu không đúng");
            RequestDispatcher rd = req.getRequestDispatcher("/views/web/login.jsp");
            rd.forward(req, resp);

        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "Lỗi hệ thống: " + e.getMessage());
            RequestDispatcher rd = req.getRequestDispatcher("/views/web/login.jsp");
            rd.forward(req, resp);
        }
    }

    private void handleRegister(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            String username = req.getParameter("username");
            String password = req.getParameter("password");
            String role = req.getParameter("role"); // optional input; if null -> user

            if (username == null || username.trim().isEmpty() || password == null || password.trim().isEmpty()) {
                req.setAttribute("error", "Vui lòng nhập username và password.");
                req.getRequestDispatcher("/views/web/register.jsp").forward(req, resp);
                return;
            }

            User exist = userService.findByUsername(username);
            if (exist != null) {
                req.setAttribute("error", "Username đã tồn tại.");
                req.getRequestDispatcher("/views/web/register.jsp").forward(req, resp);
                return;
            }

            if (role == null || role.trim().isEmpty()) role = "user";

            User u = new User();
            u.setUsername(username);
            // ✅ Lưu mật khẩu gốc (chưa mã hóa) để test dễ
            u.setPassword(password);
            u.setRole(role);

            userService.insert(u);

            // Auto login sau khi đăng ký
            HttpSession session = req.getSession();
            session.setAttribute("currentUser", u);
            resp.sendRedirect(req.getContextPath() + "/home");
        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "Lỗi: " + e.getMessage());
            req.getRequestDispatcher("/views/web/register.jsp").forward(req, resp);
        }
    }
}
