package org.apache.commons.codec.digest;

import com.google.common.base.Ascii;
import com.google.common.primitives.UnsignedBytes;
import java.security.SecureRandom;
import java.util.Random;

/* loaded from: classes3.dex */
class B64 {
    static final String B64T = "./0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";

    B64() {
    }

    static void b64from24bit(byte b10, byte b11, byte b12, int i10, StringBuilder sb2) {
        int i11 = ((b10 << Ascii.DLE) & 16777215) | ((b11 << 8) & 65535) | (b12 & UnsignedBytes.MAX_VALUE);
        while (true) {
            int i12 = i10 - 1;
            if (i10 <= 0) {
                return;
            }
            sb2.append(B64T.charAt(i11 & 63));
            i11 >>= 6;
            i10 = i12;
        }
    }

    static String getRandomSalt(int i10) {
        return getRandomSalt(i10, new SecureRandom());
    }

    static String getRandomSalt(int i10, Random random) {
        StringBuilder sb2 = new StringBuilder(i10);
        for (int i11 = 1; i11 <= i10; i11++) {
            sb2.append(B64T.charAt(random.nextInt(64)));
        }
        return sb2.toString();
    }
}
