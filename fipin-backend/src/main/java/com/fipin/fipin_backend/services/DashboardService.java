package com.fipin.fipin_backend.services;

import java.time.Instant;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fipin.fipin_backend.models.EventsModel;
import com.fipin.fipin_backend.models.SigaaScrapingLogsModel;
import com.fipin.fipin_backend.models.UsersModel;

@Service
public class DashboardService {

    @Autowired
    private UserService userService;

    @Autowired
    private GradeService gradeService;

    @Autowired
    private EventService eventService;

    @Autowired
    private SigaaScrapingLogsService sigaaScrapingLogsService;
    
    public List<Object> getDashboardInfo(UUID userId){
        Instant today = Instant.now();
        UsersModel user = userService.findUserById(userId);
        Double average = gradeService.calculateGeneralAverageByUser(userId);
        List<EventsModel> events = eventService.listAllEventsByUser(userId).stream().filter(event -> !event.getDate().isBefore(today)).collect(Collectors.toList());
        SigaaScrapingLogsModel scrapingLog = sigaaScrapingLogsService.findAllLogsByUser(userId).getLast();
        return List.of(user, average, events, scrapingLog);

    }
}
