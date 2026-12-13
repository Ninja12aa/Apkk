package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes.dex */
public final /* synthetic */ class zzaem {
    public static String zza(zzaej zzaejVar, String str) {
        try {
            String str2 = new String(MessageDigest.getInstance("SHA-256").digest(str.getBytes()));
            int length = str2.length();
            int i9 = 0;
            while (i9 < length) {
                if (zzg.zza(str2.charAt(i9))) {
                    char[] charArray = str2.toCharArray();
                    while (i9 < length) {
                        char c3 = charArray[i9];
                        if (zzg.zza(c3)) {
                            charArray[i9] = (char) (c3 ^ ' ');
                        }
                        i9++;
                    }
                    return String.valueOf(charArray);
                }
                i9++;
            }
            return str2;
        } catch (NoSuchAlgorithmException unused) {
            zzaej.zza.c("Failed to get SHA-256 MessageDigest", new Object[0]);
            return null;
        }
    }

    public static void zzb(zzaej zzaejVar, String str) {
        zzaejVar.zza(str, null);
    }
}
