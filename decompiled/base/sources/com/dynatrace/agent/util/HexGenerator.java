package com.dynatrace.agent.util;

import java.security.SecureRandom;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HexGenerator.kt */
/* loaded from: classes.dex */
public final class HexGenerator {
    public static final HexGenerator INSTANCE = new HexGenerator();

    private HexGenerator() {
    }

    public static final String generateRandomHex(int i) {
        byte[] bArr = new byte[i];
        new SecureRandom().nextBytes(bArr);
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < i; i2++) {
            String hexString = Integer.toHexString(bArr[i2] & 255);
            if (hexString.length() == 1) {
                sb.append('0');
            }
            sb.append(hexString);
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }
}
