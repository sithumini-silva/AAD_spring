package org.example.back_end.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.back_end.dto.JobDTO;
import org.example.back_end.entity.Job;
import org.example.back_end.excepiton.ResourceAlreadyExists;
import org.example.back_end.excepiton.ResourceNotFoundException;
import org.example.back_end.repository.JobRepository;
import org.example.back_end.service.JobService;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class JobServiceImpl implements JobService {

    private final ModelMapper modelMapper;
    private final JobRepository jobRepository;

    @Override
    public void saveJob(JobDTO jobDTO) {
        Job job = jobRepository.findByCompanyAndJobTitle (jobDTO.getCompany() , jobDTO.getJobTitle());
        if (job == null) {
            jobRepository.save(modelMapper.map(jobDTO, Job.class));
        }
        throw new ResourceAlreadyExists("Job is already exists");

    }

    @Override
    public void updateJob(JobDTO jobDTO) {
        Optional<Job> job = jobRepository.findById(jobDTO.getId());

        if(job.isPresent()){
            Job existingJob = job.get();
            existingJob.setJobTitle(jobDTO.getJobTitle());
            existingJob.setCompany(jobDTO.getCompany());
            existingJob.setLocation(jobDTO.getLocation());
            existingJob.setType(jobDTO.getType());
            existingJob.setJobDescription(jobDTO.getJobDescription());
            existingJob.setStatus(jobDTO.getStatus());

            jobRepository.save(existingJob);
        }else {
            throw new ResourceNotFoundException("Job Not Found");
        }
    }


    @Override
    public List<JobDTO> getAllJobs() {
        List<Job> alljobs = jobRepository.findAll();
        if (alljobs.isEmpty()) {
            throw new ResourceNotFoundException("this tabale is empty");
        }
        return modelMapper.map(alljobs, new TypeToken<List<JobDTO>>() {}.getType());
    }

    @Override
    public void changeJobStatus(Integer id) {
        Optional<Job> job = jobRepository.findById(id);

        if(job.isPresent()){
            Job existingJob = job.get();
            if("Activated".equalsIgnoreCase(existingJob.getStatus())){
                existingJob.setStatus("Deactivated");
            }else{
                existingJob.setStatus("Activated");
            }
            jobRepository.save(existingJob);
        }else{
            throw new ResourceNotFoundException("Job Not Found");
        }
    }

    @Override
    public List<JobDTO> getAllJobsByKeyword(String keyword) {
        List<Job> jobs = jobRepository.findJobByJobTitleContainingIgnoreCase(keyword);
        if (jobs.isEmpty()) {
            throw new ResourceNotFoundException("No jobs found with keyword");
        }
        return modelMapper.map(jobs, new TypeToken<List<JobDTO>>() {}.getType());
    }

    @Override
    public void deleteJob(Integer id) {
        Optional<Job> job = jobRepository.findById(id);
        if(job.isPresent()){
            jobRepository.deleteById(id);
        }else{
            throw new ResourceNotFoundException("Job Not Found");
        }
    }


    @Override
    public Page<JobDTO> getPaginatedJobs(int page, int size) {
        Page<Job> jobPage = jobRepository.findAll(PageRequest.of(page, size));
        return jobPage.map(job -> modelMapper.map(job, JobDTO.class));
    }
}
