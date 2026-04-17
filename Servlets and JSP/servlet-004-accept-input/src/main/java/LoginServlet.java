import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;

import java.io.IOException;

@WebServlet(value = "/login", loadOnStartup =  1)
public class LoginServlet implements Servlet {

    @Override
    public void init(ServletConfig servletConfig) throws ServletException {
        System.out.println("LoginServlet::init");
    }

    @Override
    public ServletConfig getServletConfig() {
        return null;
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("LoginServlet::service");
        String username = servletRequest.getParameter("username");
        String password = servletRequest.getParameter("password");
        if("admin".equalsIgnoreCase(username)  && "admin".equalsIgnoreCase(password)){
            servletResponse.getWriter().println("Logged in Successfully.");
        } else {
            servletResponse.getWriter().println("Invalid Credentials");
        }

    }

    @Override
    public String getServletInfo() {
        return "";
    }

    @Override
    public void destroy() {
        System.out.println("LoginServlet::destroy");
    }
}
