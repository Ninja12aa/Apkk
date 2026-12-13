package P0;

import B2.v;
import O0.C0198i;
import O0.l;
import a1.I;
import a1.s;
import java.util.Locale;
import u7.AbstractC1330t;
import v0.C1371n;
import v0.C1372o;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import y0.C1521p;

/* loaded from: classes.dex */
public final class d implements i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5234a;

    /* renamed from: b, reason: collision with root package name */
    public final l f5235b;

    /* renamed from: c, reason: collision with root package name */
    public I f5236c;

    /* renamed from: d, reason: collision with root package name */
    public long f5237d;

    /* renamed from: e, reason: collision with root package name */
    public long f5238e;

    /* renamed from: f, reason: collision with root package name */
    public int f5239f;

    /* renamed from: g, reason: collision with root package name */
    public int f5240g;

    /* renamed from: h, reason: collision with root package name */
    public long f5241h;

    /* renamed from: i, reason: collision with root package name */
    public int f5242i;

    /* renamed from: j, reason: collision with root package name */
    public int f5243j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f5244k;
    public boolean l;
    public boolean m;

    public d(l lVar, int i9) {
        this.f5234a = i9;
        switch (i9) {
            case 1:
                this.f5235b = lVar;
                this.f5237d = -9223372036854775807L;
                this.f5240g = -1;
                this.f5241h = -9223372036854775807L;
                this.f5238e = 0L;
                this.f5239f = -1;
                this.f5242i = -1;
                this.f5243j = -1;
                break;
            default:
                this.f5235b = lVar;
                this.f5237d = -9223372036854775807L;
                this.f5240g = -1;
                break;
        }
    }

    @Override // P0.i
    public final void a(long j9, long j10) {
        switch (this.f5234a) {
            case 0:
                this.f5237d = j9;
                this.f5239f = 0;
                this.f5238e = j10;
                break;
            default:
                this.f5237d = j9;
                this.f5240g = -1;
                this.f5238e = j10;
                break;
        }
    }

    @Override // P0.i
    public final void b(long j9) {
        switch (this.f5234a) {
            case 0:
                AbstractC1506a.i(this.f5237d == -9223372036854775807L);
                this.f5237d = j9;
                break;
            default:
                AbstractC1506a.i(this.f5237d == -9223372036854775807L);
                this.f5237d = j9;
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // P0.i
    public final void c(C1521p c1521p, long j9, int i9, boolean z8) {
        int i10;
        int i11;
        l lVar = this.f5235b;
        switch (this.f5234a) {
            case 0:
                AbstractC1506a.j(this.f5236c);
                int i12 = c1521p.f17718b;
                int D8 = c1521p.D();
                Object[] objArr = (D8 & 1024) > 0;
                if ((D8 & 512) != 0 || (D8 & 504) != 0 || (D8 & 7) != 0) {
                    AbstractC1506a.A("RtpH263Reader", "Dropping packet: video reduncancy coding is not supported, packet header VRC, or PLEN or PEBIT is non-zero");
                    break;
                } else {
                    if (objArr == true) {
                        if (this.m && this.f5239f > 0) {
                            I i13 = this.f5236c;
                            i13.getClass();
                            i13.b(this.f5241h, this.f5244k ? 1 : 0, this.f5239f, 0, null);
                            this.f5239f = 0;
                            this.f5241h = -9223372036854775807L;
                            this.f5244k = false;
                            this.m = false;
                        }
                        this.m = true;
                        if ((c1521p.h() & 252) < 128) {
                            AbstractC1506a.A("RtpH263Reader", "Picture start Code (PSC) missing, dropping packet.");
                            break;
                        } else {
                            byte[] bArr = c1521p.f17717a;
                            bArr[i12] = 0;
                            bArr[i12 + 1] = 0;
                            c1521p.J(i12);
                        }
                    } else if (this.m) {
                        int a2 = C0198i.a(this.f5240g);
                        if (i9 < a2) {
                            String str = AbstractC1527v.f17731a;
                            Locale locale = Locale.US;
                            AbstractC1506a.A("RtpH263Reader", AbstractC1330t.b("Received RTP packet with unexpected sequence number. Expected: ", a2, "; received: ", i9, ". Dropping packet."));
                            break;
                        }
                    } else {
                        AbstractC1506a.A("RtpH263Reader", "First payload octet of the H263 packet is not the beginning of a new H263 partition, Dropping current packet.");
                        break;
                    }
                    if (this.f5239f == 0) {
                        boolean z9 = this.l;
                        int i14 = c1521p.f17718b;
                        if (((c1521p.z() >> 10) & 63) == 32) {
                            int h9 = c1521p.h();
                            int i15 = (h9 >> 1) & 1;
                            if (!z9 && i15 == 0) {
                                int i16 = (h9 >> 2) & 7;
                                if (i16 == 1) {
                                    this.f5242i = 128;
                                    this.f5243j = 96;
                                } else {
                                    int i17 = i16 - 2;
                                    this.f5242i = 176 << i17;
                                    this.f5243j = 144 << i17;
                                }
                            }
                            c1521p.J(i14);
                            this.f5244k = i15 == 0;
                        } else {
                            c1521p.J(i14);
                            this.f5244k = false;
                        }
                        if (!this.l && this.f5244k) {
                            int i18 = this.f5242i;
                            C1372o c1372o = lVar.f4885c;
                            if (i18 != c1372o.f16977u || this.f5243j != c1372o.f16978v) {
                                I i19 = this.f5236c;
                                C1371n a4 = c1372o.a();
                                a4.f16937t = this.f5242i;
                                a4.f16938u = this.f5243j;
                                v.p(a4, i19);
                            }
                            this.l = true;
                        }
                    }
                    int a6 = c1521p.a();
                    this.f5236c.d(c1521p, a6, 0);
                    this.f5239f += a6;
                    this.f5241h = E2.e.L(this.f5238e, j9, this.f5237d, 90000);
                    if (z8) {
                        I i20 = this.f5236c;
                        i20.getClass();
                        i20.b(this.f5241h, this.f5244k ? 1 : 0, this.f5239f, 0, null);
                        this.f5239f = 0;
                        this.f5241h = -9223372036854775807L;
                        this.f5244k = false;
                        this.m = false;
                    }
                    this.f5240g = i9;
                    break;
                }
                break;
            default:
                AbstractC1506a.j(this.f5236c);
                int x8 = c1521p.x();
                if ((x8 & 8) == 8) {
                    if (this.f5244k && this.f5240g > 0) {
                        I i21 = this.f5236c;
                        i21.getClass();
                        i21.b(this.f5241h, this.m ? 1 : 0, this.f5240g, 0, null);
                        this.f5240g = -1;
                        this.f5241h = -9223372036854775807L;
                        this.f5244k = false;
                    }
                    this.f5244k = true;
                } else if (this.f5244k) {
                    int a9 = C0198i.a(this.f5239f);
                    if (i9 < a9) {
                        String str2 = AbstractC1527v.f17731a;
                        Locale locale2 = Locale.US;
                        AbstractC1506a.A("RtpVp9Reader", AbstractC1330t.b("Received RTP packet with unexpected sequence number. Expected: ", a9, "; received: ", i9, ". Dropping packet."));
                        break;
                    }
                } else {
                    AbstractC1506a.A("RtpVp9Reader", "First payload octet of the RTP packet is not the beginning of a new VP9 partition, Dropping current packet.");
                    break;
                }
                if ((x8 & 128) == 0 || (c1521p.x() & 128) == 0 || c1521p.a() >= 1) {
                    int i22 = x8 & 16;
                    AbstractC1506a.b("VP9 flexible mode is not supported.", i22 == 0);
                    if ((x8 & 32) != 0) {
                        c1521p.K(1);
                        if (c1521p.a() >= 1) {
                            if (i22 == 0) {
                                c1521p.K(1);
                            }
                        }
                    }
                    if ((x8 & 2) != 0) {
                        int x9 = c1521p.x();
                        int i23 = (x9 >> 5) & 7;
                        if ((x9 & 16) != 0) {
                            int i24 = i23 + 1;
                            if (c1521p.a() >= i24 * 4) {
                                for (int i25 = 0; i25 < i24; i25++) {
                                    this.f5242i = c1521p.D();
                                    this.f5243j = c1521p.D();
                                }
                            }
                        }
                        if ((x9 & 8) != 0) {
                            int x10 = c1521p.x();
                            if (c1521p.a() >= x10) {
                                for (int i26 = 0; i26 < x10; i26++) {
                                    int D9 = (c1521p.D() & 12) >> 2;
                                    if (c1521p.a() < D9) {
                                        break;
                                    } else {
                                        c1521p.K(D9);
                                    }
                                }
                            }
                        }
                    }
                    if (this.f5240g == -1 && this.f5244k) {
                        this.m = (c1521p.h() & 4) == 0;
                    }
                    if (!this.l && (i10 = this.f5242i) != -1 && (i11 = this.f5243j) != -1) {
                        C1372o c1372o2 = lVar.f4885c;
                        if (i10 != c1372o2.f16977u || i11 != c1372o2.f16978v) {
                            I i27 = this.f5236c;
                            C1371n a10 = c1372o2.a();
                            a10.f16937t = this.f5242i;
                            a10.f16938u = this.f5243j;
                            v.p(a10, i27);
                        }
                        this.l = true;
                    }
                    int a11 = c1521p.a();
                    this.f5236c.d(c1521p, a11, 0);
                    int i28 = this.f5240g;
                    if (i28 == -1) {
                        this.f5240g = a11;
                    } else {
                        this.f5240g = i28 + a11;
                    }
                    this.f5241h = E2.e.L(this.f5238e, j9, this.f5237d, 90000);
                    if (z8) {
                        I i29 = this.f5236c;
                        i29.getClass();
                        i29.b(this.f5241h, this.m ? 1 : 0, this.f5240g, 0, null);
                        this.f5240g = -1;
                        this.f5241h = -9223372036854775807L;
                        this.f5244k = false;
                    }
                    this.f5239f = i9;
                    break;
                }
                break;
        }
    }

    @Override // P0.i
    public final void d(s sVar, int i9) {
        switch (this.f5234a) {
            case 0:
                I w9 = sVar.w(i9, 2);
                this.f5236c = w9;
                w9.c(this.f5235b.f4885c);
                break;
            default:
                I w10 = sVar.w(i9, 2);
                this.f5236c = w10;
                w10.c(this.f5235b.f4885c);
                break;
        }
    }
}
