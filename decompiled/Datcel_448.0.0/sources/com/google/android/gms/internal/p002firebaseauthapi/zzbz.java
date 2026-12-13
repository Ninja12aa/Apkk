package com.google.android.gms.internal.p002firebaseauthapi;

import U4.e;
import java.security.GeneralSecurityException;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public final class zzbz {
    private static final CopyOnWriteArrayList<zzca> zza = new CopyOnWriteArrayList<>();

    public static zzca zza(String str) {
        Iterator<zzca> it = zza.iterator();
        while (it.hasNext()) {
            zzca next = it.next();
            if (next.zzb(str)) {
                return next;
            }
        }
        throw new GeneralSecurityException(e.h("No KMS client does support: ", str));
    }
}
