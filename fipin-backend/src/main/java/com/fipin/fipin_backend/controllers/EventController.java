package com.fipin.fipin_backend.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fipin.fipin_backend.data.EventsDTO;
import com.fipin.fipin_backend.models.EventsModel;
import com.fipin.fipin_backend.services.EventService;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping("/api/events")
public class EventController {

    @Autowired
    private EventService eventService;
    
    @PostMapping("/")
    public ResponseEntity<EventsModel> createEvent(@RequestBody EventsDTO eventsDTO) {
        EventsModel event = eventService.createEvent(eventsDTO);
        return new ResponseEntity<>(event, HttpStatus.CREATED);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<EventsModel>> listEventsByUser(@PathVariable UUID userId) {
        List<EventsModel> events = eventService.listAllEventsByUser(userId);
        return new ResponseEntity<>(events, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EventsModel> getEventById(@PathVariable UUID id) {
        EventsModel event = eventService.findEventByid(id);
        return new ResponseEntity<>(event, HttpStatus.ACCEPTED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EventsModel> updateEvent(@PathVariable UUID id, @RequestBody EventsDTO eventsDTO) {
        EventsModel event = eventService.updateEvent(id, eventsDTO);
        return new ResponseEntity<>(event, HttpStatus.ACCEPTED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Boolean> deleteEvent(@PathVariable UUID id){
        eventService.deleteEvent(id);
        return new ResponseEntity<>(true, HttpStatus.ACCEPTED);
    }   
}
