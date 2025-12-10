package com.qsn.controller;

import com.qsn.entity.vo.AddQuestionVo;
import com.qsn.service.QuestionService;
import com.qsn.util.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/qs")
public class QuestionController {

    @Autowired
    private QuestionService qsService;

    /**
     * @return
     */
    @RequestMapping("/info/{id}/{index}")
    public R getQuestionInfo(@PathVariable("id") String paperId, @PathVariable("index") int index) {
        AddQuestionVo qsVo = qsService.getQuestionInfoByPaperIdAndIndex(paperId, index - 1);
        return R.ok().put("data", qsVo);
    }

}
