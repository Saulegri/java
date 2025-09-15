import Classes.StopWatch;
import Classes.ThreadColor;

import java.util.concurrent.TimeUnit;

public class Example_4 {
    public static void main(String[] args) {

        StopWatch stopWatch = new StopWatch(TimeUnit.SECONDS);

        Thread green = new Thread(stopWatch::countDown, ThreadColor.ANSI_GREEN.name());

        Thread purple = new Thread(() -> stopWatch.countDown(7),
                ThreadColor.ANSI_PURPLE.name());

        Thread red = new Thread(stopWatch::countDown, ThreadColor.ANSI_RED.name());

        green.start();
        purple.start();
        red.start();

        Thread fixedGreen = new Thread(stopWatch::countDownFixed, ThreadColor.ANSI_GREEN.name());
        Thread fixedPurple = new Thread(() -> stopWatch.countDownFixed(7),
                ThreadColor.ANSI_PURPLE.name());
        Thread fixedRed = new Thread(stopWatch::countDownFixed, ThreadColor.ANSI_RED.name());

        fixedGreen.start();
        fixedPurple.start();
        fixedRed.start();

    }
}
