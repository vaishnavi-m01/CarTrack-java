package com.cartrack.CarTrackPro.controller;

import com.cartrack.CarTrackPro.model.TimelineResponse;
import com.cartrack.CarTrackPro.service.TimelineService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/vehicles")
@RequiredArgsConstructor
public class VehicleLogController {

    private final TimelineService timelineService;

    @GetMapping("/{id}/timeline")
    public ResponseEntity<List<TimelineResponse>> getVehicleTimeline(@PathVariable("id") Integer id) {
        return ResponseEntity.ok(timelineService.getVehicleTimeline(id));
    }
}
