package com.google.firebase.analytics.ktx;

import aa.k;
import android.os.Bundle;

/* loaded from: classes2.dex */
public final class ParametersBuilder {
    private final Bundle zza = new Bundle();

    public final Bundle getBundle() {
        return this.zza;
    }

    public final void param(String str, double d10) {
        k.f(str, "key");
        this.zza.putDouble(str, d10);
    }

    public final void param(String str, long j10) {
        k.f(str, "key");
        this.zza.putLong(str, j10);
    }

    public final void param(String str, Bundle bundle) {
        k.f(str, "key");
        k.f(bundle, "value");
        this.zza.putBundle(str, bundle);
    }

    public final void param(String str, String str2) {
        k.f(str, "key");
        k.f(str2, "value");
        this.zza.putString(str, str2);
    }

    public final void param(String str, Bundle[] bundleArr) {
        k.f(str, "key");
        k.f(bundleArr, "value");
        this.zza.putParcelableArray(str, bundleArr);
    }
}
