package controllers;

import entities.Colis;
import entities.DeliveryStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import services.ColisService;
import services.LivreurService;

import java.util.List;

@Controller
@RequestMapping("/api/colis")
public class ColisController {

    private ColisService colisService;
    private LivreurService livreurService;

    public void setColisService(ColisService colisService) {
        this.colisService = colisService;
    }

    public void setLivreurService(LivreurService livreurService) {
        this.livreurService = livreurService;
    }

    // Register parcel and assign to a driver
    @PostMapping("/assign")
    @ResponseBody
    public Colis assignParcel(@RequestBody Colis colis, @RequestParam String livreurId) {
        colis.setLivreur(livreurService.findById(livreurId));
        colisService.save(colis);
        return colis;
    }

    // Update parcel status
    @PutMapping("/{id}/status")
    @ResponseBody
    public Colis updateStatus(@PathVariable String id, @RequestParam DeliveryStatus status) {
        Colis colis = colisService.findById(id);
        if (colis != null) {
            colis.setStatut(status.name());
            colisService.save(colis);
        }
        return colis;
    }

    // List all parcels assigned to a driver
    @GetMapping("/livreur/{livreurId}")
    @ResponseBody
    public List<Colis> getParcelsByDriver(@PathVariable String livreurId) {
        return colisService.findByLivreurId(livreurId);
    }

    // Delete parcel
    @DeleteMapping("/{id}")
    @ResponseBody
    public String delete(@PathVariable String id) {
        colisService.delete(id);
        return "Parcel deleted successfully!";
    }

    // Update parcel information
    @PutMapping("/{id}/edit")
    @ResponseBody
    public Colis editParcel(@PathVariable String id, @RequestBody Colis updatedColis) {
        Colis colis = colisService.findById(id);
        if (colis != null) {
            colis.setDestinataire(updatedColis.getDestinataire());
            colis.setAdresse(updatedColis.getAdresse());
            colis.setPoids(updatedColis.getPoids());
            colis.setStatut(updatedColis.getStatut());
            colis.setLivreur(updatedColis.getLivreur());
            colisService.save(colis);
        }
        return colis;
    }
}
