package controllers;

import entities.DeliveryStatus;
import entities.Livreur;
import org.springframework.web.bind.annotation.*;
import services.LivreurService;

import java.util.List;

@RestController
@RequestMapping("/api/livreurs")
public class LivreurController {

    private LivreurService livreurService;

    // Setter injection for XML config
    public void setLivreurService(LivreurService livreurService) {
        this.livreurService = livreurService;
    }

    // Create driver
    @PostMapping("/create")
    @ResponseBody
    public Livreur create(@RequestBody Livreur livreur) {
        livreurService.save(livreur);
        return livreur;
    }

    // Read all drivers
    @GetMapping("/all")
    public List<Livreur> findAll() {
        return livreurService.findAll();
    }

    // Read driver by ID
    @GetMapping("/{id}")
    @ResponseBody
    public Livreur findById(@PathVariable String id) {
        return livreurService.findById(id);
    }

    // Update driver status
    @PutMapping("/{id}/status")
    @ResponseBody
    public Livreur updateStatus(@PathVariable String id, @RequestParam DeliveryStatus status) {
        return livreurService.updateStatus(id, status);
    }

    // Delete driver
    @DeleteMapping("/{id}")
    @ResponseBody
    public String delete(@PathVariable String id) {
        livreurService.delete(id);
        return "Driver deleted successfully!";
    }
}
