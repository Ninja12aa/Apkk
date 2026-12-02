package io.sentry.util;

import java.io.Writer;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d extends Writer {

    /* renamed from: H, reason: collision with root package name */
    public long f10398H = 0;

    public static int a(char c6) {
        if (c6 <= 127) {
            return 1;
        }
        if (c6 <= 2047 || Character.isSurrogate(c6)) {
            return 2;
        }
        return 3;
    }

    @Override // java.io.Writer
    public final void write(char[] cArr, int i6, int i7) {
        for (int i8 = i6; i8 < i6 + i7; i8++) {
            this.f10398H += a(cArr[i8]);
        }
    }

    @Override // java.io.Writer
    public final void write(int i6) {
        this.f10398H += a((char) i6);
    }

    @Override // java.io.Writer
    public final void write(String str, int i6, int i7) {
        for (int i8 = i6; i8 < i6 + i7; i8++) {
            this.f10398H += a(str.charAt(i8));
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // java.io.Writer, java.io.Flushable
    public final void flush() {
    }
}
