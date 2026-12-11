package in.strikes.NoHardCodingDemo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class PaymentGateway {


//    @Value("${PaymentGateway.type}")
//    private String type;
//
//    @Value("${PaymentGateway.retry-count} ")
//    private int retryCount;

//    public PaymentGateway(@Value("${PaymentGateway.type}") String type,
//                          @Value("${PaymentGateway.retry-count} ")  int retryCount) {
//        this.type = type;
//        this.retryCount = retryCount;
//    }
    private PaymentProperties paymentProperties;

    public PaymentGateway(PaymentProperties paymentProperties) {
        this.paymentProperties = paymentProperties;
    }
    public String getType() {
        return paymentProperties.getType();
    }
    public int getRetryCount() {
        return paymentProperties.getRetryCount();
    }
    public boolean isEnable() {
        return paymentProperties.isEnable();
    }

    public int getTimeout() {
        return paymentProperties.getTimeout();
    }


public void print(){
    System.out.println(getType());
    System.out.println(getRetryCount());
    System.out.println(getTimeout());
    System.out.println(isEnable());


}

    //
//    public String getType() {
//        return type;
//    }
//
//    public void setType(String type) {
//        this.type = type;
//    }
//
//    public int getRetryCount() {
//        return retryCount;
//    }
//
//    public void setRetryCount(int retryCount) {
//        this.retryCount = retryCount;
//    }
}
// @Value
//@ConfugurationProperties