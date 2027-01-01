package eventmanagement.service;

import eventmanagement.model.Event;
import eventmanagement.repository.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventService {

    @Autowired
    private EventRepository eventRepository;

    // 1. Fetch all events from the database
    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }

    // 2. Save a new event to the database
    public Event saveEvent(Event event) {
        return eventRepository.save(event);
    }

    // 3. Delete an event by its ID (ADDED THIS)
    public void deleteEvent(Long id) {
        eventRepository.deleteById(id);
    }
}