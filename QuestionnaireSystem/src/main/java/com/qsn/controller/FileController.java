package com.qsn.controller;

import com.qsn.service.PaperService;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;

@RestController
@RequestMapping("/file")
public class FileController {

    @Autowired
    private PaperService paperService;

    @RequestMapping(value = "/excel/out/{id}", method = RequestMethod.GET)
    public void downloadExcel(@PathVariable("id") String paperId, HttpServletResponse response) throws Exception {
        XSSFWorkbook workbook = paperService.downloadExcel(paperId);
        //String fileName = new Date().getTime() + "data.xlsx";
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        //response.setHeader("Content-disposition", "attachment;filename=" + fileName);
        ServletOutputStream outputStream = response.getOutputStream();
        workbook.write(outputStream);
    }

    @RequestMapping(value = "/word/out/{id}", method = RequestMethod.GET)
    public void downloadWord(@PathVariable("id") String paperId, HttpServletResponse response) throws Exception {
        XWPFDocument document = paperService.downloadWord(paperId);
        response.setContentType("application/vnd.openxmlformats-officedocument.wordprocessingml.document");
        ServletOutputStream outputStream = response.getOutputStream();
        document.write(outputStream);
    }
}
