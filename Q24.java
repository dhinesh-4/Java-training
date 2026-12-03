package Questions;
import java.time.LocalTime;
public class Q24 {

	public static void main(String[] args) {
        LocalTime now = LocalTime.now();
        System.out.printf("%02d:%02d:%02d%n", now.getHour(), now.getMinute(), now.getSecond());

	}

}
