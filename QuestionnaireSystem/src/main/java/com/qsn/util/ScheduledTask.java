package com.qsn.util;

import com.qsn.entity.PaperEntity;
import com.qsn.service.PaperService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.List;

@Component
public class ScheduledTask {

    @Autowired
    private PaperService paperService;

    /**
     * @return
     */
    @Scheduled(cron = "0/5 * * * * 0-6")
    public void updatePaperStatus() {
        List<PaperEntity> isPubPapers = paperService.getPaperListByStatus(Constant.IS_PUBLISHED);
        for(PaperEntity paper : isPubPapers) {
            if(paper.getEndTime().getTime() - new Date().getTime() < 0) {
                paperService.updateStatusByPaperId(paper.getId(), Constant.IS_OVERDUE);
            }
        }
    }

}
