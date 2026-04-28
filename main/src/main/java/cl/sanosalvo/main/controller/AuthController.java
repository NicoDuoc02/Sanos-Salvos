package cl.sanosalvo.main.controller;

import cl.sanosalvo.main.dto.UserLoginDTO;
import cl.sanosalvo.main.dto.UserRegisterDTO;
import cl.sanosalvo.main.dto.UserResponseDTO;
import cl.sanosalvo.main.model.User;
import cl.sanosalvo.main.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/auth")
public class AuthController {
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private AuthenticationManager authenticationManager;
    
    @GetMapping("/register")
    public String registerPage(Model model) {
        model.addAttribute("userRegisterDTO", new UserRegisterDTO());
        return "auth/register";
    }
    
    @PostMapping("/register")
    public String registerUser(@ModelAttribute UserRegisterDTO dto, Model model) {
        try {
            UserResponseDTO user = userService.registerUser(dto);
            return "redirect:/auth/login?success";
        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            return "auth/register";
        }
    }
    
    @GetMapping("/login")
    public String loginPage() {
        return "auth/login";
    }
    
    @PostMapping("/login")
    public String loginUser(@ModelAttribute UserLoginDTO dto, Model model) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(dto.getUsername(), dto.getPassword())
            );
            SecurityContextHolder.getContext().setAuthentication(authentication);
            return "redirect:/dashboard";
        } catch (Exception e) {
            model.addAttribute("error", "Usuario o contraseña incorrectos");
            return "auth/login";
        }
    }
    
    @PostMapping("/logout")
    public String logout() {
        SecurityContextHolder.clearContext();
        return "redirect:/";
    }
}
