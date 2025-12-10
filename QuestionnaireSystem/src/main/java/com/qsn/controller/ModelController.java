package com.qsn.controller;

import com.qsn.entity.vo.*;
import com.qsn.util.QsnEnum;
import com.qsn.service.ModelService;
import com.qsn.util.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/model")
@RestController
public class ModelController {

    @Autowired
    private ModelService modelService;

    /**
     * @param modelVo
     * @return
     */
    @RequestMapping("/create")
    public R createPaperModel(@RequestBody CreateModelVo modelVo) {
        modelService.createPaperModelByModelVo(modelVo);
        return R.ok(QsnEnum.MODEL_CREATE_SUCCESS.getMsg());
    }

    /**
     * @return
     */
    @RequestMapping("/list")
    public R getModelList() {
        List<GetModelVo> list = modelService.getPaperModelList();
        return R.ok().put("data", list);
    }

    /**
     * @param smVo
     * @return
     */
    @RequestMapping("/listby")
    public R getModelListBy(@RequestBody SearchModelVo smVo) {
        List<GetModelVo> list = modelService.getPaperModelListByCond(smVo);
        return R.ok().put("data", list);
    }

    /**
     * @return
     */
    @RequestMapping("/tag/list")
    public R getTags() {
        List<GetTagVo> list = modelService.getTagList();
        return R.ok().put("data", list);
    }

    /**
     * @param modelId
     * @return
     */
    @RequestMapping(value = "/info/{id}", method = RequestMethod.GET)
    public R getPaperInfo(@PathVariable("id") String modelId) {
        AddPaperVo paperInfo = modelService.getModelInfoById(modelId);
        return R.ok().put("data", paperInfo);
    }

    /**
     * @return
     */
    @RequestMapping("/qs/info/{id}/{index}")
    public R getQuestionInfo(@PathVariable("id") String modelId, @PathVariable("index") int index) {
        AddQuestionVo qsVo = modelService.getQuestionInfoByModelIdAndIndex(modelId, index - 1);
        return R.ok().put("data", qsVo);
    }

}
