
package com.alumni.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.alumni.dao.UserDAO;
import com.alumni.model.User;

@WebServlet("/WelcomeServlet")
public class WelcomeServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.html");
            return;
        }

        User loggedInUser = (User) session.getAttribute("user");

        UserDAO dao = new UserDAO();
        List<User> users = dao.getAllUsers();

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();

        out.println("<html><head><title>Alumni Welcome</title></head><body>");
        out.println("<h2>Welcome, " + loggedInUser.getUsername() + "!</h2>");

        out.println("<h3>Registered Alumni Users</h3>");
        out.println("<table border='1' cellpadding='10'>");
        out.println("<tr><th>ID</th><th>Username</th><th>Email</th><th>Created At</th></tr>");

        for (User u : users) {
            out.println("<tr>");
            out.println("<td>" + u.getId() + "</td>");
            out.println("<td>" + u.getUsername() + "</td>");
            out.println("<td>" + u.getEmail() + "</td>");
            out.println("<td>" + u.getCreatedAt() + "</td>");
            out.println("</tr>");
        }

        out.println("</table>");

        out.println("<br><footer>Register Number: 721225ITDA37</footer>");
        out.println("</body></html>");
    }
}
