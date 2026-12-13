package u1;

import E0.C0040e;
import N1.g0;
import O6.G;
import S0.d0;
import a1.AbstractC0350b;
import a1.C0349a;
import a1.C0352d;
import a1.C0353e;
import a1.K;
import a1.y;
import a1.z;
import android.util.Pair;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import l0.C0938V;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.pipes.PipesConfigBase;
import org.apache.tika.pipes.pipesiterator.PipesIterator;
import org.apache.tika.utils.StringUtils;
import p1.C1058d;
import u7.AbstractC1330t;
import v0.AbstractC1341D;
import v0.C1340C;
import v0.C1342E;
import v0.C1364g;
import v0.C1369l;
import v0.C1371n;
import v0.C1372o;
import v0.InterfaceC1339B;
import x4.AbstractC1451L;
import x4.C1447H;
import x4.i0;
import y0.AbstractC1506a;
import y0.AbstractC1508c;
import y0.AbstractC1527v;
import y0.C1521p;
import z0.C1550a;

/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f16338a;

    static {
        String str = AbstractC1527v.f17731a;
        f16338a = "OpusHead".getBytes(StandardCharsets.UTF_8);
    }

    public static void a(C1521p c1521p) {
        int i9 = c1521p.f17718b;
        c1521p.K(4);
        if (c1521p.k() != 1751411826) {
            i9 += 4;
        }
        c1521p.J(i9);
    }

    /* JADX WARN: Code restructure failed: missing block: B:269:0x05c4, code lost:
    
        if (r15 == 2) goto L274;
     */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0711  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0752  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0809  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x085c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:223:0x07bf  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x0a41 A[LOOP:15: B:410:0x0a41->B:418:?, LOOP_START] */
    /* JADX WARN: Removed duplicated region for block: B:419:0x0a7c  */
    /* JADX WARN: Removed duplicated region for block: B:420:? A[LOOP:14: B:405:0x0a2a->B:420:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:421:? A[LOOP:13: B:402:0x0a22->B:421:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:422:? A[LOOP:12: B:398:0x0a08->B:422:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(C1521p c1521p, int i9, int i10, int i11, int i12, String str, boolean z8, C1369l c1369l, l4.m mVar, int i13) {
        int i14;
        int D8;
        int y8;
        int k2;
        int i15;
        int i16;
        C1369l c1369l2;
        String str2;
        int i17;
        String str3;
        int i18;
        int i19;
        int i20;
        int i21;
        String str4;
        int i22;
        d0 d0Var;
        int i23;
        int i24;
        String str5;
        int i25;
        int i26;
        char c3;
        int i27;
        int i28;
        int i29;
        int i30;
        C1521p c1521p2;
        String v9;
        char c9;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        boolean h9;
        int i38;
        int i39;
        int i40;
        boolean z9;
        int i41;
        int i42;
        int i43;
        boolean h10;
        int i44;
        int i45;
        boolean z10;
        String str6;
        C1521p c1521p3 = c1521p;
        int i46 = i9;
        int i47 = i11;
        c1521p3.J(i10 + 16);
        if (z8) {
            int D9 = c1521p3.D();
            c1521p3.K(6);
            i14 = D9;
        } else {
            c1521p3.K(8);
            i14 = 0;
        }
        if (i14 == 0 || i14 == 1) {
            D8 = c1521p3.D();
            c1521p3.K(6);
            y8 = c1521p3.y();
            c1521p3.J(c1521p3.f17718b - 4);
            k2 = c1521p3.k();
            if (i14 == 1) {
                c1521p3.K(16);
            }
            i15 = -1;
        } else {
            if (i14 != 2) {
                return;
            }
            c1521p3.K(16);
            int round = (int) Math.round(Double.longBitsToDouble(c1521p3.r()));
            int B8 = c1521p3.B();
            c1521p3.K(4);
            int B9 = c1521p3.B();
            int B10 = c1521p3.B();
            boolean z11 = (B10 & 1) != 0;
            boolean z12 = (B10 & 2) != 0;
            if (z11) {
                if (B9 == 32) {
                    i15 = 4;
                    c1521p3.K(8);
                    y8 = round;
                    D8 = B8;
                    k2 = 0;
                }
                i15 = -1;
                c1521p3.K(8);
                y8 = round;
                D8 = B8;
                k2 = 0;
            } else {
                if (B9 == 8) {
                    i15 = 3;
                } else if (B9 == 16) {
                    i15 = z12 ? 268435456 : 2;
                } else if (B9 == 24) {
                    i15 = z12 ? 1342177280 : 21;
                } else {
                    if (B9 == 32) {
                        i15 = z12 ? 1610612736 : 22;
                    }
                    i15 = -1;
                }
                c1521p3.K(8);
                y8 = round;
                D8 = B8;
                k2 = 0;
            }
        }
        int i48 = 8;
        if (i46 == 1767992678) {
            D8 = -1;
            y8 = -1;
        } else {
            if (i46 != 1935764850) {
                i16 = i46 == 1935767394 ? 16000 : 8000;
            }
            y8 = i16;
            D8 = 1;
        }
        int i49 = c1521p3.f17718b;
        if (i46 == 1701733217) {
            Pair h11 = h(c1521p3, i10, i47);
            if (h11 != null) {
                i46 = ((Integer) h11.first).intValue();
                c1369l2 = c1369l == null ? null : c1369l.a(((q) h11.second).f16456b);
                ((q[]) mVar.f14073c)[i13] = (q) h11.second;
            } else {
                c1369l2 = c1369l;
            }
            c1521p3.J(i49);
        } else {
            c1369l2 = c1369l;
        }
        String str7 = "audio/mhm1";
        if (i46 == 1633889587) {
            i17 = i15;
            str2 = "audio/ac3";
        } else if (i46 == 1700998451) {
            i17 = i15;
            str2 = "audio/eac3";
        } else if (i46 == 1633889588) {
            i17 = i15;
            str2 = "audio/ac4";
        } else {
            if (i46 == 1685353315) {
                str2 = "audio/vnd.dts";
            } else if (i46 == 1685353320 || i46 == 1685353324) {
                str2 = "audio/vnd.dts.hd";
            } else if (i46 == 1685353317) {
                str2 = "audio/vnd.dts.hd;profile=lbr";
            } else if (i46 == 1685353336) {
                str2 = "audio/vnd.dts.uhd;profile=p2";
            } else if (i46 == 1935764850) {
                str2 = "audio/3gpp";
            } else if (i46 == 1935767394) {
                str2 = "audio/amr-wb";
            } else {
                if (i46 != 1936684916) {
                    if (i46 != 1953984371) {
                        if (i46 == 1819304813) {
                            i17 = i15 != -1 ? i15 : 268435456;
                        } else if (i46 == 778924082 || i46 == 778924083) {
                            str2 = "audio/mpeg";
                        } else if (i46 == 1835557169) {
                            str2 = "audio/mha1";
                        } else if (i46 == 1835560241) {
                            i17 = i15;
                            str2 = "audio/mhm1";
                        } else if (i46 == 1634492771) {
                            str2 = "audio/alac";
                        } else if (i46 == 1634492791) {
                            str2 = "audio/g711-alaw";
                        } else if (i46 == 1970037111) {
                            str2 = "audio/g711-mlaw";
                        } else if (i46 == 1332770163) {
                            str2 = "audio/opus";
                        } else if (i46 == 1716281667) {
                            str2 = "audio/flac";
                        } else if (i46 == 1835823201) {
                            str2 = "audio/true-hd";
                        } else if (i46 == 1767992678) {
                            str2 = "audio/iamf";
                        } else {
                            i17 = i15;
                            str2 = null;
                        }
                    }
                    str2 = "audio/raw";
                }
                str2 = "audio/raw";
                i17 = 2;
            }
            i17 = i15;
        }
        d0 d0Var2 = null;
        String str8 = null;
        List list = null;
        G g2 = null;
        while (true) {
            int i50 = i17;
            if (i49 - i10 >= i47) {
                String str9 = str2;
                int i51 = D8;
                int i52 = y8;
                String str10 = str8;
                List list2 = list;
                if (((C1372o) mVar.f14074d) != null || str9 == null) {
                    return;
                }
                C1371n c1371n = new C1371n();
                c1371n.f16920a = Integer.toString(i12);
                c1371n.m = AbstractC1341D.n(str9);
                c1371n.f16929j = str10;
                c1371n.f16910E = i51;
                c1371n.f16911F = i52;
                c1371n.f16912G = i50;
                c1371n.f16933p = list2;
                c1371n.f16934q = c1369l2;
                c1371n.f16923d = str;
                if (d0Var2 != null) {
                    d0 d0Var3 = d0Var2;
                    c1371n.f16927h = D3.c.U(d0Var3.f6036a);
                    c1371n.f16928i = D3.c.U(d0Var3.f6037b);
                } else {
                    G g9 = g2;
                    if (g9 != null) {
                        c1371n.f16927h = D3.c.U(g9.f5050a);
                        c1371n.f16928i = D3.c.U(g9.f5051b);
                    }
                }
                mVar.f14074d = new C1372o(c1371n);
                return;
            }
            c1521p3.J(i49);
            int k8 = c1521p3.k();
            i17 = i50;
            AbstractC0350b.e("childAtomSize must be positive", k8 > 0);
            int k9 = c1521p3.k();
            String str11 = str8;
            if (k9 == 1835557187) {
                c1521p3.J(i49 + 8);
                c1521p3.K(1);
                int x8 = c1521p3.x();
                c1521p3.K(1);
                String format = Objects.equals(str2, str7) ? String.format("mhm1.%02X", Integer.valueOf(x8)) : String.format("mha1.%02X", Integer.valueOf(x8));
                int D10 = c1521p3.D();
                byte[] bArr = new byte[D10];
                String str12 = str2;
                c1521p3.i(bArr, 0, D10);
                list = list == null ? AbstractC1451L.H(bArr) : AbstractC1451L.I(bArr, (byte[]) list.get(0));
                str4 = str12;
                i23 = D8;
                i24 = y8;
                i19 = i49;
                str11 = format;
                str3 = str7;
                i18 = i46;
                i20 = k8;
            } else {
                String str13 = str2;
                if (k9 == 1835557200) {
                    c1521p3.J(i49 + 8);
                    int x9 = c1521p3.x();
                    if (x9 > 0) {
                        byte[] bArr2 = new byte[x9];
                        c1521p3.i(bArr2, 0, x9);
                        list = list == null ? AbstractC1451L.H(bArr2) : AbstractC1451L.I((byte[]) list.get(0), bArr2);
                    }
                    str4 = str13;
                    i20 = k8;
                    i23 = D8;
                    i24 = y8;
                    i19 = i49;
                    str3 = str7;
                    d0Var = d0Var2;
                } else {
                    if (k9 == 1702061171 || (z8 && k9 == 2002876005)) {
                        int i53 = k8;
                        int i54 = D8;
                        int i55 = i49;
                        List list3 = list;
                        str3 = str7;
                        i18 = i46;
                        int i56 = y8;
                        if (k9 == 1702061171) {
                            i20 = i53;
                            i21 = i55;
                            i19 = i21;
                        } else {
                            int i57 = c1521p3.f17718b;
                            i19 = i55;
                            AbstractC0350b.e(null, i57 >= i19);
                            while (true) {
                                i20 = i53;
                                if (i57 - i19 < i20) {
                                    c1521p3.J(i57);
                                    int k10 = c1521p3.k();
                                    AbstractC0350b.e("childAtomSize must be positive", k10 > 0);
                                    if (c1521p3.k() == 1702061171) {
                                        i21 = i57;
                                    } else {
                                        i57 += k10;
                                        i53 = i20;
                                    }
                                } else {
                                    i21 = -1;
                                }
                            }
                        }
                        if (i21 != -1) {
                            d0 c10 = c(i21, c1521p3);
                            str4 = (String) c10.f6038c;
                            byte[] bArr3 = (byte[]) c10.f6039d;
                            if (bArr3 != null) {
                                if ("audio/vorbis".equals(str4)) {
                                    C1521p c1521p4 = new C1521p(bArr3);
                                    c1521p4.K(1);
                                    int i58 = 0;
                                    while (true) {
                                        if (c1521p4.a() > 0) {
                                            i25 = 255;
                                            if (c1521p4.h() == 255) {
                                                i58 += 255;
                                                c1521p4.K(1);
                                            }
                                        } else {
                                            i25 = 255;
                                        }
                                    }
                                    int x10 = c1521p4.x() + i58;
                                    int i59 = 0;
                                    while (true) {
                                        d0Var2 = c10;
                                        if (c1521p4.a() > 0 && c1521p4.h() == i25) {
                                            i59 += i25;
                                            c1521p4.K(1);
                                            c10 = d0Var2;
                                        }
                                    }
                                    int x11 = c1521p4.x() + i59;
                                    byte[] bArr4 = new byte[x10];
                                    int i60 = c1521p4.f17718b;
                                    System.arraycopy(bArr3, i60, bArr4, 0, x10);
                                    int i61 = i60 + x10 + x11;
                                    int length = bArr3.length - i61;
                                    byte[] bArr5 = new byte[length];
                                    System.arraycopy(bArr3, i61, bArr5, 0, length);
                                    list = AbstractC1451L.I(bArr4, bArr5);
                                    i22 = i54;
                                } else {
                                    d0Var2 = c10;
                                    if ("audio/mp4a-latm".equals(str4)) {
                                        C0349a r9 = AbstractC0350b.r(new K(bArr3, bArr3.length), false);
                                        i56 = r9.f8284b;
                                        i54 = r9.f8285c;
                                        str5 = r9.f8283a;
                                    } else {
                                        str5 = str11;
                                    }
                                    list = AbstractC1451L.H(bArr3);
                                    str11 = str5;
                                    i22 = i54;
                                }
                                d0Var = d0Var2;
                                i23 = i22;
                                i24 = i56;
                            } else {
                                d0Var2 = c10;
                            }
                        } else {
                            str4 = str13;
                        }
                        i22 = i54;
                        list = list3;
                        d0Var = d0Var2;
                        i23 = i22;
                        i24 = i56;
                    } else if (k9 == 1651798644) {
                        c1521p3.J(i49 + 8);
                        c1521p3.K(4);
                        d0Var = d0Var2;
                        str4 = str13;
                        g2 = new G(c1521p3.z(), c1521p3.z());
                        i23 = D8;
                        i24 = y8;
                        i19 = i49;
                        str3 = str7;
                        list = list;
                        i20 = k8;
                    } else {
                        List list4 = list;
                        int[] iArr = AbstractC0350b.f8291f;
                        int[] iArr2 = AbstractC0350b.f8289d;
                        if (k9 == 1684103987) {
                            c1521p3.J(i49 + 8);
                            String num = Integer.toString(i12);
                            K k11 = new K();
                            k11.o(c1521p3);
                            int i62 = iArr2[k11.i(2)];
                            k11.t(i48);
                            int i63 = iArr[k11.i(3)];
                            if (k11.i(1) != 0) {
                                i63++;
                            }
                            int i64 = AbstractC0350b.f8292g[k11.i(5)] * PipesIterator.DEFAULT_QUEUE_SIZE;
                            k11.c();
                            c1521p3.J(k11.f());
                            C1371n c1371n2 = new C1371n();
                            c1371n2.f16920a = num;
                            c1371n2.m = AbstractC1341D.n("audio/ac3");
                            c1371n2.f16910E = i63;
                            c1371n2.f16911F = i62;
                            c1371n2.f16934q = c1369l2;
                            c1371n2.f16923d = str;
                            c1371n2.f16927h = i64;
                            c1371n2.f16928i = i64;
                            mVar.f14074d = new C1372o(c1371n2);
                            i27 = D8;
                            i28 = y8;
                            i26 = i49;
                            str3 = str7;
                        } else if (k9 == 1684366131) {
                            c1521p3.J(i49 + 8);
                            String num2 = Integer.toString(i12);
                            K k12 = new K();
                            k12.o(c1521p3);
                            int i65 = k12.i(13) * PipesIterator.DEFAULT_QUEUE_SIZE;
                            k12.t(3);
                            int i66 = iArr2[k12.i(2)];
                            k12.t(10);
                            int i67 = iArr[k12.i(3)];
                            if (k12.i(1) != 0) {
                                i67++;
                            }
                            k12.t(3);
                            int i68 = k12.i(4);
                            k12.t(1);
                            int i69 = i67;
                            if (i68 > 0) {
                                k12.t(6);
                                i67 = k12.i(1) != 0 ? i69 + 2 : i69;
                                k12.t(1);
                            }
                            str3 = str7;
                            if (k12.b() > 7) {
                                k12.t(7);
                                if (k12.i(1) != 0) {
                                    str6 = "audio/eac3-joc";
                                    k12.c();
                                    c1521p3.J(k12.f());
                                    C1371n c1371n3 = new C1371n();
                                    c1371n3.f16920a = num2;
                                    c1371n3.m = AbstractC1341D.n(str6);
                                    c1371n3.f16910E = i67;
                                    c1371n3.f16911F = i66;
                                    c1371n3.f16934q = c1369l2;
                                    c1371n3.f16923d = str;
                                    c1371n3.f16928i = i65;
                                    mVar.f14074d = new C1372o(c1371n3);
                                    i27 = D8;
                                    i28 = y8;
                                    i26 = i49;
                                }
                            }
                            str6 = "audio/eac3";
                            k12.c();
                            c1521p3.J(k12.f());
                            C1371n c1371n32 = new C1371n();
                            c1371n32.f16920a = num2;
                            c1371n32.m = AbstractC1341D.n(str6);
                            c1371n32.f16910E = i67;
                            c1371n32.f16911F = i66;
                            c1371n32.f16934q = c1369l2;
                            c1371n32.f16923d = str;
                            c1371n32.f16928i = i65;
                            mVar.f14074d = new C1372o(c1371n32);
                            i27 = D8;
                            i28 = y8;
                            i26 = i49;
                        } else {
                            str3 = str7;
                            if (k9 == 1684103988) {
                                c1521p3.J(i49 + 8);
                                String num3 = Integer.toString(i12);
                                K k13 = new K();
                                k13.o(c1521p3);
                                int b9 = k13.b();
                                int i70 = k13.i(3);
                                if (i70 > 1) {
                                    throw C1342E.c("Unsupported AC-4 DSI version: " + i70);
                                }
                                int i71 = k13.i(7);
                                int i72 = k13.h() ? 48000 : 44100;
                                k13.t(4);
                                int i73 = k13.i(9);
                                int i74 = 1;
                                if (i71 > 1) {
                                    if (i70 == 0) {
                                        throw C1342E.c("Invalid AC-4 DSI version: " + i70);
                                    }
                                    if (k13.h()) {
                                        k13.t(16);
                                        if (k13.h()) {
                                            k13.t(128);
                                        }
                                    }
                                    i74 = 1;
                                }
                                if (i70 == i74) {
                                    i31 = i71;
                                    if (k13.b() < 66) {
                                        throw C1342E.c("Invalid AC-4 DSI bitrate.");
                                    }
                                    k13.t(66);
                                    k13.c();
                                } else {
                                    i31 = i71;
                                }
                                C0352d c0352d = new C0352d();
                                c0352d.f8315a = true;
                                c0352d.f8316b = -1;
                                c0352d.f8317c = -1;
                                c0352d.f8318d = true;
                                i26 = i49;
                                c0352d.f8319e = 2;
                                c0352d.f8320f = 1;
                                c0352d.f8321g = 0;
                                int i75 = 0;
                                while (i75 < i73) {
                                    if (i70 == 0) {
                                        h9 = k13.h();
                                        i38 = k13.i(5);
                                        i39 = k13.i(5);
                                        i40 = 0;
                                        z9 = false;
                                        i34 = y8;
                                        i41 = 0;
                                    } else {
                                        int i76 = i73;
                                        int i77 = k13.i(8);
                                        i34 = y8;
                                        int i78 = k13.i(8);
                                        int i79 = i78 == 255 ? k13.i(16) + i78 : i78;
                                        if (i77 > 2) {
                                            k13.t(i79 * 8);
                                            i75++;
                                            i73 = i76;
                                            y8 = i34;
                                        } else {
                                            i40 = (b9 - k13.b()) / 8;
                                            int i80 = k13.i(5);
                                            z9 = i80 == 31;
                                            i39 = i77;
                                            i38 = i80;
                                            i41 = i79;
                                            h9 = false;
                                        }
                                    }
                                    c0352d.f8320f = i39;
                                    i33 = D8;
                                    if (h9 || z9 || i38 != 6) {
                                        i32 = i46;
                                        c0352d.f8321g = k13.i(3);
                                        if (k13.h()) {
                                            k13.t(5);
                                        }
                                        k13.t(2);
                                        if (i70 == 1 && (i39 == 1 || i39 == 2)) {
                                            k13.t(2);
                                        }
                                        k13.t(5);
                                        k13.t(10);
                                        if (i70 == 1) {
                                            if (i39 > 0) {
                                                c0352d.f8315a = k13.h();
                                            }
                                            if (c0352d.f8315a) {
                                                if (i39 != 1) {
                                                    i44 = 2;
                                                }
                                                int i81 = k13.i(5);
                                                if (i81 >= 0 && i81 <= 15) {
                                                    c0352d.f8316b = i81;
                                                }
                                                if (i81 < 11 || i81 > 14) {
                                                    i44 = 2;
                                                } else {
                                                    c0352d.f8318d = k13.h();
                                                    i44 = 2;
                                                    c0352d.f8319e = k13.i(2);
                                                }
                                                k13.t(24);
                                            } else {
                                                i44 = 2;
                                            }
                                            if (i39 == 1 || i39 == i44) {
                                                if (k13.h() && k13.h()) {
                                                    k13.t(i44);
                                                }
                                                if (k13.h()) {
                                                    k13.s();
                                                    int i82 = 8;
                                                    int i83 = k13.i(8);
                                                    i43 = i39;
                                                    int i84 = 0;
                                                    while (i84 < i83) {
                                                        k13.t(i82);
                                                        i84++;
                                                        i82 = 8;
                                                    }
                                                    i42 = 1;
                                                }
                                            }
                                            i43 = i39;
                                            i42 = 1;
                                        } else {
                                            i42 = 1;
                                            i43 = i39;
                                        }
                                        if (!h9 && !z9) {
                                            k13.s();
                                            if (i38 == 0 || i38 == i42 || i38 == 2) {
                                                if (i43 == 0) {
                                                    for (int i85 = 0; i85 < 2; i85 += i42) {
                                                        AbstractC0350b.s(k13, c0352d);
                                                    }
                                                } else {
                                                    for (int i86 = 0; i86 < 2; i86 += i42) {
                                                        AbstractC0350b.t(k13, c0352d);
                                                    }
                                                }
                                            } else if (i38 == 3 || i38 == 4) {
                                                if (i43 == 0) {
                                                    for (int i87 = 0; i87 < 3; i87 += i42) {
                                                        AbstractC0350b.s(k13, c0352d);
                                                    }
                                                } else {
                                                    for (int i88 = 0; i88 < 3; i88 += i42) {
                                                        AbstractC0350b.t(k13, c0352d);
                                                    }
                                                }
                                            } else if (i38 != 5) {
                                                int i89 = k13.i(7);
                                                for (int i90 = 0; i90 < i89; i90 += i42) {
                                                    k13.t(8);
                                                }
                                            } else if (i43 == 0) {
                                                AbstractC0350b.s(k13, c0352d);
                                            } else {
                                                int i91 = k13.i(3);
                                                for (int i92 = 0; i92 < i91 + 2; i92 += i42) {
                                                    AbstractC0350b.t(k13, c0352d);
                                                }
                                            }
                                        } else if (i43 == 0) {
                                            AbstractC0350b.s(k13, c0352d);
                                        } else {
                                            AbstractC0350b.t(k13, c0352d);
                                        }
                                        k13.s();
                                        h10 = k13.h();
                                    } else {
                                        i32 = i46;
                                        i43 = i39;
                                        h10 = true;
                                    }
                                    if (h10) {
                                        int i93 = k13.i(7);
                                        for (int i94 = 0; i94 < i93; i94++) {
                                            k13.t(15);
                                        }
                                    }
                                    if (i43 > 0) {
                                        if (k13.h()) {
                                            if (k13.b() < 66) {
                                                z10 = false;
                                            } else {
                                                k13.t(66);
                                                z10 = true;
                                            }
                                            if (!z10) {
                                                throw C1342E.c("Can't parse bitrate DSI.");
                                            }
                                        }
                                        if (k13.h()) {
                                            k13.c();
                                            k13.u(k13.i(16));
                                            int i95 = k13.i(5);
                                            for (int i96 = 0; i96 < i95; i96++) {
                                                k13.t(3);
                                                k13.t(8);
                                            }
                                            i45 = 1;
                                            k13.c();
                                            if (i70 == i45) {
                                                int b10 = ((b9 - k13.b()) / 8) - i40;
                                                if (i41 < b10) {
                                                    throw C1342E.c("pres_bytes is smaller than presentation bytes read.");
                                                }
                                                k13.u(i41 - b10);
                                            }
                                            if (c0352d.f8315a && c0352d.f8316b == -1) {
                                                throw C1342E.c("Can't determine channel mode of presentation " + i75);
                                            }
                                            if (c0352d.f8315a) {
                                                int i97 = c0352d.f8316b;
                                                boolean z13 = c0352d.f8318d;
                                                int i98 = c0352d.f8319e;
                                                switch (i97) {
                                                    case 0:
                                                        i36 = 11;
                                                        i37 = 1;
                                                        break;
                                                    case 1:
                                                        i36 = 11;
                                                        i37 = 2;
                                                        break;
                                                    case 2:
                                                        i36 = 11;
                                                        i37 = 3;
                                                        break;
                                                    case 3:
                                                        i36 = 11;
                                                        i37 = 5;
                                                        break;
                                                    case 4:
                                                        i36 = 11;
                                                        i37 = 6;
                                                        break;
                                                    case 5:
                                                    case 7:
                                                    case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                                                        i36 = 11;
                                                        i37 = 7;
                                                        break;
                                                    case 6:
                                                    case 8:
                                                    case 10:
                                                        i36 = 11;
                                                        i37 = 8;
                                                        break;
                                                    case ModuleDescriptor.MODULE_VERSION /* 11 */:
                                                        i36 = 11;
                                                        i37 = 11;
                                                        break;
                                                    case 12:
                                                        i36 = 11;
                                                        i37 = 12;
                                                        break;
                                                    case 13:
                                                        i36 = 11;
                                                        i37 = 13;
                                                        break;
                                                    case 14:
                                                        i36 = 11;
                                                        i37 = 14;
                                                        break;
                                                    case 15:
                                                        i36 = 11;
                                                        i37 = 24;
                                                        break;
                                                    default:
                                                        i36 = 11;
                                                        i37 = -1;
                                                        break;
                                                }
                                                if (i97 == i36 || i97 == 12 || i97 == 13 || i97 == 14) {
                                                    if (!z13) {
                                                        i37 -= 2;
                                                    }
                                                    if (i98 == 0) {
                                                        i37 -= 4;
                                                    } else if (i98 == 1) {
                                                        i37 -= 2;
                                                    }
                                                }
                                                i35 = i37;
                                            } else {
                                                int i99 = c0352d.f8317c;
                                                if (i99 > 0) {
                                                    i35 = i99 + 1;
                                                    if (c0352d.f8321g == 4 && i35 == 17) {
                                                        i35 = 21;
                                                    }
                                                } else {
                                                    int i100 = c0352d.f8321g;
                                                    if (i100 != 0) {
                                                        if (i100 == 1) {
                                                            i35 = 6;
                                                        } else if (i100 == 2) {
                                                            i35 = 8;
                                                        } else if (i100 == 3) {
                                                            i35 = 10;
                                                        } else if (i100 != 4) {
                                                            AbstractC1506a.A("Ac4Util", "AC-4 level " + c0352d.f8321g + " has not been defined.");
                                                        } else {
                                                            i35 = 12;
                                                        }
                                                    }
                                                    i35 = 2;
                                                }
                                            }
                                            if (i35 <= 0) {
                                                throw C1342E.c("Cannot determine channel count of presentation.");
                                            }
                                            Object[] objArr = {Integer.valueOf(i31), Integer.valueOf(c0352d.f8320f), Integer.valueOf(c0352d.f8321g)};
                                            String str14 = AbstractC1527v.f17731a;
                                            String format2 = String.format(Locale.US, "ac-4.%02d.%02d.%02d", objArr);
                                            C1371n c1371n4 = new C1371n();
                                            c1371n4.f16920a = num3;
                                            c1371n4.m = AbstractC1341D.n("audio/ac4");
                                            c1371n4.f16910E = i35;
                                            c1371n4.f16911F = i72;
                                            c1371n4.f16934q = c1369l2;
                                            c1371n4.f16923d = str;
                                            c1371n4.f16929j = format2;
                                            mVar.f14074d = new C1372o(c1371n4);
                                            i28 = i34;
                                            i27 = i33;
                                            i18 = i32;
                                            c3 = 6;
                                            i48 = 8;
                                        }
                                    }
                                    i45 = 1;
                                    k13.c();
                                    if (i70 == i45) {
                                    }
                                    if (c0352d.f8315a) {
                                        throw C1342E.c("Can't determine channel mode of presentation " + i75);
                                    }
                                    if (c0352d.f8315a) {
                                    }
                                    if (i35 <= 0) {
                                    }
                                }
                                i32 = i46;
                                i33 = D8;
                                i34 = y8;
                                if (c0352d.f8315a) {
                                }
                                if (i35 <= 0) {
                                }
                            } else {
                                int i101 = i46;
                                i23 = D8;
                                i24 = y8;
                                i26 = i49;
                                if (k9 == 1684892784) {
                                    if (k2 <= 0) {
                                        throw C1342E.a(null, "Invalid sample rate for Dolby TrueHD MLP stream: " + k2);
                                    }
                                    d0Var = d0Var2;
                                    str4 = str13;
                                    i24 = k2;
                                    list = list4;
                                    i20 = k8;
                                    i19 = i26;
                                    i18 = i101;
                                    i48 = 8;
                                    i23 = 2;
                                } else if (k9 == 1684305011 || k9 == 1969517683) {
                                    i18 = i101;
                                    c3 = 6;
                                    i48 = 8;
                                    C1371n c1371n5 = new C1371n();
                                    c1371n5.f16920a = Integer.toString(i12);
                                    c1371n5.m = AbstractC1341D.n(str13);
                                    i27 = i23;
                                    c1371n5.f16910E = i27;
                                    i28 = i24;
                                    c1371n5.f16911F = i28;
                                    c1371n5.f16934q = c1369l2;
                                    c1371n5.f16923d = str;
                                    mVar.f14074d = new C1372o(c1371n5);
                                } else if (k9 == 1682927731) {
                                    i48 = 8;
                                    int i102 = k8 - 8;
                                    byte[] bArr6 = f16338a;
                                    byte[] copyOf = Arrays.copyOf(bArr6, bArr6.length + i102);
                                    c1521p3.J(i26 + 8);
                                    c1521p3.i(copyOf, bArr6.length, i102);
                                    list = AbstractC0350b.c(copyOf);
                                    d0Var = d0Var2;
                                    str4 = str13;
                                    i20 = k8;
                                    i19 = i26;
                                    i18 = i101;
                                } else {
                                    i48 = 8;
                                    if (k9 == 1684425825) {
                                        byte[] bArr7 = new byte[k8 - 8];
                                        bArr7[0] = 102;
                                        bArr7[1] = 76;
                                        bArr7[2] = 97;
                                        bArr7[3] = 67;
                                        c1521p3.J(i26 + 12);
                                        c1521p3.i(bArr7, 4, k8 - 12);
                                        list = AbstractC1451L.H(bArr7);
                                        d0Var = d0Var2;
                                        str4 = str13;
                                        i20 = k8;
                                        i19 = i26;
                                        i18 = i101;
                                    } else if (k9 == 1634492771) {
                                        int i103 = k8 - 12;
                                        byte[] bArr8 = new byte[i103];
                                        c1521p3.J(i26 + 12);
                                        c1521p3.i(bArr8, 0, i103);
                                        byte[] bArr9 = AbstractC1508c.f17675a;
                                        C1521p c1521p5 = new C1521p(bArr8);
                                        c1521p5.J(9);
                                        int x12 = c1521p5.x();
                                        c1521p5.J(20);
                                        Pair create = Pair.create(Integer.valueOf(c1521p5.B()), Integer.valueOf(x12));
                                        int intValue = ((Integer) create.first).intValue();
                                        int intValue2 = ((Integer) create.second).intValue();
                                        list = AbstractC1451L.H(bArr8);
                                        str4 = str13;
                                        i23 = intValue2;
                                        i24 = intValue;
                                        i20 = k8;
                                        i19 = i26;
                                        i18 = i101;
                                    } else if (k9 == 1767990114) {
                                        c1521p3.J(i26 + 9);
                                        long j9 = 0;
                                        int i104 = 0;
                                        for (int i105 = 9; i104 < i105; i105 = 9) {
                                            if (c1521p3.f17718b == c1521p3.f17719c) {
                                                throw new IllegalStateException("Attempting to read a byte over the limit.");
                                            }
                                            long x13 = c1521p3.x();
                                            j9 |= (x13 & 127) << (i104 * 7);
                                            if ((x13 & 128) == 0) {
                                                int l = D3.c.l(j9);
                                                byte[] bArr10 = new byte[l];
                                                c1521p3.i(bArr10, 0, l);
                                                byte[] bArr11 = AbstractC1508c.f17675a;
                                                c1521p2 = new C1521p(bArr10);
                                                while ((c1521p2.x() & 128) != 0) {
                                                }
                                                c1521p2.K(4);
                                                int x14 = c1521p2.x();
                                                int x15 = c1521p2.x();
                                                c1521p2.K(1);
                                                while ((c1521p2.x() & 128) != 0) {
                                                }
                                                while ((c1521p2.x() & 128) != 0) {
                                                }
                                                v9 = c1521p2.v(4, StandardCharsets.UTF_8);
                                                if (v9.equals("mp4a")) {
                                                    c9 = 6;
                                                } else {
                                                    while ((c1521p2.x() & 128) != 0) {
                                                    }
                                                    c1521p2.K(2);
                                                    K k14 = new K();
                                                    k14.o(c1521p2);
                                                    int i106 = k14.i(5);
                                                    c9 = 6;
                                                    if (i106 == 31) {
                                                        i106 = k14.i(6) + 32;
                                                    }
                                                    v9 = v9 + ".40." + i106;
                                                }
                                                Object[] objArr2 = {Integer.valueOf(x14), Integer.valueOf(x15), v9};
                                                String str15 = AbstractC1527v.f17731a;
                                                str11 = String.format(Locale.US, "iamf.%03X.%03X.%s", objArr2);
                                                list = AbstractC1451L.H(bArr10);
                                                i20 = k8;
                                                i19 = i26;
                                                i18 = i101;
                                                d0Var = d0Var2;
                                                str4 = str13;
                                            } else {
                                                i104++;
                                            }
                                        }
                                        int l8 = D3.c.l(j9);
                                        byte[] bArr102 = new byte[l8];
                                        c1521p3.i(bArr102, 0, l8);
                                        byte[] bArr112 = AbstractC1508c.f17675a;
                                        c1521p2 = new C1521p(bArr102);
                                        while ((c1521p2.x() & 128) != 0) {
                                        }
                                        c1521p2.K(4);
                                        int x142 = c1521p2.x();
                                        int x152 = c1521p2.x();
                                        c1521p2.K(1);
                                        while ((c1521p2.x() & 128) != 0) {
                                        }
                                        while ((c1521p2.x() & 128) != 0) {
                                        }
                                        v9 = c1521p2.v(4, StandardCharsets.UTF_8);
                                        if (v9.equals("mp4a")) {
                                        }
                                        Object[] objArr22 = {Integer.valueOf(x142), Integer.valueOf(x152), v9};
                                        String str152 = AbstractC1527v.f17731a;
                                        str11 = String.format(Locale.US, "iamf.%03X.%03X.%s", objArr22);
                                        list = AbstractC1451L.H(bArr102);
                                        i20 = k8;
                                        i19 = i26;
                                        i18 = i101;
                                        d0Var = d0Var2;
                                        str4 = str13;
                                    } else {
                                        c3 = 6;
                                        if (k9 == 1885564227) {
                                            c1521p3.J(i26 + 12);
                                            ByteOrder byteOrder = (c1521p3.x() & 1) != 0 ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN;
                                            int x16 = c1521p3.x();
                                            i18 = i101;
                                            if (i18 == 1768973165) {
                                                i29 = AbstractC1527v.A(x16, byteOrder);
                                                i30 = -1;
                                            } else {
                                                i29 = (i18 == 1718641517 && x16 == 32 && byteOrder.equals(ByteOrder.LITTLE_ENDIAN)) ? 4 : i17;
                                                i30 = -1;
                                            }
                                            d0Var = d0Var2;
                                            i17 = i29;
                                            if (i29 != i30) {
                                                str4 = "audio/raw";
                                                list = list4;
                                                i20 = k8;
                                                i19 = i26;
                                            } else {
                                                list = list4;
                                                i20 = k8;
                                                i19 = i26;
                                                str4 = str13;
                                            }
                                        } else {
                                            i18 = i101;
                                            i28 = i24;
                                            i27 = i23;
                                        }
                                    }
                                }
                            }
                            i23 = i27;
                            i24 = i28;
                            list = list4;
                            i20 = k8;
                            i19 = i26;
                            d0Var = d0Var2;
                            str4 = str13;
                        }
                        c3 = 6;
                        i48 = 8;
                        i18 = i46;
                        i23 = i27;
                        i24 = i28;
                        list = list4;
                        i20 = k8;
                        i19 = i26;
                        d0Var = d0Var2;
                        str4 = str13;
                    }
                    i49 = i19 + i20;
                    c1521p3 = c1521p;
                    i47 = i11;
                    d0Var2 = d0Var;
                    i46 = i18;
                    str2 = str4;
                    str8 = str11;
                    str7 = str3;
                    y8 = i24;
                    D8 = i23;
                }
                i18 = i46;
                i49 = i19 + i20;
                c1521p3 = c1521p;
                i47 = i11;
                d0Var2 = d0Var;
                i46 = i18;
                str2 = str4;
                str8 = str11;
                str7 = str3;
                y8 = i24;
                D8 = i23;
            }
            d0Var = d0Var2;
            i49 = i19 + i20;
            c1521p3 = c1521p;
            i47 = i11;
            d0Var2 = d0Var;
            i46 = i18;
            str2 = str4;
            str8 = str11;
            str7 = str3;
            y8 = i24;
            D8 = i23;
        }
    }

    public static d0 c(int i9, C1521p c1521p) {
        c1521p.J(i9 + 12);
        c1521p.K(1);
        d(c1521p);
        c1521p.K(2);
        int x8 = c1521p.x();
        if ((x8 & 128) != 0) {
            c1521p.K(2);
        }
        if ((x8 & 64) != 0) {
            c1521p.K(c1521p.x());
        }
        if ((x8 & 32) != 0) {
            c1521p.K(2);
        }
        c1521p.K(1);
        d(c1521p);
        String e9 = AbstractC1341D.e(c1521p.x());
        if ("audio/mpeg".equals(e9) || "audio/vnd.dts".equals(e9) || "audio/vnd.dts.hd".equals(e9)) {
            return new d0(e9, null, -1L, -1L);
        }
        c1521p.K(4);
        long z8 = c1521p.z();
        long z9 = c1521p.z();
        c1521p.K(1);
        int d4 = d(c1521p);
        long j9 = z9;
        byte[] bArr = new byte[d4];
        c1521p.i(bArr, 0, d4);
        if (j9 <= 0) {
            j9 = -1;
        }
        return new d0(e9, bArr, j9, z8 > 0 ? z8 : -1L);
    }

    public static int d(C1521p c1521p) {
        int x8 = c1521p.x();
        int i9 = x8 & 127;
        while ((x8 & 128) == 128) {
            x8 = c1521p.x();
            i9 = (i9 << 7) | (x8 & 127);
        }
        return i9;
    }

    public static int e(int i9) {
        return (i9 >> 24) & 255;
    }

    public static C1340C f(z0.c cVar) {
        C1550a c1550a;
        z0.d B8 = cVar.B(1751411826);
        z0.d B9 = cVar.B(1801812339);
        z0.d B10 = cVar.B(1768715124);
        if (B8 != null && B9 != null && B10 != null) {
            C1521p c1521p = B8.f17908c;
            c1521p.J(16);
            if (c1521p.k() == 1835299937) {
                C1521p c1521p2 = B9.f17908c;
                c1521p2.J(12);
                int k2 = c1521p2.k();
                String[] strArr = new String[k2];
                for (int i9 = 0; i9 < k2; i9++) {
                    int k8 = c1521p2.k();
                    c1521p2.K(4);
                    strArr[i9] = c1521p2.v(k8 - 8, StandardCharsets.UTF_8);
                }
                C1521p c1521p3 = B10.f17908c;
                c1521p3.J(8);
                ArrayList arrayList = new ArrayList();
                while (c1521p3.a() > 8) {
                    int i10 = c1521p3.f17718b;
                    int k9 = c1521p3.k();
                    int k10 = c1521p3.k() - 1;
                    if (k10 < 0 || k10 >= k2) {
                        AbstractC1330t.i("Skipped metadata with unknown key index: ", k10, "BoxParsers");
                    } else {
                        String str = strArr[k10];
                        int i11 = i10 + k9;
                        while (true) {
                            int i12 = c1521p3.f17718b;
                            if (i12 >= i11) {
                                c1550a = null;
                                break;
                            }
                            int k11 = c1521p3.k();
                            if (c1521p3.k() == 1684108385) {
                                int k12 = c1521p3.k();
                                int k13 = c1521p3.k();
                                int i13 = k11 - 16;
                                byte[] bArr = new byte[i13];
                                c1521p3.i(bArr, 0, i13);
                                c1550a = new C1550a(str, bArr, k13, k12);
                                break;
                            }
                            c1521p3.J(i12 + k11);
                        }
                        if (c1550a != null) {
                            arrayList.add(c1550a);
                        }
                    }
                    c1521p3.J(i10 + k9);
                }
                if (!arrayList.isEmpty()) {
                    return new C1340C(arrayList);
                }
            }
        }
        return null;
    }

    public static z0.f g(C1521p c1521p) {
        long r9;
        long r10;
        c1521p.J(8);
        if (e(c1521p.k()) == 0) {
            r9 = c1521p.z();
            r10 = c1521p.z();
        } else {
            r9 = c1521p.r();
            r10 = c1521p.r();
        }
        return new z0.f(r9, r10, c1521p.z());
    }

    public static Pair h(C1521p c1521p, int i9, int i10) {
        Integer num;
        q qVar;
        Pair create;
        int i11;
        int i12;
        Integer num2;
        boolean z8;
        int i13 = c1521p.f17718b;
        while (i13 - i9 < i10) {
            c1521p.J(i13);
            int k2 = c1521p.k();
            AbstractC0350b.e("childAtomSize must be positive", k2 > 0);
            if (c1521p.k() == 1936289382) {
                int i14 = i13 + 8;
                int i15 = 0;
                int i16 = -1;
                Integer num3 = null;
                String str = null;
                while (i14 - i13 < k2) {
                    c1521p.J(i14);
                    int k8 = c1521p.k();
                    int k9 = c1521p.k();
                    if (k9 == 1718775137) {
                        num3 = Integer.valueOf(c1521p.k());
                    } else if (k9 == 1935894637) {
                        c1521p.K(4);
                        str = c1521p.v(4, StandardCharsets.UTF_8);
                    } else if (k9 == 1935894633) {
                        i16 = i14;
                        i15 = k8;
                    }
                    i14 += k8;
                }
                byte[] bArr = null;
                if ("cenc".equals(str) || "cbc1".equals(str) || "cens".equals(str) || "cbcs".equals(str)) {
                    AbstractC0350b.e("frma atom is mandatory", num3 != null);
                    AbstractC0350b.e("schi atom is mandatory", i16 != -1);
                    int i17 = i16 + 8;
                    while (true) {
                        if (i17 - i16 >= i15) {
                            num = num3;
                            qVar = null;
                            break;
                        }
                        c1521p.J(i17);
                        int k10 = c1521p.k();
                        if (c1521p.k() == 1952804451) {
                            int e9 = e(c1521p.k());
                            c1521p.K(1);
                            if (e9 == 0) {
                                c1521p.K(1);
                                i12 = 0;
                                i11 = 0;
                            } else {
                                int x8 = c1521p.x();
                                i11 = x8 & 15;
                                i12 = (x8 & 240) >> 4;
                            }
                            if (c1521p.x() == 1) {
                                num2 = num3;
                                z8 = true;
                            } else {
                                num2 = num3;
                                z8 = false;
                            }
                            int x9 = c1521p.x();
                            byte[] bArr2 = new byte[16];
                            c1521p.i(bArr2, 0, 16);
                            if (z8 && x9 == 0) {
                                int x10 = c1521p.x();
                                byte[] bArr3 = new byte[x10];
                                c1521p.i(bArr3, 0, x10);
                                bArr = bArr3;
                            }
                            num = num2;
                            qVar = new q(z8, str, x9, bArr2, i12, i11, bArr);
                        } else {
                            i17 += k10;
                        }
                    }
                    AbstractC0350b.e("tenc atom is mandatory", qVar != null);
                    String str2 = AbstractC1527v.f17731a;
                    create = Pair.create(num, qVar);
                } else {
                    create = null;
                }
                if (create != null) {
                    return create;
                }
            }
            i13 += k2;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x054e  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x055b  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0570  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x057f  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x058e  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x059b  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x05a6  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x05b7  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x059e  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0591  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x056a  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0550  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x0863  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x0885  */
    /* JADX WARN: Removed duplicated region for block: B:459:0x09b7  */
    /* JADX WARN: Removed duplicated region for block: B:462:0x09b9  */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Cloneable, u1.q[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static l4.m i(C1521p c1521p, g0 g0Var, String str, C1369l c1369l, boolean z8) {
        int i9;
        C1369l c1369l2;
        int i10;
        int i11;
        String str2;
        int i12;
        char c3;
        int i13;
        char c9;
        g0 g0Var2;
        l4.m mVar;
        int i14;
        int i15;
        int i16;
        l4.m mVar2;
        int i17;
        C0938V c0938v;
        String str3;
        int i18;
        byte[] bArr;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        C1364g c1364g;
        int i29;
        int i30;
        C1364g c1364g2;
        String str4;
        int i31;
        int i32;
        int i33;
        int i34;
        C1279b c1279b;
        char c10;
        boolean z9;
        int i35;
        boolean z10;
        int i36;
        int i37;
        boolean z11;
        C1369l c1369l3;
        C1369l a2;
        int i38;
        String str5;
        i0 i0Var;
        int i39;
        i0 i0Var2;
        long j9;
        C1521p c1521p2 = c1521p;
        g0 g0Var3 = g0Var;
        String str6 = str;
        int i40 = 0;
        c1521p2.J(12);
        int k2 = c1521p2.k();
        char c11 = 3;
        l4.m mVar3 = new l4.m();
        int i41 = 8;
        mVar3.f14073c = new q[k2];
        mVar3.f14072b = 0;
        int i42 = 0;
        while (i42 < k2) {
            int i43 = c1521p2.f17718b;
            int k8 = c1521p2.k();
            int i44 = 11;
            int i45 = 7;
            String str7 = "childAtomSize must be positive";
            AbstractC0350b.e("childAtomSize must be positive", k8 > 0 ? 1 : i40);
            int k9 = c1521p2.k();
            int i46 = 5;
            int i47 = 6;
            int i48 = g0Var3.f4576b;
            if (k9 == 1635148593 || k9 == 1635148595 || k9 == 1701733238 || k9 == 1831958048 || k9 == 1836070006 || k9 == 1752589105 || k9 == 1751479857 || k9 == 1932670515 || k9 == 1211250227 || k9 == 1748121139 || k9 == 1987063864 || k9 == 1987063865 || k9 == 1635135537 || k9 == 1685479798 || k9 == 1685479729 || k9 == 1685481573 || k9 == 1685481521 || k9 == 1634760241) {
                l4.m mVar4 = mVar3;
                int i49 = k9;
                int i50 = k8;
                c1521p2.J(i43 + 16);
                c1521p2.K(16);
                int D8 = c1521p2.D();
                int D9 = c1521p2.D();
                c1521p2.K(50);
                int i51 = c1521p2.f17718b;
                if (i49 == 1701733238) {
                    Pair h9 = h(c1521p2, i43, i50);
                    if (h9 != null) {
                        i49 = ((Integer) h9.first).intValue();
                        if (c1369l == null) {
                            i9 = i43;
                            a2 = null;
                        } else {
                            i9 = i43;
                            a2 = c1369l.a(((q) h9.second).f16456b);
                        }
                        c1369l3 = a2;
                        ((q[]) mVar4.f14073c)[i42] = (q) h9.second;
                    } else {
                        i9 = i43;
                        c1369l3 = c1369l;
                    }
                    c1521p2.J(i51);
                    c1369l2 = c1369l3;
                } else {
                    i9 = i43;
                    c1369l2 = c1369l;
                }
                C1369l c1369l4 = c1369l2;
                i10 = i42;
                i11 = k2;
                int i52 = i41;
                String str8 = i49 == 1831958048 ? "video/mpeg" : i49 == 1211250227 ? "video/3gpp" : null;
                float f9 = 1.0f;
                int i53 = i51;
                int i54 = -1;
                String str9 = null;
                int i55 = -1;
                C0938V c0938v2 = null;
                int i56 = -1;
                List list = null;
                boolean z12 = false;
                ByteBuffer byteBuffer = null;
                int i57 = -1;
                byte[] bArr2 = null;
                int i58 = -1;
                int i59 = -1;
                int i60 = -1;
                int i61 = -1;
                G g2 = null;
                d0 d0Var = null;
                int i62 = i52;
                while (true) {
                    if (i53 - i9 >= i50) {
                        str2 = str9;
                        break;
                    }
                    c1521p2.J(i53);
                    int i63 = c1521p2.f17718b;
                    int i64 = i53;
                    int k10 = c1521p2.k();
                    str2 = str9;
                    if (k10 == 0 && c1521p2.f17718b - i9 == i50) {
                        break;
                    }
                    AbstractC0350b.e(str7, k10 > 0);
                    int k11 = c1521p2.k();
                    int i65 = i50;
                    if (k11 == 1635148611) {
                        AbstractC0350b.e(null, str8 == null);
                        c1521p2.J(i63 + 8);
                        C0353e a4 = C0353e.a(c1521p2);
                        mVar4.f14071a = a4.f8323b;
                        float f10 = !z12 ? a4.f8332k : f9;
                        list = a4.f8322a;
                        str9 = a4.l;
                        int i66 = a4.f8331j;
                        int i67 = a4.f8328g;
                        int i68 = a4.f8329h;
                        int i69 = a4.f8330i;
                        int i70 = a4.f8326e;
                        mVar2 = mVar4;
                        i14 = a4.f8327f;
                        i60 = i66;
                        i54 = i69;
                        i15 = i68;
                        c0938v = c0938v2;
                        f9 = f10;
                        str3 = str7;
                        str8 = "video/avc";
                        i56 = i67;
                        i62 = i70;
                        i16 = i57;
                    } else {
                        if (k11 == 1752589123) {
                            AbstractC0350b.e(null, str8 == null);
                            c1521p2.J(i63 + 8);
                            z a6 = z.a(c1521p2, false, null);
                            mVar4.f14071a = a6.f8404b;
                            float f11 = !z12 ? a6.l : f9;
                            int i71 = a6.f8413k;
                            if (i71 != -1) {
                                i57 = i71;
                            }
                            list = a6.f8403a;
                            int i72 = a6.m;
                            int i73 = a6.f8405c;
                            String str10 = a6.f8414n;
                            int i74 = a6.f8406d;
                            int i75 = a6.f8407e;
                            int i76 = a6.f8410h;
                            int i77 = a6.f8411i;
                            int i78 = a6.f8412j;
                            int i79 = a6.f8408f;
                            int i80 = a6.f8409g;
                            i59 = i74;
                            i62 = i79;
                            mVar2 = mVar4;
                            c0938v = a6.f8415o;
                            i14 = i80;
                            i61 = i73;
                            str9 = str10;
                            i15 = i77;
                            str3 = str7;
                            str8 = "video/hevc";
                            i16 = i57;
                            i60 = i72;
                            i54 = i78;
                            i17 = i49;
                            i58 = i75;
                            f9 = f11;
                            i56 = i76;
                        } else if (k11 == 1818785347) {
                            AbstractC0350b.e("lhvC must follow hvcC atom", "video/hevc".equals(str8));
                            if (c0938v2 != null) {
                                c10 = 2;
                                if (((AbstractC1451L) c0938v2.f13832a).size() >= 2) {
                                    z9 = true;
                                    AbstractC0350b.e("must have at least two layers", z9);
                                    c1521p2.J(i63 + 8);
                                    c0938v2.getClass();
                                    z a9 = z.a(c1521p2, true, c0938v2);
                                    AbstractC0350b.e("nalUnitLengthFieldLength must be same for both hvcC and lhvC atoms", mVar4.f14071a != a9.f8404b);
                                    i35 = a9.f8410h;
                                    if (i35 == -1) {
                                        if (i56 == i35) {
                                            z11 = true;
                                            z10 = true;
                                        } else {
                                            z10 = true;
                                            z11 = false;
                                        }
                                        AbstractC0350b.e("colorSpace must be the same for both views", z11);
                                    } else {
                                        z10 = true;
                                    }
                                    i36 = a9.f8411i;
                                    if (i36 != -1) {
                                        AbstractC0350b.e("colorRange must be the same for both views", i55 == i36 ? z10 : false);
                                    }
                                    i37 = a9.f8412j;
                                    if (i37 != -1) {
                                        AbstractC0350b.e("colorTransfer must be the same for both views", i54 == i37 ? z10 : false);
                                    }
                                    AbstractC0350b.e("bitdepthLuma must be the same for both views", i62 != a9.f8408f ? z10 : false);
                                    AbstractC0350b.e("bitdepthChroma must be the same for both views", i52 != a9.f8409g ? z10 : false);
                                    if (list == null) {
                                        C1447H C8 = AbstractC1451L.C();
                                        C8.c(list);
                                        C8.c(a9.f8403a);
                                        list = C8.f();
                                    } else {
                                        AbstractC0350b.e("initializationData must be already set from hvcC atom", false);
                                    }
                                    str9 = a9.f8414n;
                                    mVar2 = mVar4;
                                    str8 = "video/mv-hevc";
                                    i14 = i52;
                                    i15 = i55;
                                    c0938v = c0938v2;
                                    str3 = str7;
                                    i16 = i57;
                                }
                            } else {
                                c10 = 2;
                            }
                            z9 = false;
                            AbstractC0350b.e("must have at least two layers", z9);
                            c1521p2.J(i63 + 8);
                            c0938v2.getClass();
                            z a92 = z.a(c1521p2, true, c0938v2);
                            AbstractC0350b.e("nalUnitLengthFieldLength must be same for both hvcC and lhvC atoms", mVar4.f14071a != a92.f8404b);
                            i35 = a92.f8410h;
                            if (i35 == -1) {
                            }
                            i36 = a92.f8411i;
                            if (i36 != -1) {
                            }
                            i37 = a92.f8412j;
                            if (i37 != -1) {
                            }
                            AbstractC0350b.e("bitdepthLuma must be the same for both views", i62 != a92.f8408f ? z10 : false);
                            AbstractC0350b.e("bitdepthChroma must be the same for both views", i52 != a92.f8409g ? z10 : false);
                            if (list == null) {
                            }
                            str9 = a92.f8414n;
                            mVar2 = mVar4;
                            str8 = "video/mv-hevc";
                            i14 = i52;
                            i15 = i55;
                            c0938v = c0938v2;
                            str3 = str7;
                            i16 = i57;
                        } else {
                            int i81 = 1;
                            int i82 = 2;
                            if (k11 == 1986361461) {
                                c1521p2.J(i63 + 8);
                                int i83 = c1521p2.f17718b;
                                C1279b c1279b2 = null;
                                while (i83 - i63 < k10) {
                                    c1521p2.J(i83);
                                    int k12 = c1521p2.k();
                                    int i84 = i83;
                                    AbstractC0350b.e(str7, k12 > 0 ? i81 : 0);
                                    String str11 = str8;
                                    if (c1521p2.k() == 1702454643) {
                                        c1521p2.J(i84 + 8);
                                        int i85 = c1521p2.f17718b;
                                        while (true) {
                                            if (i85 - i84 >= k12) {
                                                i32 = i62;
                                                i33 = i52;
                                                i34 = i55;
                                                c1279b = null;
                                                break;
                                            }
                                            c1521p2.J(i85);
                                            int k13 = c1521p2.k();
                                            AbstractC0350b.e(str7, k13 > 0 ? i81 : 0);
                                            int i86 = i85;
                                            if (c1521p2.k() == 1937011305) {
                                                c1521p2.K(4);
                                                int x8 = c1521p2.x();
                                                i32 = i62;
                                                boolean z13 = (x8 & 1) == i81;
                                                i33 = i52;
                                                boolean z14 = (x8 & 2) == i82;
                                                i34 = i55;
                                                boolean z15 = (x8 & 8) == i41;
                                                C0040e c0040e = new C0040e();
                                                c0040e.f1914a = z13;
                                                c0040e.f1915b = z14;
                                                c0040e.f1916c = z15;
                                                c1279b = new C1279b(c0040e);
                                            } else {
                                                i85 = i86 + k13;
                                                i41 = 8;
                                                i81 = 1;
                                                i82 = 2;
                                            }
                                        }
                                        c1279b2 = c1279b;
                                    } else {
                                        i32 = i62;
                                        i33 = i52;
                                        i34 = i55;
                                    }
                                    i83 = i84 + k12;
                                    str8 = str11;
                                    i62 = i32;
                                    i52 = i33;
                                    i55 = i34;
                                    i41 = 8;
                                    i81 = 1;
                                    i82 = 2;
                                }
                                String str12 = str8;
                                int i87 = i62;
                                i14 = i52;
                                i15 = i55;
                                Y6.f fVar = c1279b2 == null ? null : new Y6.f(c1279b2, 28);
                                if (fVar != null) {
                                    C0040e c0040e2 = (C0040e) ((C1279b) fVar.f8065b).f16337a;
                                    boolean z16 = c0040e2.f1916c;
                                    if (c0938v2 == null || ((AbstractC1451L) c0938v2.f13832a).size() < 2) {
                                        i31 = i57;
                                        if (i31 == -1) {
                                            i31 = z16 ? i46 : 4;
                                        }
                                        mVar2 = mVar4;
                                        c0938v = c0938v2;
                                        str3 = str7;
                                        i16 = i31;
                                        str9 = str2;
                                        str8 = str12;
                                        i62 = i87;
                                        i41 = 8;
                                    } else {
                                        AbstractC0350b.e("both eye views must be marked as available", c0040e2.f1914a && c0040e2.f1915b);
                                        AbstractC0350b.e("for MV-HEVC, eye_views_reversed must be set to false", !z16);
                                    }
                                }
                                i31 = i57;
                                mVar2 = mVar4;
                                c0938v = c0938v2;
                                str3 = str7;
                                i16 = i31;
                                str9 = str2;
                                str8 = str12;
                                i62 = i87;
                                i41 = 8;
                            } else {
                                String str13 = str8;
                                int i88 = i62;
                                i14 = i52;
                                i15 = i55;
                                i16 = i57;
                                if (k11 == 1685480259 || k11 == 1685485123) {
                                    mVar2 = mVar4;
                                    i17 = i49;
                                    c0938v = c0938v2;
                                    str3 = str7;
                                    i18 = i63;
                                } else if (k11 == 1685485379) {
                                    mVar2 = mVar4;
                                    i17 = i49;
                                    c0938v = c0938v2;
                                    str3 = str7;
                                    i18 = i63;
                                } else {
                                    if (k11 == 1987076931) {
                                        AbstractC0350b.e(null, str13 == null);
                                        str4 = i49 == 1987063864 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                                        c1521p2.J(i63 + 12);
                                        byte x9 = (byte) c1521p2.x();
                                        byte x10 = (byte) c1521p2.x();
                                        int x11 = c1521p2.x();
                                        int i89 = x11 >> 4;
                                        byte b9 = (byte) ((x11 >> 1) & 7);
                                        if (str4.equals("video/x-vnd.on2.vp9")) {
                                            byte[] bArr3 = AbstractC1508c.f17675a;
                                            byte[] bArr4 = new byte[12];
                                            bArr4[0] = 1;
                                            bArr4[1] = 1;
                                            bArr4[2] = x9;
                                            bArr4[3] = 2;
                                            bArr4[4] = 1;
                                            bArr4[i46] = x10;
                                            bArr4[i47] = 3;
                                            bArr4[i45] = 1;
                                            bArr4[8] = (byte) i89;
                                            bArr4[9] = 4;
                                            bArr4[10] = 1;
                                            bArr4[i44] = b9;
                                            list = AbstractC1451L.H(bArr4);
                                        }
                                        boolean z17 = (x11 & 1) != 0;
                                        int x12 = c1521p2.x();
                                        int x13 = c1521p2.x();
                                        i56 = C1364g.f(x12);
                                        mVar2 = mVar4;
                                        i15 = z17 ? 1 : 2;
                                        i17 = i49;
                                        i54 = C1364g.g(x13);
                                        c0938v = c0938v2;
                                        str3 = str7;
                                        i62 = i89;
                                        i14 = i62;
                                        i41 = 8;
                                    } else {
                                        int i90 = 12;
                                        if (k11 == 1635135811) {
                                            int i91 = k10 - 8;
                                            byte[] bArr5 = new byte[i91];
                                            c1521p2.i(bArr5, 0, i91);
                                            list = AbstractC1451L.H(bArr5);
                                            c1521p2.J(i63 + 8);
                                            byte[] bArr6 = c1521p2.f17717a;
                                            K k14 = new K(bArr6, bArr6.length);
                                            k14.q(c1521p2.f17718b * 8);
                                            k14.u(1);
                                            int i92 = k14.i(3);
                                            k14.t(i47);
                                            boolean h10 = k14.h();
                                            boolean h11 = k14.h();
                                            int i93 = -1;
                                            if (i92 == 2 && h10) {
                                                i21 = h11 ? 12 : 10;
                                                if (h11) {
                                                    i22 = 12;
                                                    i19 = i21;
                                                    i20 = i22;
                                                    k14.t(13);
                                                    k14.s();
                                                    i23 = k14.i(4);
                                                    if (i23 != 1) {
                                                    }
                                                    c1364g = c1364g2;
                                                    str4 = "video/av01";
                                                    int i94 = c1364g.f16889e;
                                                    int i95 = c1364g.f16890f;
                                                    i56 = c1364g.f16885a;
                                                    int i96 = c1364g.f16886b;
                                                    i54 = c1364g.f16887c;
                                                    mVar2 = mVar4;
                                                    i17 = i49;
                                                    i14 = i95;
                                                    i15 = i96;
                                                    c0938v = c0938v2;
                                                    str3 = str7;
                                                    i41 = 8;
                                                    i62 = i94;
                                                }
                                                i22 = 10;
                                                i19 = i21;
                                                i20 = i22;
                                                k14.t(13);
                                                k14.s();
                                                i23 = k14.i(4);
                                                if (i23 != 1) {
                                                }
                                                c1364g = c1364g2;
                                                str4 = "video/av01";
                                                int i942 = c1364g.f16889e;
                                                int i952 = c1364g.f16890f;
                                                i56 = c1364g.f16885a;
                                                int i962 = c1364g.f16886b;
                                                i54 = c1364g.f16887c;
                                                mVar2 = mVar4;
                                                i17 = i49;
                                                i14 = i952;
                                                i15 = i962;
                                                c0938v = c0938v2;
                                                str3 = str7;
                                                i41 = 8;
                                                i62 = i942;
                                            } else if (i92 <= 2) {
                                                i21 = h10 ? 10 : 8;
                                                if (!h10) {
                                                    i22 = 8;
                                                    i19 = i21;
                                                    i20 = i22;
                                                    k14.t(13);
                                                    k14.s();
                                                    i23 = k14.i(4);
                                                    if (i23 != 1) {
                                                        AbstractC1506a.r("BoxParsers", "Unsupported obu_type: " + i23);
                                                        c1364g2 = new C1364g(-1, -1, -1, null, i19, i20);
                                                    } else if (k14.h()) {
                                                        AbstractC1506a.r("BoxParsers", "Unsupported obu_extension_flag");
                                                        c1364g2 = new C1364g(-1, -1, -1, null, i19, i20);
                                                    } else {
                                                        boolean h12 = k14.h();
                                                        k14.s();
                                                        if (!h12 || k14.i(8) <= 127) {
                                                            int i97 = k14.i(3);
                                                            k14.s();
                                                            if (k14.h()) {
                                                                AbstractC1506a.r("BoxParsers", "Unsupported reduced_still_picture_header");
                                                                c1364g2 = new C1364g(-1, -1, -1, null, i19, i20);
                                                            } else if (k14.h()) {
                                                                AbstractC1506a.r("BoxParsers", "Unsupported timing_info_present_flag");
                                                                c1364g2 = new C1364g(-1, -1, -1, null, i19, i20);
                                                            } else if (k14.h()) {
                                                                AbstractC1506a.r("BoxParsers", "Unsupported initial_display_delay_present_flag");
                                                                c1364g2 = new C1364g(-1, -1, -1, null, i19, i20);
                                                            } else {
                                                                int i98 = i46;
                                                                int i99 = k14.i(i98);
                                                                int i100 = 0;
                                                                while (i100 <= i99) {
                                                                    k14.t(i90);
                                                                    int i101 = i90;
                                                                    if (k14.i(i98) > i45) {
                                                                        k14.s();
                                                                    }
                                                                    i100++;
                                                                    i90 = i101;
                                                                    i98 = 5;
                                                                    i45 = 7;
                                                                }
                                                                int i102 = k14.i(4);
                                                                int i103 = k14.i(4);
                                                                k14.t(i102 + 1);
                                                                k14.t(i103 + 1);
                                                                if (k14.h()) {
                                                                    k14.t(7);
                                                                }
                                                                k14.t(7);
                                                                boolean h13 = k14.h();
                                                                if (h13) {
                                                                    k14.t(2);
                                                                }
                                                                if (k14.h()) {
                                                                    i24 = 1;
                                                                    i25 = 2;
                                                                } else {
                                                                    i24 = 1;
                                                                    i25 = k14.i(1);
                                                                }
                                                                if (i25 > 0 && !k14.h()) {
                                                                    k14.t(i24);
                                                                }
                                                                if (h13) {
                                                                    k14.t(3);
                                                                }
                                                                k14.t(3);
                                                                boolean h14 = k14.h();
                                                                if (i97 == 2 && h14) {
                                                                    k14.s();
                                                                }
                                                                boolean z18 = i97 != 1 && k14.h();
                                                                if (k14.h()) {
                                                                    int i104 = k14.i(8);
                                                                    int i105 = k14.i(8);
                                                                    int i106 = k14.i(8);
                                                                    if (z18) {
                                                                        i29 = 1;
                                                                    } else {
                                                                        i29 = 1;
                                                                        if (i104 == 1 && i105 == 13 && i106 == 0) {
                                                                            i30 = 1;
                                                                            i26 = C1364g.f(i104);
                                                                            i27 = i19;
                                                                            i93 = i30 != i29 ? 1 : 2;
                                                                            i28 = C1364g.g(i105);
                                                                        }
                                                                    }
                                                                    i30 = k14.i(i29);
                                                                    i26 = C1364g.f(i104);
                                                                    i27 = i19;
                                                                    i93 = i30 != i29 ? 1 : 2;
                                                                    i28 = C1364g.g(i105);
                                                                } else {
                                                                    i26 = -1;
                                                                    i27 = i19;
                                                                    i28 = -1;
                                                                }
                                                                c1364g = new C1364g(i26, i93, i28, null, i27, i20);
                                                                str4 = "video/av01";
                                                                int i9422 = c1364g.f16889e;
                                                                int i9522 = c1364g.f16890f;
                                                                i56 = c1364g.f16885a;
                                                                int i9622 = c1364g.f16886b;
                                                                i54 = c1364g.f16887c;
                                                                mVar2 = mVar4;
                                                                i17 = i49;
                                                                i14 = i9522;
                                                                i15 = i9622;
                                                                c0938v = c0938v2;
                                                                str3 = str7;
                                                                i41 = 8;
                                                                i62 = i9422;
                                                            }
                                                        } else {
                                                            AbstractC1506a.r("BoxParsers", "Excessive obu_size");
                                                            c1364g2 = new C1364g(-1, -1, -1, null, i19, i20);
                                                        }
                                                    }
                                                    c1364g = c1364g2;
                                                    str4 = "video/av01";
                                                    int i94222 = c1364g.f16889e;
                                                    int i95222 = c1364g.f16890f;
                                                    i56 = c1364g.f16885a;
                                                    int i96222 = c1364g.f16886b;
                                                    i54 = c1364g.f16887c;
                                                    mVar2 = mVar4;
                                                    i17 = i49;
                                                    i14 = i95222;
                                                    i15 = i96222;
                                                    c0938v = c0938v2;
                                                    str3 = str7;
                                                    i41 = 8;
                                                    i62 = i94222;
                                                }
                                                i22 = 10;
                                                i19 = i21;
                                                i20 = i22;
                                                k14.t(13);
                                                k14.s();
                                                i23 = k14.i(4);
                                                if (i23 != 1) {
                                                }
                                                c1364g = c1364g2;
                                                str4 = "video/av01";
                                                int i942222 = c1364g.f16889e;
                                                int i952222 = c1364g.f16890f;
                                                i56 = c1364g.f16885a;
                                                int i962222 = c1364g.f16886b;
                                                i54 = c1364g.f16887c;
                                                mVar2 = mVar4;
                                                i17 = i49;
                                                i14 = i952222;
                                                i15 = i962222;
                                                c0938v = c0938v2;
                                                str3 = str7;
                                                i41 = 8;
                                                i62 = i942222;
                                            } else {
                                                i19 = -1;
                                                i20 = -1;
                                                k14.t(13);
                                                k14.s();
                                                i23 = k14.i(4);
                                                if (i23 != 1) {
                                                }
                                                c1364g = c1364g2;
                                                str4 = "video/av01";
                                                int i9422222 = c1364g.f16889e;
                                                int i9522222 = c1364g.f16890f;
                                                i56 = c1364g.f16885a;
                                                int i9622222 = c1364g.f16886b;
                                                i54 = c1364g.f16887c;
                                                mVar2 = mVar4;
                                                i17 = i49;
                                                i14 = i9522222;
                                                i15 = i9622222;
                                                c0938v = c0938v2;
                                                str3 = str7;
                                                i41 = 8;
                                                i62 = i9422222;
                                            }
                                        } else {
                                            if (k11 == 1668050025) {
                                                if (byteBuffer == null) {
                                                    byteBuffer = ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
                                                }
                                                ByteBuffer byteBuffer2 = byteBuffer;
                                                byteBuffer2.position(21);
                                                byteBuffer2.putShort(c1521p2.u());
                                                byteBuffer2.putShort(c1521p2.u());
                                                mVar2 = mVar4;
                                                byteBuffer = byteBuffer2;
                                                i17 = i49;
                                                c0938v = c0938v2;
                                                str3 = str7;
                                                str9 = str2;
                                                str8 = str13;
                                                i62 = i88;
                                            } else if (k11 == 1835295606) {
                                                if (byteBuffer == null) {
                                                    byteBuffer = ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
                                                }
                                                ByteBuffer byteBuffer3 = byteBuffer;
                                                short u6 = c1521p2.u();
                                                short u9 = c1521p2.u();
                                                short u10 = c1521p2.u();
                                                short u11 = c1521p2.u();
                                                short u12 = c1521p2.u();
                                                i17 = i49;
                                                short u13 = c1521p2.u();
                                                c0938v = c0938v2;
                                                short u14 = c1521p2.u();
                                                str3 = str7;
                                                short u15 = c1521p2.u();
                                                long z19 = c1521p2.z();
                                                long z20 = c1521p2.z();
                                                mVar2 = mVar4;
                                                byteBuffer3.position(1);
                                                byteBuffer3.putShort(u12);
                                                byteBuffer3.putShort(u13);
                                                byteBuffer3.putShort(u6);
                                                byteBuffer3.putShort(u9);
                                                byteBuffer3.putShort(u10);
                                                byteBuffer3.putShort(u11);
                                                byteBuffer3.putShort(u14);
                                                byteBuffer3.putShort(u15);
                                                byteBuffer3.putShort((short) (z19 / 10000));
                                                byteBuffer3.putShort((short) (z20 / 10000));
                                                byteBuffer = byteBuffer3;
                                                str9 = str2;
                                                str8 = str13;
                                                i62 = i88;
                                            } else {
                                                mVar2 = mVar4;
                                                i17 = i49;
                                                c0938v = c0938v2;
                                                str3 = str7;
                                                if (k11 == 1681012275) {
                                                    AbstractC0350b.e(null, str13 == null);
                                                    str8 = "video/3gpp";
                                                } else if (k11 == 1702061171) {
                                                    AbstractC0350b.e(null, str13 == null);
                                                    d0 c12 = c(i63, c1521p2);
                                                    byte[] bArr7 = (byte[]) c12.f6039d;
                                                    if (bArr7 != null) {
                                                        list = AbstractC1451L.H(bArr7);
                                                    }
                                                    str8 = (String) c12.f6038c;
                                                    d0Var = c12;
                                                } else if (k11 == 1651798644) {
                                                    i41 = 8;
                                                    c1521p2.J(i63 + 8);
                                                    c1521p2.K(4);
                                                    g2 = new G(c1521p2.z(), c1521p2.z());
                                                    str9 = str2;
                                                    str8 = str13;
                                                    i62 = i88;
                                                } else {
                                                    i41 = 8;
                                                    if (k11 == 1885434736) {
                                                        c1521p2.J(i63 + 8);
                                                        f9 = c1521p2.B() / c1521p2.B();
                                                        str9 = str2;
                                                        str8 = str13;
                                                        i62 = i88;
                                                        z12 = true;
                                                    } else if (k11 == 1937126244) {
                                                        int i107 = i63 + 8;
                                                        while (true) {
                                                            if (i107 - i63 >= k10) {
                                                                bArr = null;
                                                                break;
                                                            }
                                                            c1521p2.J(i107);
                                                            int k15 = c1521p2.k();
                                                            if (c1521p2.k() == 1886547818) {
                                                                bArr = Arrays.copyOfRange(c1521p2.f17717a, i107, k15 + i107);
                                                                break;
                                                            }
                                                            i107 += k15;
                                                        }
                                                        bArr2 = bArr;
                                                        str9 = str2;
                                                        str8 = str13;
                                                        i62 = i88;
                                                    } else if (k11 == 1936995172) {
                                                        int x14 = c1521p2.x();
                                                        c1521p2.K(3);
                                                        if (x14 == 0) {
                                                            int x15 = c1521p2.x();
                                                            if (x15 == 0) {
                                                                i16 = 0;
                                                            } else if (x15 == 1) {
                                                                i16 = 1;
                                                            } else if (x15 == 2) {
                                                                i16 = 2;
                                                            } else if (x15 == 3) {
                                                                i16 = 3;
                                                            }
                                                        }
                                                        str9 = str2;
                                                        str8 = str13;
                                                        i62 = i88;
                                                    } else if (k11 == 1634760259) {
                                                        int i108 = k10 - 12;
                                                        byte[] bArr8 = new byte[i108];
                                                        c1521p2.J(i63 + 12);
                                                        c1521p2.i(bArr8, 0, i108);
                                                        list = AbstractC1451L.H(bArr8);
                                                        C1521p c1521p3 = new C1521p(bArr8);
                                                        K k16 = new K(bArr8, i108);
                                                        int i109 = 8;
                                                        k16.q(c1521p3.f17718b * 8);
                                                        int i110 = 1;
                                                        k16.u(1);
                                                        int i111 = k16.i(8);
                                                        int i112 = 0;
                                                        int i113 = -1;
                                                        int i114 = -1;
                                                        int i115 = -1;
                                                        int i116 = -1;
                                                        int i117 = -1;
                                                        while (i112 < i111) {
                                                            k16.u(i110);
                                                            int i118 = k16.i(i109);
                                                            int i119 = i117;
                                                            int i120 = i116;
                                                            int i121 = i115;
                                                            int i122 = i114;
                                                            int i123 = i113;
                                                            int i124 = 0;
                                                            while (i124 < i118) {
                                                                k16.t(6);
                                                                boolean h15 = k16.h();
                                                                k16.s();
                                                                int i125 = i44;
                                                                k16.u(i125);
                                                                k16.t(4);
                                                                int i126 = k16.i(4) + 8;
                                                                k16.u(1);
                                                                if (h15) {
                                                                    int i127 = k16.i(i109);
                                                                    int i128 = k16.i(i109);
                                                                    k16.u(1);
                                                                    boolean h16 = k16.h();
                                                                    int f12 = C1364g.f(i127);
                                                                    i120 = h16 ? 1 : 2;
                                                                    i119 = f12;
                                                                    i123 = C1364g.g(i128);
                                                                }
                                                                i124++;
                                                                i122 = i126;
                                                                i109 = 8;
                                                                i44 = i125;
                                                                i121 = i122;
                                                            }
                                                            i112++;
                                                            i110 = 1;
                                                            i113 = i123;
                                                            i114 = i122;
                                                            i115 = i121;
                                                            i116 = i120;
                                                            i117 = i119;
                                                            i109 = 8;
                                                        }
                                                        str8 = "video/apv";
                                                        i54 = i113;
                                                        i62 = i114;
                                                        i14 = i115;
                                                        i15 = i116;
                                                        i56 = i117;
                                                        str9 = str2;
                                                    } else {
                                                        if (k11 == 1668246642) {
                                                            if (i56 == -1 && i54 == -1) {
                                                                int k17 = c1521p2.k();
                                                                if (k17 == 1852009592 || k17 == 1852009571) {
                                                                    int D10 = c1521p2.D();
                                                                    int D11 = c1521p2.D();
                                                                    c1521p2.K(2);
                                                                    boolean z21 = k10 == 19 && (c1521p2.x() & 128) != 0;
                                                                    i56 = C1364g.f(D10);
                                                                    int i129 = z21 ? 1 : 2;
                                                                    i54 = C1364g.g(D11);
                                                                    i15 = i129;
                                                                } else {
                                                                    AbstractC1506a.A("BoxParsers", "Unsupported color type: " + B0.a.k(k17));
                                                                }
                                                            }
                                                        }
                                                        str9 = str2;
                                                        str8 = str13;
                                                        i62 = i88;
                                                        i41 = 8;
                                                    }
                                                }
                                                str9 = str2;
                                                i62 = i88;
                                            }
                                            i41 = 8;
                                        }
                                    }
                                    str8 = str4;
                                    str9 = str2;
                                }
                                int i130 = k10 - 8;
                                byte[] bArr9 = new byte[i130];
                                c1521p2.i(bArr9, 0, i130);
                                if (list != null) {
                                    C1447H C9 = AbstractC1451L.C();
                                    C9.c(list);
                                    C9.a(bArr9);
                                    list = C9.f();
                                } else {
                                    AbstractC0350b.e("initializationData must already be set from hvcC or avcC atom", false);
                                }
                                i41 = 8;
                                c1521p2.J(i18 + 8);
                                p5.e c13 = p5.e.c(c1521p2);
                                if (c13 != null) {
                                    str9 = c13.f14960a;
                                    str8 = "video/dolby-vision";
                                } else {
                                    str9 = str2;
                                    str8 = str13;
                                }
                                i62 = i88;
                            }
                        }
                        i53 = i64 + k10;
                        i49 = i17;
                        c0938v2 = c0938v;
                        str7 = str3;
                        i52 = i14;
                        i55 = i15;
                        mVar4 = mVar2;
                        i45 = 7;
                        i46 = 5;
                        i47 = 6;
                        i57 = i16;
                        i50 = i65;
                    }
                    i17 = i49;
                    i53 = i64 + k10;
                    i49 = i17;
                    c0938v2 = c0938v;
                    str7 = str3;
                    i52 = i14;
                    i55 = i15;
                    mVar4 = mVar2;
                    i45 = 7;
                    i46 = 5;
                    i47 = 6;
                    i57 = i16;
                    i50 = i65;
                }
                l4.m mVar5 = mVar4;
                i12 = i50;
                String str14 = str8;
                int i131 = i62;
                int i132 = i52;
                int i133 = i55;
                int i134 = i57;
                c3 = 3;
                i13 = 0;
                c9 = '\f';
                if (str14 == null) {
                    g0Var2 = g0Var;
                    str6 = str;
                    mVar = mVar5;
                } else {
                    C1371n c1371n = new C1371n();
                    c1371n.f16920a = Integer.toString(i48);
                    c1371n.m = AbstractC1341D.n(str14);
                    c1371n.f16929j = str2;
                    c1371n.f16937t = D8;
                    c1371n.f16938u = D9;
                    c1371n.f16939v = i59;
                    c1371n.f16940w = i58;
                    c1371n.f16943z = f9;
                    g0Var2 = g0Var;
                    c1371n.f16942y = g0Var2.f4578d;
                    c1371n.f16906A = bArr2;
                    c1371n.f16907B = i134;
                    c1371n.f16933p = list;
                    c1371n.f16932o = i60;
                    c1371n.f16909D = i61;
                    c1371n.f16934q = c1369l4;
                    str6 = str;
                    c1371n.f16923d = str6;
                    c1371n.f16908C = new C1364g(i56, i133, i54, byteBuffer != null ? byteBuffer.array() : null, i131, i132);
                    G g9 = g2;
                    if (g9 != null) {
                        c1371n.f16927h = D3.c.U(g9.f5050a);
                        c1371n.f16928i = D3.c.U(g9.f5051b);
                    } else {
                        d0 d0Var2 = d0Var;
                        if (d0Var2 != null) {
                            c1371n.f16927h = D3.c.U(d0Var2.f6036a);
                            c1371n.f16928i = D3.c.U(d0Var2.f6037b);
                        }
                    }
                    C1372o c1372o = new C1372o(c1371n);
                    mVar = mVar5;
                    mVar.f14074d = c1372o;
                }
            } else if (k9 == 1836069985 || k9 == 1701733217 || k9 == 1633889587 || k9 == 1700998451 || k9 == 1633889588 || k9 == 1835823201 || k9 == 1685353315 || k9 == 1685353317 || k9 == 1685353320 || k9 == 1685353324 || k9 == 1685353336 || k9 == 1935764850 || k9 == 1935767394 || k9 == 1819304813 || k9 == 1936684916 || k9 == 1953984371 || k9 == 778924082 || k9 == 778924083 || k9 == 1835557169 || k9 == 1835560241 || k9 == 1634492771 || k9 == 1634492791 || k9 == 1970037111 || k9 == 1332770163 || k9 == 1716281667 || k9 == 1767992678 || k9 == 1768973165 || k9 == 1718641517) {
                c1521p2 = c1521p;
                l4.m mVar6 = mVar3;
                i13 = i40;
                b(c1521p2, k9, i43, k8, g0Var3.f4576b, str6, z8, c1369l, mVar6, i42);
                str6 = str;
                i9 = i43;
                i12 = k8;
                mVar = mVar6;
                i10 = i42;
                g0Var2 = g0Var3;
                i11 = k2;
                c3 = c11;
                c9 = '\f';
            } else {
                if (k9 == 1414810956 || k9 == 1954034535 || k9 == 2004251764 || k9 == 1937010800 || k9 == 1664495672 || k9 == 1836070003) {
                    c1521p2.J(i43 + 16);
                    String str15 = "application/ttml+xml";
                    long j10 = Long.MAX_VALUE;
                    if (k9 != 1414810956) {
                        if (k9 == 1954034535) {
                            int i135 = k8 - 16;
                            byte[] bArr10 = new byte[i135];
                            c1521p2.i(bArr10, i40, i135);
                            str15 = "application/x-quicktime-tx3g";
                            i38 = i40;
                            i0Var2 = AbstractC1451L.H(bArr10);
                            i39 = i43;
                            j9 = Long.MAX_VALUE;
                            if (str15 != null) {
                                C1371n c1371n2 = new C1371n();
                                c1371n2.f16920a = Integer.toString(i48);
                                c1371n2.m = AbstractC1341D.n(str15);
                                c1371n2.f16923d = str6;
                                c1371n2.f16935r = j9;
                                c1371n2.f16933p = i0Var2;
                                mVar3.f14074d = new C1372o(c1371n2);
                            }
                            c1521p2 = c1521p;
                            i9 = i39;
                            mVar = mVar3;
                            i10 = i42;
                            g0Var2 = g0Var3;
                            i11 = k2;
                            i13 = i38;
                            c3 = c11;
                            i12 = k8;
                        } else if (k9 == 2004251764) {
                            str15 = "application/x-mp4-vtt";
                        } else if (k9 == 1937010800) {
                            j10 = 0;
                        } else if (k9 == 1664495672) {
                            mVar3.f14072b = 1;
                            str15 = "application/x-mp4-cea-608";
                        } else {
                            if (k9 != 1836070003) {
                                throw new IllegalStateException();
                            }
                            int i136 = c1521p2.f17718b;
                            c1521p2.K(4);
                            if (c1521p2.k() == 1702061171) {
                                byte[] bArr11 = (byte[]) c(i136, c1521p2).f6039d;
                                if (bArr11 == null) {
                                    i38 = i40;
                                    i39 = i43;
                                } else if (bArr11.length != 64) {
                                    i38 = i40;
                                    i39 = i43;
                                } else {
                                    AbstractC1506a.i(bArr11.length == 64 ? 1 : i40);
                                    ArrayList arrayList = new ArrayList(16);
                                    int i137 = i40;
                                    while (i137 < bArr11.length - 3) {
                                        int D12 = D3.c.D(bArr11[i137], bArr11[i137 + 1], bArr11[i137 + 2], bArr11[i137 + 3]);
                                        int i138 = (D12 >> 16) & 255;
                                        int i139 = ((D12 >> 8) & 255) - 128;
                                        int i140 = (D12 & 255) - 128;
                                        arrayList.add(String.format("%06x", Integer.valueOf((AbstractC1527v.i((i138 - ((i140 * 3455) / PipesConfigBase.DEFAULT_MAX_FILES_PROCESSED_PER_PROCESS)) - ((i139 * 7169) / PipesConfigBase.DEFAULT_MAX_FILES_PROCESSED_PER_PROCESS), 0, 255) << 8) | (AbstractC1527v.i(U4.e.e(i139, 14075, PipesConfigBase.DEFAULT_MAX_FILES_PROCESSED_PER_PROCESS, i138), 0, 255) << 16) | AbstractC1527v.i(U4.e.e(i140, 17790, PipesConfigBase.DEFAULT_MAX_FILES_PROCESSED_PER_PROCESS, i138), 0, 255))));
                                        i137 += 4;
                                        i40 = 0;
                                    }
                                    i38 = i40;
                                    String str16 = "size: " + g0Var3.f4579e + "x" + g0Var3.f4580f + "\npalette: " + new p5.e(", ", 2).b(arrayList) + "\n";
                                    String str17 = AbstractC1527v.f17731a;
                                    str5 = "application/vobsub";
                                    i0Var = AbstractC1451L.H(str16.getBytes(StandardCharsets.UTF_8));
                                }
                                c1521p2 = c1521p;
                                i9 = i39;
                                mVar = mVar3;
                                i10 = i42;
                                g0Var2 = g0Var3;
                                i11 = k2;
                                i13 = i38;
                                c3 = c11;
                                i12 = k8;
                            } else {
                                i38 = i40;
                                str5 = null;
                                i0Var = null;
                            }
                            str15 = str5;
                            i39 = i43;
                            i0Var2 = i0Var;
                            j9 = Long.MAX_VALUE;
                            if (str15 != null) {
                            }
                            c1521p2 = c1521p;
                            i9 = i39;
                            mVar = mVar3;
                            i10 = i42;
                            g0Var2 = g0Var3;
                            i11 = k2;
                            i13 = i38;
                            c3 = c11;
                            i12 = k8;
                        }
                    }
                    i38 = i40;
                    i39 = i43;
                    j9 = j10;
                    i0Var2 = null;
                    if (str15 != null) {
                    }
                    c1521p2 = c1521p;
                    i9 = i39;
                    mVar = mVar3;
                    i10 = i42;
                    g0Var2 = g0Var3;
                    i11 = k2;
                    i13 = i38;
                    c3 = c11;
                    i12 = k8;
                } else {
                    if (k9 == 1835365492) {
                        c1521p2.J(i43 + 16);
                        if (k9 == 1835365492) {
                            c1521p2.s();
                            String s5 = c1521p2.s();
                            if (s5 != null) {
                                C1371n c1371n3 = new C1371n();
                                c1371n3.f16920a = Integer.toString(i48);
                                c1371n3.m = AbstractC1341D.n(s5);
                                mVar3.f14074d = new C1372o(c1371n3);
                            }
                        }
                    } else if (k9 == 1667329389) {
                        C1371n c1371n4 = new C1371n();
                        c1371n4.f16920a = Integer.toString(i48);
                        c1371n4.m = AbstractC1341D.n("application/x-camera-motion");
                        mVar3.f14074d = new C1372o(c1371n4);
                    }
                    i13 = i40;
                    mVar = mVar3;
                    i9 = i43;
                    i10 = i42;
                    g0Var2 = g0Var3;
                    i11 = k2;
                    c3 = c11;
                    i12 = k8;
                }
                c9 = '\f';
            }
            c1521p2.J(i9 + i12);
            g0Var3 = g0Var2;
            c11 = c3;
            k2 = i11;
            i42 = i10 + 1;
            mVar3 = mVar;
            i40 = i13;
        }
        return mVar3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:316:0x00ec, code lost:
    
        if (r23 == 0) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:317:0x00ee, code lost:
    
        r23 = -9223372036854775807L;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x057b  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0650 A[ADDED_TO_REGION, LOOP:15: B:263:0x0650->B:266:0x065c, LOOP_START, PHI: r28
      0x0650: PHI (r28v4 int) = (r28v3 int), (r28v5 int) binds: [B:262:0x064e, B:266:0x065c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:278:0x06af  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x06b2  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x063c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:329:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x09bd A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:411:0x01ff A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:413:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x06ce  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0705  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0719  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList j(z0.c cVar, y yVar, long j9, C1369l c1369l, boolean z8, boolean z9, w4.d dVar) {
        long j10;
        long j11;
        int i9;
        int i10;
        int i11;
        long j12;
        long j13;
        long U8;
        int i12;
        int i13;
        int i14;
        String str;
        z0.d B8;
        long[] jArr;
        long[] jArr2;
        C1372o c1372o;
        C1372o c1372o2;
        w4.d dVar2;
        p pVar;
        z0.c A8;
        Pair create;
        int i15;
        long k2;
        p pVar2;
        InterfaceC1280c interfaceC1280c;
        boolean z10;
        int i16;
        int i17;
        int i18;
        int a2;
        C1521p c1521p;
        long[] jArr3;
        int[] iArr;
        ArrayList arrayList;
        int i19;
        int i20;
        long j14;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int[] iArr2;
        int[] iArr3;
        long[] jArr4;
        long[] jArr5;
        int i26;
        byte b9;
        boolean z11;
        long j15;
        int i27;
        long j16;
        int i28;
        long j17;
        long[] jArr6;
        long j18;
        C1372o c1372o3;
        int i29;
        long[] jArr7;
        ArrayList arrayList2;
        s sVar;
        int[] iArr4;
        int i30;
        int i31;
        s sVar2;
        z0.c cVar2 = cVar;
        int i32 = 10;
        byte b10 = -1;
        ArrayList arrayList3 = new ArrayList();
        int i33 = 0;
        while (true) {
            ArrayList arrayList4 = cVar2.f17907e;
            if (i33 >= arrayList4.size()) {
                return arrayList3;
            }
            z0.c cVar3 = (z0.c) arrayList4.get(i33);
            if (cVar3.f240b != 1953653099) {
                i9 = i32;
                b9 = b10;
                arrayList2 = arrayList3;
                i19 = i33;
            } else {
                z0.d B9 = cVar2.B(1836476516);
                B9.getClass();
                z0.c A9 = cVar3.A(1835297121);
                A9.getClass();
                z0.d B10 = A9.B(1751411826);
                B10.getClass();
                C1521p c1521p2 = B10.f17908c;
                c1521p2.J(16);
                int k8 = c1521p2.k();
                byte b11 = k8 == 1936684398 ? (byte) 1 : k8 == 1986618469 ? (byte) 2 : (k8 == 1952807028 || k8 == 1935832172 || k8 == 1937072756 || k8 == 1668047728 || k8 == 1937072752) ? (byte) 3 : k8 == 1835365473 ? (byte) 5 : b10;
                int i34 = 1;
                if (b11 == b10) {
                    dVar2 = dVar;
                    i9 = i32;
                } else {
                    z0.d B11 = cVar3.B(1953196132);
                    B11.getClass();
                    C1521p c1521p3 = B11.f17908c;
                    c1521p3.J(8);
                    int e9 = e(c1521p3.k());
                    c1521p3.K(e9 != 0 ? 16 : 8);
                    int k9 = c1521p3.k();
                    c1521p3.K(4);
                    int i35 = c1521p3.f17718b;
                    int i36 = e9 == 0 ? 4 : 8;
                    int i37 = 0;
                    while (true) {
                        j10 = -9223372036854775807L;
                        if (i37 >= i36) {
                            c1521p3.K(i36);
                            break;
                        }
                        if (c1521p3.f17717a[i35 + i37] != b10) {
                            j11 = e9 == 0 ? c1521p3.z() : c1521p3.C();
                        } else {
                            i37++;
                        }
                    }
                    c1521p3.K(i32);
                    int D8 = c1521p3.D();
                    c1521p3.K(4);
                    int k10 = c1521p3.k();
                    int k11 = c1521p3.k();
                    c1521p3.K(4);
                    int k12 = c1521p3.k();
                    int k13 = c1521p3.k();
                    i9 = i32;
                    if (k10 == 0 && k11 == 65536 && ((k12 == -65536 || k12 == 65536) && k13 == 0)) {
                        i10 = 90;
                    } else if (k10 == 0 && k11 == -65536 && ((k12 == 65536 || k12 == -65536) && k13 == 0)) {
                        i10 = 270;
                    } else if ((k10 == -65536 || k10 == 65536) && k11 == 0 && k12 == 0 && k13 == -65536) {
                        i10 = 180;
                    } else {
                        i11 = 0;
                        c1521p3.K(16);
                        short u6 = c1521p3.u();
                        c1521p3.K(2);
                        g0 g0Var = new g0(k9, j11, D8, i11, u6, c1521p3.u());
                        j12 = j9 != -9223372036854775807L ? j11 : j9;
                        long j19 = g(B9.f17908c).f17913c;
                        if (j12 != -9223372036854775807L) {
                            j13 = j19;
                            U8 = -9223372036854775807L;
                        } else {
                            String str2 = AbstractC1527v.f17731a;
                            j13 = j19;
                            U8 = AbstractC1527v.U(j12, 1000000L, j19, RoundingMode.DOWN);
                        }
                        z0.c A10 = A9.A(1835626086);
                        A10.getClass();
                        z0.c A11 = A10.A(1937007212);
                        A11.getClass();
                        z0.d B12 = A9.B(1835296868);
                        B12.getClass();
                        C1521p c1521p4 = B12.f17908c;
                        c1521p4.J(8);
                        int e10 = e(c1521p4.k());
                        c1521p4.K(e10 != 0 ? 8 : 16);
                        long z12 = c1521p4.z();
                        int i38 = c1521p4.f17718b;
                        i12 = e10 != 0 ? 4 : 8;
                        i13 = 0;
                        while (true) {
                            if (i13 < i12) {
                                c1521p4.K(i12);
                                break;
                            }
                            if (c1521p4.f17717a[i38 + i13] != b10) {
                                long z13 = e10 == 0 ? c1521p4.z() : c1521p4.C();
                                if (z13 != 0) {
                                    String str3 = AbstractC1527v.f17731a;
                                    j10 = AbstractC1527v.U(z13, 1000000L, z12, RoundingMode.DOWN);
                                }
                            } else {
                                i13++;
                            }
                        }
                        long j20 = j10;
                        int D9 = c1521p4.D();
                        char[] cArr = {(char) (((D9 >> 10) & 31) + 96), (char) (((D9 >> 5) & 31) + 96), (char) ((D9 & 31) + 96)};
                        for (i14 = 0; i14 < 3; i14++) {
                            char c3 = cArr[i14];
                            if (c3 < 'a' || c3 > 'z') {
                                str = null;
                                break;
                            }
                        }
                        str = new String(cArr);
                        B8 = A11.B(1937011556);
                        if (B8 != null) {
                            throw C1342E.a(null, "Malformed sample table (stbl) missing sample description (stsd)");
                        }
                        l4.m i39 = i(B8.f17908c, g0Var, str, c1369l, z9);
                        if (!z8 && (A8 = cVar3.A(1701082227)) != null) {
                            z0.d B13 = A8.B(1701606260);
                            if (B13 == null) {
                                create = null;
                            } else {
                                C1521p c1521p5 = B13.f17908c;
                                c1521p5.J(8);
                                int e11 = e(c1521p5.k());
                                int B14 = c1521p5.B();
                                long[] jArr8 = new long[B14];
                                long[] jArr9 = new long[B14];
                                int i40 = 0;
                                while (i40 < B14) {
                                    int i41 = i34;
                                    jArr8[i40] = e11 == i41 ? c1521p5.C() : c1521p5.z();
                                    if (e11 == i41) {
                                        i15 = i40;
                                        k2 = c1521p5.r();
                                    } else {
                                        i15 = i40;
                                        k2 = c1521p5.k();
                                    }
                                    jArr9[i15] = k2;
                                    if (c1521p5.u() != 1) {
                                        throw new IllegalArgumentException("Unsupported media rate.");
                                    }
                                    c1521p5.K(2);
                                    i40 = i15 + 1;
                                    i34 = 1;
                                }
                                create = Pair.create(jArr8, jArr9);
                            }
                            if (create != null) {
                                long[] jArr10 = (long[]) create.first;
                                jArr2 = (long[]) create.second;
                                jArr = jArr10;
                                c1372o = (C1372o) i39.f14074d;
                                if (c1372o != null) {
                                    dVar2 = dVar;
                                } else {
                                    int i42 = g0Var.f4577c;
                                    if (i42 != 0) {
                                        z0.b bVar = new z0.b(i42);
                                        C1371n a4 = c1372o.a();
                                        C1340C c1340c = ((C1372o) i39.f14074d).l;
                                        a4.f16930k = c1340c != null ? c1340c.a(bVar) : new C1340C(bVar);
                                        c1372o2 = new C1372o(a4);
                                    } else {
                                        c1372o2 = c1372o;
                                    }
                                    dVar2 = dVar;
                                    pVar = new p(g0Var.f4576b, b11, z12, j13, U8, j20, c1372o2, i39.f14072b, (q[]) i39.f14073c, i39.f14071a, jArr, jArr2);
                                    pVar2 = (p) dVar2.apply(pVar);
                                    if (pVar2 != null) {
                                        arrayList2 = arrayList3;
                                        i19 = i33;
                                        b9 = -1;
                                        i33 = i19 + 1;
                                        cVar2 = cVar;
                                        arrayList3 = arrayList2;
                                        i32 = i9;
                                        b10 = b9;
                                    } else {
                                        z0.c A12 = cVar3.A(1835297121);
                                        A12.getClass();
                                        z0.c A13 = A12.A(1835626086);
                                        A13.getClass();
                                        z0.c A14 = A13.A(1937007212);
                                        A14.getClass();
                                        z0.d B15 = A14.B(1937011578);
                                        C1372o c1372o4 = pVar2.f16450g;
                                        if (B15 != null) {
                                            interfaceC1280c = new E.g(B15, c1372o4);
                                        } else {
                                            z0.d B16 = A14.B(1937013298);
                                            if (B16 == null) {
                                                throw C1342E.a(null, "Track has no sample table size information");
                                            }
                                            I1.e eVar = new I1.e();
                                            C1521p c1521p6 = B16.f17908c;
                                            eVar.f3233e = c1521p6;
                                            c1521p6.J(12);
                                            eVar.f3230b = c1521p6.B() & 255;
                                            eVar.f3229a = c1521p6.B();
                                            interfaceC1280c = eVar;
                                        }
                                        int b12 = interfaceC1280c.b();
                                        if (b12 == 0) {
                                            arrayList2 = arrayList3;
                                            i19 = i33;
                                            sVar = new s(pVar2, new long[0], new int[0], 0, new long[0], new int[0], 0L);
                                            b9 = -1;
                                        } else {
                                            if (pVar2.f16445b == 2) {
                                                long j21 = pVar2.f16449f;
                                                if (j21 > 0) {
                                                    C1371n a6 = c1372o4.a();
                                                    a6.f16941x = b12 / (j21 / 1000000.0f);
                                                    pVar2 = pVar2.a(new C1372o(a6));
                                                }
                                            }
                                            z0.d B17 = A14.B(1937007471);
                                            if (B17 == null) {
                                                B17 = A14.B(1668232756);
                                                B17.getClass();
                                                z10 = true;
                                            } else {
                                                z10 = false;
                                            }
                                            z0.d B18 = A14.B(1937011555);
                                            B18.getClass();
                                            z0.d B19 = A14.B(1937011827);
                                            B19.getClass();
                                            z0.d B20 = A14.B(1937011571);
                                            C1521p c1521p7 = B20 != null ? B20.f17908c : null;
                                            z0.d B21 = A14.B(1668576371);
                                            C1521p c1521p8 = B21 != null ? B21.f17908c : null;
                                            C1278a c1278a = new C1278a(B18.f17908c, B17.f17908c, z10);
                                            C1521p c1521p9 = B19.f17908c;
                                            c1521p9.J(12);
                                            int B22 = c1521p9.B() - 1;
                                            int B23 = c1521p9.B();
                                            int B24 = c1521p9.B();
                                            if (c1521p8 != null) {
                                                c1521p8.J(12);
                                                i16 = c1521p8.B();
                                            } else {
                                                i16 = 0;
                                            }
                                            if (c1521p7 != null) {
                                                c1521p7.J(12);
                                                i17 = c1521p7.B();
                                                if (i17 > 0) {
                                                    i18 = c1521p7.B() - 1;
                                                    a2 = interfaceC1280c.a();
                                                    C1372o c1372o5 = pVar2.f16450g;
                                                    c1521p = c1521p8;
                                                    String str4 = c1372o5.f16970n;
                                                    if (a2 == -1 && (("audio/raw".equals(str4) || "audio/g711-mlaw".equals(str4) || "audio/g711-alaw".equals(str4)) && B22 == 0 && i16 == 0 && i17 == 0)) {
                                                        int i43 = c1278a.f16328a;
                                                        long[] jArr11 = new long[i43];
                                                        int[] iArr5 = new int[i43];
                                                        while (c1278a.a()) {
                                                            int i44 = c1278a.f16329b;
                                                            jArr11[i44] = c1278a.f16331d;
                                                            iArr5[i44] = c1278a.f16330c;
                                                        }
                                                        long j22 = B24;
                                                        int i45 = 8192 / a2;
                                                        int i46 = 0;
                                                        for (int i47 = 0; i47 < i43; i47++) {
                                                            i46 += AbstractC1527v.f(iArr5[i47], i45);
                                                        }
                                                        jArr5 = new long[i46];
                                                        iArr2 = new int[i46];
                                                        long[] jArr12 = new long[i46];
                                                        iArr3 = new int[i46];
                                                        int i48 = 0;
                                                        int i49 = 0;
                                                        int i50 = 0;
                                                        int i51 = 0;
                                                        int i52 = 0;
                                                        while (i48 < i43) {
                                                            int i53 = iArr5[i48];
                                                            long j23 = jArr11[i48];
                                                            int i54 = i52;
                                                            int i55 = i43;
                                                            int i56 = i51;
                                                            int i57 = i54;
                                                            int i58 = i48;
                                                            int i59 = i53;
                                                            while (i59 > 0) {
                                                                int min = Math.min(i45, i59);
                                                                jArr5[i57] = j23;
                                                                int i60 = i59;
                                                                int i61 = a2 * min;
                                                                iArr2[i57] = i61;
                                                                int i62 = i50 + i61;
                                                                i56 = Math.max(i56, i61);
                                                                jArr12[i57] = i49 * j22;
                                                                iArr3[i57] = 1;
                                                                j23 += iArr2[i57];
                                                                i49 += min;
                                                                i57++;
                                                                i45 = i45;
                                                                i59 = i60 - min;
                                                                i50 = i62;
                                                            }
                                                            int i63 = i57;
                                                            i51 = i56;
                                                            i43 = i55;
                                                            i52 = i63;
                                                            i45 = i45;
                                                            i48 = i58 + 1;
                                                        }
                                                        long j24 = j22 * i49;
                                                        j16 = i50;
                                                        arrayList = arrayList3;
                                                        i19 = i33;
                                                        j15 = j24;
                                                        jArr4 = jArr12;
                                                        i27 = i51;
                                                        b9 = -1;
                                                    } else {
                                                        jArr3 = new long[b12];
                                                        iArr = new int[b12];
                                                        long[] jArr13 = new long[b12];
                                                        int[] iArr6 = new int[b12];
                                                        arrayList = arrayList3;
                                                        i19 = i33;
                                                        C1521p c1521p10 = c1521p7;
                                                        int i64 = i16;
                                                        int i65 = i17;
                                                        i20 = i18;
                                                        long j25 = 0;
                                                        long j26 = 0;
                                                        j14 = 0;
                                                        int i66 = 0;
                                                        int i67 = 0;
                                                        i21 = 0;
                                                        i22 = 0;
                                                        InterfaceC1280c interfaceC1280c2 = interfaceC1280c;
                                                        i23 = 0;
                                                        while (true) {
                                                            if (i23 < b12) {
                                                                i24 = i65;
                                                                i25 = B22;
                                                                iArr2 = iArr;
                                                                iArr3 = iArr6;
                                                                jArr4 = jArr13;
                                                                jArr5 = jArr3;
                                                                break;
                                                            }
                                                            boolean z14 = true;
                                                            while (i21 == 0) {
                                                                z14 = c1278a.a();
                                                                if (!z14) {
                                                                    break;
                                                                }
                                                                int i68 = i65;
                                                                long j27 = c1278a.f16331d;
                                                                i21 = c1278a.f16330c;
                                                                j14 = j27;
                                                                B22 = B22;
                                                                i65 = i68;
                                                                b12 = b12;
                                                            }
                                                            i28 = b12;
                                                            i24 = i65;
                                                            i25 = B22;
                                                            if (!z14) {
                                                                AbstractC1506a.A("BoxParsers", "Unexpected end of chunk data");
                                                                long[] copyOf = Arrays.copyOf(jArr3, i23);
                                                                int[] copyOf2 = Arrays.copyOf(iArr, i23);
                                                                jArr4 = Arrays.copyOf(jArr13, i23);
                                                                jArr5 = copyOf;
                                                                iArr2 = copyOf2;
                                                                iArr3 = Arrays.copyOf(iArr6, i23);
                                                                b12 = i23;
                                                                break;
                                                            }
                                                            if (c1521p != null) {
                                                                int i69 = i22;
                                                                while (i69 == 0 && i64 > 0) {
                                                                    i69 = c1521p.B();
                                                                    i66 = c1521p.k();
                                                                    i64--;
                                                                }
                                                                i22 = i69 - 1;
                                                            }
                                                            jArr3[i23] = j14;
                                                            int c9 = interfaceC1280c2.c();
                                                            iArr[i23] = c9;
                                                            j25 += c9;
                                                            if (c9 > i67) {
                                                                i67 = c9;
                                                            }
                                                            jArr13[i23] = j26 + i66;
                                                            iArr6[i23] = c1521p10 == null ? 1 : 0;
                                                            if (i23 == i20) {
                                                                iArr6[i23] = 1;
                                                                i65 = i24 - 1;
                                                                if (i65 > 0) {
                                                                    c1521p10.getClass();
                                                                    i20 = c1521p10.B() - 1;
                                                                }
                                                            } else {
                                                                i65 = i24;
                                                            }
                                                            j26 += B24;
                                                            B23--;
                                                            if (B23 != 0 || i25 <= 0) {
                                                                B22 = i25;
                                                            } else {
                                                                B23 = c1521p9.B();
                                                                B24 = c1521p9.k();
                                                                B22 = i25 - 1;
                                                            }
                                                            j14 += iArr[i23];
                                                            i21--;
                                                            i23++;
                                                            i20 = i20;
                                                            jArr3 = jArr3;
                                                            b12 = i28;
                                                        }
                                                        i26 = i21;
                                                        long j28 = j26 + i66;
                                                        if (c1521p != null) {
                                                            while (i64 > 0) {
                                                                if (c1521p.B() != 0) {
                                                                    z11 = false;
                                                                    b9 = -1;
                                                                    break;
                                                                }
                                                                c1521p.k();
                                                                i64--;
                                                            }
                                                        }
                                                        b9 = -1;
                                                        z11 = true;
                                                        if (i24 == 0 || B23 != 0 || i26 != 0 || i25 != 0 || i22 != 0 || !z11) {
                                                            StringBuilder sb = new StringBuilder("Inconsistent stbl box for track ");
                                                            sb.append(pVar2.f16444a);
                                                            sb.append(": remainingSynchronizationSamples ");
                                                            sb.append(i24);
                                                            sb.append(", remainingSamplesAtTimestampDelta ");
                                                            sb.append(B23);
                                                            sb.append(", remainingSamplesInChunk ");
                                                            sb.append(i26);
                                                            sb.append(", remainingTimestampDeltaChanges ");
                                                            sb.append(i25);
                                                            sb.append(", remainingSamplesAtTimestampOffset ");
                                                            sb.append(i22);
                                                            sb.append(z11 ? ", ctts invalid" : StringUtils.EMPTY);
                                                            AbstractC1506a.A("BoxParsers", sb.toString());
                                                        }
                                                        j15 = j28;
                                                        i27 = i67;
                                                        j16 = j25;
                                                    }
                                                    long[] jArr14 = jArr5;
                                                    int[] iArr7 = iArr3;
                                                    int[] iArr8 = iArr2;
                                                    j17 = pVar2.f16449f;
                                                    if (j17 > 0) {
                                                        long U9 = AbstractC1527v.U(j16 * 8, 1000000L, j17, RoundingMode.HALF_DOWN);
                                                        if (U9 > 0 && U9 < 2147483647L) {
                                                            C1371n a9 = c1372o5.a();
                                                            a9.f16927h = (int) U9;
                                                            pVar2 = pVar2.a(new C1372o(a9));
                                                        }
                                                    }
                                                    RoundingMode roundingMode = RoundingMode.DOWN;
                                                    long U10 = AbstractC1527v.U(j15, 1000000L, pVar2.f16446c, roundingMode);
                                                    long j29 = pVar2.f16446c;
                                                    jArr6 = pVar2.f16452i;
                                                    if (jArr6 != null) {
                                                        AbstractC1527v.T(jArr4, j29);
                                                        sVar2 = new s(pVar2, jArr14, iArr8, i27, jArr4, iArr7, U10);
                                                    } else {
                                                        int length = jArr6.length;
                                                        C1372o c1372o6 = pVar2.f16450g;
                                                        int i70 = pVar2.f16445b;
                                                        long[] jArr15 = pVar2.f16453j;
                                                        if (length == 1 && i70 == 1 && jArr4.length >= 2) {
                                                            jArr15.getClass();
                                                            long j30 = jArr15[0];
                                                            jArr7 = jArr15;
                                                            i29 = i70;
                                                            long U11 = j30 + AbstractC1527v.U(jArr6[0], pVar2.f16446c, pVar2.f16447d, roundingMode);
                                                            int length2 = jArr4.length - 1;
                                                            int i71 = AbstractC1527v.i(4, 0, length2);
                                                            int i72 = AbstractC1527v.i(jArr4.length - 4, 0, length2);
                                                            long j31 = jArr4[0];
                                                            if (j31 <= j30 && j30 < jArr4[i71] && jArr4[i72] < U11 && U11 <= j15) {
                                                                long j32 = j15 - U11;
                                                                long U12 = AbstractC1527v.U(j30 - j31, c1372o6.f16950G, pVar2.f16446c, roundingMode);
                                                                c1372o3 = c1372o6;
                                                                j18 = j15;
                                                                long U13 = AbstractC1527v.U(j32, c1372o6.f16950G, pVar2.f16446c, roundingMode);
                                                                if ((U12 != 0 || U13 != 0) && U12 <= 2147483647L && U13 <= 2147483647L) {
                                                                    yVar.f8401a = (int) U12;
                                                                    yVar.f8402b = (int) U13;
                                                                    AbstractC1527v.T(jArr4, j29);
                                                                    sVar2 = new s(pVar2, jArr14, iArr8, i27, jArr4, iArr7, AbstractC1527v.U(jArr6[0], 1000000L, pVar2.f16447d, roundingMode));
                                                                }
                                                            } else {
                                                                j18 = j15;
                                                                c1372o3 = c1372o6;
                                                            }
                                                        } else {
                                                            j18 = j15;
                                                            c1372o3 = c1372o6;
                                                            i29 = i70;
                                                            jArr7 = jArr15;
                                                        }
                                                        int i73 = 1;
                                                        if (jArr6.length == 1) {
                                                            if (jArr6[0] == 0) {
                                                                jArr7.getClass();
                                                                long j33 = jArr7[0];
                                                                for (int i74 = 0; i74 < jArr4.length; i74++) {
                                                                    jArr4[i74] = AbstractC1527v.U(jArr4[i74] - j33, 1000000L, pVar2.f16446c, RoundingMode.DOWN);
                                                                }
                                                                arrayList2 = arrayList;
                                                                sVar = new s(pVar2, jArr14, iArr8, i27, jArr4, iArr7, AbstractC1527v.U(j18 - j33, 1000000L, pVar2.f16446c, RoundingMode.DOWN));
                                                            } else {
                                                                i73 = 1;
                                                            }
                                                        }
                                                        int i75 = i29;
                                                        boolean z15 = i75 == i73;
                                                        int[] iArr9 = new int[jArr6.length];
                                                        int[] iArr10 = new int[jArr6.length];
                                                        jArr7.getClass();
                                                        int i76 = 0;
                                                        boolean z16 = false;
                                                        int i77 = 0;
                                                        int i78 = 0;
                                                        while (i76 < jArr6.length) {
                                                            int[] iArr11 = iArr9;
                                                            long j34 = jArr7[i76];
                                                            if (j34 != -1) {
                                                                iArr4 = iArr10;
                                                                i30 = i76;
                                                                long U14 = AbstractC1527v.U(jArr6[i76], pVar2.f16446c, pVar2.f16447d, RoundingMode.DOWN);
                                                                iArr11[i30] = AbstractC1527v.e(jArr4, j34, true);
                                                                long j35 = j34 + U14;
                                                                iArr4[i30] = AbstractC1527v.a(jArr4, j35, z15);
                                                                int i79 = iArr11[i30];
                                                                while (true) {
                                                                    i31 = iArr11[i30];
                                                                    if (i31 < 0 || (iArr7[i31] & 1) != 0) {
                                                                        break;
                                                                    }
                                                                    iArr11[i30] = i31 - 1;
                                                                }
                                                                if (i31 < 0) {
                                                                    iArr11[i30] = i79;
                                                                    while (true) {
                                                                        int i80 = iArr11[i30];
                                                                        if (i80 >= iArr4[i30] || (iArr7[i80] & 1) != 0) {
                                                                            break;
                                                                        }
                                                                        iArr11[i30] = i80 + 1;
                                                                    }
                                                                }
                                                                if (i75 == 2 && iArr11[i30] != iArr4[i30]) {
                                                                    while (true) {
                                                                        int i81 = iArr4[i30];
                                                                        if (i81 >= jArr4.length - 1) {
                                                                            break;
                                                                        }
                                                                        int i82 = i81 + 1;
                                                                        if (jArr4[i82] > j35) {
                                                                            break;
                                                                        }
                                                                        iArr4[i30] = i82;
                                                                    }
                                                                }
                                                                int i83 = iArr4[i30];
                                                                int i84 = iArr11[i30];
                                                                int i85 = (i83 - i84) + i77;
                                                                boolean z17 = i78 != i84;
                                                                i78 = i83;
                                                                z16 = z17 | z16;
                                                                i77 = i85;
                                                            } else {
                                                                iArr4 = iArr10;
                                                                i30 = i76;
                                                            }
                                                            i76 = i30 + 1;
                                                            iArr9 = iArr11;
                                                            iArr10 = iArr4;
                                                        }
                                                        int[] iArr12 = iArr9;
                                                        int[] iArr13 = iArr10;
                                                        boolean z18 = (i77 != b12) | z16;
                                                        long[] jArr16 = z18 ? new long[i77] : jArr14;
                                                        int[] iArr14 = z18 ? new int[i77] : iArr8;
                                                        if (z18) {
                                                            i27 = 0;
                                                        }
                                                        int[] iArr15 = z18 ? new int[i77] : iArr7;
                                                        long[] jArr17 = new long[i77];
                                                        int i86 = 0;
                                                        boolean z19 = false;
                                                        int i87 = 0;
                                                        long j36 = 0;
                                                        int i88 = i27;
                                                        while (i86 < jArr6.length) {
                                                            long j37 = jArr7[i86];
                                                            boolean z20 = z18;
                                                            int i89 = iArr12[i86];
                                                            long[] jArr18 = jArr4;
                                                            int i90 = iArr13[i86];
                                                            long[] jArr19 = jArr6;
                                                            if (z20) {
                                                                int i91 = i90 - i89;
                                                                System.arraycopy(jArr14, i89, jArr16, i87, i91);
                                                                System.arraycopy(iArr8, i89, iArr14, i87, i91);
                                                                System.arraycopy(iArr7, i89, iArr15, i87, i91);
                                                            }
                                                            int i92 = i88;
                                                            while (i89 < i90) {
                                                                RoundingMode roundingMode2 = RoundingMode.DOWN;
                                                                int i93 = i89;
                                                                long[] jArr20 = jArr16;
                                                                long U15 = AbstractC1527v.U(j36, 1000000L, pVar2.f16447d, roundingMode2);
                                                                long U16 = AbstractC1527v.U(jArr18[i93] - j37, 1000000L, pVar2.f16446c, roundingMode2);
                                                                if (U16 < 0) {
                                                                    z19 = true;
                                                                }
                                                                jArr17[i87] = U15 + U16;
                                                                if (z20 && iArr14[i87] > i92) {
                                                                    i92 = iArr8[i93];
                                                                }
                                                                i87++;
                                                                i89 = i93 + 1;
                                                                jArr16 = jArr20;
                                                            }
                                                            j36 += jArr19[i86];
                                                            i86++;
                                                            i88 = i92;
                                                            z18 = z20;
                                                            jArr6 = jArr19;
                                                            jArr4 = jArr18;
                                                        }
                                                        long[] jArr21 = jArr16;
                                                        long U17 = AbstractC1527v.U(j36, 1000000L, pVar2.f16447d, RoundingMode.DOWN);
                                                        if (z19) {
                                                            C1371n a10 = c1372o3.a();
                                                            a10.f16936s = true;
                                                            pVar2 = pVar2.a(new C1372o(a10));
                                                        }
                                                        arrayList2 = arrayList;
                                                        sVar = new s(pVar2, jArr21, iArr14, i88, jArr17, iArr15, U17);
                                                    }
                                                    arrayList2 = arrayList;
                                                    sVar = sVar2;
                                                } else {
                                                    c1521p7 = null;
                                                }
                                            } else {
                                                i17 = 0;
                                            }
                                            i18 = -1;
                                            a2 = interfaceC1280c.a();
                                            C1372o c1372o52 = pVar2.f16450g;
                                            c1521p = c1521p8;
                                            String str42 = c1372o52.f16970n;
                                            if (a2 == -1) {
                                            }
                                            jArr3 = new long[b12];
                                            iArr = new int[b12];
                                            long[] jArr132 = new long[b12];
                                            int[] iArr62 = new int[b12];
                                            arrayList = arrayList3;
                                            i19 = i33;
                                            C1521p c1521p102 = c1521p7;
                                            int i642 = i16;
                                            int i652 = i17;
                                            i20 = i18;
                                            long j252 = 0;
                                            long j262 = 0;
                                            j14 = 0;
                                            int i662 = 0;
                                            int i672 = 0;
                                            i21 = 0;
                                            i22 = 0;
                                            InterfaceC1280c interfaceC1280c22 = interfaceC1280c;
                                            i23 = 0;
                                            while (true) {
                                                if (i23 < b12) {
                                                }
                                                j14 += iArr[i23];
                                                i21--;
                                                i23++;
                                                i20 = i20;
                                                jArr3 = jArr3;
                                                b12 = i28;
                                            }
                                            i26 = i21;
                                            long j282 = j262 + i662;
                                            if (c1521p != null) {
                                            }
                                            b9 = -1;
                                            z11 = true;
                                            if (i24 == 0) {
                                            }
                                            StringBuilder sb2 = new StringBuilder("Inconsistent stbl box for track ");
                                            sb2.append(pVar2.f16444a);
                                            sb2.append(": remainingSynchronizationSamples ");
                                            sb2.append(i24);
                                            sb2.append(", remainingSamplesAtTimestampDelta ");
                                            sb2.append(B23);
                                            sb2.append(", remainingSamplesInChunk ");
                                            sb2.append(i26);
                                            sb2.append(", remainingTimestampDeltaChanges ");
                                            sb2.append(i25);
                                            sb2.append(", remainingSamplesAtTimestampOffset ");
                                            sb2.append(i22);
                                            sb2.append(z11 ? ", ctts invalid" : StringUtils.EMPTY);
                                            AbstractC1506a.A("BoxParsers", sb2.toString());
                                            j15 = j282;
                                            i27 = i672;
                                            j16 = j252;
                                            long[] jArr142 = jArr5;
                                            int[] iArr72 = iArr3;
                                            int[] iArr82 = iArr2;
                                            j17 = pVar2.f16449f;
                                            if (j17 > 0) {
                                            }
                                            RoundingMode roundingMode3 = RoundingMode.DOWN;
                                            long U102 = AbstractC1527v.U(j15, 1000000L, pVar2.f16446c, roundingMode3);
                                            long j292 = pVar2.f16446c;
                                            jArr6 = pVar2.f16452i;
                                            if (jArr6 != null) {
                                            }
                                            arrayList2 = arrayList;
                                            sVar = sVar2;
                                        }
                                        arrayList2.add(sVar);
                                    }
                                }
                            }
                        }
                        jArr = null;
                        jArr2 = null;
                        c1372o = (C1372o) i39.f14074d;
                        if (c1372o != null) {
                        }
                    }
                    i11 = i10;
                    c1521p3.K(16);
                    short u62 = c1521p3.u();
                    c1521p3.K(2);
                    g0 g0Var2 = new g0(k9, j11, D8, i11, u62, c1521p3.u());
                    if (j9 != -9223372036854775807L) {
                    }
                    long j192 = g(B9.f17908c).f17913c;
                    if (j12 != -9223372036854775807L) {
                    }
                    z0.c A102 = A9.A(1835626086);
                    A102.getClass();
                    z0.c A112 = A102.A(1937007212);
                    A112.getClass();
                    z0.d B122 = A9.B(1835296868);
                    B122.getClass();
                    C1521p c1521p42 = B122.f17908c;
                    c1521p42.J(8);
                    int e102 = e(c1521p42.k());
                    c1521p42.K(e102 != 0 ? 8 : 16);
                    long z122 = c1521p42.z();
                    int i382 = c1521p42.f17718b;
                    if (e102 != 0) {
                    }
                    i13 = 0;
                    while (true) {
                        if (i13 < i12) {
                        }
                        i13++;
                    }
                    long j202 = j10;
                    int D92 = c1521p42.D();
                    char[] cArr2 = {(char) (((D92 >> 10) & 31) + 96), (char) (((D92 >> 5) & 31) + 96), (char) ((D92 & 31) + 96)};
                    while (i14 < 3) {
                    }
                    str = new String(cArr2);
                    B8 = A112.B(1937011556);
                    if (B8 != null) {
                    }
                }
                pVar = null;
                pVar2 = (p) dVar2.apply(pVar);
                if (pVar2 != null) {
                }
            }
            i33 = i19 + 1;
            cVar2 = cVar;
            arrayList3 = arrayList2;
            i32 = i9;
            b10 = b9;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01bc, code lost:
    
        r3.J(r15);
        r17 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01a6, code lost:
    
        r3.J(r9);
        r3.K(16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01b8, code lost:
    
        r4 = new o1.l(r0, r4, r3.t(r11 - 16));
        r17 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x01c1, code lost:
    
        r17 = r6 ? 1 : 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x023f, code lost:
    
        y0.AbstractC1506a.l("MetadataUtil", "Skipped unknown metadata entry: " + B0.a.k(r9));
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0252, code lost:
    
        r3.J(r15);
        r4 = null;
        r17 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x007b, code lost:
    
        r0 = o1.k.a(u1.o.h(r3) - 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0084, code lost:
    
        if (r0 == null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0086, code lost:
    
        r4 = new o1.o("TCON", r13, x4.AbstractC1451L.H(r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0090, code lost:
    
        y0.AbstractC1506a.A("MetadataUtil", "Failed to parse standard genre code");
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0095, code lost:
    
        r4 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x00aa, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0273, code lost:
    
        r3.J(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0276, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0071, code lost:
    
        r17 = r6 ? 1 : 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x01c6, code lost:
    
        r0 = 16777215 & r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x01cd, code lost:
    
        if (r0 != 6516084) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x01cf, code lost:
    
        r4 = u1.o.e(r9, r3);
        r17 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x01d7, code lost:
    
        if (r0 == 7233901) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x01dc, code lost:
    
        if (r0 != 7631467) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x01e3, code lost:
    
        if (r0 == 6516589) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x01e8, code lost:
    
        if (r0 != 7828084) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x01ef, code lost:
    
        if (r0 != 6578553) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x01f1, code lost:
    
        r4 = u1.o.k(r9, "TDRC", r3);
        r17 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x01fb, code lost:
    
        if (r0 != 4280916) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x01fd, code lost:
    
        r4 = u1.o.k(r9, "TPE1", r3);
        r17 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0046, code lost:
    
        r3.J(r10);
        r10 = r10 + r14;
        r3.K(r4);
        r1 = new java.util.ArrayList();
        r6 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0207, code lost:
    
        if (r0 != 7630703) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0209, code lost:
    
        r4 = u1.o.k(r9, "TSSE", r3);
        r17 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0213, code lost:
    
        if (r0 != 6384738) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0215, code lost:
    
        r4 = u1.o.k(r9, "TALB", r3);
        r17 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x021f, code lost:
    
        if (r0 != 7108978) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0221, code lost:
    
        r4 = u1.o.k(r9, "USLT", r3);
        r17 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x022b, code lost:
    
        if (r0 != 6776174) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0052, code lost:
    
        r9 = r3.f17718b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x022d, code lost:
    
        r4 = u1.o.k(r9, "TCON", r3);
        r17 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0232, code lost:
    
        r17 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0235, code lost:
    
        if (r0 != 6779504) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0237, code lost:
    
        r4 = u1.o.k(r9, "TIT1", r3);
        r17 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0257, code lost:
    
        r4 = u1.o.k(r9, "TCOM", r3);
        r17 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x025f, code lost:
    
        r4 = u1.o.k(r9, "TIT2", r3);
        r17 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0277, code lost:
    
        r17 = r6 ? 1 : 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x027d, code lost:
    
        if (r1.isEmpty() == false) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0054, code lost:
    
        if (r9 >= r10) goto L230;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x0281, code lost:
    
        r13 = new v0.C1340C(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0056, code lost:
    
        r15 = r3.k() + r9;
        r9 = r3.k();
        r4 = (r9 >> 24) & 255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x006b, code lost:
    
        if (r4 == 169) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x006f, code lost:
    
        if (r4 != 253) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0079, code lost:
    
        if (r9 != 1735291493) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a1, code lost:
    
        if (r9 != 1684632427) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00a3, code lost:
    
        r4 = u1.o.g(r9, "TPOS", r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0096, code lost:
    
        r3.J(r15);
        r17 = r6 ? 1 : 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0267, code lost:
    
        if (r4 == null) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0269, code lost:
    
        r1.add(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x026c, code lost:
    
        r6 = r17;
        r13 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00b0, code lost:
    
        if (r9 != 1953655662) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00b2, code lost:
    
        r4 = u1.o.g(r9, "TRCK", r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00bc, code lost:
    
        if (r9 != 1953329263) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00be, code lost:
    
        r4 = u1.o.i(r9, "TBPM", r3, true, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00c8, code lost:
    
        if (r9 != 1668311404) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ca, code lost:
    
        r4 = u1.o.i(r9, "TCMP", r3, true, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00d4, code lost:
    
        if (r9 != 1668249202) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00d6, code lost:
    
        r4 = u1.o.f(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00de, code lost:
    
        if (r9 != 1631670868) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00e0, code lost:
    
        r4 = u1.o.k(r9, "TPE2", r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00ea, code lost:
    
        if (r9 != 1936682605) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00ec, code lost:
    
        r4 = u1.o.k(r9, "TSOT", r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00f6, code lost:
    
        if (r9 != 1936679276) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00f8, code lost:
    
        r4 = u1.o.k(r9, "TSOA", r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0102, code lost:
    
        if (r9 != 1936679282) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0104, code lost:
    
        r4 = u1.o.k(r9, "TSOP", r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x010e, code lost:
    
        if (r9 != 1936679265) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0110, code lost:
    
        r4 = u1.o.k(r9, "TSO2", r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x011b, code lost:
    
        if (r9 != 1936679791) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x011d, code lost:
    
        r4 = u1.o.k(r9, "TSOC", r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0128, code lost:
    
        if (r9 != 1920233063) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x012a, code lost:
    
        r4 = u1.o.i(r9, "ITUNESADVISORY", r3, r6, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0135, code lost:
    
        if (r9 != 1885823344) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0137, code lost:
    
        r4 = u1.o.i(r9, "ITUNESGAPLESS", r3, r6, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0142, code lost:
    
        if (r9 != 1936683886) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0144, code lost:
    
        r4 = u1.o.k(r9, "TVSHOWSORT", r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x014f, code lost:
    
        if (r9 != 1953919848) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0151, code lost:
    
        r4 = u1.o.k(r9, "TVSHOW", r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x015c, code lost:
    
        if (r9 != 757935405) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x015e, code lost:
    
        r0 = r13;
        r4 = r0;
        r9 = -1;
        r11 = -1;
        r6 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0162, code lost:
    
        r12 = r3.f17718b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0164, code lost:
    
        if (r12 >= r15) goto L233;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0166, code lost:
    
        r14 = r3.k();
        r13 = r3.k();
        r17 = r6;
        r3.K(4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0177, code lost:
    
        if (r13 != 1835360622) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0179, code lost:
    
        r0 = r3.t(r14 - 12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0198, code lost:
    
        r6 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0183, code lost:
    
        if (r13 != 1851878757) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0185, code lost:
    
        r4 = r3.t(r14 - 12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x018f, code lost:
    
        if (r13 != 1684108385) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0191, code lost:
    
        r9 = r12;
        r11 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0193, code lost:
    
        r3.K(r14 - 12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x019c, code lost:
    
        r17 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x019e, code lost:
    
        if (r0 == null) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01a0, code lost:
    
        if (r4 == null) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01a3, code lost:
    
        if (r9 != (-1)) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01bb, code lost:
    
        r4 = null;
        r17 = r17;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:199:0x033a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C1340C k(z0.d dVar) {
        int i9;
        int i10;
        C1340C c1340c;
        C1340C b9;
        z0.e eVar;
        InterfaceC1339B[] interfaceC1339BArr;
        C1340C c1340c2;
        int i11;
        char c3;
        C1521p c1521p = dVar.f17908c;
        int i12 = 8;
        c1521p.J(8);
        int i13 = 0;
        C1340C c1340c3 = new C1340C(new InterfaceC1339B[0]);
        while (c1521p.a() >= i12) {
            int i14 = c1521p.f17718b;
            int k2 = c1521p.k();
            int k8 = c1521p.k();
            String str = null;
            if (k8 == 1835365473) {
                c1521p.J(i14);
                int i15 = i14 + k2;
                c1521p.K(i12);
                a(c1521p);
                int i16 = i13;
                while (true) {
                    int i17 = c1521p.f17718b;
                    if (i17 >= i15) {
                        i9 = i16 == true ? 1 : 0;
                        c3 = '\f';
                        break;
                    }
                    int k9 = c1521p.k();
                    c3 = '\f';
                    if (c1521p.k() == 1768715124) {
                        break;
                    }
                    int i18 = i16 == true ? 1 : 0;
                    c1521p.J(i17 + k9);
                    i16 = i18;
                    i12 = 8;
                    str = null;
                }
                C1340C c1340c4 = null;
                c1340c3 = c1340c3.b(c1340c4);
                i10 = 8;
            } else {
                i9 = i13 == true ? 1 : 0;
                if (k8 == 1936553057) {
                    c1521p.J(i14);
                    int i19 = i14 + k2;
                    c1521p.K(12);
                    while (true) {
                        int i20 = c1521p.f17718b;
                        if (i20 >= i19) {
                            i10 = 8;
                            break;
                        }
                        int k10 = c1521p.k();
                        if (c1521p.k() != 1935766900) {
                            c1521p.J(i20 + k10);
                        } else if (k10 < 16) {
                            c1340c2 = null;
                            i10 = 8;
                        } else {
                            c1521p.K(4);
                            int i21 = -1;
                            int i22 = i9;
                            int i23 = i22;
                            while (i22 < 2) {
                                int x8 = c1521p.x();
                                int x9 = c1521p.x();
                                if (x8 == 0) {
                                    i21 = x9;
                                } else if (x8 == 1) {
                                    i23 = x9;
                                }
                                i22++;
                            }
                            if (i21 == 12) {
                                i11 = 240;
                            } else if (i21 == 13) {
                                i11 = 120;
                            } else if (i21 != 21) {
                                i11 = -2147483647;
                            } else {
                                i10 = 8;
                                if (c1521p.a() >= 8 && c1521p.f17718b + 8 <= i19) {
                                    int k11 = c1521p.k();
                                    int k12 = c1521p.k();
                                    if (k11 >= 12 && k12 == 1936877170) {
                                        i11 = c1521p.y();
                                        if (i11 != -2147483647) {
                                            C1058d c1058d = new C1058d(i11, i23);
                                            InterfaceC1339B[] interfaceC1339BArr2 = new InterfaceC1339B[1];
                                            interfaceC1339BArr2[i9] = c1058d;
                                            c1340c2 = new C1340C(interfaceC1339BArr2);
                                        }
                                    }
                                }
                                i11 = -2147483647;
                                if (i11 != -2147483647) {
                                }
                            }
                            i10 = 8;
                            if (i11 != -2147483647) {
                            }
                        }
                    }
                    c1340c2 = null;
                    b9 = c1340c3.b(c1340c2);
                } else {
                    i10 = 8;
                    if (k8 == -1451722374) {
                        short u6 = c1521p.u();
                        c1521p.K(2);
                        String v9 = c1521p.v(u6, StandardCharsets.UTF_8);
                        int max = Math.max(v9.lastIndexOf(43), v9.lastIndexOf(45));
                        try {
                            try {
                                eVar = new z0.e(Float.parseFloat(v9.substring(i9, max)), Float.parseFloat(v9.substring(max, v9.length() - 1)));
                                interfaceC1339BArr = new InterfaceC1339B[1];
                                i9 = 0;
                            } catch (IndexOutOfBoundsException | NumberFormatException unused) {
                                i9 = 0;
                            }
                        } catch (IndexOutOfBoundsException | NumberFormatException unused2) {
                            i9 = i9;
                        }
                        try {
                            interfaceC1339BArr[0] = eVar;
                            c1340c = new C1340C(interfaceC1339BArr);
                        } catch (IndexOutOfBoundsException | NumberFormatException unused3) {
                            c1340c = null;
                            b9 = c1340c3.b(c1340c);
                            c1340c3 = b9;
                            c1521p.J(i14 + k2);
                            i12 = i10;
                            i13 = i9;
                        }
                        b9 = c1340c3.b(c1340c);
                    }
                }
                c1340c3 = b9;
            }
            c1521p.J(i14 + k2);
            i12 = i10;
            i13 = i9;
        }
        return c1340c3;
    }
}
