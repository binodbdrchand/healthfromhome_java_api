package com.healthfromhome.api.repository;

import com.healthfromhome.api.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RoomRepository extends JpaRepository<Room, Long> {

    List<Room> findByAvailability(String availability);
    List<Room> findByDepartmentId(Long departmentId);

}