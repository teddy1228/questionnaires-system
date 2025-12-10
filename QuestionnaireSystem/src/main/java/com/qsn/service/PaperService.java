package com.qsn.service;

import com.qsn.entity.PaperEntity;
import com.qsn.entity.vo.AddAnswerVo;
import com.qsn.entity.vo.AddPaperVo;
import com.qsn.entity.vo.GetPaperVo;
import com.qsn.entity.vo.QsAnalyseVo;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.xwpf.usermodel.XWPFDocument;

import java.util.Date;
import java.util.List;

public interface PaperService {

    void savePaper(int userId, AddPaperVo paperVo);

    void editPaper(int userId, AddPaperVo paperVo);

    List<GetPaperVo> getPaperListByUserId(int userId);

    List<GetPaperVo> getPaperListByUserIdAndTitle(int userId, String text);

    List<GetPaperVo> getPaperListByUserIdAndStatus(int userId, Integer status);

    void updateStatusByPaperId(String paperId, Integer status);

    void delPaperInfoAndData(String paperId);

    PaperEntity getPaperById(String paperId);

    AddPaperVo getPaperInfoById(String paperId);

    void saveAnswerByPaperId(String paperId, List<AddAnswerVo> ansVos);

    XSSFWorkbook downloadExcel(String paperId) throws Exception;

    XWPFDocument downloadWord(String paperId) throws Exception;

    void updateEndTimeByPaperId(String paperId, Date date);

    List<PaperEntity> getPaperListByStatus(Integer isPublished);

    List<QsAnalyseVo> getPaperAnalyseInfoByPaperId(String paperId);

    List<PaperEntity> getPaperList();
}
