package com.cartrack.CarTrackPro.serviceImgl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import com.cartrack.CarTrackPro.entity.TripEntity;
import com.cartrack.CarTrackPro.repository.TripRepository;
import com.cartrack.CarTrackPro.service.TripService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TripServiceImgl implements TripService {

    private final TripRepository tripRepository;

    @Override
    public TripEntity createTrip(TripEntity trip) {
        trip.setId(null);
        return tripRepository.save(trip);
    }

    @Override
    public List<TripEntity> getAllTrips(Integer vehicleId) {
        if (vehicleId != null && vehicleId != 0) {
            return tripRepository.findByVehicle_Id(vehicleId);
        }
        return tripRepository.findAll();
    }

    @Override
    public List<TripEntity> getTripsByVehicleId(Integer vehicleId) {
        return tripRepository.findByVehicle_Id(vehicleId);
    }

    @Override
    public Optional<TripEntity> getById(Integer id) {
        return tripRepository.findById(id);
    }

    @Override
    public TripEntity updateTrip(Integer id, TripEntity trip) {
        TripEntity existing = getById(id)
                .orElseThrow(() -> new RuntimeException("Trip not found with id: " + id));

        existing.setVehicle(trip.getVehicle());
        existing.setTitle(trip.getTitle());
        existing.setDate(trip.getDate());
        existing.setDistanceKm(trip.getDistanceKm());
        existing.setDuration(trip.getDuration());
        existing.setNote(trip.getNote());

        return tripRepository.save(existing);
    }

    @Override
    public void deleteTrip(Integer id) {
        tripRepository.deleteById(id);
    }
}
