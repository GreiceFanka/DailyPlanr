package dailyplanr.service;

import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

@Service
public class RecaptchaService {
	 @Value("${google.recaptcha.key.secret}")
	    private String secretKey;

	    private static final String GOOGLE_RECAPTCHA_VERIFY_URL = "https://www.google.com/recaptcha/api/siteverify";

	    public boolean validarCaptcha(String recaptchaResponse) {
	        if (recaptchaResponse == null || recaptchaResponse.isEmpty()) {
	            return false;
	        }

	        RestTemplate restTemplate = new RestTemplate();
	        MultiValueMap<String, String> requestMap = new LinkedMultiValueMap<>();
	        requestMap.add("secret", secretKey);
	        requestMap.add("response", recaptchaResponse);
	        HttpHeaders headers = new HttpHeaders();
	        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

	        HttpEntity<MultiValueMap<String, String>> requestEntity =
	                new HttpEntity<>(requestMap, headers);

	        try {
	        	ResponseEntity<Map<String, Object>> response = restTemplate.exchange(
	               GOOGLE_RECAPTCHA_VERIFY_URL,
	               HttpMethod.POST,
	               requestEntity,
	               new ParameterizedTypeReference<Map<String, Object>>() {}
	                    );
	        	 Map<String, Object> apiResponse = response.getBody();
	        	 return apiResponse != null && Boolean.TRUE.equals(apiResponse.get("success"));
	        } catch (Exception e) {
	            return false;
	        }
	    }

}
