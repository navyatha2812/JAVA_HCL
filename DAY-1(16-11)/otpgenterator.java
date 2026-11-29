import java.util.concurrent.ThreadLocalRandom;
public class otpgenterator {
    public static void main(String[] args) {
        int digit = 4;
        int min = (int) Math.pow(10, digit - 1);
        int max = (int) Math.pow(10, digit);
        int otp = ThreadLocalRandom.current().nextInt(min, max);
        System.out.println("OTP: " + otp);
    }//not using new keyword
}