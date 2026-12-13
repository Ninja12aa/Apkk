package com.google.android.gms.internal.p002firebaseauthapi;

/* loaded from: classes.dex */
public abstract class zzf {
    public int zza(CharSequence charSequence, int i9) {
        int length = charSequence.length();
        zzw.zza(i9, length, "index");
        while (i9 < length) {
            if (zza(charSequence.charAt(i9))) {
                return i9;
            }
            i9++;
        }
        return -1;
    }

    public abstract boolean zza(char c3);
}
