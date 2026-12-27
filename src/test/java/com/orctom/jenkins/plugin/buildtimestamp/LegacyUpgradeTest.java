package com.orctom.jenkins.plugin.buildtimestamp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Files;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;
import org.jvnet.hudson.test.JenkinsRule;
import org.jvnet.hudson.test.junit.jupiter.WithJenkins;

@WithJenkins
class LegacyUpgradeTest {
    @Test
    void restoresAndResavesLegacyExtraTimestamps(JenkinsRule j) throws Exception {
        var descriptor = j.jenkins.getDescriptorByType(BuildTimestampWrapper.DescriptorImpl.class);
        var file = j.jenkins.getRootDir().toPath().resolve(descriptor.getId() + ".xml");
        // Version 1.0.1 had no shift field. Version 1.0.2 added it to the same Tuple type.
        Files.writeString(file, """
                <com.orctom.jenkins.plugin.buildtimestamp.BuildTimestampWrapper_-DescriptorImpl>
                  <timezone>Asia/Kathmandu</timezone>
                  <pattern>yyyyMMdd</pattern>
                  <extraProperties>
                    <com.orctom.jenkins.plugin.buildtimestamp.Tuple>
                      <key>YEAR</key>
                      <value>yyyy</value>
                    </com.orctom.jenkins.plugin.buildtimestamp.Tuple>
                    <com.orctom.jenkins.plugin.buildtimestamp.Tuple>
                      <key>TODAY</key>
                      <value>yyyy-MM-dd</value>
                      <shiftExpression/>
                    </com.orctom.jenkins.plugin.buildtimestamp.Tuple>
                    <com.orctom.jenkins.plugin.buildtimestamp.Tuple>
                      <key>TOMORROW</key>
                      <value>yyyy-MM-dd</value>
                      <shiftExpression>+ 1 days 0 hours 0 minutes</shiftExpression>
                    </com.orctom.jenkins.plugin.buildtimestamp.Tuple>
                  </extraProperties>
                </com.orctom.jenkins.plugin.buildtimestamp.BuildTimestampWrapper_-DescriptorImpl>
                """);

        var expected = Set.of(
                new BuildTimestampExtraProperty("YEAR", "yyyy", null),
                new BuildTimestampExtraProperty("TODAY", "yyyy-MM-dd", ""),
                new BuildTimestampExtraProperty("TOMORROW", "yyyy-MM-dd", "+ 1 days 0 hours 0 minutes"));
        descriptor.load();
        assertEquals(expected, descriptor.getExtraProperties());

        descriptor.save();
        String saved = Files.readString(file);
        assertFalse(saved.contains("com.orctom.jenkins.plugin.buildtimestamp.Tuple"));
        assertTrue(saved.contains(BuildTimestampExtraProperty.class.getName()));
        descriptor.setTimezone("UTC");
        descriptor.setPattern("HH");
        descriptor.setExtraProperties(new HashSet<>());
        descriptor.load();
        assertEquals(expected, descriptor.getExtraProperties());
        assertEquals("Asia/Kathmandu", descriptor.getTimezone());
        assertEquals("yyyyMMdd", descriptor.getPattern());
    }
}
