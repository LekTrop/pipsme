package ua.pipsme.telegram.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import ua.pipsme.telegram.models.dto.KeyCrmOrder;

@Service
public class KeyCrmService {

    private final RestTemplate restTemplate;
    private final String token;

    public KeyCrmService(RestTemplate restTemplate, @Value("${KEYCRM_API_TOKEN}") String token) {
        this.restTemplate = restTemplate;
        this.token = token;
    }

    public KeyCrmOrder findOrderById(Integer orderId) {
        final String url = "https://openapi.keycrm.app/v1/order/" + orderId +
                "?include=products.offer,manager,status,shipping.deliveryService,assigned";

        final HttpHeaders headers = getHttpHeaders();
        final HttpEntity<Void> entity = new HttpEntity<>(headers);

        final ResponseEntity<KeyCrmOrder> response = restTemplate.exchange(
                url,
                HttpMethod.GET,
                entity,
                KeyCrmOrder.class
        );

        return response.getBody();
    }

    private HttpHeaders getHttpHeaders() {
        final HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);
        headers.setContentType(MediaType.APPLICATION_JSON);
        return headers;
    }
}
