package com.qsn.service;

import com.qsn.entity.AnswerEntity;
import com.qsn.entity.AnswerInfoEntity;

import java.util.List;

public interface AnswerService {

    String addOneAnswer(AnswerEntity ans);

    List<AnswerInfoEntity> getAnswerInfoList(String paperId);

    List<AnswerEntity> getAnswerListByPaperIdAndSaveId(String paperId, Integer id);

    Integer getAnswerCountByPaperIdAndQsId(String paperId, String id);

    List<AnswerEntity> getAnswerByPaperIdAndQsId(String paperId, String id);
}
