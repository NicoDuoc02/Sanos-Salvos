package cl.sanosalvo.main.controller.api;

import cl.sanosalvo.main.dto.PetCreateDTO;
import cl.sanosalvo.main.dto.PetResponseDTO;
import cl.sanosalvo.main.service.PetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pets")
@CrossOrigin(origins = "*")
public class PetAPIController {
    
    @Autowired
    private PetService petService;
    
    @GetMapping("/lost")
    public ResponseEntity<List<PetResponseDTO>> getLostPets() {
        return ResponseEntity.ok(petService.getLostPets());
    }
    
    @GetMapping("/found")
    public ResponseEntity<List<PetResponseDTO>> getFoundPets() {
        return ResponseEntity.ok(petService.getFoundPets());
    }
    
    @GetMapping("/active")
    public ResponseEntity<List<PetResponseDTO>> getAllActivePets() {
        return ResponseEntity.ok(petService.getAllActivePets());
    }
    
    @PostMapping("/create/{userId}")
    public ResponseEntity<?> createPet(@PathVariable Long userId, @RequestBody PetCreateDTO dto) {
        try {
            PetResponseDTO pet = petService.createPet(userId, dto);
            return ResponseEntity.ok(pet);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(
                new ErrorResponse(e.getMessage())
            );
        }
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<?> getPet(@PathVariable Long id) {
        try {
            PetResponseDTO pet = petService.getPetById(id);
            return ResponseEntity.ok(pet);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<PetResponseDTO>> getPetsByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(petService.getPetsByUser(userId));
    }
    
    @PutMapping("/{id}/user/{userId}")
    public ResponseEntity<?> updatePet(@PathVariable Long id, @PathVariable Long userId, @RequestBody PetCreateDTO dto) {
        try {
            PetResponseDTO pet = petService.updatePet(id, userId, dto);
            return ResponseEntity.ok(pet);
        } catch (RuntimeException e) {
            return ResponseEntity.status(403).body(
                new ErrorResponse(e.getMessage())
            );
        }
    }
    
    @DeleteMapping("/{id}/user/{userId}")
    public ResponseEntity<?> deletePet(@PathVariable Long id, @PathVariable Long userId) {
        try {
            petService.deletePet(id, userId);
            return ResponseEntity.ok(new SuccessResponse("Mascota eliminada"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(403).body(
                new ErrorResponse(e.getMessage())
            );
        }
    }
    
    @PatchMapping("/{id}/resolve/user/{userId}")
    public ResponseEntity<?> resolvePet(@PathVariable Long id, @PathVariable Long userId) {
        try {
            PetResponseDTO pet = petService.resolvePet(id, userId);
            return ResponseEntity.ok(pet);
        } catch (RuntimeException e) {
            return ResponseEntity.status(403).body(
                new ErrorResponse(e.getMessage())
            );
        }
    }
    
    public static class ErrorResponse {
        public String error;
        public ErrorResponse(String error) {
            this.error = error;
        }
    }
    
    public static class SuccessResponse {
        public String message;
        public SuccessResponse(String message) {
            this.message = message;
        }
    }
}
