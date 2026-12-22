package io.github.setchy.dgs.formatters.sample;

import com.google.protobuf.RuntimeVersion;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ProtobufVersionAlignmentTest {

    private static final Pattern PROTOBUF_VERSION_PROPERTY =
            Pattern.compile("<protobuf-java\\.version>([^<]+)</protobuf-java\\.version>");

    @Test
    void protobufRuntimeVersionMatchesLibraryProtobufVersion() throws IOException {
        Path libraryPom = Path.of("..", "dgs-extended-formatters", "pom.xml");
        if (!Files.exists(libraryPom)) {
            libraryPom = Path.of("dgs-extended-formatters", "pom.xml");
        }

        Matcher matcher = PROTOBUF_VERSION_PROPERTY.matcher(Files.readString(libraryPom));
        assertTrue(matcher.find(), "Could not find protobuf-java.version in " + libraryPom);

        String libraryProtobufVersion = matcher.group(1).trim();
        String runtimeProtobufVersion = RuntimeVersion.MAJOR + "." + RuntimeVersion.MINOR + "." + RuntimeVersion.PATCH;

        assertEquals(libraryProtobufVersion, runtimeProtobufVersion,
                "The Spring Boot-managed protobuf-java runtime must match dgs-extended-formatters' protobuf-java.version");
    }
}
