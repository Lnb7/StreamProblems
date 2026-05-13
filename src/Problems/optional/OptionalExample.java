package Problems.optional;

import java.util.Optional;

public class OptionalExample {
    public static void main(String[] args) {
        Optional<String> optional = Optional.of("hello Optional"); //Optional[hello Optional]
       // Optional<Object> optional1 = Optional.of(null); // give Exception
        System.out.println(optional);
        Optional<Object> optional2 = Optional.ofNullable(null);
        System.out.println(optional2); // Optional.empty

        System.out.println(optional.isPresent()); //true
        System.out.println(optional.isEmpty()); //false
        System.out.println(optional.get()); //hello Optional

        Object defaultValue = Optional.ofNullable(null).orElse("Default Value");
        System.out.println(defaultValue); //Default Value

        Object exceptionOccured = Optional.of("data").orElseThrow(() -> new RuntimeException("Exception occured"));
        System.out.println(exceptionOccured);
    }
}
