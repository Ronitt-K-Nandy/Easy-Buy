package com.substring.easybuy.common.events;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderEvent {
    public Long orderId;
    public String userId;
    public String status;
    public String message;
    public BigDecimal totalAmount;

}
