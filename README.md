# Quarkus Profiles Playground

An educational JBang script demonstrating Quarkus profile-specific configuration.

## What Works

This playground validates:
- ✅ **//FILES directive**: Successfully bundles properties files with JBang script
- ✅ **//Q:CONFIG quarkus.profile=**: Sets active profile at compile time
- ✅ **Profile-specific configuration**: Properties override based on active profile
- ✅ **Profile detection**: Code can read which profile is active via `quarkus.profile`

## Available Profiles

- **dev** - Development mode (default)
- **prod** - Production mode
- **test** - Test mode
- **staging** - Staging mode

Each profile has its own `application-<profile>.properties` file that overrides base properties.

## How to Switch Profiles

Edit [QProfiles.java](QProfiles.java#L14) and change the profile value:

```java
//Q:CONFIG quarkus.profile=dev   // Change 'dev' to: prod, test, or staging
```

## Running the Script

```bash
# Run with default profile (dev)
jbang QProfiles.java

# Run with custom name
jbang QProfiles.java "Developer"

# Override profile at runtime (alternative method)
jbang -Dquarkus.profile=prod QProfiles.java
```

## Example Output

```
=========================================
QUARKUS PROFILE PLAYGROUND
=========================================
Active Profile: DEV
App: Quarkus Profiles Playground [DEV]
Message: Hello from DEV profile!
=========================================
Hello World!!
=========================================
```

## Configuration Files

- [application.properties](application.properties) - Base configuration
- [application-dev.properties](application-dev.properties) - Dev overrides
- [application-prod.properties](application-prod.properties) - Prod overrides
- [application-test.properties](application-test.properties) - Test overrides
- [application-staging.properties](application-staging.properties) - Staging overrides

Profile-specific properties override base properties when that profile is active.

## Key Learnings

1. **Property Names Matter**: The property names in your `.properties` files must exactly match the `@ConfigProperty(name = "...")` in your code
2. **//FILES Bundles Resources**: The `//FILES` directive includes properties files in the JBang execution
3. **Profile Activation**: Use `//Q:CONFIG quarkus.profile=<name>` to activate a profile at compile time
4. **Profile Hierarchy**: Profile-specific properties override base `application.properties`
5. **Built-in Property**: `quarkus.profile` is automatically available and contains the active profile name

## References

- [JBang Script Directives](https://www.jbang.dev/documentation/jbang/latest/script-directives.html)
- [Quarkus Scripting Guide](https://quarkus.io/guides/scripting)
- [Quarkus Configuration Profiles](https://quarkus.io/guides/config-reference#profiles)
