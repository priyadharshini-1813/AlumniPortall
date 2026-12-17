
package com.alumni.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.alumni.dao.UserDAO;
import com.alumni.model.User;

@WebServlet("/SignupServlet")
public class SignupServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String email = request.getParameter("email");

        User user = new User();

        user.setUsername(username);
        user.setPassword(password);
        user.setEmail(email);

        UserDAO userDAO = new UserDAO();

        boolean success = userDAO.register(user);

        if (success) {
            response.getWriter().println("<html><body>");
            response.getWriter().println("<h2>Registration Successful!</h2>");
            response.getWriter().println("<p>Your account has been created.</p>");
            response.getWriter().println("<a href='login.html'>Login Here</a>");
            response.getWriter().println("</body></html>");
        } else {
            response.getWriter().println("<html><body>");
            response.getWriter().println("<h2>Registration Failed!</h2>");
            response.getWriter().println(
                "<p>Username already exists or registration could not be completed.</p>"
            );
            response.getWriter().println("<a href='signup.html'>Try Again</a>");
            response.getWriter().println("</body></html>");
        }
    }
}
