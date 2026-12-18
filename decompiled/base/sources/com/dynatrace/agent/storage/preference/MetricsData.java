package com.dynatrace.agent.storage.preference;

import com.dynatrace.agent.metrics.AppVersion;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MetricsData.kt */
/* loaded from: classes.dex */
public final class MetricsData {
    private final AppVersion appVersion;
    private final String bundle;
    private final boolean crashReportingOptIn;
    private final int deviceBatteryLevel;
    private final boolean deviceIsRooted;
    private final String deviceManufacturer;
    private final String deviceModelIdentifier;
    private final int deviceOrientation;
    private final int deviceScreenHeight;
    private final int deviceScreenWidth;
    private final String instanceId;
    private final Double locationLatitude;
    private final Double locationLongitude;
    private final String networkType;
    private final String osName;
    private final String osVersion;
    private final boolean sessionActive;
    private final String sessionId;

    public static /* synthetic */ MetricsData copy$default(MetricsData metricsData, int i, int i2, int i3, int i4, Double d, Double d2, String str, String str2, boolean z, String str3, String str4, String str5, AppVersion appVersion, String str6, String str7, String str8, boolean z2, boolean z3, int i5, Object obj) {
        boolean z4;
        boolean z5;
        int i6 = (i5 & 1) != 0 ? metricsData.deviceScreenWidth : i;
        int i7 = (i5 & 2) != 0 ? metricsData.deviceScreenHeight : i2;
        int i8 = (i5 & 4) != 0 ? metricsData.deviceOrientation : i3;
        int i9 = (i5 & 8) != 0 ? metricsData.deviceBatteryLevel : i4;
        Double d3 = (i5 & 16) != 0 ? metricsData.locationLatitude : d;
        Double d4 = (i5 & 32) != 0 ? metricsData.locationLongitude : d2;
        String str9 = (i5 & 64) != 0 ? metricsData.deviceManufacturer : str;
        String str10 = (i5 & 128) != 0 ? metricsData.deviceModelIdentifier : str2;
        boolean z6 = (i5 & 256) != 0 ? metricsData.deviceIsRooted : z;
        String str11 = (i5 & 512) != 0 ? metricsData.osName : str3;
        String str12 = (i5 & 1024) != 0 ? metricsData.osVersion : str4;
        String str13 = (i5 & 2048) != 0 ? metricsData.bundle : str5;
        AppVersion appVersion2 = (i5 & 4096) != 0 ? metricsData.appVersion : appVersion;
        String str14 = (i5 & 8192) != 0 ? metricsData.instanceId : str6;
        int i10 = i6;
        String str15 = (i5 & 16384) != 0 ? metricsData.sessionId : str7;
        String str16 = (i5 & 32768) != 0 ? metricsData.networkType : str8;
        boolean z7 = (i5 & 65536) != 0 ? metricsData.crashReportingOptIn : z2;
        if ((i5 & 131072) != 0) {
            z5 = z7;
            z4 = metricsData.sessionActive;
        } else {
            z4 = z3;
            z5 = z7;
        }
        return metricsData.copy(i10, i7, i8, i9, d3, d4, str9, str10, z6, str11, str12, str13, appVersion2, str14, str15, str16, z5, z4);
    }

    public final MetricsData copy(int i, int i2, int i3, int i4, Double d, Double d2, String str, String str2, boolean z, String osName, String str3, String str4, AppVersion appVersion, String instanceId, String sessionId, String networkType, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(osName, "osName");
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(networkType, "networkType");
        return new MetricsData(i, i2, i3, i4, d, d2, str, str2, z, osName, str3, str4, appVersion, instanceId, sessionId, networkType, z2, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MetricsData)) {
            return false;
        }
        MetricsData metricsData = (MetricsData) obj;
        return this.deviceScreenWidth == metricsData.deviceScreenWidth && this.deviceScreenHeight == metricsData.deviceScreenHeight && this.deviceOrientation == metricsData.deviceOrientation && this.deviceBatteryLevel == metricsData.deviceBatteryLevel && Intrinsics.areEqual(this.locationLatitude, metricsData.locationLatitude) && Intrinsics.areEqual(this.locationLongitude, metricsData.locationLongitude) && Intrinsics.areEqual(this.deviceManufacturer, metricsData.deviceManufacturer) && Intrinsics.areEqual(this.deviceModelIdentifier, metricsData.deviceModelIdentifier) && this.deviceIsRooted == metricsData.deviceIsRooted && Intrinsics.areEqual(this.osName, metricsData.osName) && Intrinsics.areEqual(this.osVersion, metricsData.osVersion) && Intrinsics.areEqual(this.bundle, metricsData.bundle) && Intrinsics.areEqual(this.appVersion, metricsData.appVersion) && Intrinsics.areEqual(this.instanceId, metricsData.instanceId) && Intrinsics.areEqual(this.sessionId, metricsData.sessionId) && Intrinsics.areEqual(this.networkType, metricsData.networkType) && this.crashReportingOptIn == metricsData.crashReportingOptIn && this.sessionActive == metricsData.sessionActive;
    }

    public int hashCode() {
        int hashCode = ((((((Integer.hashCode(this.deviceScreenWidth) * 31) + Integer.hashCode(this.deviceScreenHeight)) * 31) + Integer.hashCode(this.deviceOrientation)) * 31) + Integer.hashCode(this.deviceBatteryLevel)) * 31;
        Double d = this.locationLatitude;
        int hashCode2 = (hashCode + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.locationLongitude;
        int hashCode3 = (hashCode2 + (d2 == null ? 0 : d2.hashCode())) * 31;
        String str = this.deviceManufacturer;
        int hashCode4 = (hashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.deviceModelIdentifier;
        int hashCode5 = (((((hashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.deviceIsRooted)) * 31) + this.osName.hashCode()) * 31;
        String str3 = this.osVersion;
        int hashCode6 = (hashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.bundle;
        int hashCode7 = (hashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        AppVersion appVersion = this.appVersion;
        return ((((((((((hashCode7 + (appVersion != null ? appVersion.hashCode() : 0)) * 31) + this.instanceId.hashCode()) * 31) + this.sessionId.hashCode()) * 31) + this.networkType.hashCode()) * 31) + Boolean.hashCode(this.crashReportingOptIn)) * 31) + Boolean.hashCode(this.sessionActive);
    }

    public String toString() {
        return "MetricsData(deviceScreenWidth=" + this.deviceScreenWidth + ", deviceScreenHeight=" + this.deviceScreenHeight + ", deviceOrientation=" + this.deviceOrientation + ", deviceBatteryLevel=" + this.deviceBatteryLevel + ", locationLatitude=" + this.locationLatitude + ", locationLongitude=" + this.locationLongitude + ", deviceManufacturer=" + this.deviceManufacturer + ", deviceModelIdentifier=" + this.deviceModelIdentifier + ", deviceIsRooted=" + this.deviceIsRooted + ", osName=" + this.osName + ", osVersion=" + this.osVersion + ", bundle=" + this.bundle + ", appVersion=" + this.appVersion + ", instanceId=" + this.instanceId + ", sessionId=" + this.sessionId + ", networkType=" + this.networkType + ", crashReportingOptIn=" + this.crashReportingOptIn + ", sessionActive=" + this.sessionActive + ')';
    }

    public MetricsData(int i, int i2, int i3, int i4, Double d, Double d2, String str, String str2, boolean z, String osName, String str3, String str4, AppVersion appVersion, String instanceId, String sessionId, String networkType, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(osName, "osName");
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(networkType, "networkType");
        this.deviceScreenWidth = i;
        this.deviceScreenHeight = i2;
        this.deviceOrientation = i3;
        this.deviceBatteryLevel = i4;
        this.locationLatitude = d;
        this.locationLongitude = d2;
        this.deviceManufacturer = str;
        this.deviceModelIdentifier = str2;
        this.deviceIsRooted = z;
        this.osName = osName;
        this.osVersion = str3;
        this.bundle = str4;
        this.appVersion = appVersion;
        this.instanceId = instanceId;
        this.sessionId = sessionId;
        this.networkType = networkType;
        this.crashReportingOptIn = z2;
        this.sessionActive = z3;
    }

    public final int getDeviceScreenWidth() {
        return this.deviceScreenWidth;
    }

    public final int getDeviceScreenHeight() {
        return this.deviceScreenHeight;
    }

    public final int getDeviceOrientation() {
        return this.deviceOrientation;
    }

    public final int getDeviceBatteryLevel() {
        return this.deviceBatteryLevel;
    }

    public final Double getLocationLatitude() {
        return this.locationLatitude;
    }

    public final Double getLocationLongitude() {
        return this.locationLongitude;
    }

    public final String getDeviceManufacturer() {
        return this.deviceManufacturer;
    }

    public final String getDeviceModelIdentifier() {
        return this.deviceModelIdentifier;
    }

    public final boolean getDeviceIsRooted() {
        return this.deviceIsRooted;
    }

    public /* synthetic */ MetricsData(int i, int i2, int i3, int i4, Double d, Double d2, String str, String str2, boolean z, String str3, String str4, String str5, AppVersion appVersion, String str6, String str7, String str8, boolean z2, boolean z3, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? -1 : i, (i5 & 2) != 0 ? -1 : i2, (i5 & 4) != 0 ? -1 : i3, (i5 & 8) == 0 ? i4 : -1, (i5 & 16) != 0 ? null : d, (i5 & 32) != 0 ? null : d2, (i5 & 64) != 0 ? null : str, (i5 & 128) != 0 ? null : str2, (i5 & 256) != 0 ? false : z, (i5 & 512) != 0 ? "Android" : str3, (i5 & 1024) != 0 ? null : str4, (i5 & 2048) != 0 ? null : str5, (i5 & 4096) == 0 ? appVersion : null, (i5 & 8192) != 0 ? "" : str6, (i5 & 16384) != 0 ? "" : str7, (i5 & 32768) == 0 ? str8 : "", (i5 & 65536) != 0 ? false : z2, (i5 & 131072) != 0 ? false : z3);
    }

    public final String getOsName() {
        return this.osName;
    }

    public final String getOsVersion() {
        return this.osVersion;
    }

    public final String getBundle() {
        return this.bundle;
    }

    public final AppVersion getAppVersion() {
        return this.appVersion;
    }

    public final String getInstanceId() {
        return this.instanceId;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final String getNetworkType() {
        return this.networkType;
    }

    public final boolean getCrashReportingOptIn() {
        return this.crashReportingOptIn;
    }

    public final boolean getSessionActive() {
        return this.sessionActive;
    }
}
