package com.google.android.gms.internal.p002firebaseauthapi;

import U4.e;
import android.util.Base64;
import com.google.android.gms.common.internal.D;
import java.io.UnsupportedEncodingException;
import java.util.List;

/* loaded from: classes.dex */
public final class zzahp {
    public static long zza(String str) {
        zzaho zzb = zzb(str);
        return zzb.zza().longValue() - zzb.zzb().longValue();
    }

    private static zzaho zzb(String str) {
        D.d(str);
        List<String> zza = zzv.zza('.').zza((CharSequence) str);
        if (zza.size() < 2) {
            throw new RuntimeException(e.h("Invalid idToken ", str));
        }
        String str2 = zza.get(1);
        try {
            return zzaho.zza(new String(str2 == null ? null : Base64.decode(str2, 11), "UTF-8"));
        } catch (UnsupportedEncodingException e9) {
            throw new RuntimeException("Unable to decode token", e9);
        }
    }
}
