import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(value = "/login3", loadOnStartup = 1 )
public class LoginServlet3 extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("LoginServlet::service");
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        if("Vaishnavi".equalsIgnoreCase(username) && "Vaish@123".equalsIgnoreCase(password)){
            resp.getWriter().println("Logged in Successfully");
        } else {
            resp.getWriter().println("Invalid Credentials");
        }
    }
}
