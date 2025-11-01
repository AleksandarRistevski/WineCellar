package com.Alex.WineCellar.controller;

import com.Alex.WineCellar.exception.NotFoundException;
import com.Alex.WineCellar.model.Wine;
import com.Alex.WineCellar.model.WineRepository;
import com.Alex.WineCellar.model.WineType;
import jakarta.validation.Valid;
import jakarta.validation.constraints.PositiveOrZero;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/wines")
public class WineController {
    public final WineRepository repo;

    public WineController(WineRepository repo){
        this.repo = repo;
    }
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Wine create(@Valid @RequestBody Wine wine){
        return repo.save(wine);
    }
    @GetMapping
    public List<Wine> all() {
        return repo.findAll();
    }
    @GetMapping("/{id}")
    public Wine one(@PathVariable Integer id){
        return repo.findById(id).orElseThrow
                (()-> new NotFoundException("Wine not found: " +id));
    }
    @PutMapping("/{id}")
    public Wine update(@PathVariable Integer id, @Valid @RequestBody Wine updated) {
        return repo.findById(id).map(existing -> {
            existing.setName(updated.getName());
            existing.setVintage(updated.getVintage());
            existing.setType(updated.getType());
            existing.setAbv(updated.getAbv());
            existing.setRegion(updated.getRegion());
            existing.setQuantity(updated.getQuantity());
            return repo.save(existing);
        }).orElseThrow(() -> new NotFoundException("Wine not found: " + id));
    }
    @PatchMapping("/{id}/stock")
    public Wine patchStock(@PathVariable Integer id, @RequestParam int delta) {
        return repo.findById(id).map(existing -> {
            int q = Math.max(0, existing.getQuantity() + delta);
            existing.setQuantity(q);
            return repo.save(existing);
        }).orElseThrow(() -> new NotFoundException("Wine not found: " + id));
    }
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) {
        if (!repo.existsById(id)) throw new NotFoundException("Wine not found: " + id);
        repo.deleteById(id);
    }

}

