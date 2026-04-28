// Inicializar mapa
let mapInstance = null;
let selectedLat = null;
let selectedLng = null;
let circleLayer = null;

function setupClickHandler() {
    if (mapInstance) {
        // Evento click en el mapa
        mapInstance.on('click', function(e) {
            selectedLat = e.latlng.lat;
            selectedLng = e.latlng.lng;
            
            var latInput = document.getElementById('latitude');
            var lngInput = document.getElementById('longitude');
            
            if (latInput) latInput.value = selectedLat;
            if (lngInput) lngInput.value = selectedLng;
            
            // Limpiar marcador anterior
            mapInstance.eachLayer(function(layer) {
                if (layer instanceof L.Marker && layer.getLatLng().lat === selectedLat && 
                    layer.getLatLng().lng === selectedLng) {
                    return;
                }
                if (layer instanceof L.Marker) {
                    mapInstance.removeLayer(layer);
                }
            });
            
            // Agregar nuevo marcador
            L.marker([selectedLat, selectedLng]).addTo(mapInstance)
                .bindPopup('Ubicación seleccionada')
                .openPopup();
            
            // Dibujar círculo de 5km
            if (circleLayer) {
                mapInstance.removeLayer(circleLayer);
            }
            
            circleLayer = L.circle([selectedLat, selectedLng], {
                color: 'blue',
                fillColor: '#3388ff',
                fillOpacity: 0.2,
                radius: 5000,
                weight: 2
            }).addTo(mapInstance);
            
            console.log('Ubicación seleccionada:', selectedLat, selectedLng);
        });
    }
}

function initializeMap() {
    if (document.getElementById('map')) {
        // Obtener ubicación actual del usuario
        if (navigator.geolocation) {
            navigator.geolocation.getCurrentPosition(function(position) {
                const lat = position.coords.latitude;
                const lng = position.coords.longitude;
                
                mapInstance = L.map('map').setView([lat, lng], 13);
                setupMapTileLayer();
                setupClickHandler();
                
                // Marcar ubicación inicial del usuario
                L.marker([lat, lng], {
                    title: 'Tu ubicación'
                }).addTo(mapInstance).bindPopup('Tu ubicación actual');
            }, function(error) {
                // Si no se puede obtener ubicación, usar ubicación por defecto
                console.log('Usando ubicación por defecto');
                mapInstance = L.map('map').setView([-33.8688, -151.2093], 13);
                setupMapTileLayer();
                setupClickHandler();
            });
        } else {
            mapInstance = L.map('map').setView([-33.8688, -151.2093], 13);
            setupMapTileLayer();
            setupClickHandler();
        }
    }
}

function setupMapTileLayer() {
    L.tileLayer('https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png', {
        attribution: '© OpenStreetMap contributors',
        maxZoom: 19
    }).addTo(mapInstance);
}

function submitPet() {
    const form = document.getElementById('petForm');
    
    if (!selectedLat || !selectedLng) {
        alert('Por favor selecciona una ubicación en el mapa');
        return;
    }
    
    // Aquí se enviaría el formulario vía AJAX o se submitiría
    alert('Mascota reportada en: ' + selectedLat + ', ' + selectedLng);
    // form.submit();
}

// Calcular distancia entre dos puntos (Fórmula de Haversine)
function calculateDistance(lat1, lon1, lat2, lon2) {
    const R = 6371; // Radio de la Tierra en km
    const dLat = (lat2 - lat1) * Math.PI / 180;
    const dLon = (lon2 - lon1) * Math.PI / 180;
    const a = 
        Math.sin(dLat/2) * Math.sin(dLat/2) +
        Math.cos(lat1 * Math.PI / 180) * Math.cos(lat2 * Math.PI / 180) *
        Math.sin(dLon/2) * Math.sin(dLon/2);
    const c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1-a));
    return R * c;
}

// Inicializar cuando el documento esté listo
document.addEventListener('DOMContentLoaded', function() {
    initializeMap();
});
