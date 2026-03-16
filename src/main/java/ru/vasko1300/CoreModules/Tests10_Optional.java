package ru.vasko1300.CoreModules;

import java.util.Optional;

public class Tests10_Optional {
    public static void main(String[] args) {
        Optional<USB> maybeUSB1 = Optional.of(new USB("12345"));
        Optional<USB> maybeUSB2 = Optional.ofNullable(new USB("345"));
        Optional<USB> maybeUSB3 = Optional.ofNullable(null);

        maybeUSB2.filter(usb -> "345".equals(usb.getVersion())).
                ifPresent(usb -> System.out.println("ok: " + usb.getVersion()));
        maybeUSB2.ifPresent(System.out::println);
        maybeUSB3.ifPresent(System.out::println);
        System.out.println(maybeUSB2);
        System.out.println(maybeUSB3);
    }
}
class USB {
    private String version;
    USB(String version) {
        this.version = version;
    }
    public String getVersion() {
        return version;
    }
}
