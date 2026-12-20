package com.google.mlkit.common.sdkinternal.model;

import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.net.URL;
import java.net.URLConnection;

@KeepForSdk
/* loaded from: classes2.dex */
public class URLWrapper {
    private final URL zza;

    @KeepForSdk
    public URLWrapper(@RecentlyNonNull String str) {
        this.zza = new URL(str);
    }

    @RecentlyNonNull
    @KeepForSdk
    public URLConnection openConnection() {
        return this.zza.openConnection();
    }
}
