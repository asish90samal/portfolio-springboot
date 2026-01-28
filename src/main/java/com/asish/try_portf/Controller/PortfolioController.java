package com.asish.try_portf.Controller;

import com.asish.try_portf.Model.Project;
import com.asish.try_portf.Model.Skill;
import com.asish.try_portf.Service.PortfolioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class PortfolioController {

    @Autowired
    private PortfolioService portfolioService;

    @GetMapping("/projects")
    public ResponseEntity<List<Project>> getAllProjects(){
        return ResponseEntity.ok(portfolioService.getAllProjects());

    }
    @GetMapping("/projects/{id}")
    public ResponseEntity<Project> getProjectByID(@PathVariable Long id){
        Project project = portfolioService.getProjectById(id);
        if (project != null){
            return ResponseEntity.ok(project);
        }
        return ResponseEntity.notFound().build();
    }
    @GetMapping("/projects/category/{category}")
    public ResponseEntity<List<Project>> getProjectsByCategory(@PathVariable String category) {
        return ResponseEntity.ok(portfolioService.getProjectsByCategory(category));
    }

    @GetMapping("/skills")
    public ResponseEntity<List<Skill>> getAllSkills() {
        return ResponseEntity.ok(portfolioService.getAllSkills());
    }

    @GetMapping("/skills/category/{category}")
    public ResponseEntity<List<Skill>> getSkillsByCategory(@PathVariable String category) {
        return ResponseEntity.ok(portfolioService.getSkillsByCategory(category));
    }
}
