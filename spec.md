
Project goal

Create a small, educational playground that demonstrates Quarkus profiles using JBang. The playground must allow switching between multiple Quarkus profiles in a development environment and show profile-specific configuration being loaded.

Background

This project is intended for learning and experimentation only. It should remain minimal and focused on illustrating how Quarkus profile-specific configuration works when running a script via JBang.

Scope

In scope
- Multiple profile-specific configuration files using the conventional naming pattern application-<profile>.properties.
- An easy way to choose the profile before runtime in the development workflow.
- A visible confirmation that the selected profile's configuration has been loaded, such as printing a message configured in that profile.
- Use the existing QProfiles.java script as the baseline.

Out of scope
- Any changes to Java source files for this request.
- Production-ready packaging or deployment.
- Advanced configuration beyond profile selection and a simple confirmation output.

Functional requirements

Profile configuration
- Provide at least two distinct application-<profile>.properties files.
- Each profile file must define a unique message used to confirm which profile is active.

Profile selection
- The profile must be selectable before application startup in a development-friendly way.
- Document how a user selects a profile when running the JBang script.

Output behavior
- When the application runs, it must output the message configured for the selected profile.

Non-functional requirements

- Keep the setup minimal and easy to understand.
- Prefer clear instructions and simple steps over complex tooling.
- Use only ASCII in documentation.

Expecatations

I want to validate mainly the behavior of //FILES jbang directive 
and also the behavior of the //Q:CONFIG jquarkus.profile= directive.

References

- https://www.jbang.dev/documentation/jbang/latest/script-directives.html
- https://quarkus.io/guides/scripting