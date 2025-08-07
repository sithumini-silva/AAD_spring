package org.example.back_end.service;

import org.example.back_end.dto.JobDTO;
import org.springframework.data.domain.Page;

import java.util.List;

public interface JobService {
    public void saveJob(JobDTO jobDTO);
    public void updateJob(JobDTO jobDTO);
    List<JobDTO> getAllJobs();
    public void changeJobStatus(Integer id);
    public List<JobDTO> getAllJobsByKeyword(String keyword);
    public void deleteJob(Integer id);
    public Page<JobDTO> getPaginatedJobs(int page, int size);
}
