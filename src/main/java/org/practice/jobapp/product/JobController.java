package org.practice.jobapp.product;

import org.springframework.ui.Model;
import org.practice.jobapp.product.model.JobPost;
import org.practice.jobapp.product.repo.JobRepo;
import org.practice.jobapp.product.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
public class JobController {

    @Autowired
    private JobService jobService;

    @RequestMapping({"/","/home"})
    public String home(){
        return "home";
    }

    @RequestMapping("/addjob")
    public String addJob(){
        return "addjob";
    }

    @PostMapping("handleForm")
    public String handleForm(JobPost  jobPost){
        jobService.addData(jobPost);
        return "success";
    }

    @GetMapping("/viewalljobs")
    public String viewJobs(Model m){
        List<JobPost> jobPosts = jobService.getAllJobs();
        m.addAttribute("jobPosts", jobPosts);
        return "viewalljobs";
    }
}
