package com.example.demo.controller;

import com.example.demo.entity.Task;
import com.example.demo.service.TaskService;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class PdfExportController {

    @Autowired
    private TaskService service;

    @GetMapping("/export/pdf")
    public void exportPdf(HttpServletResponse response) throws Exception {

        response.setContentType("application/pdf");

        response.setHeader(
                "Content-Disposition",
                "attachment; filename=Tasks.pdf");

        Document document = new Document();

        PdfWriter.getInstance(
                document,
                response.getOutputStream());

        document.open();

        Font font = FontFactory.getFont(
                FontFactory.HELVETICA_BOLD, 18);

        Paragraph title =
                new Paragraph("AI Task Management Report", font);

        title.setAlignment(Element.ALIGN_CENTER);

        document.add(title);
        document.add(new Paragraph(" "));

        PdfPTable table = new PdfPTable(6);

        table.addCell("ID");
        table.addCell("Title");
        table.addCell("Status");
        table.addCell("Priority");
        table.addCell("Category");
        table.addCell("Progress");

        List<Task> tasks = service.getAllTasks();

        for(Task task : tasks){

            table.addCell(String.valueOf(task.getId()));
            table.addCell(task.getTitle());
            table.addCell(task.getStatus());
            table.addCell(task.getPriority());
            table.addCell(task.getCategory());
            table.addCell(task.getProgress()+"%");
        }

        document.add(table);

        document.close();
    }
}