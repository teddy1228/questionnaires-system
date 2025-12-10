package com.qsn.service;

import com.qsn.entity.vo.*;

import java.util.List;

public interface ModelService {

    void createPaperModelByModelVo(CreateModelVo modelVo);

    List<GetModelVo> getPaperModelList();

    List<GetModelVo> getPaperModelListByCond(SearchModelVo smVo);

    List<GetTagVo> getTagList();

    AddPaperVo getModelInfoById(String modelId);

    AddQuestionVo getQuestionInfoByModelIdAndIndex(String modelId, int i);
}
