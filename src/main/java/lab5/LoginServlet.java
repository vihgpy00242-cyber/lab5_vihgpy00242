package lab5;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.commons.codec.binary.Base64;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        // Đọc cookie từ trình duyệt
        Cookie[] cookies = req.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if (cookie.getName().equals("user")) {
                    String encoded = cookie.getValue();
                    byte[] bytes = Base64.decodeBase64(encoded.getBytes("UTF-8")); // Sử dụng decodeBase64
                    String[] userInfo = new String(bytes, "UTF-8").split(",");
                    req.setAttribute("username", userInfo[0]);
                    req.setAttribute("password", userInfo[1]);
                }
            }
        }
        // Chuyển hướng đến login.jsp
        req.getRequestDispatcher("/login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        // Lấy dữ liệu từ form
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String remember = req.getParameter("remember-me");

        // Kiểm tra thông tin đăng nhập
        if (username != null && username.equalsIgnoreCase("FPT") && password != null && password.equals("poly")) {
            req.setAttribute("message", "Login successfully!");
            // Lưu username vào session
            req.getSession().setAttribute("username", username);

            // Nếu chọn "Remember me", lưu thông tin vào cookie
            if (remember != null) {
                byte[] bytes = (username + "," + password).getBytes("UTF-8");
                String userInfo = Base64.encodeBase64String(bytes); // Sử dụng encodeBase64String
                Cookie cookie = new Cookie("user", userInfo);
                cookie.setMaxAge(30 * 24 * 60 * 60); // Hiệu lực 30 ngày
                cookie.setPath("/"); // Hiệu lực toàn ứng dụng
                resp.addCookie(cookie); // Gửi cookie về trình duyệt
            }
        } else {
            req.setAttribute("message", "Invalid login info!");
            // Giữ lại thông tin nhập để hiển thị lại trên form
            req.setAttribute("username", username);
            req.setAttribute("password", password);
        }

        // Chuyển hướng lại login.jsp để hiển thị kết quả
        req.getRequestDispatcher("/login.jsp").forward(req, resp);
    }
}