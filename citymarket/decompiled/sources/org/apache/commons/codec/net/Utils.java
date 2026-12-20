package org.apache.commons.codec.net;

import org.apache.commons.codec.DecoderException;

/* loaded from: classes3.dex */
class Utils {
    private static final int RADIX = 16;

    Utils() {
    }

    static int digit16(byte b10) {
        int digit = Character.digit((char) b10, 16);
        if (digit != -1) {
            return digit;
        }
        throw new DecoderException("Invalid URL encoding: not a valid digit (radix 16): " + ((int) b10));
    }

    static char hexDigit(int i10) {
        return Character.toUpperCase(Character.forDigit(i10 & 15, 16));
    }
}
