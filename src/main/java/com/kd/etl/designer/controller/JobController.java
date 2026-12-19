package com.kd.etl.designer.controller;

import com.kd.etl.designer.service.JobAnalysisService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

import java.io.IOException;

@Slf4j
@RestController()
@RequestMapping("/job")
public class JobController {

    private JobAnalysisService jobAnalysisService;

    public JobController(JobAnalysisService jobAnalysisService){
        this.jobAnalysisService = jobAnalysisService;
    }

    @GetMapping(value="/analyse/{jobId}", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> createJournal(@PathVariable String jobId) throws IOException {
        log.info("analysing the job id : {}", jobId);
        return jobAnalysisService.analyseEtlJob(jobId);
    }

}
