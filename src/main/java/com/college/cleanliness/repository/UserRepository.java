package com.college.cleanliness.repository;

import com.college.cleanliness.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    
    boolean existsByEmail(String email);
    
    @Query("SELECT u FROM User u JOIN u.roles r WHERE r.name = 'STAFF'")
    List<User> findAllStaff();
    
    @Query("SELECT u FROM User u JOIN u.roles r WHERE r.name = 'STUDENT'")
    List<User> findAllStudents();
    
    @Query("SELECT u FROM User u JOIN u.roles r WHERE r.name = 'STAFF' ORDER BY u.points DESC")
    List<User> findTopStaffByPoints();
    
    @Query("SELECT COUNT(u) FROM User u JOIN u.roles r WHERE r.name = 'STUDENT'")
    Long countStudents();
    
    @Query("SELECT COUNT(u) FROM User u JOIN u.roles r WHERE r.name = 'STAFF'")
    Long countStaff();
}
