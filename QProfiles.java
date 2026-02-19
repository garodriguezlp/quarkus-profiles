///usr/bin/env jbang "$0" "$@" ; exit $?

//JAVA 17+

// Update the Quarkus version to what you want here or run jbang with
// `-Dquarkus.version=<version>` to override it.
//DEPS io.quarkus:quarkus-bom:${quarkus.version:3.15.1}@pom
//DEPS io.quarkus:quarkus-picocli
//DEPS io.quarkus:quarkus-arc

// Configuration files
//FILES application.properties
//FILES application-dev.properties
//FILES application-prod.properties
//FILES application-test.properties
//FILES application-staging.properties

// To switch profiles, change the line below:
//Q:CONFIG quarkus.profile=dev
//Q:CONFIG quarkus.banner.enabled=false
//Q:CONFIG quarkus.log.level=WARN

import picocli.CommandLine;

import jakarta.enterprise.context.Dependent;
import jakarta.inject.Inject;
import org.eclipse.microprofile.config.inject.ConfigProperty;

@CommandLine.Command
public class QProfiles implements Runnable {

    @CommandLine.Parameters(index = "0", description = "The greeting to print", defaultValue = "World!")
    String name;

    @Inject
    CommandLine.IFactory factory;

    private final GreetingService greetingService;

    public QProfiles(GreetingService greetingService) {
        this.greetingService = greetingService;
    }

    @Override
    public void run() {
        greetingService.sayHello(name);
    }

}

@Dependent
class GreetingService {
    
    @ConfigProperty(name = "greeting.message", defaultValue = "Hello (no config found)")
    String greetingMessage;
    
    @ConfigProperty(name = "app.name", defaultValue = "Unknown App")
    String appName;
    
    @ConfigProperty(name = "quarkus.profile")
    String activeProfile;
    
    void sayHello(String name) {
        System.out.println("\n=========================================");
        System.out.println("QUARKUS PROFILE PLAYGROUND");
        System.out.println("=========================================");
        System.out.println("Active Profile: " + activeProfile.toUpperCase());
        System.out.println("App: " + appName);
        System.out.println("Message: " + greetingMessage);
        System.out.println("=========================================");
        System.out.println("Hello " + name + "!");
        System.out.println("=========================================\n");
    }
}