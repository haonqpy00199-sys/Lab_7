package com.poly.servlet;

import java.io.File;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

@WebServlet("/upload")
@MultipartConfig
public class UploadServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setCharacterEncoding("UTF-8");
        resp.setContentType("application/json");

        // Nhận file từ input name="file"
        Part filePart = req.getPart("file");

        String fileName = filePart.getSubmittedFileName();
        String type = filePart.getContentType();
        long size = filePart.getSize();

        // Lưu file vào thư mục uploads trong webapp
        String appPath = req.getServletContext().getRealPath("");
        File uploadDir = new File(appPath + "uploads");
        if (!uploadDir.exists()) {
            uploadDir.mkdir();
        }

        filePart.write(uploadDir + "/" + fileName);

        // Trả về JSON
        String json = "{"
                + "\"name\":\"" + fileName + "\","
                + "\"type\":\"" + type + "\","
                + "\"size\":" + size
                + "}";

        resp.getWriter().print(json);
    }
}
