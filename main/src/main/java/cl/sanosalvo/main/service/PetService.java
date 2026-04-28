package cl.sanosalvo.main.service;

import cl.sanosalvo.main.dto.PetCreateDTO;
import cl.sanosalvo.main.dto.PetResponseDTO;
import cl.sanosalvo.main.model.Pet;
import cl.sanosalvo.main.model.PetStatus;
import cl.sanosalvo.main.model.ReportStatus;
import cl.sanosalvo.main.model.User;
import cl.sanosalvo.main.repository.PetRepository;
import cl.sanosalvo.main.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class PetService {
    
    @Autowired
    private PetRepository petRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    public PetResponseDTO createPet(Long userId, PetCreateDTO dto) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        
        Pet pet = new Pet();
        pet.setName(dto.getName());
        pet.setType(dto.getType());
        pet.setColor(dto.getColor());
        pet.setDescription(dto.getDescription());
        pet.setStatus(PetStatus.valueOf(dto.getStatus().toUpperCase()));
        pet.setLatitude(dto.getLatitude());
        pet.setLongitude(dto.getLongitude());
        pet.setBreed(dto.getBreed());
        pet.setGender(dto.getGender());
        pet.setAge(dto.getAge());
        pet.setAdditionalNotes(dto.getAdditionalNotes());
        pet.setReportStatus(ReportStatus.ACTIVE);
        pet.setReportedAt(LocalDateTime.now());
        pet.setUser(user);
        
        Pet savedPet = petRepository.save(pet);
        return mapToResponseDTO(savedPet);
    }
    
    public PetResponseDTO getPetById(Long id) {
        Pet pet = petRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Mascota no encontrada"));
        return mapToResponseDTO(pet);
    }
    
    public List<PetResponseDTO> getLostPets() {
        return petRepository.findByStatusAndReportStatus(PetStatus.LOST, ReportStatus.ACTIVE)
            .stream()
            .map(this::mapToResponseDTO)
            .collect(Collectors.toList());
    }
    
    public List<PetResponseDTO> getFoundPets() {
        return petRepository.findByStatusAndReportStatus(PetStatus.FOUND, ReportStatus.ACTIVE)
            .stream()
            .map(this::mapToResponseDTO)
            .collect(Collectors.toList());
    }
    
    public List<PetResponseDTO> getPetsByUser(Long userId) {
        return petRepository.findByUserIdAndReportStatus(userId, ReportStatus.ACTIVE)
            .stream()
            .map(this::mapToResponseDTO)
            .collect(Collectors.toList());
    }
    
    public List<PetResponseDTO> getAllActivePets() {
        return petRepository.findAllByReportStatus(ReportStatus.ACTIVE)
            .stream()
            .map(this::mapToResponseDTO)
            .collect(Collectors.toList());
    }
    
    public PetResponseDTO updatePet(Long petId, Long userId, PetCreateDTO dto) {
        Pet pet = petRepository.findById(petId)
            .orElseThrow(() -> new RuntimeException("Mascota no encontrada"));
        
        if (!pet.getUser().getId().equals(userId)) {
            throw new RuntimeException("No tienes permisos para actualizar esta mascota");
        }
        
        pet.setName(dto.getName());
        pet.setType(dto.getType());
        pet.setColor(dto.getColor());
        pet.setDescription(dto.getDescription());
        pet.setStatus(PetStatus.valueOf(dto.getStatus().toUpperCase()));
        pet.setLatitude(dto.getLatitude());
        pet.setLongitude(dto.getLongitude());
        pet.setBreed(dto.getBreed());
        pet.setGender(dto.getGender());
        pet.setAge(dto.getAge());
        pet.setAdditionalNotes(dto.getAdditionalNotes());
        
        Pet updatedPet = petRepository.save(pet);
        return mapToResponseDTO(updatedPet);
    }
    
    public void deletePet(Long petId, Long userId) {
        Pet pet = petRepository.findById(petId)
            .orElseThrow(() -> new RuntimeException("Mascota no encontrada"));
        
        if (!pet.getUser().getId().equals(userId)) {
            throw new RuntimeException("No tienes permisos para eliminar esta mascota");
        }
        
        petRepository.deleteById(petId);
    }
    
    public PetResponseDTO resolvePet(Long petId, Long userId) {
        Pet pet = petRepository.findById(petId)
            .orElseThrow(() -> new RuntimeException("Mascota no encontrada"));
        
        if (!pet.getUser().getId().equals(userId)) {
            throw new RuntimeException("No tienes permisos para resolver este reporte");
        }
        
        pet.setReportStatus(ReportStatus.RESOLVED);
        Pet updatedPet = petRepository.save(pet);
        return mapToResponseDTO(updatedPet);
    }
    
    private PetResponseDTO mapToResponseDTO(Pet pet) {
        PetResponseDTO dto = new PetResponseDTO();
        dto.setId(pet.getId());
        dto.setName(pet.getName());
        dto.setType(pet.getType());
        dto.setColor(pet.getColor());
        dto.setDescription(pet.getDescription());
        dto.setStatus(pet.getStatus().name());
        dto.setLatitude(pet.getLatitude());
        dto.setLongitude(pet.getLongitude());
        dto.setImageUrl(pet.getImageUrl());
        dto.setReportedAt(pet.getReportedAt());
        dto.setReportStatus(pet.getReportStatus().name());
        dto.setBreed(pet.getBreed());
        dto.setGender(pet.getGender());
        dto.setAge(pet.getAge());
        dto.setAdditionalNotes(pet.getAdditionalNotes());
        dto.setUserId(pet.getUser().getId());
        dto.setUserName(pet.getUser().getFullName());
        dto.setUserPhoneNumber(pet.getUser().getPhoneNumber());
        return dto;
    }
}
