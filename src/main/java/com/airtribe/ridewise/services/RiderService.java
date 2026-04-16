package com.airtribe.ridewise.services;

import com.airtribe.ridewise.entity.Rider;

import java.util.List;

public interface RiderService {


        Rider registerRider(Rider rider);

        void getRiderById(String riderId);

        Rider updateRiderLocation(String riderId, double newLocation);

        List<Rider> getAllRiders();




}
