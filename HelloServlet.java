import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class HelloServlet extends HttpServlet {
    public void init() throws ServletException {
        System.out.println("Servlet Initialized");
    }
    public void doGet(HttpServletRequest req, HttpServletResponse res)
        throws IOException, ServletException {
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();
        out.println("<h2>Welcome to Servlet Example</h2>");
    }
    public void destroy() {
        System.out.println("Servlet Destroyed");
    }
}
