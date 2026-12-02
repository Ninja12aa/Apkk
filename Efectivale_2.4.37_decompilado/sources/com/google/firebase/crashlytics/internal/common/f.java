package com.google.firebase.crashlytics.internal.common;

import android.os.Process;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
class f {

    /* renamed from: a, reason: collision with root package name */
    private static final AtomicLong f10399a = new AtomicLong(0);

    /* renamed from: b, reason: collision with root package name */
    private static String f10400b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(t tVar) {
        byte[] bArr = new byte[10];
        e(bArr);
        d(bArr);
        c(bArr);
        String A = g.A(tVar.a());
        String v6 = g.v(bArr);
        Locale locale = Locale.US;
        f10400b = String.format(locale, "%s%s%s%s", v6.substring(0, 12), v6.substring(12, 16), v6.subSequence(16, 20), A.substring(0, 12)).toUpperCase(locale);
    }

    private static byte[] a(long j6) {
        ByteBuffer allocate = ByteBuffer.allocate(4);
        allocate.putInt((int) j6);
        allocate.order(ByteOrder.BIG_ENDIAN);
        allocate.position(0);
        return allocate.array();
    }

    private static byte[] b(long j6) {
        ByteBuffer allocate = ByteBuffer.allocate(2);
        allocate.putShort((short) j6);
        allocate.order(ByteOrder.BIG_ENDIAN);
        allocate.position(0);
        return allocate.array();
    }

    private void c(byte[] bArr) {
        byte[] b7 = b(Integer.valueOf(Process.myPid()).shortValue());
        bArr[8] = b7[0];
        bArr[9] = b7[1];
    }

    private void d(byte[] bArr) {
        byte[] b7 = b(f10399a.incrementAndGet());
        bArr[6] = b7[0];
        bArr[7] = b7[1];
    }

    private void e(byte[] bArr) {
        long time = new Date().getTime();
        byte[] a7 = a(time / 1000);
        bArr[0] = a7[0];
        bArr[1] = a7[1];
        bArr[2] = a7[2];
        bArr[3] = a7[3];
        byte[] b7 = b(time % 1000);
        bArr[4] = b7[0];
        bArr[5] = b7[1];
    }

    public String toString() {
        return f10400b;
    }
}
