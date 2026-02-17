package com.cartrack.CarTrackPro.service;

import com.cartrack.CarTrackPro.model.TimelineResponse;
import java.util.List;

public interface TimelineService {
    List<TimelineResponse> getVehicleTimeline(Integer vehicleId);
}
