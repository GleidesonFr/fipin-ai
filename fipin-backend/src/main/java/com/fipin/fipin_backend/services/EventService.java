package com.fipin.fipin_backend.services;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fipin.fipin_backend.data.EventsDTO;
import com.fipin.fipin_backend.errors.EventNotFoundException;
import com.fipin.fipin_backend.models.EventsModel;
import com.fipin.fipin_backend.repositories.EventsRepository;

@Service
public class EventService {

    @Autowired
    private EventsRepository eventsRepository;

    public EventsModel createEvent(EventsDTO eventsDTO){
        if(eventsRepository.existsById(eventsDTO.id())){
            throw new EventNotFoundException();
        }else{
            EventsModel eventsModel = new EventsModel();
            eventsModel.setCreated_at(eventsDTO.created_at());
            eventsModel.setDate(eventsDTO.date());
            eventsModel.setDescription(eventsDTO.description());
            eventsModel.setTitle(eventsDTO.title());
            eventsModel.setUpdated_at(eventsDTO.updated_at());
            eventsModel.setUser(eventsDTO.usersModel());
            return eventsRepository.save(eventsModel);
        }
    }

    public List<EventsModel> listAllEventsByUser(UUID userId){
        return eventsRepository.findByUserId(userId);
    }

    public EventsModel findEventByid(UUID id){
        return eventsRepository.findById(id)
        .orElseThrow(() -> new EventNotFoundException());
    }

    public void deleteEvent(UUID id){
        eventsRepository.deleteById(id);
    }

    public EventsModel updateEvent(UUID id, EventsDTO eventsDTO) {
        EventsModel event = eventsRepository.findById(id)
        .orElseThrow(() -> new EventNotFoundException());
        event.setCreated_at(eventsDTO.created_at());
        event.setDate(eventsDTO.date());
        event.setDescription(eventsDTO.description());
        event.setTitle(eventsDTO.title());
        event.setUpdated_at(eventsDTO.updated_at());
        event.setUser(eventsDTO.usersModel());
        return eventsRepository.saveAndFlush(event);
    }
}
