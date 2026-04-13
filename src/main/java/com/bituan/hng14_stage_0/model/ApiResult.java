package com.bituan.hng14_stage_0.model;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import tools.jackson.databind.ObjectMapper;

import java.time.LocalDateTime;
import java.time.ZonedDateTime;
import java.util.Map;

@Data
@Builder
@RequiredArgsConstructor
@JsonAutoDetect(isGetterVisibility = JsonAutoDetect.Visibility.NONE)
public class ApiResult {
    private final String name;
    private final String gender;
    private final float probability;
    private final int sampleSize;
    @JsonProperty("is_confident")
    private final boolean isConfident;
    private final ZonedDateTime processedAt;
}
