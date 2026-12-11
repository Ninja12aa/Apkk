package C0;

import java.io.FileOutputStream;
import java.io.OutputStream;

/* loaded from: classes.dex */
public final class D0 extends OutputStream {

    /* renamed from: S, reason: collision with root package name */
    public final FileOutputStream f504S;

    public D0(FileOutputStream fileOutputStream) {
        this.f504S = fileOutputStream;
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() {
        this.f504S.flush();
    }

    @Override // java.io.OutputStream
    public final void write(int i5) {
        this.f504S.write(i5);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] b2) {
        kotlin.jvm.internal.l.f(b2, "b");
        this.f504S.write(b2);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bytes, int i5, int i6) {
        kotlin.jvm.internal.l.f(bytes, "bytes");
        this.f504S.write(bytes, i5, i6);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
