package com.dynatrace.android.agent.events.eventsapi;

import com.dynatrace.agent.common.InstrumentationFlavor;
import com.dynatrace.agent.metrics.AppVersion;
import com.dynatrace.android.agent.AdkSettings;
import com.dynatrace.android.agent.Version;
import com.dynatrace.android.agent.conf.Configuration;
import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.events.eventsapi.EventMetrics;
import com.dynatrace.android.agent.events.eventsapi.format.Formatter;
import com.dynatrace.android.agent.events.eventsapi.format.IdentityFormatter;
import com.dynatrace.android.agent.events.eventsapi.format.ToStringFormatter;
import com.dynatrace.android.agent.metrics.AndroidMetrics;

/* loaded from: classes.dex */
public class EventMetricsAggregator {
    private final Formatter batteryLevelFormatter;
    private final Formatter deviceOrientationFormatter;
    private final Formatter instanceIdFormatter;
    private final Formatter instrumentationFlavorFormatter;
    private final Formatter sessionIdFormatter;
    private final Formatter versionCodeFormatter;

    private EventMetricsAggregator(Builder builder) {
        this.sessionIdFormatter = builder.sessionIdFormatter;
        this.instanceIdFormatter = builder.instanceIdFormatter;
        this.versionCodeFormatter = builder.versionCodeFormatter;
        this.deviceOrientationFormatter = builder.deviceOrientationFormatter;
        this.instrumentationFlavorFormatter = builder.instrumentationFlavorFormatter;
        this.batteryLevelFormatter = builder.batteryLevelFormatter;
    }

    public EventMetrics aggregateEventMetrics(Session session, Configuration configuration, AndroidMetrics androidMetrics) {
        EventMetrics.Builder withSchemaVersion = new EventMetrics.Builder().withAgentVersion(Version.getVersion()).withAgentTechnologyType("android").withOsName("Android").withOsVersion(androidMetrics.osVersion).withDeviceManufacturer(androidMetrics.manufacturer).withDeviceModelIdentifier(androidMetrics.modelId).withDeviceRooted(androidMetrics.deviceRooted).withAppBundle(AdkSettings.applIdentifier).withDeviceBatteryLevel((Integer) this.batteryLevelFormatter.format(Integer.valueOf(androidMetrics.batteryLevel))).withWindowOrientation((String) this.deviceOrientationFormatter.format(Integer.valueOf(androidMetrics.deviceOrientation))).withSessionId((String) this.sessionIdFormatter.format(session)).withInstanceId((String) this.instanceIdFormatter.format(Long.valueOf(session.visitorId))).withApplicationId(configuration.applicationId).withAgentFlavor((String) this.instrumentationFlavorFormatter.format(configuration.instrumentationFlavor)).withSchemaVersion("1.3");
        AppVersion appVersion = androidMetrics.getAppVersion();
        if (appVersion != null) {
            withSchemaVersion.withAppVersion((String) this.versionCodeFormatter.format(Long.valueOf(appVersion.getVersionCode())));
            withSchemaVersion.withAppShortVersion(appVersion.getVersionName());
        }
        return withSchemaVersion.build();
    }

    /* loaded from: classes.dex */
    public static class Builder {
        private Formatter sessionIdFormatter = new ToStringFormatter();
        private Formatter instanceIdFormatter = new ToStringFormatter();
        private Formatter versionCodeFormatter = new ToStringFormatter();
        private Formatter deviceOrientationFormatter = new ToStringFormatter();
        private Formatter instrumentationFlavorFormatter = new ToStringFormatter();
        private Formatter batteryLevelFormatter = new IdentityFormatter();

        public Builder withSessionIdFormatter(Formatter<Session, String> formatter) {
            this.sessionIdFormatter = formatter;
            return this;
        }

        public Builder withInstanceIdFormatter(Formatter<Long, String> formatter) {
            this.instanceIdFormatter = formatter;
            return this;
        }

        public Builder withVersionCodeFormatter(Formatter<Long, String> formatter) {
            this.versionCodeFormatter = formatter;
            return this;
        }

        public Builder withDeviceOrientationFormatter(Formatter<Integer, String> formatter) {
            this.deviceOrientationFormatter = formatter;
            return this;
        }

        public Builder withInstrumentationFlavorFormatter(Formatter<InstrumentationFlavor, String> formatter) {
            this.instrumentationFlavorFormatter = formatter;
            return this;
        }

        public Builder withBatteryLevelFormatter(Formatter<Integer, Integer> formatter) {
            this.batteryLevelFormatter = formatter;
            return this;
        }

        public EventMetricsAggregator build() {
            return new EventMetricsAggregator(this);
        }
    }
}
