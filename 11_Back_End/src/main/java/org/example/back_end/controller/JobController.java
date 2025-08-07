package org.example.back_end.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.back_end.dto.JobDTO;
import org.example.back_end.entity.Job;
import org.example.back_end.excepiton.ResourceNotFoundException;
import org.example.back_end.repository.JobRepository;
import org.example.back_end.service.impl.JobServiceImpl;
import org.example.back_end.util.APIResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RequestMapping("api/v1/job")
@RestController
@RequiredArgsConstructor
@CrossOrigin
@Slf4j
public class JobController {

    private final JobServiceImpl jobService;
    private final JobRepository jobRepository;

    @PostMapping("create")
    public ResponseEntity<APIResponse> createJob(@Valid @RequestBody JobDTO jobDTO) {
        jobService.saveJob(jobDTO);

        log.info("INFO - job created");
//        return ResponseEntity.ok(new APIResponse(200,"saved sucessfully",null));
        return new ResponseEntity<>(new APIResponse(201,"saved successfully",null), HttpStatus.CREATED);
    }

    @PutMapping("edit")
    public ResponseEntity<APIResponse> updateJob(@RequestBody JobDTO jobDTO) {
        jobService.updateJob(jobDTO);
        return ResponseEntity.ok(new APIResponse(200, "Job updated successfully", null));
    }

    @GetMapping("alljobs")
    public ResponseEntity<APIResponse> getAllJobs() {
        List<JobDTO> jobDTO = jobService.getAllJobs();
        return ResponseEntity.ok(new APIResponse(200,"all jobs",jobDTO));
    }

    @PatchMapping("status/{id}")
    public ResponseEntity<APIResponse> changeStatus(@PathVariable Integer id) {
        jobService.changeJobStatus(id);
        return ResponseEntity.ok(new APIResponse(200,"change successfully",null));
    }

    @GetMapping("search/{keyword}")
    public ResponseEntity<APIResponse> searchJob(@PathVariable String keyword) {
        List<JobDTO> rest = jobService.getAllJobsByKeyword(keyword);
        return ResponseEntity.ok(new APIResponse(200,"search successfully",rest));
    }

    @DeleteMapping("delete/{id}")
    public void deleteJob(@PathVariable Integer id) {
        Optional<Job> existingJob = jobRepository.findById(id);
        if (existingJob.isPresent()) {
            jobRepository.delete(existingJob.get());
        }
        else {
            throw new ResourceNotFoundException("Job not found");
        }
    }
}
