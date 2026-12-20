package com.google.android.libraries.places.internal;

import com.medallia.digital.mobilesdk.o2;

/* loaded from: classes2.dex */
public class zzix {
    private final String zza;
    private final Class zzb;
    private final boolean zzc;

    protected zzix(String str, Class cls, boolean z10) {
        this(str, cls, z10, true);
    }

    public static zzix zza(String str, Class cls) {
        return new zzix(str, cls, false, false);
    }

    public final String toString() {
        String name = getClass().getName();
        String str = this.zza;
        String name2 = this.zzb.getName();
        int length = name.length();
        StringBuilder sb2 = new StringBuilder(length + 3 + str.length() + name2.length());
        sb2.append(name);
        sb2.append(o2.f23978c);
        sb2.append(str);
        sb2.append("[");
        sb2.append(name2);
        sb2.append("]");
        return sb2.toString();
    }

    public final boolean zzb() {
        return this.zzc;
    }

    private zzix(String str, Class cls, boolean z10, boolean z11) {
        zzkt.zzb(str);
        this.zza = str;
        this.zzb = cls;
        this.zzc = z10;
        System.identityHashCode(this);
        for (int i10 = 0; i10 < 5; i10++) {
        }
    }
}
