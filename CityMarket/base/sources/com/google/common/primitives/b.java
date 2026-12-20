package com.google.common.primitives;

/* JADX INFO: compiled from: UnsignedBytes.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    private b() {
    }

    public static int a(byte b10, byte b11) {
        return (b10 & 255) - (b11 & 255);
    }
}
