package lab5;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/send-email")
public class SendEmailServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        // Chuyển hướng đến form nhập liệu
        req.getRequestDispatcher("/sendEmail.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        try {
            // Lấy dữ liệu từ form
            String from = req.getParameter("from");
            String to = req.getParameter("to");
            String subject = req.getParameter("subject");
            String body = req.getParameter("body");

            // Gọi phương thức gửi email
            Mailer.send(from, to, subject, body);

            // Đặt thông báo thành công
            req.setAttribute("message", "Email sent successfully!");
        } catch (Exception e) {
            // Đặt thông báo lỗi
            req.setAttribute("error", "Failed to send email: " + e.getMessage());
            e.printStackTrace();
        }

        // Chuyển hướng lại form để hiển thị kết quả
        req.getRequestDispatcher("/sendEmail.jsp").forward(req, resp);
    }
}
