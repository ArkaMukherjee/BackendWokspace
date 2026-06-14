import com.github.javafaker.Faker;
import reactor.core.publisher.Mono;

import java.sql.SQLOutput;
import java.util.Optional;

public class Test {

    public static void main(String[] args) {



   /*     // Mono
        Mono<Integer> mono = Mono.just("Test Mono")
                .map(value -> value.length())
                .map(l -> l / 0);

        mono.subscribe(item -> System.out.println(item),
                err -> System.out.println(err.getMessage()),
                () -> System.out.println("Completed"));


        // Faker (com.github.javafaker)

        System.out.println(Faker.instance().name().firstName());*/
        
        
        // Mono from Supplier
        Mono<String> mono2 =Mono.fromSupplier(() -> getData());

        mono2.subscribe(item-> System.out.println(item));
    }

    private static String getData() {
        System.out.println("Inside name generation");
        return Faker.instance().name().firstName();
    }
}
