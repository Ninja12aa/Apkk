package com.google.android.gms.internal.auth;

import android.net.Uri;
import org.apache.tika.utils.StringUtils;
import x.C1432j;

/* loaded from: classes.dex */
public final class zzci {
    private final C1432j zza;

    public zzci(C1432j c1432j) {
        this.zza = c1432j;
    }

    public final String zza(Uri uri, String str, String str2, String str3) {
        C1432j c1432j;
        if (uri != null) {
            c1432j = (C1432j) this.zza.get(uri.toString());
        } else {
            c1432j = null;
        }
        if (c1432j == null) {
            return null;
        }
        return (String) c1432j.get(StringUtils.EMPTY.concat(str3));
    }
}
