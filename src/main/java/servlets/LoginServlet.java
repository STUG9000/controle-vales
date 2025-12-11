package servlets;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;

public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String user = req.getParameter("user");
        String pass = req.getParameter("pass");

        if (user.equals("admin") && pass.equals("123")) {
            req.getSession().setAttribute("logged", true);
            resp.sendRedirect("home.jsp");
        } else {
            resp.sendRedirect("login.html?error=true");
        }
    }
}