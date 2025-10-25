package com.rahul.demo.Repository;

import com.rahul.demo.Model.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoomRepository extends JpaRepository<Room, Integer> {
    // All CRUD methods are available automatically
    // Examples: findAll(), findById(), save(), deleteById()
}
