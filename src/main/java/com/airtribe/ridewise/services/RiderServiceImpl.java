package com.airtribe.ridewise.services;

import com.airtribe.ridewise.entity.Rider;
import com.airtribe.ridewise.exceptions.RiderNotFoundException;
import com.airtribe.ridewise.util.IdGenerator;
import com.airtribe.ridewise.util.Validator;

import java.sql.SQLOutput;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class RiderServiceImpl implements RiderService {

    IdGenerator idGenerator;
    Validator validator;
    public Map<String, Rider> riders = new LinkedHashMap<>();

    public RiderServiceImpl() {
        this.idGenerator = new IdGenerator();
        this.validator = new Validator();
    }

    public RiderServiceImpl(IdGenerator idGenerator, Validator validator) {
        this.idGenerator = idGenerator;
        this.validator = validator;
    }

    @Override
    public Rider registerRider(Rider rider) {
        validator.validateRider(rider);
            String riderId = idGenerator.generateRiderId();
            rider.setRiderId(riderId);

            if(riders.containsKey(riderId)){
                System.out.println("Rider with ID " + riderId + " already exists.");
                return null;
            }
        riders.put(riderId, rider);
        System.out.println("Rider registered successfully: " + rider.getName() + " with ID: " + rider.getRiderId());
        return rider;

    }

    @Override
    public void getRiderById(String riderId)  throws RiderNotFoundException {
        if(!riders.containsKey(riderId))  {
            throw new RiderNotFoundException("Rider with ID " + riderId + " not found.");
        }

        System.out.println("Rider found: " + riders.get(riderId).getName());

    }

    @Override
    public Rider updateRiderLocation(String riderId, double newLocation) {
        return null;
    }

    @Override
    public List<Rider> getAllRiders() {

        return riders.values().stream().toList();
    }


}
