package cl.sanosalvo.main.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import cl.sanosalvo.main.model.Role;
import cl.sanosalvo.main.model.RoleEnum;
import cl.sanosalvo.main.repository.RoleRepository;

@Component
public class DataInitializer implements CommandLineRunner {
    
    @Autowired
    private RoleRepository roleRepository;
    
    @Override
    public void run(String... args) throws Exception {
        // Crear roles por defecto si no existen
        if (roleRepository.findByName(RoleEnum.USER).isEmpty()) {
            roleRepository.save(new Role(RoleEnum.USER));
        }
        
        if (roleRepository.findByName(RoleEnum.ADMIN).isEmpty()) {
            roleRepository.save(new Role(RoleEnum.ADMIN));
        }
    }
}
