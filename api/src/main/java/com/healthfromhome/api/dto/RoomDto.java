package com.healthfromhome.api.dto;

public record RoomDto(
        Long id,
        String roomNumber,
        String type,
        Integer capacity,
        String availability,
        Long departmentId,
        String departmentName
) {}