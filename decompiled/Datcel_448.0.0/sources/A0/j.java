package A0;

import java.io.InputStream;
import org.apache.tika.fork.ForkServer;
import y0.AbstractC1506a;

/* loaded from: classes.dex */
public final class j extends InputStream {

    /* renamed from: a, reason: collision with root package name */
    public final h f34a;

    /* renamed from: b, reason: collision with root package name */
    public final k f35b;

    /* renamed from: d, reason: collision with root package name */
    public boolean f37d = false;

    /* renamed from: e, reason: collision with root package name */
    public boolean f38e = false;

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f36c = new byte[1];

    public j(h hVar, k kVar) {
        this.f34a = hVar;
        this.f35b = kVar;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f38e) {
            return;
        }
        this.f34a.close();
        this.f38e = true;
    }

    @Override // java.io.InputStream
    public final int read() {
        byte[] bArr = this.f36c;
        if (read(bArr, 0, bArr.length) == -1) {
            return -1;
        }
        return bArr[0] & ForkServer.ERROR;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i9, int i10) {
        AbstractC1506a.i(!this.f38e);
        boolean z8 = this.f37d;
        h hVar = this.f34a;
        if (!z8) {
            hVar.z(this.f35b);
            this.f37d = true;
        }
        int read = hVar.read(bArr, i9, i10);
        if (read == -1) {
            return -1;
        }
        return read;
    }
}
