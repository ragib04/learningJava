package servletdemo.demo.com;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/students")
public class StudentServlet extends HttpServlet {

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws ServletException, IOException {
        request.getRequestDispatcher("/student.jsp")
                .forward(request, response);
    }

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String studentName = request.getParameter("studentName");
        String course = request.getParameter("course");
        String email = request.getParameter("email");
        String throughouts = request.getParameter("throughouts");
        String qualification = request.getParameter("qualification");

        if (isBlank(studentName) || isBlank(course) || isBlank(email)
                || isBlank(throughouts) || isBlank(qualification)) {
            request.setAttribute("message", "All fields are required.");
        } else {
            System.out.printf(
                    "Student: %s, Course: %s, Email: %s, Throughouts: %s, Qualification: %s%n",
                    studentName, course, email, throughouts, qualification
            );
            request.setAttribute(
                    "message",
                    "Student registration submitted successfully."
            );
        }

        request.getRequestDispatcher("/student.jsp")
                .forward(request, response);
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
