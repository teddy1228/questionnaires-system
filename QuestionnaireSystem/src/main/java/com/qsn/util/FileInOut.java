package com.qsn.util;

import com.qsn.entity.vo.*;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.xwpf.usermodel.ParagraphAlignment;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.apache.poi.xwpf.usermodel.XWPFRun;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.List;

@Component
public class FileInOut {

    public static XSSFWorkbook ExcelExport(List<SaveQsTitleVo> qsTitleVos, List<SaveToExcelVo> excelVos) throws IOException {
        XSSFWorkbook workbook = new XSSFWorkbook();
        XSSFSheet sheet = workbook.createSheet();
        XSSFRow titleRow = sheet.createRow(0);
        int i = 0;
        titleRow.createCell(i++).setCellValue("Order");
        titleRow.createCell(i++).setCellValue("Submit Date");
        for(SaveQsTitleVo qsTitleVo : qsTitleVos) {
            titleRow.createCell(i++).setCellValue(qsTitleVo.getQsOrder() + "."
                    + qsTitleVo.getQsTitle() + "[" +
                    StringUtils.qsType2String(qsTitleVo.getQsType()) + "]");
        }

        int j = 1, k;
        for (SaveToExcelVo excelVo : excelVos) {
            k = 0;
            XSSFRow dataRow = sheet.createRow(j++);
            dataRow.createCell(k++).setCellValue(excelVo.getIndex());
            dataRow.createCell(k++).setCellValue(DateTimeUtils.date2FormatStr(excelVo.getSubmitTime()));
            List<SaveAnswerVo> ans = excelVo.getAns();
            for(SaveAnswerVo answerVo : ans) {
                dataRow.createCell(k++).setCellValue(answerVo.getOptions());
            }
        }

        return workbook;
    }

    public static XWPFDocument WordExport(AddPaperVo paperVo) throws IOException {
        XWPFDocument document = new XWPFDocument();
        XWPFParagraph paragraph = document.createParagraph();
        paragraph.setAlignment(ParagraphAlignment.LEFT);
        XWPFRun run = paragraph.createRun();
        run.setText(paperVo.getTitle());
        run.addCarriageReturn();

        List<AddQuestionVo> qsList = paperVo.getContent();
        for(AddQuestionVo qs : qsList) {
            run.setText(qs.getQs_order() + "." + qs.getQs_title() + "[" +
                    StringUtils.qsType2String(Integer.parseInt(qs.getQs_type())) + "]");
            run.addCarriageReturn();
            List<String> qsOption = qs.getQs_option();
            for(String opt : qsOption) {
                run.addTab();
                run.setText(opt);
                run.addCarriageReturn();
            }
            run.addCarriageReturn();
        }
        return document;
    }

}
