package servletdemo.demo.com;

import fruitapplication.Bag;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/fruits")
public class FruitServlet extends HttpServlet {

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws ServletException, IOException {
        request.getRequestDispatcher("/fruit.jsp")
                .forward(request, response);
    }

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String fruitName = request.getParameter("fruitName");
        String taste = request.getParameter("taste");

        if (isBlank(fruitName) || isBlank(taste)) {
            request.setAttribute("message", "All fields are required.");
        } else {
            try {
                boolean added = Bag.addfruit(fruitName, taste);
                request.setAttribute(
                        "message",
                        added
                                ? "Fruit added successfully."
                                : "Fruit was not added."
                );
            } catch (ClassNotFoundException | SQLException exception) {
                log("Could not save fruit to the database.", exception);
                request.setAttribute(
                        "message",
                        "Could not save the fruit. Check the database connection."
                );
            }
        }

        request.getRequestDispatcher("/fruit.jsp")
                .forward(request, response);
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
