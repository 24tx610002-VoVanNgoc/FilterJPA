package ltweb.thuchanh.filters;

import java.io.IOException;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import ltweb.thuchanh.entity.User;

public class AuthFilter implements Filter {
    public void init(FilterConfig filterConfig) throws ServletException {}

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;
        String path = req.getRequestURI().substring(req.getContextPath().length()).toLowerCase();

        // ✅ Cho phép truy cập các URL công khai, static, login, register
        if (path.startsWith("/resources/") || path.startsWith("/static/") ||
            path.equals("/") || path.startsWith("/home") ||
            path.startsWith("/login") || path.startsWith("/register") ||
            path.startsWith("/logout")) {
            chain.doFilter(request, response);
            return;
        }

        // ✅ Lấy người dùng hiện tại từ session
        HttpSession session = req.getSession(false);
        User currentUser = null;
        if (session != null) {
            Object o = session.getAttribute("currentUser");
            if (o instanceof User) {
                currentUser = (User) o;
            }
        }

        // ✅ Nếu chưa đăng nhập
        if (currentUser == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        String role = currentUser.getRole() == null ? "" : currentUser.getRole().toLowerCase();

        // ✅ Nếu vào vùng /admin
        if (path.startsWith("/admin")) {
            if (!role.equals("admin")) {
                // Không có quyền admin -> chặn
                req.setAttribute("error", "Bạn không có quyền truy cập trang quản trị.");
                req.getRequestDispatcher("/views/web/home.jsp").forward(req, resp);
                return;
            }
        }

        // ✅ Nếu vào vùng /user
        if (path.startsWith("/user")) {
            if (!(role.equals("user") || role.equals("admin"))) {
                req.setAttribute("error", "Bạn không có quyền truy cập khu vực người dùng.");
                req.getRequestDispatcher("/views/web/login.jsp").forward(req, resp);
                return;
            }
        }

        // ✅ Admin được phép truy cập mọi nơi, User chỉ truy cập vùng cho phép
        chain.doFilter(request, response);
    }

    public void destroy() {}
}
