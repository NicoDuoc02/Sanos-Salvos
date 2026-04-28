// Mejorar el formulario de creación de mascota con validación y envío
document.addEventListener('DOMContentLoaded', function() {
    const petForm = document.getElementById('petForm');
    
    if (petForm) {
        // Overriding the submitPet function
        window.submitPet = function() {
            const form = document.getElementById('petForm');
            
            if (!selectedLat || !selectedLng) {
                alert('Por favor selecciona una ubicación en el mapa');
                return;
            }
            
            // Validar formulario
            if (!form.name.value || !form.type.value || !form.color.value || 
                !form.status.value || !form.description.value) {
                alert('Por favor completa todos los campos requeridos');
                return;
            }
            
            // Recopilar datos
            const petData = {
                name: form.name.value,
                type: form.type.value,
                color: form.color.value,
                breed: form.breed.value,
                gender: form.gender.value,
                age: form.age.value ? parseInt(form.age.value) : null,
                status: form.status.value,
                description: form.description.value,
                additionalNotes: form.additionalNotes.value,
                latitude: selectedLat,
                longitude: selectedLng
            };
            
            // Mostrar loading
            const submitBtn = event.target;
            submitBtn.disabled = true;
            submitBtn.textContent = 'Reportando...';
            
            // TODO: Obtener userId del usuario autenticado
            const userId = 1; // Placeholder
            
            PetAPIService.createPet(userId, petData)
                .then(response => {
                    alert('¡Mascota reportada exitosamente!');
                    window.location.href = '/dashboard';
                })
                .catch(error => {
                    alert('Error: ' + error.message);
                    submitBtn.disabled = false;
                    submitBtn.textContent = 'Reportar Mascota';
                });
        };
    }
});
