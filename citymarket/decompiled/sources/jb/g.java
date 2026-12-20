package jb;

import aa.k;
import com.medallia.digital.mobilesdk.j3;
import java.io.Closeable;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import kb.f;
import kb.i;

/* loaded from: classes3.dex */
public final class g implements Closeable {

    /* renamed from: a, reason: collision with root package name */
    private boolean f29846a;

    /* renamed from: b, reason: collision with root package name */
    private int f29847b;

    /* renamed from: c, reason: collision with root package name */
    private long f29848c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f29849d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f29850e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f29851f;

    /* renamed from: g, reason: collision with root package name */
    private final kb.f f29852g;

    /* renamed from: h, reason: collision with root package name */
    private final kb.f f29853h;

    /* renamed from: i, reason: collision with root package name */
    private c f29854i;

    /* renamed from: j, reason: collision with root package name */
    private final byte[] f29855j;

    /* renamed from: k, reason: collision with root package name */
    private final f.a f29856k;

    /* renamed from: l, reason: collision with root package name */
    private final boolean f29857l;

    /* renamed from: m, reason: collision with root package name */
    private final kb.h f29858m;

    /* renamed from: n, reason: collision with root package name */
    private final a f29859n;

    /* renamed from: o, reason: collision with root package name */
    private final boolean f29860o;

    /* renamed from: p, reason: collision with root package name */
    private final boolean f29861p;

    public interface a {
        void b(i iVar);

        void d(String str);

        void e(i iVar);

        void g(i iVar);

        void h(int i10, String str);
    }

    public g(boolean z10, kb.h hVar, a aVar, boolean z11, boolean z12) {
        k.f(hVar, "source");
        k.f(aVar, "frameCallback");
        this.f29857l = z10;
        this.f29858m = hVar;
        this.f29859n = aVar;
        this.f29860o = z11;
        this.f29861p = z12;
        this.f29852g = new kb.f();
        this.f29853h = new kb.f();
        this.f29855j = z10 ? null : new byte[4];
        this.f29856k = z10 ? null : new f.a();
    }

    private final void b() {
        short s10;
        String str;
        long j10 = this.f29848c;
        if (j10 > 0) {
            this.f29858m.L(this.f29852g, j10);
            if (!this.f29857l) {
                kb.f fVar = this.f29852g;
                f.a aVar = this.f29856k;
                k.c(aVar);
                fVar.p(aVar);
                this.f29856k.c(0L);
                f fVar2 = f.f29845a;
                f.a aVar2 = this.f29856k;
                byte[] bArr = this.f29855j;
                k.c(bArr);
                fVar2.b(aVar2, bArr);
                this.f29856k.close();
            }
        }
        switch (this.f29847b) {
            case 8:
                long N = this.f29852g.N();
                if (N == 1) {
                    throw new ProtocolException("Malformed close payload length of 1.");
                }
                if (N != 0) {
                    s10 = this.f29852g.readShort();
                    str = this.f29852g.F();
                    String a10 = f.f29845a.a(s10);
                    if (a10 != null) {
                        throw new ProtocolException(a10);
                    }
                } else {
                    s10 = 1005;
                    str = "";
                }
                this.f29859n.h(s10, str);
                this.f29846a = true;
                return;
            case 9:
                this.f29859n.g(this.f29852g.u());
                return;
            case 10:
                this.f29859n.b(this.f29852g.u());
                return;
            default:
                throw new ProtocolException("Unknown control opcode: " + wa.c.M(this.f29847b));
        }
    }

    private final void c() {
        boolean z10;
        if (this.f29846a) {
            throw new IOException("closed");
        }
        long h10 = this.f29858m.m().h();
        this.f29858m.m().b();
        try {
            int b10 = wa.c.b(this.f29858m.readByte(), j3.f23711c);
            this.f29858m.m().g(h10, TimeUnit.NANOSECONDS);
            int i10 = b10 & 15;
            this.f29847b = i10;
            boolean z11 = (b10 & 128) != 0;
            this.f29849d = z11;
            boolean z12 = (b10 & 8) != 0;
            this.f29850e = z12;
            if (z12 && !z11) {
                throw new ProtocolException("Control frames must be final.");
            }
            boolean z13 = (b10 & 64) != 0;
            if (i10 == 1 || i10 == 2) {
                if (!z13) {
                    z10 = false;
                } else {
                    if (!this.f29860o) {
                        throw new ProtocolException("Unexpected rsv1 flag");
                    }
                    z10 = true;
                }
                this.f29851f = z10;
            } else if (z13) {
                throw new ProtocolException("Unexpected rsv1 flag");
            }
            if ((b10 & 32) != 0) {
                throw new ProtocolException("Unexpected rsv2 flag");
            }
            if ((b10 & 16) != 0) {
                throw new ProtocolException("Unexpected rsv3 flag");
            }
            int b11 = wa.c.b(this.f29858m.readByte(), j3.f23711c);
            boolean z14 = (b11 & 128) != 0;
            if (z14 == this.f29857l) {
                throw new ProtocolException(this.f29857l ? "Server-sent frames must not be masked." : "Client-sent frames must be masked.");
            }
            long j10 = b11 & j3.f23712d;
            this.f29848c = j10;
            if (j10 == 126) {
                this.f29848c = wa.c.c(this.f29858m.readShort(), 65535);
            } else if (j10 == j3.f23712d) {
                long readLong = this.f29858m.readLong();
                this.f29848c = readLong;
                if (readLong < 0) {
                    throw new ProtocolException("Frame length 0x" + wa.c.N(this.f29848c) + " > 0x7FFFFFFFFFFFFFFF");
                }
            }
            if (this.f29850e && this.f29848c > 125) {
                throw new ProtocolException("Control frame must be less than 125B.");
            }
            if (z14) {
                kb.h hVar = this.f29858m;
                byte[] bArr = this.f29855j;
                k.c(bArr);
                hVar.readFully(bArr);
            }
        } catch (Throwable th) {
            this.f29858m.m().g(h10, TimeUnit.NANOSECONDS);
            throw th;
        }
    }

    private final void d() {
        while (!this.f29846a) {
            long j10 = this.f29848c;
            if (j10 > 0) {
                this.f29858m.L(this.f29853h, j10);
                if (!this.f29857l) {
                    kb.f fVar = this.f29853h;
                    f.a aVar = this.f29856k;
                    k.c(aVar);
                    fVar.p(aVar);
                    this.f29856k.c(this.f29853h.N() - this.f29848c);
                    f fVar2 = f.f29845a;
                    f.a aVar2 = this.f29856k;
                    byte[] bArr = this.f29855j;
                    k.c(bArr);
                    fVar2.b(aVar2, bArr);
                    this.f29856k.close();
                }
            }
            if (this.f29849d) {
                return;
            }
            f();
            if (this.f29847b != 0) {
                throw new ProtocolException("Expected continuation opcode. Got: " + wa.c.M(this.f29847b));
            }
        }
        throw new IOException("closed");
    }

    private final void e() {
        int i10 = this.f29847b;
        if (i10 != 1 && i10 != 2) {
            throw new ProtocolException("Unknown opcode: " + wa.c.M(i10));
        }
        d();
        if (this.f29851f) {
            c cVar = this.f29854i;
            if (cVar == null) {
                cVar = new c(this.f29861p);
                this.f29854i = cVar;
            }
            cVar.a(this.f29853h);
        }
        if (i10 == 1) {
            this.f29859n.d(this.f29853h.F());
        } else {
            this.f29859n.e(this.f29853h.u());
        }
    }

    private final void f() {
        while (!this.f29846a) {
            c();
            if (!this.f29850e) {
                return;
            } else {
                b();
            }
        }
    }

    public final void a() {
        c();
        if (this.f29850e) {
            b();
        } else {
            e();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        c cVar = this.f29854i;
        if (cVar != null) {
            cVar.close();
        }
    }
}
