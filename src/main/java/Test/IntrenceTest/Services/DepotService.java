package Test.IntrenceTest.Services;

import java.util.List;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import Test.IntrenceTest.Dtos.Vehicle;

@Service
public class DepotService {

    private final RestTemplate restTemplate = new RestTemplate();

    public List<Vehicle> fetchVehicles() {
        String url = "http://20.207.122.201/evaluation-service/depots";

        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer YOUR_TOKEN");

        HttpEntity<String> entity = new HttpEntity<>(headers);

        ResponseEntity<DepotResponse> response =
                restTemplate.exchange(url, HttpMethod.GET, entity, DepotResponse.class);

        return response.getBody().getVehicles();
    }
}
