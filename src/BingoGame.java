import java.util.stream.IntStream;
import java.util.stream.Stream;

public class BingoGame {
    public static void main(String[] args) {
        Stream<String> bStream = Stream.iterate(1, i -> i <= 15, i -> i + 1)
                .map(i -> "B" + i);

        Stream<String> iStream = IntStream.range(16, 31)
                .mapToObj(i -> "I" + i);

        Stream<String> nStream = Stream.iterate(31, i -> i <= 45, i -> i + 1)
                .map(i -> "N" + i);

        Stream<String> gStream = IntStream.rangeClosed(45, 61)
                .mapToObj(i -> "G" + i);

        Stream.Builder<String> oBuilder = Stream.builder();
        for (int i = 61; i <= 75; i++) {
            oBuilder.add("O" + i);
        }
        Stream<String> oStream = oBuilder.build();

        Stream<String> combinedStream = Stream.concat(bStream, Stream.concat(iStream,
                Stream.concat(nStream, Stream.concat(gStream, oStream))));

        combinedStream.forEach(System.out::println);
    }
}