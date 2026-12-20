package b4;

import aa.k;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.io.OutputStream;
import y3.n0;

/* loaded from: classes.dex */
public final class e extends OutputStream {

    /* renamed from: a, reason: collision with root package name */
    private final OutputStream f5249a;

    /* renamed from: b, reason: collision with root package name */
    private final n0 f5250b;

    /* renamed from: c, reason: collision with root package name */
    private final long f5251c;

    /* renamed from: d, reason: collision with root package name */
    private long f5252d;

    public e(OutputStream outputStream, n0 n0Var, long j10) {
        k.f(outputStream, "stream");
        k.f(n0Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f5249a = outputStream;
        this.f5250b = n0Var;
        this.f5251c = j10;
        if (j10 != -1) {
            n0Var.a(100);
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f5249a.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() {
        this.f5249a.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i10) {
        this.f5249a.write(i10);
        long j10 = this.f5251c;
        if (j10 < 0) {
            this.f5250b.b(-1);
            return;
        }
        long j11 = this.f5252d + 1;
        this.f5252d = j11;
        this.f5250b.b((int) ((j11 * 1.0f) / j10));
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) {
        k.f(bArr, "b");
        this.f5249a.write(bArr, i10, i11);
        long j10 = this.f5251c;
        if (j10 < 0) {
            this.f5250b.b(-1);
            return;
        }
        if (i11 < bArr.length) {
            this.f5252d += i11;
        } else {
            this.f5252d += bArr.length;
        }
        this.f5250b.b((int) ((this.f5252d * 1.0f) / j10));
    }
}
