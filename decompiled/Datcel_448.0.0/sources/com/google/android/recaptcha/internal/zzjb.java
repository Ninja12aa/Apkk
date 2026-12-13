package com.google.android.recaptcha.internal;

import android.os.Build;
import java.util.LinkedHashMap;
import java.util.Map;
import x7.C1496e;
import y7.s;

/* loaded from: classes.dex */
public final class zzjb {
    public static final Map zza() {
        C1496e[] c1496eArr = {new C1496e(-4, zzba.zzo), new C1496e(-12, zzba.zzp), new C1496e(-6, zzba.zzk), new C1496e(-11, zzba.zzm), new C1496e(-13, zzba.zzq), new C1496e(-14, zzba.zzr), new C1496e(-2, zzba.zzl), new C1496e(-7, zzba.zzs), new C1496e(-5, zzba.zzt), new C1496e(-9, zzba.zzu), new C1496e(-8, zzba.zzE), new C1496e(-15, zzba.zzn), new C1496e(-1, zzba.zzv), new C1496e(-3, zzba.zzx), new C1496e(-10, zzba.zzy)};
        LinkedHashMap linkedHashMap = new LinkedHashMap(s.D(15));
        s.G(linkedHashMap, c1496eArr);
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 26) {
            linkedHashMap.put(-16, zzba.zzw);
        }
        if (i9 >= 27) {
            linkedHashMap.put(1, zzba.zzA);
            linkedHashMap.put(2, zzba.zzB);
            linkedHashMap.put(0, zzba.zzC);
            linkedHashMap.put(3, zzba.zzD);
        }
        if (i9 >= 29) {
            linkedHashMap.put(4, zzba.zzz);
        }
        return linkedHashMap;
    }
}
