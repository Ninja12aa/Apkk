package com.dynatrace.android.agent.conf;

import android.content.Context;
import android.content.SharedPreferences;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.conf.ServerConfiguration;
import com.dynatrace.android.agent.conf.UserPrivacyOptions;
import com.dynatrace.android.agent.util.Utility;
import org.json.JSONException;

/* loaded from: classes.dex */
public class PreferencesManager {
    private static final String TAG = Global.LOG_PREFIX + "PreferencesManager";
    private final ServerConfigurationManager serverConfigurationManager;
    private final SharedPreferences sharedPreferences;

    PreferencesManager(SharedPreferences sharedPreferences, ServerConfigurationManager serverConfigurationManager) {
        this.sharedPreferences = sharedPreferences;
        this.serverConfigurationManager = serverConfigurationManager;
    }

    public static PreferencesManager createPreferencesManager(Context context, ServerConfigurationManager serverConfigurationManager) {
        return new PreferencesManager(context.getSharedPreferences("com.dynatrace.android.dtxPref", 0), serverConfigurationManager);
    }

    public boolean getNewVisitorFlag() {
        return loadPrefValue("DTXNewVisitorSent", true);
    }

    public void setNewVisitorSent(boolean z) {
        this.sharedPreferences.edit().putBoolean("DTXNewVisitorSent", z).apply();
    }

    @Deprecated
    public String getBeacon() {
        return loadPrefValue("DTX_BeaconSignal", "dynaTraceMonitor");
    }

    @Deprecated
    public void setBeacon(String str) {
        if ("dynaTraceMonitor".equals(str)) {
            removeBeacon();
        } else {
            this.sharedPreferences.edit().putString("DTX_BeaconSignal", str).apply();
        }
    }

    @Deprecated
    public void removeBeacon() {
        this.sharedPreferences.edit().remove("DTX_BeaconSignal").apply();
    }

    public UserPrivacyOptions readPrivacySettings() {
        UserPrivacyOptions userPrivacyOptions = PrivacyRules.NO_USER_DEFINED_VALUE;
        try {
            boolean z = this.sharedPreferences.getBoolean("DTXOptInCrashes", userPrivacyOptions.isCrashReportingOptedIn());
            DataCollectionLevel valueOf = DataCollectionLevel.valueOf(this.sharedPreferences.getString("DTXDataCollectionLevel", userPrivacyOptions.getDataCollectionLevel().name()));
            boolean z2 = this.sharedPreferences.getBoolean("DTXCrashReplayOptedIn", userPrivacyOptions.isCrashReportingOptedIn());
            if (!z && z2) {
                this.sharedPreferences.edit().putBoolean("DTXCrashReplayOptedIn", false).apply();
                if (Global.DEBUG) {
                    Utility.zlogE(TAG, "CrashReplayOptedIn cannot be true when CrashReportOptIn is false");
                }
                z2 = false;
            }
            UserPrivacyOptions.Builder withCrashReportingOptedIn = new UserPrivacyOptions.Builder().withDataCollectionLevel(valueOf).withCrashReportingOptedIn(z);
            int i = this.sharedPreferences.getInt("DTXCScreenRecordOptedIn", -1);
            if (i != -1) {
                withCrashReportingOptedIn.withScreenRecordOptedIn(Boolean.valueOf(i == 1));
            } else {
                withCrashReportingOptedIn.withScreenRecordOptedIn(null);
                withCrashReportingOptedIn.withCrashReplayOptedIn(z2);
            }
            return withCrashReportingOptedIn.build();
        } catch (Exception e) {
            if (Global.DEBUG) {
                Utility.zlogD(TAG, "could not read privacy settings", e);
            }
            this.removePrivacySettings();
            return userPrivacyOptions;
        }
    }

    public void storePrivacySettings(UserPrivacyOptions userPrivacyOptions) {
        SharedPreferences.Editor putBoolean = this.sharedPreferences.edit().putBoolean("DTXOptInCrashes", userPrivacyOptions.isCrashReportingOptedIn()).putString("DTXDataCollectionLevel", userPrivacyOptions.getDataCollectionLevel().name()).putBoolean("DTXCrashReplayOptedIn", userPrivacyOptions.isCrashReplayOptedIn());
        Boolean isScreenRecordOptedIn = userPrivacyOptions.isScreenRecordOptedIn();
        if (isScreenRecordOptedIn != null) {
            putBoolean.putInt("DTXCScreenRecordOptedIn", isScreenRecordOptedIn.booleanValue() ? 1 : 0);
        } else {
            putBoolean.putInt("DTXCScreenRecordOptedIn", -1);
        }
        putBoolean.apply();
    }

    public void removePrivacySettings() {
        this.sharedPreferences.edit().remove("DTXOptInCrashes").remove("DTXDataCollectionLevel").remove("DTXCrashReplayOptedIn").remove("DTXCScreenRecordOptedIn").apply();
    }

    private ServerConfiguration prepareConfiguration(ServerConfiguration serverConfiguration, int i, boolean z) {
        ServerConfiguration.Builder withGen3Enabled;
        if (serverConfiguration != null) {
            withGen3Enabled = serverConfiguration.newBuilder();
        } else {
            withGen3Enabled = new ServerConfiguration.Builder().withServerId(i).withGen3Enabled(z);
        }
        return withGen3Enabled.withTimestamp(0L).withCapture(1).withMultiplicity(1).withSwitchServer(false).withTrafficControlPercentage(-1).build();
    }

    private ServerConfiguration readConfiguration() {
        if (!this.sharedPreferences.contains("ServerConfig")) {
            return null;
        }
        String loadPrefValue = loadPrefValue("ServerConfig", (String) null);
        if (Global.DEBUG) {
            Utility.zlogD(TAG, "stored configuration: " + loadPrefValue);
        }
        try {
            return this.serverConfigurationManager.fromMemory(loadPrefValue);
        } catch (Exception e) {
            if (Global.DEBUG) {
                Utility.zlogD(TAG, "can't parse stored configuration", e);
            }
            this.removeServerConfiguration();
            return null;
        }
    }

    public ServerConfiguration getServerConfiguration(int i, boolean z) {
        return prepareConfiguration(readConfiguration(), i, z);
    }

    public void setServerConfiguration(ServerConfiguration serverConfiguration) {
        SharedPreferences.Editor edit = this.sharedPreferences.edit();
        try {
            edit.putString("ServerConfig", this.serverConfigurationManager.generateStorableConfiguration(serverConfiguration));
        } catch (JSONException e) {
            if (Global.DEBUG) {
                Utility.zlogD(TAG, "unable to generate configuration", e);
            }
            edit.remove("ServerConfig");
        }
        edit.apply();
    }

    public void removeServerConfiguration() {
        this.sharedPreferences.edit().remove("ServerConfig").apply();
    }

    private String loadPrefValue(String str, String str2) {
        try {
            return this.sharedPreferences.getString(str, str2);
        } catch (ClassCastException unused) {
            this.sharedPreferences.edit().remove(str).apply();
            return str2;
        }
    }

    private boolean loadPrefValue(String str, boolean z) {
        try {
            return this.sharedPreferences.getBoolean(str, z);
        } catch (ClassCastException unused) {
            this.sharedPreferences.edit().remove(str).apply();
            return z;
        }
    }
}
