package webapp.md4_session01_ex04;

import java.io.*;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

@WebServlet(name = "result", value = "/result")
public class HelloServlet extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
       float rate = Float.parseFloat(request.getParameter("rate"));
       float usd = Float.parseFloat(request.getParameter("usd"));
       float result = usd * rate;
       request.setAttribute("result", result);
       request.setAttribute("rate", rate);
       request.setAttribute("usd", usd);
       RequestDispatcher rd = request.getRequestDispatcher("result.jsp");
       rd.forward(request,response);
    }

}