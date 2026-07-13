package com.bocascacao.controller;

import com.bocascacao.model.HarvestBatch;
import com.bocascacao.repository.HarvestBatchRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/batches")
@CrossOrigin(origins = "*") // Allows your Next.js Command Center to read this data safely
public class HarvestBatchController {

    @Autowired
    private HarvestBatchRepository repository;

    // Next.js uses this to display the dashboard
    @GetMapping
    public List<HarvestBatch> getAllBatches() {
        return repository.findAll();
    }

    // Your Mobile App will use this to send offline harvests
    @PostMapping
    public HarvestBatch createBatch(@RequestBody HarvestBatch batch) {
        return repository.save(batch);
    }
}
