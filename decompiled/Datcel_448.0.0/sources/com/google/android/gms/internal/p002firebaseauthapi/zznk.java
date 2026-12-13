package com.google.android.gms.internal.p002firebaseauthapi;

import java.lang.Enum;
import java.security.GeneralSecurityException;
import java.util.Map;

/* loaded from: classes.dex */
public final class zznk<E extends Enum<E>, O> {
    private final Map<E, O> zza;
    private final Map<O, E> zzb;

    public static <E extends Enum<E>, O> zznn<E, O> zza() {
        return new zznn<>();
    }

    private zznk(Map<E, O> map, Map<O, E> map2) {
        this.zza = map;
        this.zzb = map2;
    }

    public final E zza(O o8) {
        E e9 = this.zzb.get(o8);
        if (e9 != null) {
            return e9;
        }
        throw new GeneralSecurityException("Unable to convert object enum: ".concat(String.valueOf(o8)));
    }

    public final O zza(E e9) {
        O o8 = this.zza.get(e9);
        if (o8 != null) {
            return o8;
        }
        throw new GeneralSecurityException("Unable to convert proto enum: ".concat(String.valueOf(e9)));
    }
}
