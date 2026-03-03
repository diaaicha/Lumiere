package main.java.sn.edu.ugb.demo.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;

import sn.edu.ugb.demo.entity.Produit;
import sn.edu.ugb.demo.service.ProduitService;

@RestController
@RequestMapping("/produits")
@CrossOrigin(origins = "http://localhost:4200")
public class ProduitController {

    private final ProduitService service;

    public ProduitController(ProduitService service) {
        this.service = service;
    }

    @GetMapping
    public List<Produit> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Produit getById(@PathVariable Long id) {
        return service.getById(id)
                .orElseThrow(() -> new RuntimeException("Produit non trouvé"));
    }

    @PostMapping
    public Produit create(@RequestBody Produit produit) {
        return service.save(produit);
    }

    @PutMapping("/{id}")
    public Produit update(@PathVariable Long id, @RequestBody Produit produit) {
        produit.setId(id);
        return service.save(produit);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}