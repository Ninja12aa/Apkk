package c0;

import java.io.FileOutputStream;
import java.io.OutputStream;

/* renamed from: c0.j0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0499j0 extends OutputStream {

    /* renamed from: a, reason: collision with root package name */
    public final FileOutputStream f9648a;

    public C0499j0(FileOutputStream fileOutputStream) {
        this.f9648a = fileOutputStream;
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() {
        this.f9648a.flush();
    }

    @Override // java.io.OutputStream
    public final void write(int i9) {
        this.f9648a.write(i9);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] b9) {
        kotlin.jvm.internal.k.f(b9, "b");
        this.f9648a.write(b9);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bytes, int i9, int i10) {
        kotlin.jvm.internal.k.f(bytes, "bytes");
        this.f9648a.write(bytes, i9, i10);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
