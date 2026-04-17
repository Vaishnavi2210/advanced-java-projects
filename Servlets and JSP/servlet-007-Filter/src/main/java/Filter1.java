import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;

import java.io.IOException;

public class Filter1 implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        System.out.println("Filter1::init");
    }

    @Override
    public void destroy() {
        System.out.println("Filter1::destroy");
    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        System.out.println("Filter1::doFilter");
        String username = servletRequest.getParameter("username");
        String password = servletRequest.getParameter("password");
        if ("admin".equals(username) && "admin".equals(password)) {
            filterChain.doFilter(servletRequest, servletResponse);
        } else {
            servletResponse.getWriter().println("invalid credentials");
        }
    }


}
