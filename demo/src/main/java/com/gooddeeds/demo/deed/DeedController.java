package com.gooddeeds.demo.deed;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@Tag(name = "Buone Azioni", description = "Gestione delle buone azioni (deeds)")
public class DeedController {

    @Autowired
    private DeedService deedService;

    @GetMapping("/deeds")
    @Operation(summary = "Ottieni tutte le buone azioni", description = "Restituisce la lista di tutte le buone azioni registrate")
    @ApiResponse(responseCode = "200", description = "Lista delle buone azioni restituita con successo")
    public Iterable<Deed> getDeeds() {
        return deedService.getAllDeeds();
    }

    @GetMapping("/deeds/{id}")
    @Operation(summary = "Ottieni una buona azione per ID", description = "Restituisce i dettagli di una specifica buona azione")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Buona azione trovata"),
            @ApiResponse(responseCode = "404", description = "Buona azione non trovata")
    })
    public Deed getDeedById(@Parameter(description = "ID della buona azione") @PathVariable Long id) {
        return deedService.getDeedById(id);
    }

    @PostMapping("/deeds/filter")
    @Operation(summary = "Filtra le buone azioni", description = "Restituisce le buone azioni filtrate secondo i criteri specificati")
    @ApiResponse(responseCode = "200", description = "Buone azioni filtrate restituite con successo")
    public Iterable<Deed> filterDeeds(
            @RequestBody DeedFilterRequest filterRequest) {
        return deedService.filterDeeds(
                filterRequest.getTitle(),
                filterRequest.getDescription(),
                filterRequest.getIsCompleted(),
                filterRequest.getDateFrom(),
                filterRequest.getDateTo());
    }

    @PostMapping("/deed")
    public Deed createDeed(@RequestBody Deed deed) {
        return deedService.createDeed(deed);
    }

    @PutMapping("/deed/{id}")
    public Deed updateDeed(@PathVariable Long id, @RequestBody Deed deed) {
        return deedService.updateDeed(id, deed);
    }

    @DeleteMapping("/deed/{id}")
    public void deleteDeed(@PathVariable Long id) {
        deedService.deleteDeed(id);
    }
}
