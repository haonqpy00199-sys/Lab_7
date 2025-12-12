package com.poly.servlet;

import com.poly.entity.Employee;
import com.poly.util.RestIO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@WebServlet("/employees/*")
public class EmployeeRestServlet extends HttpServlet {

    private Map<String, Employee> map = new HashMap<>(Map.of(
            "NV01", new Employee("NV01", "Nhân viên 01", true, 500),
            "NV02", new Employee("NV02", "Nhân viên 02", false, 1500),
            "NV03", new Employee("NV03", "Nhân viên 03", true, 5000),
            "NV04", new Employee("NV04", "Nhân viên 04", false, 2500),
            "NV05", new Employee("NV05", "Nhân viên 05", true, 3500)
    ));

    // GET /employees + GET /employees/{id}
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String info = req.getPathInfo(); // /NV03

        if (info == null || info.equals("/")) {
            RestIO.writeObject(resp, map.values());  // Trả danh sách
        } else {
            String id = info.substring(1);
            RestIO.writeObject(resp, map.get(id));
        }
    }

    // POST /employees
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        Employee e = RestIO.readObject(req, Employee.class);
        map.put(e.getId(), e);
        RestIO.writeObject(resp, e);
    }

    // PUT /employees/{id}
    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String id = req.getPathInfo().substring(1);
        Employee e = RestIO.readObject(req, Employee.class);
        map.put(id, e);
        RestIO.writeEmpty(resp);
    }

    // DELETE /employees/{id}
    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String id = req.getPathInfo().substring(1);
        map.remove(id);
        RestIO.writeEmpty(resp);
    }
}
