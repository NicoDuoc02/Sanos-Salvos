package cl.sanosalvo.main.controller;

import cl.sanosalvo.main.dto.PetCreateDTO;
import cl.sanosalvo.main.dto.PetResponseDTO;
import cl.sanosalvo.main.service.PetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/pets")
public class PetController {
    
    @Autowired
    private PetService petService;
    
    @GetMapping("/lost")
    public String lostPets(Model model) {
        List<PetResponseDTO> pets = petService.getLostPets();
        model.addAttribute("pets", pets);
        model.addAttribute("status", "LOST");
        return "pets/list";
    }
    
    @GetMapping("/found")
    public String foundPets(Model model) {
        List<PetResponseDTO> pets = petService.getFoundPets();
        model.addAttribute("pets", pets);
        model.addAttribute("status", "FOUND");
        return "pets/list";
    }
    
    @GetMapping("/create")
    public String createPage(Model model, Authentication auth) {
        if (auth == null || !auth.isAuthenticated()) {
            return "redirect:/auth/login";
        }
        model.addAttribute("petCreateDTO", new PetCreateDTO());
        return "pets/create";
    }
    
    @PostMapping("/create")
    public String createPet(@ModelAttribute PetCreateDTO dto, Authentication auth, Model model) {
        try {
            String username = auth.getName();
            // En una aplicación real, obtenerías el usuario desde el servicio
            // Por ahora asumimos que puedes obtener el userId del usuario autenticado
            model.addAttribute("error", "Por favor usa la API REST para crear mascotas o actualiza este formulario");
            return "pets/create";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "pets/create";
        }
    }
    
    @GetMapping("/{id}")
    public String petDetail(@PathVariable Long id, Model model) {
        try {
            PetResponseDTO pet = petService.getPetById(id);
            model.addAttribute("pet", pet);
            return "pets/detail";
        } catch (RuntimeException e) {
            return "redirect:/pets/lost?error=Pet+not+found";
        }
    }
}
