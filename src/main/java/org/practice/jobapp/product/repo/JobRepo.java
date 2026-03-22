package org.practice.jobapp.product.repo;

import org.practice.jobapp.product.model.JobPost;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Repository
public class JobRepo {

    private List<JobPost> jobs = new ArrayList(Arrays.asList(
            new JobPost(1,"java Developer", "must have good expereince in core understanding", 1, Arrays.asList("java", "springBoot")),
            new JobPost(1,"java Developer", "must have good expereince in core understanding", 1, Arrays.asList("java", "reach", "angular")),
            new JobPost(1,"java Developer", "must have good expereince in core understanding", 1, Arrays.asList("javascript", "springBoot")),
            new JobPost(1,"java Developer", "must have good expereince in core understanding", 1, Arrays.asList("core java", "hibernate mongodb"))
    ));

    public List<JobPost> getAllJobs(){
        return jobs;
    }

    public void addJob(JobPost post){
        jobs.add(post);
        System.out.println(jobs);
    }
}
