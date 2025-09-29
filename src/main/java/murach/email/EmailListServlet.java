// src/main/java/murach/email/EmailListServlet.java
package murach.email;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import murach.business.User;
import murach.data.UserDB;

public class EmailListServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String url = "/index.jsp";
        String action = request.getParameter("action");
        if (action == null) action = "join";

        if (action.equals("join")) {
            url = "/index.jsp";
        } else if (action.equals("add")) {
            String email = request.getParameter("email");
            String first = request.getParameter("firstName");   // tên input ở index.jsp
            String last  = request.getParameter("lastName");

            String message = "";
            if (email == null || email.isBlank()
                    || first == null || first.isBlank()
                    || last == null || last.isBlank()) {
                message = "Please fill out all three text boxes.";
                url = "/index.jsp";
            } else {
                User user = new User();
                user.setEmail(email);
                user.setFirstName(first);
                user.setLastName(last);

                UserDB.insert(user);
                request.setAttribute("user", user);
                url = "/thanks.jsp";
            }
            request.setAttribute("message", message);
        }

        getServletContext().getRequestDispatcher(url).forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        doPost(req, resp);
    }
}
