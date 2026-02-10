import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class HelloServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String name = request.getParameter("username");
        String age = request.getParameter("age");

        out.println("<html><body>");
        out.println("<h2>Hello " + name + "!</h2>");
        out.println("<p>Your age is: " + age + "</p>");
        out.println("</body></html>");
    }
}
