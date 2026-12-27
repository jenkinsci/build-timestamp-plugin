package com.orctom.jenkins.plugin.buildtimestamp;

import static org.junit.jupiter.api.Assertions.assertEquals;

import hudson.util.XStream2;
import java.util.Set;
import org.junit.jupiter.api.Test;

class BuildTimestampExtraPropertyTest {
    @Test
    void loadsExtraPropertyWithoutShift() {
        String element = BuildTimestampExtraProperty.class.getName();
        String xml = "<set><" + element + "><key>EXTRA</key><value>yyyy</value></" + element + "></set>";
        Set<?> properties = (Set<?>) new XStream2().fromXML(xml);

        assertEquals(Set.of(new BuildTimestampExtraProperty("EXTRA", "yyyy", null)), properties);
    }
}
