package my.work.demo.random.generator;

import java.util.random.RandomGenerator;
import java.util.random.RandomGeneratorFactory;
import java.util.stream.IntStream;

public class RandomGeneratorDemo {
    static void main() {
        RandomGenerator defaultGenerator = RandomGeneratorFactory.getDefault().create();
        System.out.println("\nDefault algorithm: " + defaultGenerator.getClass());

        System.out.println("\nAll algorithms:");
        RandomGeneratorFactory.all()
                .map(factory -> factory.group() + " : " + factory.name())
                .sorted()
                .forEach(System.out::println);

        System.out.println("\nGenerate 10 numbers:");
        RandomGenerator customGenerator = RandomGeneratorFactory.of("Xoshiro256PlusPlus").create();
        IntStream
                .range(0, 10)
                .forEach(i -> {
                    System.out.println(customGenerator.nextInt(100));
                });
    }
}
