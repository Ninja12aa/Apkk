package com.google.android.gms.internal.p002firebaseauthapi;

import U4.e;
import java.security.InvalidAlgorithmParameterException;
import java.util.Locale;

/* loaded from: classes.dex */
public final class zzzz {
    public static String zza(String str, String str2) {
        if (str2.toLowerCase(Locale.US).startsWith(str)) {
            return str2.substring(str.length());
        }
        throw new IllegalArgumentException(e.h("key URI must start with ", str));
    }

    public static void zza(int i9) {
        if (i9 != 16 && i9 != 32) {
            throw new InvalidAlgorithmParameterException(String.format("invalid key size %d; only 128-bit and 256-bit AES keys are supported", Integer.valueOf(i9 << 3)));
        }
    }
}
