package com.shivanee.podcastshownotes;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api/jobs")
public class EpisodeJobController {

    private final EpisodeJobRepository repository;

    public EpisodeJobController(EpisodeJobRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public ResponseEntity<EpisodeJob> createJob(@RequestBody EpisodeJob job) {
        job.setId(null);
        job.setStatus("QUEUED");
        EpisodeJob saved = repository.save(job);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping
    public List<EpisodeJob> listJobs() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<EpisodeJob> getJob(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
