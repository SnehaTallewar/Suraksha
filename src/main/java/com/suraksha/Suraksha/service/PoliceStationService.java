
package com.suraksha.Suraksha.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class PoliceStationService {

    @Value("${geoapify.api.key}")
    private String apiKey;

    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper objectMapper = new ObjectMapper();

    public List<Map<String, Object>> findNearbyPoliceStations(
            double lat, double lon) {

        String url = UriComponentsBuilder
                .fromUriString("https://api.geoapify.com/v2/places")
                .queryParam("categories", "service.police")
                .queryParam("filter",
                        "circle:" + lon + "," + lat + ",5000")
                .queryParam("bias",
                        "proximity:" + lon + "," + lat)
                .queryParam("limit", 20)
                .queryParam("apiKey", apiKey)
                .build()
                .encode()
                .toUriString();

        try {
            String response = restTemplate.getForObject(
                    url, String.class);

            JsonNode features = objectMapper
                    .readTree(response)
                    .path("features");

            List<Map<String, Object>> stations =
                    new ArrayList<>();

            for (JsonNode feature : features) {
                JsonNode properties = feature.path("properties");

                JsonNode coordinates = feature
                        .path("geometry")
                        .path("coordinates");

                double stationLon = coordinates.get(0).asDouble();
                double stationLat = coordinates.get(1).asDouble();

                String name = properties.path("name").asText("");
                String address = properties.path("formatted")
                        .asText("Address unavailable");

                String phone = properties.path("datasource")
                        .path("raw")
                        .path("phone")
                        .asText("");

                if (phone.isBlank()) {
                    phone = properties.path("contact")
                            .path("phone").asText("");
                }

                double distance = calculateDistance(
                        lat, lon, stationLat, stationLon);

                Map<String, Object> station = new HashMap<>();
                station.put("name",
                        name.isBlank() ? "Police Station" : name);
                station.put("address", address);
                station.put("phone", phone);
                station.put("lat", stationLat);
                station.put("lon", stationLon);
                station.put("distanceKm",
                        Math.round(distance * 100.0) / 100.0);
                station.put("mapUrl",
                        "https://www.google.com/maps/dir/?api=1"
                        + "&destination=" + stationLat
                        + "," + stationLon);

                stations.add(station);
            }

            stations.sort(Comparator.comparingDouble(
                    station -> ((Number) station.get("distanceKm"))
                            .doubleValue()));

            return stations;

        } catch (Exception e) {
            throw new RuntimeException(
                    "Unable to retrieve nearby police stations.", e);
        }
    }

    private double calculateDistance(
            double lat1, double lon1,
            double lat2, double lon2) {

        double earthRadiusKm = 6371.0;

        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);

        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                + Math.cos(Math.toRadians(lat1))
                * Math.cos(Math.toRadians(lat2))
                * Math.sin(dLon / 2) * Math.sin(dLon / 2);

        double c = 2 * Math.atan2(
                Math.sqrt(a), Math.sqrt(1 - a));

        return earthRadiusKm * c;
    }
}
