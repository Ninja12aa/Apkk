package com.huawei.agconnect.config.impl;

import Dc.a;
import com.medallia.digital.mobilesdk.C2606t1;

/* JADX INFO: loaded from: classes.dex */
public class Hex {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f22500a = "0123456789ABCDEF".toCharArray();

    public static byte[] a(String str) {
        char[] charArray = str.toCharArray();
        if ((charArray.length & 1) != 0) {
            throw new IllegalArgumentException("Odd number of characters.");
        }
        byte[] bArr = new byte[charArray.length >> 1];
        int i10 = 0;
        int i11 = 0;
        while (i10 < charArray.length) {
            int iDigit = Character.digit(charArray[i10], 16);
            if (iDigit == -1) {
                throw new IllegalArgumentException(a.k(i10, "Illegal hexadecimal character at index "));
            }
            int i12 = i10 + 1;
            int iDigit2 = Character.digit(charArray[i12], 16);
            if (iDigit2 == -1) {
                throw new IllegalArgumentException(a.k(i12, "Illegal hexadecimal character at index "));
            }
            i10 += 2;
            bArr[i11] = (byte) (((iDigit << 4) | iDigit2) & C2606t1.f25309c);
            i11++;
        }
        return bArr;
    }

    public static String b(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder(bArr.length * 2);
        for (byte b10 : bArr) {
            char[] cArr = f22500a;
            sb2.append(cArr[(b10 >> 4) & 15]);
            sb2.append(cArr[b10 & 15]);
        }
        return sb2.toString();
    }
}
