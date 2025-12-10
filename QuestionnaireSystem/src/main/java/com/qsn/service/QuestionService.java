package com.qsn.service;

import com.qsn.entity.QuestionEntity;
import com.qsn.entity.vo.AddQuestionVo;

import java.util.List;

public interface QuestionService {

    String addOneQuestion(QuestionEntity qs);

    List<QuestionEntity> getQuestionListByPaperId(String paperId);

    int updateQuestionById(QuestionEntity qs);

    int deleteQuestionById(String id);

    void delQuestionByPaperId(String paperId);

    AddQuestionVo getQuestionInfoByPaperIdAndIndex(String paperId, int i);

    Integer getOrderByQsId(String qsId);
}
