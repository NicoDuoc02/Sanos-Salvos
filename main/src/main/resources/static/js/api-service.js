// API Service para integración con el backend
class PetAPIService {
    static BASE_URL = '/api/pets';
    static USER_BASE_URL = '/api/users';
    
    static async getLostPets() {
        try {
            const response = await fetch(`${this.BASE_URL}/lost`);
            return await response.json();
        } catch (error) {
            console.error('Error fetching lost pets:', error);
            return [];
        }
    }
    
    static async getFoundPets() {
        try {
            const response = await fetch(`${this.BASE_URL}/found`);
            return await response.json();
        } catch (error) {
            console.error('Error fetching found pets:', error);
            return [];
        }
    }
    
    static async getPetById(id) {
        try {
            const response = await fetch(`${this.BASE_URL}/${id}`);
            return await response.json();
        } catch (error) {
            console.error('Error fetching pet:', error);
            return null;
        }
    }
    
    static async createPet(userId, petData) {
        try {
            const response = await fetch(`${this.BASE_URL}/create/${userId}`, {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json',
                },
                body: JSON.stringify(petData)
            });
            
            if (!response.ok) {
                const error = await response.json();
                throw new Error(error.error || 'Error creando mascota');
            }
            
            return await response.json();
        } catch (error) {
            console.error('Error creating pet:', error);
            throw error;
        }
    }
    
    static async updatePet(petId, userId, petData) {
        try {
            const response = await fetch(`${this.BASE_URL}/${petId}/user/${userId}`, {
                method: 'PUT',
                headers: {
                    'Content-Type': 'application/json',
                },
                body: JSON.stringify(petData)
            });
            
            if (!response.ok) {
                throw new Error('Error actualizando mascota');
            }
            
            return await response.json();
        } catch (error) {
            console.error('Error updating pet:', error);
            throw error;
        }
    }
    
    static async deletePet(petId, userId) {
        try {
            const response = await fetch(`${this.BASE_URL}/${petId}/user/${userId}`, {
                method: 'DELETE'
            });
            
            if (!response.ok) {
                throw new Error('Error eliminando mascota');
            }
            
            return await response.json();
        } catch (error) {
            console.error('Error deleting pet:', error);
            throw error;
        }
    }
    
    static async resolvePet(petId, userId) {
        try {
            const response = await fetch(`${this.BASE_URL}/${petId}/resolve/user/${userId}`, {
                method: 'PATCH'
            });
            
            if (!response.ok) {
                throw new Error('Error resolviendo reporte');
            }
            
            return await response.json();
        } catch (error) {
            console.error('Error resolving pet:', error);
            throw error;
        }
    }
}

class UserAPIService {
    static BASE_URL = '/api/users';
    
    static async getUser(id) {
        try {
            const response = await fetch(`${this.BASE_URL}/${id}`);
            return await response.json();
        } catch (error) {
            console.error('Error fetching user:', error);
            return null;
        }
    }
    
    static async updateUser(id, userData) {
        try {
            const response = await fetch(`${this.BASE_URL}/${id}`, {
                method: 'PUT',
                headers: {
                    'Content-Type': 'application/json',
                },
                body: JSON.stringify(userData)
            });
            
            if (!response.ok) {
                throw new Error('Error actualizando usuario');
            }
            
            return await response.json();
        } catch (error) {
            console.error('Error updating user:', error);
            throw error;
        }
    }
}
