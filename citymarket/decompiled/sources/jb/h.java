package jb;

import aa.k;
import com.medallia.digital.mobilesdk.j3;
import java.io.Closeable;
import java.io.IOException;
import java.util.Random;
import kb.f;
import kb.i;

/* loaded from: classes3.dex */
public final class h implements Closeable {

    /* renamed from: a, reason: collision with root package name */
    private final kb.f f29862a;

    /* renamed from: b, reason: collision with root package name */
    private final kb.f f29863b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f29864c;

    /* renamed from: d, reason: collision with root package name */
    private a f29865d;

    /* renamed from: e, reason: collision with root package name */
    private final byte[] f29866e;

    /* renamed from: f, reason: collision with root package name */
    private final f.a f29867f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f29868g;

    /* renamed from: h, reason: collision with root package name */
    private final kb.g f29869h;

    /* renamed from: i, reason: collision with root package name */
    private final Random f29870i;

    /* renamed from: j, reason: collision with root package name */
    private final boolean f29871j;

    /* renamed from: k, reason: collision with root package name */
    private final boolean f29872k;

    /* renamed from: l, reason: collision with root package name */
    private final long f29873l;

    public h(boolean z10, kb.g gVar, Random random, boolean z11, boolean z12, long j10) {
        k.f(gVar, "sink");
        k.f(random, "random");
        this.f29868g = z10;
        this.f29869h = gVar;
        this.f29870i = random;
        this.f29871j = z11;
        this.f29872k = z12;
        this.f29873l = j10;
        this.f29862a = new kb.f();
        this.f29863b = gVar.l();
        this.f29866e = z10 ? new byte[4] : null;
        this.f29867f = z10 ? new f.a() : null;
    }

    private final void b(int i10, i iVar) {
        if (this.f29864c) {
            throw new IOException("closed");
        }
        int t10 = iVar.t();
        if (!(((long) t10) <= 125)) {
            throw new IllegalArgumentException("Payload size must be less than or equal to 125".toString());
        }
        this.f29863b.writeByte(i10 | 128);
        if (this.f29868g) {
            this.f29863b.writeByte(t10 | 128);
            Random random = this.f29870i;
            byte[] bArr = this.f29866e;
            k.c(bArr);
            random.nextBytes(bArr);
            this.f29863b.write(this.f29866e);
            if (t10 > 0) {
                long N = this.f29863b.N();
                this.f29863b.q0(iVar);
                kb.f fVar = this.f29863b;
                f.a aVar = this.f29867f;
                k.c(aVar);
                fVar.p(aVar);
                this.f29867f.c(N);
                f.f29845a.b(this.f29867f, this.f29866e);
                this.f29867f.close();
            }
        } else {
            this.f29863b.writeByte(t10);
            this.f29863b.q0(iVar);
        }
        this.f29869h.flush();
    }

    public final void a(int i10, i iVar) {
        i iVar2 = i.f30243d;
        if (i10 != 0 || iVar != null) {
            if (i10 != 0) {
                f.f29845a.c(i10);
            }
            kb.f fVar = new kb.f();
            fVar.writeShort(i10);
            if (iVar != null) {
                fVar.q0(iVar);
            }
            iVar2 = fVar.u();
        }
        try {
            b(8, iVar2);
        } finally {
            this.f29864c = true;
        }
    }

    public final void c(int i10, i iVar) {
        k.f(iVar, "data");
        if (this.f29864c) {
            throw new IOException("closed");
        }
        this.f29862a.q0(iVar);
        int i11 = i10 | 128;
        if (this.f29871j && iVar.t() >= this.f29873l) {
            a aVar = this.f29865d;
            if (aVar == null) {
                aVar = new a(this.f29872k);
                this.f29865d = aVar;
            }
            aVar.a(this.f29862a);
            i11 = i10 | 192;
        }
        long N = this.f29862a.N();
        this.f29863b.writeByte(i11);
        int i12 = this.f29868g ? 128 : 0;
        if (N <= 125) {
            this.f29863b.writeByte(i12 | ((int) N));
        } else if (N <= 65535) {
            this.f29863b.writeByte(i12 | 126);
            this.f29863b.writeShort((int) N);
        } else {
            this.f29863b.writeByte(i12 | j3.f23712d);
            this.f29863b.v0(N);
        }
        if (this.f29868g) {
            Random random = this.f29870i;
            byte[] bArr = this.f29866e;
            k.c(bArr);
            random.nextBytes(bArr);
            this.f29863b.write(this.f29866e);
            if (N > 0) {
                kb.f fVar = this.f29862a;
                f.a aVar2 = this.f29867f;
                k.c(aVar2);
                fVar.p(aVar2);
                this.f29867f.c(0L);
                f.f29845a.b(this.f29867f, this.f29866e);
                this.f29867f.close();
            }
        }
        this.f29863b.s0(this.f29862a, N);
        this.f29869h.B();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        a aVar = this.f29865d;
        if (aVar != null) {
            aVar.close();
        }
    }

    public final void d(i iVar) {
        k.f(iVar, "payload");
        b(9, iVar);
    }

    public final void e(i iVar) {
        k.f(iVar, "payload");
        b(10, iVar);
    }
}
