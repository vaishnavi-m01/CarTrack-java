package com.cartrack.CarTrackPro.service;

import java.util.List;
import java.util.Optional;
import com.cartrack.CarTrackPro.entity.TripEntity;

public interface TripService {
    TripEntity createTrip(TripEntity trip);

    List<TripEntity> getAllTrips(Integer vehicleId);

    List<TripEntity> getTripsByVehicleId(Integer vehicleId);

    Optional<TripEntity> getById(Integer id);

    TripEntity updateTrip(Integer id, TripEntity trip);

    void deleteTrip(Integer id);
}
