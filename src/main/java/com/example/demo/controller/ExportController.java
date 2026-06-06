package com.example.demo.controller;

import com.example.demo.entity.Task;
import com.example.demo.service.TaskService;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@Controller
public class ExportController {

    @Autowired
    private TaskService service;

    @GetMapping("/export/excel")
    public void exportExcel(HttpServletResponse response)
            throws IOException {

        response.setContentType(
                "application/octet-stream");

        response.setHeader(
                "Content-Disposition",
                "attachment; filename=Tasks.xlsx");

        List<Task> tasks = service.getAllTasks();

        Workbook workbook = new XSSFWorkbook();

        Sheet sheet =
                workbook.createSheet("Tasks");

        Row header = sheet.createRow(0);

        header.createCell(0).setCellValue("ID");
        header.createCell(1).setCellValue("Title");
        header.createCell(2).setCellValue("Description");
        header.createCell(3).setCellValue("Status");
        header.createCell(4).setCellValue("Priority");
        header.createCell(5).setCellValue("Category");

        int rowCount = 1;

        for(Task task : tasks){

            Row row =
                    sheet.createRow(rowCount++);

            row.createCell(0)
                    .setCellValue(task.getId());

            row.createCell(1)
                    .setCellValue(task.getTitle());

            row.createCell(2)
                    .setCellValue(task.getDescription());

            row.createCell(3)
                    .setCellValue(task.getStatus());

            row.createCell(4)
                    .setCellValue(task.getPriority());

            row.createCell(5)
                    .setCellValue(task.getCategory());
        }

        workbook.write(response.getOutputStream());

        workbook.close();
    }
}