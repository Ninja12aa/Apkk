package u1;

import a1.G;
import a7.C0363a;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import java.util.UUID;
import o1.C1023a;
import o1.C1027e;
import org.apache.tika.utils.StringUtils;
import u7.AbstractC1330t;
import v0.AbstractC1341D;
import v0.C1340C;
import v0.C1371n;
import v0.InterfaceC1339B;
import x4.AbstractC1451L;
import y0.AbstractC1506a;
import y0.C1521p;
import z0.C1550a;

/* loaded from: classes.dex */
public abstract class o {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f16443a = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};

    public static byte[] a(UUID uuid, UUID[] uuidArr, byte[] bArr) {
        int length = (bArr != null ? bArr.length : 0) + 32;
        if (uuidArr != null) {
            length += (uuidArr.length * 16) + 4;
        }
        ByteBuffer allocate = ByteBuffer.allocate(length);
        allocate.putInt(length);
        allocate.putInt(1886614376);
        allocate.putInt(uuidArr != null ? 16777216 : 0);
        allocate.putLong(uuid.getMostSignificantBits());
        allocate.putLong(uuid.getLeastSignificantBits());
        if (uuidArr != null) {
            allocate.putInt(uuidArr.length);
            for (UUID uuid2 : uuidArr) {
                allocate.putLong(uuid2.getMostSignificantBits());
                allocate.putLong(uuid2.getLeastSignificantBits());
            }
        }
        if (bArr == null || bArr.length == 0) {
            allocate.putInt(0);
        } else {
            allocate.putInt(bArr.length);
            allocate.put(bArr);
        }
        return allocate.array();
    }

    public static C1550a b(C1340C c1340c, String str) {
        int i9 = 0;
        while (true) {
            InterfaceC1339B[] interfaceC1339BArr = c1340c.f16755a;
            if (i9 >= interfaceC1339BArr.length) {
                return null;
            }
            InterfaceC1339B interfaceC1339B = interfaceC1339BArr[i9];
            if (interfaceC1339B instanceof C1550a) {
                C1550a c1550a = (C1550a) interfaceC1339B;
                if (c1550a.f17900a.equals(str)) {
                    return c1550a;
                }
            }
            i9++;
        }
    }

    public static String c(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        boolean z8 = false;
        String str = null;
        while (it.hasNext()) {
            String str2 = ((s) it.next()).f16475a.f16450g.f16970n;
            if (AbstractC1341D.m(str2)) {
                return "video/mp4";
            }
            if (AbstractC1341D.i(str2)) {
                z8 = true;
            } else if (AbstractC1341D.k(str2)) {
                if (Objects.equals(str2, "image/heic")) {
                    str = "image/heif";
                } else if (Objects.equals(str2, "image/avif")) {
                    str = "image/avif";
                }
            }
        }
        return z8 ? "audio/mp4" : str != null ? str : "application/mp4";
    }

    public static boolean d(int i9, boolean z8) {
        if ((i9 >>> 8) == 3368816) {
            return true;
        }
        if (i9 == 1751476579 && z8) {
            return true;
        }
        int[] iArr = f16443a;
        for (int i10 = 0; i10 < 29; i10++) {
            if (iArr[i10] == i9) {
                return true;
            }
        }
        return false;
    }

    public static C1027e e(int i9, C1521p c1521p) {
        int k2 = c1521p.k();
        if (c1521p.k() == 1684108385) {
            c1521p.K(8);
            String t5 = c1521p.t(k2 - 16);
            return new C1027e("und", t5, t5);
        }
        AbstractC1506a.A("MetadataUtil", "Failed to parse comment attribute: " + B0.a.k(i9));
        return null;
    }

    public static C1023a f(C1521p c1521p) {
        int k2 = c1521p.k();
        if (c1521p.k() != 1684108385) {
            AbstractC1506a.A("MetadataUtil", "Failed to parse cover art attribute");
            return null;
        }
        int k8 = c1521p.k();
        byte[] bArr = d.f16338a;
        int i9 = k8 & 16777215;
        String str = i9 == 13 ? "image/jpeg" : i9 == 14 ? "image/png" : null;
        if (str == null) {
            AbstractC1330t.i("Unrecognized cover art flags: ", i9, "MetadataUtil");
            return null;
        }
        c1521p.K(4);
        int i10 = k2 - 16;
        byte[] bArr2 = new byte[i10];
        c1521p.i(bArr2, 0, i10);
        return new C1023a(3, str, null, bArr2);
    }

    public static o1.o g(int i9, String str, C1521p c1521p) {
        int k2 = c1521p.k();
        if (c1521p.k() == 1684108385 && k2 >= 22) {
            c1521p.K(10);
            int D8 = c1521p.D();
            if (D8 > 0) {
                String i10 = h.e.i(D8, StringUtils.EMPTY);
                int D9 = c1521p.D();
                if (D9 > 0) {
                    i10 = i10 + "/" + D9;
                }
                return new o1.o(str, null, AbstractC1451L.H(i10));
            }
        }
        AbstractC1506a.A("MetadataUtil", "Failed to parse index/count attribute: " + B0.a.k(i9));
        return null;
    }

    public static int h(C1521p c1521p) {
        int k2 = c1521p.k();
        if (c1521p.k() == 1684108385) {
            c1521p.K(8);
            int i9 = k2 - 16;
            if (i9 == 1) {
                return c1521p.x();
            }
            if (i9 == 2) {
                return c1521p.D();
            }
            if (i9 == 3) {
                return c1521p.A();
            }
            if (i9 == 4 && (c1521p.h() & 128) == 0) {
                return c1521p.B();
            }
        }
        AbstractC1506a.A("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    public static o1.j i(int i9, String str, C1521p c1521p, boolean z8, boolean z9) {
        int h9 = h(c1521p);
        if (z9) {
            h9 = Math.min(1, h9);
        }
        if (h9 >= 0) {
            return z8 ? new o1.o(str, null, AbstractC1451L.H(Integer.toString(h9))) : new C1027e("und", str, Integer.toString(h9));
        }
        AbstractC1506a.A("MetadataUtil", "Failed to parse uint8 attribute: " + B0.a.k(i9));
        return null;
    }

    public static C0363a j(byte[] bArr) {
        UUID[] uuidArr;
        C1521p c1521p = new C1521p(bArr);
        if (c1521p.f17719c < 32) {
            return null;
        }
        c1521p.J(0);
        int a2 = c1521p.a();
        int k2 = c1521p.k();
        if (k2 != a2) {
            AbstractC1506a.A("PsshAtomUtil", "Advertised atom size (" + k2 + ") does not match buffer size: " + a2);
            return null;
        }
        int k8 = c1521p.k();
        if (k8 != 1886614376) {
            AbstractC1330t.i("Atom type is not pssh: ", k8, "PsshAtomUtil");
            return null;
        }
        int e9 = d.e(c1521p.k());
        if (e9 > 1) {
            AbstractC1330t.i("Unsupported pssh version: ", e9, "PsshAtomUtil");
            return null;
        }
        UUID uuid = new UUID(c1521p.r(), c1521p.r());
        if (e9 == 1) {
            int B8 = c1521p.B();
            uuidArr = new UUID[B8];
            for (int i9 = 0; i9 < B8; i9++) {
                uuidArr[i9] = new UUID(c1521p.r(), c1521p.r());
            }
        } else {
            uuidArr = null;
        }
        int B9 = c1521p.B();
        int a4 = c1521p.a();
        if (B9 == a4) {
            byte[] bArr2 = new byte[B9];
            c1521p.i(bArr2, 0, B9);
            return new C0363a(uuid, e9, bArr2, uuidArr);
        }
        AbstractC1506a.A("PsshAtomUtil", "Atom data size (" + B9 + ") does not match the bytes left: " + a4);
        return null;
    }

    public static o1.o k(int i9, String str, C1521p c1521p) {
        int k2 = c1521p.k();
        if (c1521p.k() == 1684108385) {
            c1521p.K(8);
            return new o1.o(str, null, AbstractC1451L.H(c1521p.t(k2 - 16)));
        }
        AbstractC1506a.A("MetadataUtil", "Failed to parse text attribute: " + B0.a.k(i9));
        return null;
    }

    public static void l(int i9, C1340C c1340c, C1371n c1371n, C1340C c1340c2, C1340C... c1340cArr) {
        if (c1340c2 == null) {
            c1340c2 = new C1340C(new InterfaceC1339B[0]);
        }
        if (c1340c != null) {
            int i10 = 0;
            while (true) {
                InterfaceC1339B[] interfaceC1339BArr = c1340c.f16755a;
                if (i10 >= interfaceC1339BArr.length) {
                    break;
                }
                InterfaceC1339B interfaceC1339B = interfaceC1339BArr[i10];
                if (interfaceC1339B instanceof C1550a) {
                    C1550a c1550a = (C1550a) interfaceC1339B;
                    if (!c1550a.f17900a.equals("com.android.capture.fps")) {
                        c1340c2 = c1340c2.a(c1550a);
                    } else if (i9 == 2) {
                        c1340c2 = c1340c2.a(c1550a);
                    }
                }
                i10++;
            }
        }
        for (C1340C c1340c3 : c1340cArr) {
            c1340c2 = c1340c2.b(c1340c3);
        }
        if (c1340c2.f16755a.length > 0) {
            c1371n.f16930k = c1340c2;
        }
    }

    public static G m(a1.r rVar, boolean z8, boolean z9) {
        G g2;
        int i9;
        int i10;
        long j9;
        int i11;
        int i12;
        int[] iArr;
        boolean z10 = true;
        long g9 = rVar.g();
        long j10 = -1;
        long j11 = 4096;
        if (g9 != -1 && g9 <= 4096) {
            j11 = g9;
        }
        int i13 = (int) j11;
        C1521p c1521p = new C1521p(64);
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        while (i15 < i13) {
            c1521p.G(8);
            if (!rVar.t(c1521p.f17717a, i14, 8, z10)) {
                break;
            }
            long z11 = c1521p.z();
            int i17 = z10;
            int k2 = c1521p.k();
            if (z11 == 1) {
                rVar.y(c1521p.f17717a, 8, 8);
                i11 = 16;
                c1521p.I(16);
                j9 = c1521p.r();
                i10 = i15;
            } else {
                if (z11 == 0) {
                    long g10 = rVar.g();
                    if (g10 != j10) {
                        z11 = (g10 - rVar.u()) + 8;
                    }
                }
                i10 = i15;
                j9 = z11;
                i11 = 8;
            }
            long j12 = i11;
            if (j9 < j12) {
                return new j();
            }
            int i18 = i10 + i11;
            g2 = null;
            if (k2 == 1836019574) {
                i13 += (int) j9;
                if (g9 != -1 && i13 > g9) {
                    i13 = (int) g9;
                }
                i15 = i18;
                z10 = i17;
                j10 = -1;
                i14 = 0;
            } else {
                if (k2 == 1836019558 || k2 == 1836475768) {
                    i9 = i17;
                    break;
                }
                if (k2 == 1835295092) {
                    i16 = i17;
                }
                long j13 = g9;
                if ((i18 + j9) - j12 >= i13) {
                    i9 = 0;
                    break;
                }
                int i19 = (int) (j9 - j12);
                i15 = i18 + i19;
                if (k2 != 1718909296) {
                    i12 = 0;
                    if (i19 != 0) {
                        rVar.B(i19);
                    }
                } else {
                    if (i19 < 8) {
                        return new j();
                    }
                    c1521p.G(i19);
                    i12 = 0;
                    rVar.y(c1521p.f17717a, 0, i19);
                    if (d(c1521p.k(), z9)) {
                        i16 = i17;
                    }
                    c1521p.K(4);
                    int a2 = c1521p.a() / 4;
                    if (i16 == 0 && a2 > 0) {
                        iArr = new int[a2];
                        int i20 = 0;
                        while (true) {
                            if (i20 >= a2) {
                                break;
                            }
                            int k8 = c1521p.k();
                            iArr[i20] = k8;
                            if (d(k8, z9)) {
                                i16 = i17;
                                break;
                            }
                            i20++;
                        }
                    } else {
                        iArr = null;
                    }
                    if (i16 == 0) {
                        j jVar = new j();
                        if (iArr == null) {
                            A4.a aVar = A4.a.f111c;
                            return jVar;
                        }
                        A4.a aVar2 = A4.a.f111c;
                        if (iArr.length == 0) {
                            return jVar;
                        }
                        new A4.a(Arrays.copyOf(iArr, iArr.length));
                        return jVar;
                    }
                }
                i14 = i12;
                z10 = i17;
                g9 = j13;
                j10 = -1;
            }
        }
        g2 = null;
        i9 = i14;
        return i16 == 0 ? j.f16400c : z8 != i9 ? i9 != 0 ? j.f16398a : j.f16399b : g2;
    }
}
