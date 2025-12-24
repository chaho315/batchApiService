package io.batch.apiservice.batchapiservice;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApirequestVO {

    private long id;
    private ProductVO productVO;

}