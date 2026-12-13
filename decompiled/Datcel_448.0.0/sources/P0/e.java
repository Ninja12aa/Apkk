package P0;

import O0.C0198i;
import O0.l;
import a1.I;
import a1.s;
import java.util.Locale;
import java.util.TreeMap;
import u7.AbstractC1330t;
import v0.C1342E;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import y0.C1521p;
import z0.o;

/* loaded from: classes.dex */
public final class e implements i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5245a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f5246b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f5247c;

    /* renamed from: d, reason: collision with root package name */
    public Object f5248d;

    /* renamed from: e, reason: collision with root package name */
    public Object f5249e;

    /* renamed from: f, reason: collision with root package name */
    public int f5250f;

    /* renamed from: g, reason: collision with root package name */
    public long f5251g;

    /* renamed from: h, reason: collision with root package name */
    public int f5252h;

    /* renamed from: i, reason: collision with root package name */
    public int f5253i;

    /* renamed from: j, reason: collision with root package name */
    public long f5254j;

    public e(String str, String str2, long j9, int i9, int i10, int i11, int[] iArr, TreeMap treeMap) {
        this.f5245a = 2;
        this.f5246b = str;
        this.f5247c = str2;
        this.f5251g = j9;
        this.f5254j = 0L;
        this.f5250f = i9;
        this.f5252h = i10;
        this.f5253i = i11;
        this.f5248d = iArr;
        this.f5249e = treeMap;
    }

    @Override // P0.i
    public void a(long j9, long j10) {
        switch (this.f5245a) {
            case 0:
                this.f5251g = j9;
                this.f5253i = 0;
                this.f5254j = j10;
                break;
            default:
                this.f5251g = j9;
                this.f5253i = 0;
                this.f5254j = j10;
                break;
        }
    }

    @Override // P0.i
    public void b(long j9) {
        int i9 = this.f5245a;
    }

    @Override // P0.i
    public void c(C1521p c1521p, long j9, int i9, boolean z8) {
        int i10;
        Object obj = this.f5246b;
        switch (this.f5245a) {
            case 0:
                try {
                    int i11 = c1521p.f17717a[0] & 31;
                    AbstractC1506a.j((I) this.f5249e);
                    if (i11 > 0 && i11 < 24) {
                        int a2 = c1521p.a();
                        this.f5253i = g() + this.f5253i;
                        ((I) this.f5249e).d(c1521p, a2, 0);
                        this.f5253i += a2;
                        this.f5250f = (c1521p.f17717a[0] & 31) == 5 ? 1 : 0;
                    } else if (i11 == 24) {
                        c1521p.x();
                        while (c1521p.a() > 4) {
                            int D8 = c1521p.D();
                            this.f5253i = g() + this.f5253i;
                            ((I) this.f5249e).d(c1521p, D8, 0);
                            this.f5253i += D8;
                        }
                        this.f5250f = 0;
                    } else {
                        if (i11 != 28) {
                            throw C1342E.b(String.format("RTP H264 packetization mode [%d] not supported.", Integer.valueOf(i11)), null);
                        }
                        byte[] bArr = c1521p.f17717a;
                        byte b9 = bArr[0];
                        byte b10 = bArr[1];
                        int i12 = (b9 & 224) | (b10 & 31);
                        boolean z9 = (b10 & 128) > 0;
                        boolean z10 = (b10 & 64) > 0;
                        C1521p c1521p2 = (C1521p) obj;
                        if (z9) {
                            this.f5253i = g() + this.f5253i;
                            byte[] bArr2 = c1521p.f17717a;
                            i10 = 1;
                            bArr2[1] = (byte) i12;
                            c1521p2.getClass();
                            c1521p2.H(bArr2, bArr2.length);
                            c1521p2.J(1);
                        } else {
                            i10 = 1;
                            int a4 = C0198i.a(this.f5252h);
                            if (i9 != a4) {
                                String str = AbstractC1527v.f17731a;
                                Locale locale = Locale.US;
                                AbstractC1506a.A("RtpH264Reader", AbstractC1330t.b("Received RTP packet with unexpected sequence number. Expected: ", a4, "; received: ", i9, ". Dropping packet."));
                            } else {
                                byte[] bArr3 = c1521p.f17717a;
                                c1521p2.getClass();
                                c1521p2.H(bArr3, bArr3.length);
                                c1521p2.J(2);
                            }
                        }
                        int a6 = c1521p2.a();
                        ((I) this.f5249e).d(c1521p2, a6, 0);
                        this.f5253i += a6;
                        if (z10) {
                            this.f5250f = (i12 & 31) == 5 ? i10 : 0;
                        }
                    }
                    if (z8) {
                        if (this.f5251g == -9223372036854775807L) {
                            this.f5251g = j9;
                        }
                        ((I) this.f5249e).b(E2.e.L(this.f5254j, j9, this.f5251g, 90000), this.f5250f, this.f5253i, 0, null);
                        this.f5253i = 0;
                    }
                    this.f5252h = i9;
                    return;
                } catch (IndexOutOfBoundsException e9) {
                    throw C1342E.b(null, e9);
                }
            default:
                byte[] bArr4 = c1521p.f17717a;
                if (bArr4.length == 0) {
                    throw C1342E.b("Empty RTP data packet.", null);
                }
                int i13 = (bArr4[0] >> 1) & 63;
                AbstractC1506a.j((I) this.f5249e);
                if (i13 >= 0 && i13 < 48) {
                    int a9 = c1521p.a();
                    this.f5253i = h() + this.f5253i;
                    ((I) this.f5249e).d(c1521p, a9, 0);
                    this.f5253i += a9;
                    int i14 = (c1521p.f17717a[0] >> 1) & 63;
                    this.f5250f = (i14 == 19 || i14 == 20) ? 1 : 0;
                } else if (i13 == 48) {
                    c1521p.J(2);
                    int i15 = 0;
                    while (c1521p.a() > 2) {
                        int D9 = c1521p.D();
                        int i16 = (c1521p.f17717a[c1521p.f17718b] & 126) >> 1;
                        if (c1521p.a() < D9) {
                            throw C1342E.b("Malformed Aggregation Packet. NAL unit size exceeds packet size.", null);
                        }
                        this.f5253i = h() + this.f5253i;
                        ((I) this.f5249e).d(c1521p, D9, 0);
                        this.f5253i += D9;
                        this.f5250f |= (i16 == 19 || i16 == 20) ? 1 : 0;
                        i15++;
                    }
                    if (c1521p.a() > 0) {
                        throw C1342E.b("Malformed Aggregation Packet. Packet size exceeds NAL unit size.", null);
                    }
                    if (i15 < 2) {
                        throw C1342E.b("Aggregation Packet must contain at least 2 NAL units.", null);
                    }
                } else {
                    if (i13 != 49) {
                        throw C1342E.b(String.format("RTP H265 payload type [%d] not supported.", Integer.valueOf(i13)), null);
                    }
                    byte[] bArr5 = c1521p.f17717a;
                    if (bArr5.length < 3) {
                        throw C1342E.b("Malformed FU header.", null);
                    }
                    int i17 = bArr5[1] & 7;
                    byte b11 = bArr5[2];
                    int i18 = b11 & 63;
                    boolean z11 = (b11 & 128) > 0;
                    boolean z12 = (b11 & 64) > 0;
                    C1521p c1521p3 = (C1521p) obj;
                    if (z11) {
                        this.f5253i = h() + this.f5253i;
                        byte[] bArr6 = c1521p.f17717a;
                        bArr6[1] = (byte) ((i18 << 1) & 127);
                        bArr6[2] = (byte) i17;
                        c1521p3.getClass();
                        c1521p3.H(bArr6, bArr6.length);
                        c1521p3.J(1);
                    } else {
                        int i19 = (this.f5252h + 1) % 65535;
                        if (i9 != i19) {
                            String str2 = AbstractC1527v.f17731a;
                            Locale locale2 = Locale.US;
                            AbstractC1506a.A("RtpH265Reader", AbstractC1330t.b("Received RTP packet with unexpected sequence number. Expected: ", i19, "; received: ", i9, ". Dropping packet."));
                        } else {
                            c1521p3.getClass();
                            c1521p3.H(bArr5, bArr5.length);
                            c1521p3.J(3);
                        }
                    }
                    int a10 = c1521p3.a();
                    ((I) this.f5249e).d(c1521p3, a10, 0);
                    this.f5253i += a10;
                    if (z12) {
                        this.f5250f = (i18 == 19 || i18 == 20) ? 1 : 0;
                    }
                }
                if (z8) {
                    if (this.f5251g == -9223372036854775807L) {
                        this.f5251g = j9;
                    }
                    ((I) this.f5249e).b(E2.e.L(this.f5254j, j9, this.f5251g, 90000), this.f5250f, this.f5253i, 0, null);
                    this.f5253i = 0;
                }
                this.f5252h = i9;
                return;
        }
    }

    @Override // P0.i
    public void d(s sVar, int i9) {
        switch (this.f5245a) {
            case 0:
                I w9 = sVar.w(i9, 2);
                this.f5249e = w9;
                String str = AbstractC1527v.f17731a;
                w9.c(((l) this.f5248d).f4885c);
                break;
            default:
                I w10 = sVar.w(i9, 2);
                this.f5249e = w10;
                w10.c(((l) this.f5248d).f4885c);
                break;
        }
    }

    public int g() {
        C1521p c1521p = (C1521p) this.f5247c;
        c1521p.J(0);
        int a2 = c1521p.a();
        I i9 = (I) this.f5249e;
        i9.getClass();
        i9.d(c1521p, a2, 0);
        return a2;
    }

    public int h() {
        C1521p c1521p = (C1521p) this.f5247c;
        c1521p.J(0);
        int a2 = c1521p.a();
        I i9 = (I) this.f5249e;
        i9.getClass();
        i9.d(c1521p, a2, 0);
        return a2;
    }

    public e(l lVar, int i9) {
        this.f5245a = i9;
        switch (i9) {
            case 1:
                this.f5246b = new C1521p();
                this.f5247c = new C1521p(o.f17962a);
                this.f5248d = lVar;
                this.f5251g = -9223372036854775807L;
                this.f5252h = -1;
                break;
            default:
                this.f5247c = new C1521p(o.f17962a);
                this.f5248d = lVar;
                this.f5246b = new C1521p();
                this.f5251g = -9223372036854775807L;
                this.f5252h = -1;
                break;
        }
    }

    private final void e(long j9) {
    }

    private final void f(long j9) {
    }
}
