package s0;

import java.io.FileOutputStream;
import java.io.OutputStream;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class Z extends OutputStream {

    /* renamed from: H, reason: collision with root package name */
    public final FileOutputStream f12666H;

    public Z(FileOutputStream fileOutputStream) {
        this.f12666H = fileOutputStream;
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() {
        this.f12666H.flush();
    }

    @Override // java.io.OutputStream
    public final void write(int i6) {
        this.f12666H.write(i6);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        G5.i.f("b", bArr);
        this.f12666H.write(bArr);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i6, int i7) {
        G5.i.f("bytes", bArr);
        this.f12666H.write(bArr, i6, i7);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
