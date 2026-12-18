package com.dynatrace.android.agent.conf;

import com.dynatrace.agent.common.InstrumentationFlavor;
import com.dynatrace.android.agent.SessionReplayComponentProvider;
import java.util.Arrays;

/* loaded from: classes.dex */
public class ConfigurationPreset {
    protected static final String[] MONITORED_DOMAINS_DEFAULT = new String[0];
    protected static final String[] MONITORED_HTTPS_DOMAINS_DEFAULT = new String[0];
    protected static final InstrumentationFlavor INSTRUMENTATION_FLAVOR = InstrumentationFlavor.PLAIN;

    public boolean getActivityMonitoring() {
        return true;
    }

    public boolean getAnrReporting() {
        return true;
    }

    public boolean getApplicationMonitoring() {
        return true;
    }

    public boolean getAutoStart() {
        return true;
    }

    public boolean getCertificateValidation() {
        return true;
    }

    public boolean getCrashReporting() {
        return true;
    }

    public boolean getDebugLogLevel() {
        return false;
    }

    public int getEventThrottlingLimit() {
        return 500;
    }

    public boolean getFileDomainCookies() {
        return true;
    }

    public int getGraceTime() {
        return 500;
    }

    public boolean getHybridApp() {
        return false;
    }

    public InstrumentationFlavor getInstrumentationFlavor() {
        return InstrumentationFlavor.MAUI;
    }

    public String[] getMonitoredDomains() {
        return new String[0];
    }

    public String[] getMonitoredHttpsDomains() {
        return new String[0];
    }

    public boolean getNamePrivacy() {
        return false;
    }

    public boolean getNativeCrashReporting() {
        return true;
    }

    public boolean getSendEmptyActions() {
        return true;
    }

    public SessionReplayComponentProvider getSessionReplayComponentProvider() {
        return null;
    }

    public boolean getStartupLoadBalancing() {
        return true;
    }

    public boolean getStartupWithGrailEnabled() {
        return false;
    }

    public boolean getUserOptIn() {
        return true;
    }

    public int getWaitTime() {
        return 60000;
    }

    public boolean getWebRequestTiming() {
        return true;
    }

    public boolean isRageTapDetectionEnabled() {
        return true;
    }

    @Deprecated
    public static Configuration generateImproperConfiguration() {
        ConfigurationPreset configurationPreset = new ConfigurationPreset();
        return new Configuration("", "", "", AgentMode.SAAS, configurationPreset.getCertificateValidation(), null, null, configurationPreset.getGraceTime(), configurationPreset.getWaitTime(), configurationPreset.getSendEmptyActions(), configurationPreset.getNamePrivacy(), configurationPreset.getApplicationMonitoring(), configurationPreset.getActivityMonitoring(), configurationPreset.getCrashReporting(), configurationPreset.getNativeCrashReporting(), configurationPreset.getAnrReporting(), configurationPreset.getWebRequestTiming(), configurationPreset.getMonitoredDomains(), configurationPreset.getMonitoredHttpsDomains(), configurationPreset.getHybridApp(), configurationPreset.getFileDomainCookies(), configurationPreset.getDebugLogLevel(), configurationPreset.getAutoStart(), null, configurationPreset.getUserOptIn(), configurationPreset.getStartupLoadBalancing(), configurationPreset.getStartupWithGrailEnabled(), configurationPreset.getInstrumentationFlavor(), configurationPreset.getSessionReplayComponentProvider(), configurationPreset.isRageTapDetectionEnabled(), null, null, configurationPreset.getEventThrottlingLimit());
    }

    public String toString() {
        return "ConfigurationPreset{, graceTime=" + getGraceTime() + ", waitTime=" + getWaitTime() + ", applicationMonitoring=" + getApplicationMonitoring() + ", activityMonitoring=" + getActivityMonitoring() + ", certificateValidation=" + getCertificateValidation() + ", sendEmptyActions=" + getSendEmptyActions() + ", namePrivacy=" + getNamePrivacy() + ", crashReporting=" + getCrashReporting() + ", nativeCrashReporting=" + getNativeCrashReporting() + ", anrReporting=" + getAnrReporting() + ", webRequestTiming=" + getWebRequestTiming() + ", monitoredDomains=" + Arrays.toString(getMonitoredDomains()) + ", monitoredHttpsDomains=" + Arrays.toString(getMonitoredHttpsDomains()) + ", hybridApp=" + getHybridApp() + ", fileDomainCookies=" + getFileDomainCookies() + ", debugLogLevel=" + getDebugLogLevel() + ", autoStart=" + getAutoStart() + ", userOptIn=" + getUserOptIn() + ", startupLoadBalancing=" + getStartupLoadBalancing() + ", startupWithGrailEnabled=" + getStartupWithGrailEnabled() + ", instrumentationFlavor=" + getInstrumentationFlavor() + ", sessionReplayComponentProvider=" + getSessionReplayComponentProvider() + ", isRageTapDetectionEnabled=" + isRageTapDetectionEnabled() + ", eventThrottlingLimit=" + getEventThrottlingLimit() + '}';
    }
}
