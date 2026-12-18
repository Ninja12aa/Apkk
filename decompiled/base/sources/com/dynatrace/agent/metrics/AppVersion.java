package com.dynatrace.agent.metrics;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: AppVersion.kt */
/* loaded from: classes.dex */
public final class AppVersion {
    private final long versionCode;
    private final String versionName;

    public final long component1() {
        return this.versionCode;
    }

    public final String component2() {
        return this.versionName;
    }

    public final AppVersion copy(long j, String str) {
        return new AppVersion(j, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppVersion)) {
            return false;
        }
        AppVersion appVersion = (AppVersion) obj;
        return this.versionCode == appVersion.versionCode && Intrinsics.areEqual(this.versionName, appVersion.versionName);
    }

    public int hashCode() {
        int hashCode = Long.hashCode(this.versionCode) * 31;
        String str = this.versionName;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "AppVersion(versionCode=" + this.versionCode + ", versionName=" + this.versionName + ')';
    }

    public AppVersion(long j, String str) {
        this.versionCode = j;
        this.versionName = str;
    }

    public final long getVersionCode() {
        return this.versionCode;
    }

    public final String getVersionName() {
        return this.versionName;
    }
}
