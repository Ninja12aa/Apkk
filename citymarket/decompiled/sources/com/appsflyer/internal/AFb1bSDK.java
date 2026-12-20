package com.appsflyer.internal;

import android.content.SharedPreferences;
import com.appsflyer.AFLogger;

/* loaded from: classes.dex */
public final class AFb1bSDK implements AFd1mSDK {
    private final SharedPreferences valueOf;

    public AFb1bSDK(SharedPreferences sharedPreferences) {
        this.valueOf = sharedPreferences;
    }

    @Override // com.appsflyer.internal.AFd1mSDK
    public final void AFInAppEventParameterName(String str) {
        this.valueOf.edit().remove(str).apply();
    }

    @Override // com.appsflyer.internal.AFd1mSDK
    public final int AFInAppEventType(String str) {
        try {
            return this.valueOf.getInt(str, 0);
        } catch (ClassCastException e10) {
            AFLogger.afErrorLog("Unexpected data type found for key ".concat(String.valueOf(str)), e10);
            return 0;
        }
    }

    @Override // com.appsflyer.internal.AFd1mSDK
    public final String AFKeystoreWrapper(String str, String str2) {
        try {
            return this.valueOf.getString(str, str2);
        } catch (ClassCastException e10) {
            AFLogger.afErrorLog("Unexpected data type found for key ".concat(String.valueOf(str)), e10);
            return str2;
        }
    }

    @Override // com.appsflyer.internal.AFd1mSDK
    public final long valueOf(String str) {
        try {
            return this.valueOf.getLong(str, 0L);
        } catch (ClassCastException e10) {
            AFLogger.afErrorLog("Unexpected data type found for key ".concat(String.valueOf(str)), e10);
            return 0L;
        }
    }

    @Override // com.appsflyer.internal.AFd1mSDK
    public final void values(String str, String str2) {
        this.valueOf.edit().putString(str, str2).apply();
    }

    @Override // com.appsflyer.internal.AFd1mSDK
    public final void AFInAppEventParameterName(String str, boolean z10) {
        this.valueOf.edit().putBoolean(str, z10).apply();
    }

    @Override // com.appsflyer.internal.AFd1mSDK
    public final void AFKeystoreWrapper(String str, int i10) {
        this.valueOf.edit().putInt(str, i10).apply();
    }

    @Override // com.appsflyer.internal.AFd1mSDK
    public final void valueOf(String str, long j10) {
        this.valueOf.edit().putLong(str, j10).apply();
    }

    @Override // com.appsflyer.internal.AFd1mSDK
    public final boolean values(String str) {
        try {
            return this.valueOf.getBoolean(str, false);
        } catch (ClassCastException e10) {
            AFLogger.afErrorLog("Unexpected data type found for key ".concat(String.valueOf(str)), e10);
            return false;
        }
    }
}
