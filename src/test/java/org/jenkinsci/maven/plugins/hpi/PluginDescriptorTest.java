package org.jenkinsci.maven.plugins.hpi;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.apache.maven.plugin.descriptor.MojoDescriptor;
import org.apache.maven.plugin.descriptor.PluginDescriptorBuilder;
import org.junit.jupiter.api.Test;

class PluginDescriptorTest {

    @Test
    void onlyHpiAcceptsDependentWarFilters() throws Exception {
        try (var reader = new InputStreamReader(
                getClass().getResourceAsStream("/META-INF/maven/plugin.xml"), StandardCharsets.UTF_8)) {
            var plugin = new PluginDescriptorBuilder().build(reader);
            for (String parameter : List.of("dependentWarIncludes", "dependentWarExcludes")) {
                var goals = plugin.getMojos().stream()
                        .filter(mojo -> mojo.getParameterMap().containsKey(parameter))
                        .map(MojoDescriptor::getGoal)
                        .toList();
                assertEquals(List.of("hpi"), goals, parameter);
            }
        }
    }
}
