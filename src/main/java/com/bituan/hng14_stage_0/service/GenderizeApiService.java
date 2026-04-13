package com.bituan.hng14_stage_0.service;

import com.bituan.hng14_stage_0.exception.BadRequest;
import com.bituan.hng14_stage_0.exception.GenderizeApiException;
import com.bituan.hng14_stage_0.exception.ServerException;
import com.bituan.hng14_stage_0.model.ApiResult;
import com.bituan.hng14_stage_0.model.GenderizeApiResponse;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.temporal.ChronoUnit;

@Service
public class GenderizeApiService {
    public ApiResult classifyName (String name) {

        if (name == null || name.isBlank()) {
            throw new BadRequest("Missing or empty name parameter");
        }

        RestClient restClient = RestClient.create();
        ResponseEntity<GenderizeApiResponse> response = restClient.get()
                .uri("https://api.genderize.io?name=" + name)
                .retrieve()
                .onStatus(HttpStatusCode::isError, ((req, res) -> {
                    throw new GenderizeApiException(res.getStatusCode().value(), res.getBody().toString());
                }))
                .toEntity(GenderizeApiResponse.class);

        if (!response.hasBody()) {
            throw new ServerException("Upstream or server failure");
        }

        if (response.getBody().getCount() <= 0 || response.getBody().getGender() == null) {
            throw new BadRequest("No prediction available for the provided name");
        }

        return ApiResult.builder()
                .name(response.getBody().getName())
                .gender(response.getBody().getGender())
                .probability(response.getBody().getProbability())
                .sampleSize(response.getBody().getCount())
                .isConfident(response.getBody().getProbability() >= 0.7 && response.getBody().getCount() >= 100)
                .processedAt(ZonedDateTime.now(ZoneOffset.UTC).truncatedTo(ChronoUnit.SECONDS))
                .build();
    }
}
