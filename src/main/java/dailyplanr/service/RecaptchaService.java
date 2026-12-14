package dailyplanr.service;

import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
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

	        try {
	            @SuppressWarnings("unchecked")
				Map<String, Object> apiResponse = restTemplate.postForObject(GOOGLE_RECAPTCHA_VERIFY_URL, requestMap, Map.class);
	            return apiResponse != null && Boolean.TRUE.equals(apiResponse.get("success"));
	        } catch (Exception e) {
	            return false;
	        }
	    }

}
