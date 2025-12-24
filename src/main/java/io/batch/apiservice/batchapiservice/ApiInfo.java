package io.batch.apiservice.batchapiservice;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApiInfo {

    private String url;
    private List<? extends ApirequestVO> apiRequestList;
}
