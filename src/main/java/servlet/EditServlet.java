package servlet;

import dao.RecordDAO;
import model.Record;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/edit")
public class EditServlet extends HttpServlet {

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(
                request.getParameter("id"));

        RecordDAO dao = new RecordDAO();

        Record record = dao.getRecordById(id);

        System.out.println("ID = " + id);

        if(record == null){
                response.getWriter().println(
                        "Khong tim thay record voi ID = " + id
        );
        return;
}

        request.setAttribute("record", record);

        request.getRequestDispatcher("/edit.jsp")
        .forward(request, response);
    }

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(
                request.getParameter("id"));

        String stname =
                request.getParameter("stname");

        String course =
                request.getParameter("course");

        int fee = Integer.parseInt(
                request.getParameter("fee"));

        Record record =
                new Record(id, stname, course, fee);

        RecordDAO dao = new RecordDAO();

        dao.updateRecord(record);

        response.sendRedirect(
                request.getContextPath() + "/index.jsp");        }
}