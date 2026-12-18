package in.collection.springPropertiesEx;

import org.springframework.stereotype.Component;

@Component
public class payGetWay {

    paymentProperti payProperti;

    public payGetWay(paymentProperti payProperti) {
        this.payProperti = payProperti;

    }

    public String getType()
    {
        return payProperti.getType();
    }
    public int getRetryCount() {
        return payProperti.getTimeOut();
    }
    public boolean isEnabled() {
        return payProperti.isEnabled();
    }
    public int getTimeOut()
    {
        return payProperti.getTimeOut();
    }


    public void show()
    {
        System.out.println(getType());
        System.out.println(getRetryCount());
        System.out.println(isEnabled());
        System.out.println(getTimeOut());
    }


}
