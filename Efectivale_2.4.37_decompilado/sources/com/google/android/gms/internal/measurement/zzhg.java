package com.google.android.gms.internal.measurement;

import android.net.Uri;
import javax.annotation.Nullable;
import k.g;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class zzhg {
    private final g zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzhg(g gVar) {
        this.zza = gVar;
    }

    @Nullable
    public final String zza(@Nullable Uri uri, @Nullable String str, @Nullable String str2, String str3) {
        if (uri == null) {
            return null;
        }
        g gVar = (g) this.zza.get(uri.toString());
        if (gVar == null) {
            return null;
        }
        return (String) gVar.get("".concat(String.valueOf(str3)));
    }
}
