package c6;

import java.io.IOException;
import okio.Source;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class i extends okio.n {

    /* renamed from: b, reason: collision with root package name */
    private final long f5783b;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f5784e;

    /* renamed from: f, reason: collision with root package name */
    private long f5785f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Source source, long j6, boolean z6) {
        super(source);
        s5.h.f(source, "delegate");
        this.f5783b = j6;
        this.f5784e = z6;
    }

    private final void b(okio.e eVar, long j6) {
        okio.e eVar2 = new okio.e();
        eVar2.O(eVar);
        eVar.write(eVar2, j6);
        eVar2.b();
    }

    @Override // okio.n, okio.Source
    public long read(okio.e eVar, long j6) {
        s5.h.f(eVar, "sink");
        long j7 = this.f5785f;
        long j8 = this.f5783b;
        if (j7 > j8) {
            j6 = 0;
        } else if (this.f5784e) {
            long j9 = j8 - j7;
            if (j9 == 0) {
                return -1L;
            }
            j6 = Math.min(j6, j9);
        }
        long read = super.read(eVar, j6);
        if (read != -1) {
            this.f5785f += read;
        }
        long j10 = this.f5785f;
        long j11 = this.f5783b;
        if ((j10 < j11 && read == -1) || j10 > j11) {
            if (read > 0 && j10 > j11) {
                b(eVar, eVar.size() - (this.f5785f - this.f5783b));
            }
            throw new IOException("expected " + this.f5783b + " bytes but got " + this.f5785f);
        }
        return read;
    }
}
