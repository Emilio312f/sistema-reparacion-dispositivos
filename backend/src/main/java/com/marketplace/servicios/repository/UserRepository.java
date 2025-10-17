package com.marketplace.servicios.repository;

import com.marketplace.servicios.entity.User;
import com.marketplace.servicios.entity.UserRole;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Repositorio para la entidad User
 * 
 * Proporciona métodos de acceso a datos para usuarios,
 * incluyendo consultas personalizadas para autenticación
 * y gestión de usuarios.
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    // =========================================================================
    // MÉTODOS PARA AUTENTICACIÓN
    // =========================================================================
    
    /**
     * Busca un usuario por su email
     */
    Optional<User> findByEmail(String email);
    
    /**
     * Busca un usuario por email que esté activo
     */
    Optional<User> findByEmailAndIsActiveTrue(String email);
    
    /**
     * Verifica si existe un usuario con el email dado
     */
    boolean existsByEmail(String email);
    
    /**
     * Verifica si existe un usuario activo con el email dado
     */
    boolean existsByEmailAndIsActiveTrue(String email);
    
    // =========================================================================
    // MÉTODOS POR ROLE
    // =========================================================================
    
    /**
     * Busca usuarios por rol
     */
    List<User> findByRole(UserRole role);
    
    /**
     * Busca usuarios activos por rol
     */
    List<User> findByRoleAndIsActiveTrue(UserRole role);
    
    /**
     * Busca usuarios por rol con paginación
     */
    Page<User> findByRole(UserRole role, Pageable pageable);
    
    /**
     * Busca usuarios activos por rol con paginación
     */
    Page<User> findByRoleAndIsActiveTrue(UserRole role, Pageable pageable);
    
    // =========================================================================
    // MÉTODOS POR ESTADO
    // =========================================================================
    
    /**
     * Busca usuarios activos
     */
    List<User> findByIsActiveTrue();
    
    /**
     * Busca usuarios inactivos
     */
    List<User> findByIsActiveFalse();
    
    /**
     * Busca usuarios con email verificado
     */
    List<User> findByEmailVerifiedTrue();
    
    /**
     * Busca usuarios con email no verificado
     */
    List<User> findByEmailVerifiedFalse();
    
    // =========================================================================
    // MÉTODOS DE BÚSQUEDA AVANZADA
    // =========================================================================
    
    /**
     * Busca usuarios por nombre o apellido (case insensitive)
     */
    @Query("SELECT u FROM User u WHERE " +
           "LOWER(u.firstName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(u.lastName) LIKE LOWER(CONCAT('%', :searchTerm, '%'))")
    List<User> findByNameContainingIgnoreCase(@Param("searchTerm") String searchTerm);
    
    /**
     * Busca usuarios por email, nombre o apellido (case insensitive)
     */
    @Query("SELECT u FROM User u WHERE " +
           "LOWER(u.email) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(u.firstName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(u.lastName) LIKE LOWER(CONCAT('%', :searchTerm, '%'))")
    Page<User> findByEmailOrNameContainingIgnoreCase(@Param("searchTerm") String searchTerm, Pageable pageable);
    
    /**
     * Busca usuarios activos por email, nombre o apellido
     */
    @Query("SELECT u FROM User u WHERE u.isActive = true AND " +
           "(LOWER(u.email) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(u.firstName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(u.lastName) LIKE LOWER(CONCAT('%', :searchTerm, '%')))")
    Page<User> findActiveUsersByEmailOrNameContainingIgnoreCase(@Param("searchTerm") String searchTerm, Pageable pageable);
    
    // =========================================================================
    // MÉTODOS POR FECHA
    // =========================================================================
    
    /**
     * Busca usuarios creados después de una fecha específica
     */
    List<User> findByCreatedAtAfter(LocalDateTime date);
    
    /**
     * Busca usuarios creados entre dos fechas
     */
    List<User> findByCreatedAtBetween(LocalDateTime startDate, LocalDateTime endDate);
    
    /**
     * Busca usuarios creados hoy
     */
    @Query("SELECT u FROM User u WHERE DATE(u.createdAt) = CURRENT_DATE")
    List<User> findUsersCreatedToday();
    
    // =========================================================================
    // MÉTODOS DE ESTADÍSTICAS
    // =========================================================================
    
    /**
     * Cuenta usuarios por rol
     */
    long countByRole(UserRole role);
    
    /**
     * Cuenta usuarios activos por rol
     */
    long countByRoleAndIsActiveTrue(UserRole role);
    
    /**
     * Cuenta usuarios activos
     */
    long countByIsActiveTrue();
    
    /**
     * Cuenta usuarios con email verificado
     */
    long countByEmailVerifiedTrue();
    
    /**
     * Obtiene estadísticas de usuarios por rol
     */
    @Query("SELECT u.role, COUNT(u) FROM User u GROUP BY u.role")
    List<Object[]> getUserStatsByRole();
    
    /**
     * Obtiene estadísticas de usuarios activos por rol
     */
    @Query("SELECT u.role, COUNT(u) FROM User u WHERE u.isActive = true GROUP BY u.role")
    List<Object[]> getActiveUserStatsByRole();
    
    // =========================================================================
    // MÉTODOS PARA TÉCNICOS
    // =========================================================================
    
    /**
     * Busca técnicos con perfil completo
     */
    @Query("SELECT u FROM User u LEFT JOIN FETCH u.technicianProfile tp " +
           "WHERE u.role = 'TECHNICIAN' AND u.isActive = true AND tp IS NOT NULL")
    List<User> findActiveTechniciansWithProfile();
    
    /**
     * Busca técnicos por ciudad
     */
    @Query("SELECT u FROM User u JOIN u.technicianProfile tp " +
           "WHERE u.role = 'TECHNICIAN' AND u.isActive = true AND " +
           "LOWER(tp.city) = LOWER(:city)")
    List<User> findTechniciansByCity(@Param("city") String city);
    
    /**
     * Busca técnicos disponibles
     */
    @Query("SELECT u FROM User u JOIN u.technicianProfile tp " +
           "WHERE u.role = 'TECHNICIAN' AND u.isActive = true AND tp.isAvailable = true")
    List<User> findAvailableTechnicians();
}