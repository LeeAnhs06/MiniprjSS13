package org.example.miniprjss13.controller;

import jakarta.validation.Valid;
import org.example.miniprjss13.model.dto.SupplyCreateDTO;
import org.example.miniprjss13.model.entity.Supply;
import org.example.miniprjss13.service.SupplyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/supplies")
public class SupplyController {
    @Autowired
    private SupplyService supplyService;

    @PostMapping
    public Supply create(@Valid @RequestBody SupplyCreateDTO dto) {
        return supplyService.create(dto);
    }

    @GetMapping
    public List<Supply> getAll() {
        return supplyService.getAll();
    }

    @PutMapping("/{id}")
    public Supply update(@PathVariable Long id, @Valid @RequestBody SupplyCreateDTO dto) {
        return supplyService.update(id, dto);
    }

    @PatchMapping("/{id}")
    public Supply patch(@PathVariable Long id, @Valid @RequestBody SupplyCreateDTO dto) {
        return supplyService.patch(id, dto);
    }

    @DeleteMapping("/{id}")
    public Supply delete(@PathVariable Long id) {
        return supplyService.delete(id);
    }
}


