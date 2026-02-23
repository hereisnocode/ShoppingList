package ru.azs34soft.shoppinglist.entity.web.response;

import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Data
public class AbstractResponse {
    private String status;
    private String requestId;
    private Object data;
    private String message;

    public AbstractResponse(Object data, String requestId) {
        this.status = "SUCCESS";
        this.requestId = requestId;
        this.data = data;
        this.message = "Request processed successfully";
    }

    public AbstractResponse(String status, String requestId) {
        this.requestId = requestId;
        this.status = status;
        this.data = null;
        this.message = null;
    }
}
