package c1;

import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import u7.AbstractC1330t;
import v0.AbstractC1341D;
import v0.C1371n;
import v0.C1372o;
import x4.AbstractC1444E;
import x4.AbstractC1451L;
import x4.AbstractC1484t;
import x4.C1448I;
import x4.i0;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import y0.C1521p;

/* loaded from: classes.dex */
public final class f implements InterfaceC0518a {

    /* renamed from: a, reason: collision with root package name */
    public final i0 f9744a;

    /* renamed from: b, reason: collision with root package name */
    public final int f9745b;

    public f(int i9, i0 i0Var) {
        this.f9745b = i9;
        this.f9744a = i0Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:18:0x01bb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0199  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static f b(int i9, C1521p c1521p) {
        int i10;
        InterfaceC0518a gVar;
        String str;
        int i11 = 1;
        int i12 = 4;
        AbstractC1484t.d(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i13 = c1521p.f17719c;
        int i14 = -2;
        int i15 = 0;
        while (c1521p.a() > 8) {
            int m = c1521p.m();
            int m2 = c1521p.f17718b + c1521p.m();
            c1521p.I(m2);
            if (m == 1414744396) {
                gVar = b(c1521p.m(), c1521p);
            } else {
                d dVar = null;
                switch (m) {
                    case 1718776947:
                        if (i14 != 2) {
                            if (i14 != i11) {
                                i10 = i11;
                                AbstractC1506a.A("StreamFormatChunk", "Ignoring strf box for unsupported track type: " + AbstractC1527v.D(i14));
                                gVar = dVar;
                                break;
                            } else {
                                int q4 = c1521p.q();
                                String str2 = q4 != i11 ? q4 != 85 ? q4 != 255 ? q4 != 8192 ? q4 != 8193 ? null : "audio/vnd.dts" : "audio/ac3" : "audio/mp4a-latm" : "audio/mpeg" : "audio/raw";
                                if (str2 != null) {
                                    int q5 = c1521p.q();
                                    int m8 = c1521p.m();
                                    c1521p.K(6);
                                    int q9 = c1521p.q();
                                    String str3 = AbstractC1527v.f17731a;
                                    int A8 = AbstractC1527v.A(q9, ByteOrder.LITTLE_ENDIAN);
                                    int q10 = c1521p.a() > 0 ? c1521p.q() : 0;
                                    i10 = i11;
                                    C1371n c1371n = new C1371n();
                                    c1371n.m = AbstractC1341D.n(str2);
                                    c1371n.f16910E = q5;
                                    c1371n.f16911F = m8;
                                    if (str2.equals("audio/raw") && A8 != 0) {
                                        c1371n.f16912G = A8;
                                    }
                                    if (str2.equals("audio/mp4a-latm") && q10 > 0) {
                                        byte[] bArr = new byte[q10];
                                        c1521p.i(bArr, 0, q10);
                                        c1371n.f16933p = AbstractC1451L.H(bArr);
                                    }
                                    gVar = new g(new C1372o(c1371n));
                                    break;
                                } else {
                                    AbstractC1330t.i("Ignoring track with unsupported format tag ", q4, "StreamFormatChunk");
                                }
                            }
                        } else {
                            c1521p.K(i12);
                            int m9 = c1521p.m();
                            int m10 = c1521p.m();
                            c1521p.K(i12);
                            int m11 = c1521p.m();
                            switch (m11) {
                                case 808802372:
                                case 877677894:
                                case 1145656883:
                                case 1145656920:
                                case 1482049860:
                                case 1684633208:
                                case 2021026148:
                                    str = "video/mp4v-es";
                                    break;
                                case 826496577:
                                case 828601953:
                                case 875967048:
                                    str = "video/avc";
                                    break;
                                case 842289229:
                                    str = "video/mp42";
                                    break;
                                case 859066445:
                                    str = "video/mp43";
                                    break;
                                case 1196444237:
                                case 1735420525:
                                    str = "video/mjpeg";
                                    break;
                                default:
                                    str = null;
                                    break;
                            }
                            if (str != null) {
                                C1371n c1371n2 = new C1371n();
                                c1371n2.f16937t = m9;
                                c1371n2.f16938u = m10;
                                c1371n2.m = AbstractC1341D.n(str);
                                gVar = new g(new C1372o(c1371n2));
                                break;
                            } else {
                                AbstractC1330t.i("Ignoring track with unsupported compression ", m11, "StreamFormatChunk");
                            }
                        }
                        i10 = i11;
                        gVar = dVar;
                    case 1751742049:
                        int m12 = c1521p.m();
                        c1521p.K(8);
                        int m13 = c1521p.m();
                        int m14 = c1521p.m();
                        c1521p.K(i12);
                        c1521p.m();
                        c1521p.K(12);
                        i10 = i11;
                        gVar = new c(m12, m13, m14);
                        break;
                    case 1752331379:
                        int m15 = c1521p.m();
                        c1521p.K(12);
                        c1521p.m();
                        int m16 = c1521p.m();
                        int m17 = c1521p.m();
                        c1521p.K(i12);
                        int m18 = c1521p.m();
                        int m19 = c1521p.m();
                        c1521p.K(i12);
                        dVar = new d(m15, m16, m17, m18, m19, c1521p.m());
                        i10 = i11;
                        gVar = dVar;
                        break;
                    case 1852994675:
                        gVar = new h(c1521p.v(c1521p.a(), StandardCharsets.UTF_8));
                        break;
                    default:
                        i10 = i11;
                        gVar = dVar;
                        break;
                }
                if (gVar != null) {
                    if (gVar.getType() == 1752331379) {
                        i14 = ((d) gVar).a();
                    }
                    int i16 = i15 + 1;
                    int e9 = AbstractC1444E.e(objArr.length, i16);
                    if (e9 > objArr.length) {
                        objArr = Arrays.copyOf(objArr, e9);
                    }
                    objArr[i15] = gVar;
                    i15 = i16;
                }
                c1521p.J(m2);
                c1521p.I(i13);
                i11 = i10;
                i12 = 4;
            }
            i10 = i11;
            if (gVar != null) {
            }
            c1521p.J(m2);
            c1521p.I(i13);
            i11 = i10;
            i12 = 4;
        }
        return new f(i9, AbstractC1451L.B(i15, objArr));
    }

    public final InterfaceC0518a a(Class cls) {
        C1448I listIterator = this.f9744a.listIterator(0);
        while (listIterator.hasNext()) {
            InterfaceC0518a interfaceC0518a = (InterfaceC0518a) listIterator.next();
            if (interfaceC0518a.getClass() == cls) {
                return interfaceC0518a;
            }
        }
        return null;
    }

    @Override // c1.InterfaceC0518a
    public final int getType() {
        return this.f9745b;
    }
}
