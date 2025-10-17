package lab5;

import java.io.IOException;
import java.util.Arrays;
import java.util.Date;

import org.apache.commons.beanutils.BeanUtils;
import org.apache.commons.beanutils.ConvertUtils;
import org.apache.commons.beanutils.converters.DateConverter;
import org.apache.commons.beanutils.converters.DateTimeConverter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/save")
public class SaveServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        // Chuyển hướng đến JSP hiển thị form
        req.getRequestDispatcher("/form.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        try {
            // Khởi tạo bean để chứa dữ liệu form
            Staff bean = new Staff();
            
            // Khai báo định dạng ngày
            DateTimeConverter dtc = new DateConverter(new Date());
            dtc.setPattern("MM/dd/yyyy");
            ConvertUtils.register(dtc, Date.class);
            
            // Đọc và chuyển đổi tham số vào bean
            BeanUtils.populate(bean, req.getParameterMap());
            
            // In thông tin ra console để kiểm tra
            System.out.println("Fullname: " + bean.getFullname());
            System.out.println("Birthday: " + bean.getBirthday());
            System.out.println("Gender: " + (bean.isGender() ? "Male" : "Female"));
            System.out.println("Hobbies: " + Arrays.toString(bean.getHobbies()));
            System.out.println("Country: " + bean.getCountry());
            System.out.println("Salary: " + bean.getSalary());
            
            // Có thể chuyển hướng hoặc forward đến trang kết quả
            req.setAttribute("staff", bean);
            req.getRequestDispatcher("/result.jsp").forward(req, resp);
            
        } catch (Exception e) {
            e.printStackTrace();
            // Xử lý lỗi: có thể chuyển hướng đến trang lỗi
            req.setAttribute("error", e.getMessage());
            req.getRequestDispatcher("/error.jsp").forward(req, resp);
        }
    }
}
