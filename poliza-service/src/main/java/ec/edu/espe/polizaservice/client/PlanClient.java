package ec.edu.espe.polizaservice.client;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;

@Component
@RequiredArgsConstructor
public class PlanClient {

    private final RestClient restClient = RestClient.create();

    @Value("${external.plan.base-url}")
    private String baseUrl;

    public boolean existsById(Long id) {
        try {
            restClient.get()
                    .uri(baseUrl + "/api/planes/" + id)
                    .retrieve()
                    .toBodilessEntity();
            return true;
        } catch (HttpClientErrorException e) {
            if (e.getStatusCode() == HttpStatus.NOT_FOUND) return false;
            throw e;
        }
    }
}