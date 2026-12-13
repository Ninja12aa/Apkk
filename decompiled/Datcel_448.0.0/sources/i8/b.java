package i8;

import C0.C0030x;
import S0.f0;
import com.google.android.gms.common.api.f;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes.dex */
public final class b extends OutputStream {

    /* renamed from: a, reason: collision with root package name */
    public final int f12643a = f.API_PRIORITY_OTHER;

    /* renamed from: b, reason: collision with root package name */
    public final g8.a f12644b;

    /* renamed from: c, reason: collision with root package name */
    public final g8.b f12645c;

    /* renamed from: d, reason: collision with root package name */
    public long f12646d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f12647e;

    public b(f0 f0Var, C0030x c0030x) {
        this.f12644b = f0Var;
        this.f12645c = c0030x;
    }

    public final void a(int i9) {
        if (this.f12647e || this.f12646d + i9 <= this.f12643a) {
            return;
        }
        this.f12647e = true;
        this.f12644b.accept(this);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        try {
            flush();
        } catch (IOException unused) {
        }
        ((OutputStream) this.f12645c.g(this)).close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() {
        ((OutputStream) this.f12645c.g(this)).flush();
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        a(bArr.length);
        ((OutputStream) this.f12645c.g(this)).write(bArr);
        this.f12646d += bArr.length;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i9, int i10) {
        a(i10);
        ((OutputStream) this.f12645c.g(this)).write(bArr, i9, i10);
        this.f12646d += i10;
    }

    @Override // java.io.OutputStream
    public final void write(int i9) {
        a(1);
        ((OutputStream) this.f12645c.g(this)).write(i9);
        this.f12646d++;
    }
}
