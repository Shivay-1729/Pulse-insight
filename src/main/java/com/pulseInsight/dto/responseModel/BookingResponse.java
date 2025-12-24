package com.pulseInsight.dto.responseModel;


import com.pulseInsight.entity.BookingEntity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookingResponse {
    private String bookingNumber;
    private String packageName;
    private String testName;

    public  BookingResponse(BookingEntity bookingEntity) {

    }
}
