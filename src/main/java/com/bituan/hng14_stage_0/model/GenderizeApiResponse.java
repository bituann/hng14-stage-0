package com.bituan.hng14_stage_0.model;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class GenderizeApiResponse {
    private String name;
    private String gender;
    private float probability;
    private int count;
}
