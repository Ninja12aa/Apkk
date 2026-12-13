package a1;

import android.util.Base64;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import m1.C0986a;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.fork.ForkServer;
import org.apache.tika.pipes.PipesConfigBase;
import org.apache.tika.pipes.PipesServer;
import org.apache.tika.pipes.pipesiterator.PipesIterator;
import org.apache.tika.utils.XMLReaderUtils;
import r1.C1186a;
import v0.C1340C;
import v0.C1342E;
import x4.C1452M;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import y0.C1521p;

/* renamed from: a1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0350b {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f8286a = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f8287b = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    /* renamed from: c, reason: collision with root package name */
    public static final int[] f8288c = {1, 2, 3, 6};

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f8289d = {48000, 44100, 32000};

    /* renamed from: e, reason: collision with root package name */
    public static final int[] f8290e = {24000, 22050, 16000};

    /* renamed from: f, reason: collision with root package name */
    public static final int[] f8291f = {2, 1, 2, 3, 3, 4, 4, 5};

    /* renamed from: g, reason: collision with root package name */
    public static final int[] f8292g = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320, 384, 448, 512, 576, 640};

    /* renamed from: h, reason: collision with root package name */
    public static final int[] f8293h = {69, 87, 104, 121, 139, 174, 208, 243, 278, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    /* renamed from: i, reason: collision with root package name */
    public static final int[] f8294i = {2002, 2000, 1920, 1601, 1600, 1001, PipesIterator.DEFAULT_QUEUE_SIZE, 960, 800, 800, 480, 400, 400, 2048};

    /* renamed from: j, reason: collision with root package name */
    public static final int[] f8295j = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};

    /* renamed from: k, reason: collision with root package name */
    public static final int[] f8296k = {-1, 8000, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, 48000, -1, -1};
    public static final int[] l = {64, 112, 128, 192, 224, 256, 384, 448, 512, 640, 768, 896, 1024, 1152, 1280, 1536, 1920, 2048, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};
    public static final int[] m = {8000, 16000, 32000, 64000, 128000, 22050, 44100, 88200, 176400, 352800, 12000, 24000, 48000, 96000, 192000, 384000};

    /* renamed from: n, reason: collision with root package name */
    public static final int[] f8297n = {5, 8, 10, 12};

    /* renamed from: o, reason: collision with root package name */
    public static final int[] f8298o = {6, 9, 12, 15};

    /* renamed from: p, reason: collision with root package name */
    public static final int[] f8299p = {2, 4, 6, 8};

    /* renamed from: q, reason: collision with root package name */
    public static final int[] f8300q = {9, 11, 13, 16};

    /* renamed from: r, reason: collision with root package name */
    public static final int[] f8301r = {5, 8, 10, 12};

    /* renamed from: s, reason: collision with root package name */
    public static final String[] f8302s = {"audio/mpeg-L1", "audio/mpeg-L2", "audio/mpeg"};

    /* renamed from: t, reason: collision with root package name */
    public static final int[] f8303t = {44100, 48000, 32000};

    /* renamed from: u, reason: collision with root package name */
    public static final int[] f8304u = {32000, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000};

    /* renamed from: v, reason: collision with root package name */
    public static final int[] f8305v = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000};

    /* renamed from: w, reason: collision with root package name */
    public static final int[] f8306w = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000};

    /* renamed from: x, reason: collision with root package name */
    public static final int[] f8307x = {32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000};

    /* renamed from: y, reason: collision with root package name */
    public static final int[] f8308y = {8000, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000};

    public static boolean A(int i9, C1521p c1521p, boolean z8) {
        if (c1521p.a() < 7) {
            if (z8) {
                return false;
            }
            throw C1342E.a(null, "too short header: " + c1521p.a());
        }
        if (c1521p.x() != i9) {
            if (z8) {
                return false;
            }
            throw C1342E.a(null, "expected header type " + Integer.toHexString(i9));
        }
        if (c1521p.x() == 118 && c1521p.x() == 111 && c1521p.x() == 114 && c1521p.x() == 98 && c1521p.x() == 105 && c1521p.x() == 115) {
            return true;
        }
        if (z8) {
            return false;
        }
        throw C1342E.a(null, "expected characters 'vorbis'");
    }

    public static byte[] a(int i9, int i10) {
        int i11 = -1;
        for (int i12 = 0; i12 < 13; i12++) {
            if (i9 == f8286a[i12]) {
                i11 = i12;
            }
        }
        int i13 = -1;
        for (int i14 = 0; i14 < 16; i14++) {
            if (i10 == f8287b[i14]) {
                i13 = i14;
            }
        }
        if (i9 == -1 || i13 == -1) {
            throw new IllegalArgumentException(U4.e.f("Invalid sample rate or number of channels: ", i9, i10, ", "));
        }
        return b(2, i11, i13);
    }

    public static byte[] b(int i9, int i10, int i11) {
        return new byte[]{(byte) (((i9 << 3) & 248) | ((i10 >> 1) & 7)), (byte) (((i10 << 7) & 128) | ((i11 << 3) & 120))};
    }

    public static ArrayList c(byte[] bArr) {
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(bArr);
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(((((bArr[11] & ForkServer.ERROR) << 8) | (bArr[10] & ForkServer.ERROR)) * 1000000000) / 48000).array());
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(80000000L).array());
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x008c, code lost:
    
        if (r13 == r22.f8393f) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0099, code lost:
    
        if ((r21.x() * org.apache.tika.pipes.pipesiterator.PipesIterator.DEFAULT_QUEUE_SIZE) == r1) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00a7, code lost:
    
        if (r4 == r1) goto L52;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean d(C1521p c1521p, w wVar, int i9, u uVar) {
        int i10 = c1521p.f17718b;
        long z8 = c1521p.z();
        long j9 = z8 >>> 16;
        if (j9 == i9) {
            boolean z9 = (j9 & 1) == 1;
            int i11 = (int) ((z8 >> 12) & 15);
            int i12 = (int) ((z8 >> 8) & 15);
            int i13 = (int) ((z8 >> 4) & 15);
            int i14 = (int) ((z8 >> 1) & 7);
            boolean z10 = (z8 & 1) == 1;
            if (i13 > 7 ? !(i13 > 10 || wVar.f8394g != 2) : i13 == wVar.f8394g - 1) {
                if ((i14 == 0 || i14 == wVar.f8396i) && !z10) {
                    try {
                        long E8 = c1521p.E();
                        if (!z9) {
                            E8 *= wVar.f8389b;
                        }
                        uVar.f8384a = E8;
                        int w9 = w(i11, c1521p);
                        if (w9 != -1 && w9 <= wVar.f8389b) {
                            if (i12 != 0) {
                                if (i12 > 11) {
                                    int i15 = wVar.f8392e;
                                    if (i12 != 12) {
                                        if (i12 <= 14) {
                                            int D8 = c1521p.D();
                                            if (i12 == 14) {
                                                D8 *= 10;
                                            }
                                        }
                                    }
                                }
                            }
                            int x8 = c1521p.x();
                            int i16 = c1521p.f17718b;
                            byte[] bArr = c1521p.f17717a;
                            int i17 = i16 - 1;
                            String str = AbstractC1527v.f17731a;
                            int i18 = 0;
                            for (int i19 = i10; i19 < i17; i19++) {
                                i18 = AbstractC1527v.l[i18 ^ (bArr[i19] & ForkServer.ERROR)];
                            }
                            if (x8 == i18) {
                                return true;
                            }
                        }
                    } catch (NumberFormatException unused) {
                    }
                }
            }
        }
        return false;
    }

    public static void e(String str, boolean z8) {
        if (!z8) {
            throw C1342E.a(null, str);
        }
    }

    public static void f(long j9, C1521p c1521p, I[] iArr) {
        int i9;
        while (true) {
            if (c1521p.a() <= 1) {
                return;
            }
            int i10 = 0;
            while (true) {
                if (c1521p.a() == 0) {
                    i9 = -1;
                    break;
                }
                int x8 = c1521p.x();
                i10 += x8;
                if (x8 != 255) {
                    i9 = i10;
                    break;
                }
            }
            int i11 = 0;
            while (true) {
                if (c1521p.a() == 0) {
                    i11 = -1;
                    break;
                }
                int x9 = c1521p.x();
                i11 += x9;
                if (x9 != 255) {
                    break;
                }
            }
            int i12 = c1521p.f17718b + i11;
            if (i11 == -1 || i11 > c1521p.a()) {
                AbstractC1506a.A("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                i12 = c1521p.f17719c;
            } else if (i9 == 4 && i11 >= 8) {
                int x10 = c1521p.x();
                int D8 = c1521p.D();
                int k2 = D8 == 49 ? c1521p.k() : 0;
                int x11 = c1521p.x();
                if (D8 == 47) {
                    c1521p.K(1);
                }
                boolean z8 = x10 == 181 && (D8 == 49 || D8 == 47) && x11 == 3;
                if (D8 == 49) {
                    z8 &= k2 == 1195456820;
                }
                if (z8) {
                    g(j9, c1521p, iArr);
                }
            }
            c1521p.J(i12);
        }
    }

    public static void g(long j9, C1521p c1521p, I[] iArr) {
        int x8 = c1521p.x();
        if ((x8 & 64) != 0) {
            c1521p.K(1);
            int i9 = (x8 & 31) * 3;
            int i10 = c1521p.f17718b;
            for (I i11 : iArr) {
                c1521p.J(i10);
                i11.d(c1521p, i9, 0);
                AbstractC1506a.i(j9 != -9223372036854775807L);
                i11.b(j9, 1, i9, 0, null);
            }
        }
    }

    public static int h(int i9, int i10) {
        int i11 = i10 / 2;
        if (i9 < 0 || i9 >= 3 || i10 < 0 || i11 >= 19) {
            return -1;
        }
        int i12 = f8289d[i9];
        if (i12 == 44100) {
            return ((i10 % 2) + f8293h[i11]) * 2;
        }
        int i13 = f8292g[i11];
        return i12 == 32000 ? i13 * 6 : i13 * 4;
    }

    public static void i(int i9, C1521p c1521p) {
        c1521p.G(7);
        byte[] bArr = c1521p.f17717a;
        bArr[0] = -84;
        bArr[1] = 64;
        bArr[2] = -1;
        bArr[3] = -1;
        bArr[4] = (byte) ((i9 >> 16) & 255);
        bArr[5] = (byte) ((i9 >> 8) & 255);
        bArr[6] = (byte) (i9 & 255);
    }

    public static int j(int i9) {
        int i10;
        int i11;
        int i12;
        int i13;
        if (!((i9 & (-2097152)) == -2097152) || (i10 = (i9 >>> 19) & 3) == 1 || (i11 = (i9 >>> 17) & 3) == 0 || (i12 = (i9 >>> 12) & 15) == 0 || i12 == 15 || (i13 = (i9 >>> 10) & 3) == 3) {
            return -1;
        }
        int i14 = f8303t[i13];
        if (i10 == 2) {
            i14 /= 2;
        } else if (i10 == 0) {
            i14 /= 4;
        }
        int i15 = (i9 >>> 9) & 1;
        if (i11 == 3) {
            return ((((i10 == 3 ? f8304u[i12 - 1] : f8305v[i12 - 1]) * 12) / i14) + i15) * 4;
        }
        int i16 = i10 == 3 ? i11 == 2 ? f8306w[i12 - 1] : f8307x[i12 - 1] : f8308y[i12 - 1];
        if (i10 == 3) {
            return U4.e.e(i16, 144, i14, i15);
        }
        return U4.e.e(i11 == 1 ? 72 : 144, i16, i14, i15);
    }

    public static int k(int i9) {
        if (i9 == 20) {
            return 63750;
        }
        if (i9 == 30) {
            return 2250000;
        }
        switch (i9) {
            case 5:
                return 80000;
            case 6:
                return 768000;
            case 7:
                return 192000;
            case 8:
                return 2250000;
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                return 40000;
            case 10:
                return 100000;
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                return 16000;
            case 12:
                return 7000;
            default:
                switch (i9) {
                    case 14:
                        return 3062500;
                    case 15:
                        return 8000;
                    case 16:
                        return 256000;
                    case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                        return 336000;
                    case 18:
                        return 768000;
                    default:
                        return -2147483647;
                }
        }
    }

    public static K l(byte[] bArr) {
        byte b9 = bArr[0];
        if (b9 == Byte.MAX_VALUE || b9 == 100 || b9 == 64 || b9 == 113) {
            return new K(bArr, bArr.length);
        }
        byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
        byte b10 = copyOf[0];
        if (b10 == -2 || b10 == -1 || b10 == 37 || b10 == -14 || b10 == -24) {
            for (int i9 = 0; i9 < copyOf.length - 1; i9 += 2) {
                byte b11 = copyOf[i9];
                int i10 = i9 + 1;
                copyOf[i9] = copyOf[i10];
                copyOf[i10] = b11;
            }
        }
        K k2 = new K(copyOf, copyOf.length);
        if (copyOf[0] == 31) {
            K k8 = new K(copyOf, copyOf.length);
            while (k8.b() >= 16) {
                k8.t(2);
                int i11 = k8.i(14) & 16383;
                int min = Math.min(8 - k2.f8281d, 14);
                int i12 = k2.f8281d;
                int i13 = (8 - i12) - min;
                byte[] bArr2 = k2.f8279b;
                int i14 = k2.f8280c;
                byte b12 = (byte) (((65280 >> i12) | ((1 << i13) - 1)) & bArr2[i14]);
                bArr2[i14] = b12;
                int i15 = 14 - min;
                bArr2[i14] = (byte) (b12 | ((i11 >>> i15) << i13));
                int i16 = i14 + 1;
                while (i15 > 8) {
                    k2.f8279b[i16] = (byte) (i11 >>> (i15 - 8));
                    i15 -= 8;
                    i16++;
                }
                int i17 = 8 - i15;
                byte[] bArr3 = k2.f8279b;
                byte b13 = (byte) (bArr3[i16] & ((1 << i17) - 1));
                bArr3[i16] = b13;
                bArr3[i16] = (byte) (((i11 & ((1 << i15) - 1)) << i17) | b13);
                k2.t(14);
                k2.a();
            }
        }
        k2.p(copyOf, copyOf.length);
        return k2;
    }

    public static long m(byte b9, byte b10) {
        int i9;
        int i10 = b9 & ForkServer.ERROR;
        int i11 = b9 & 3;
        if (i11 != 0) {
            i9 = 2;
            if (i11 != 1 && i11 != 2) {
                i9 = b10 & 63;
            }
        } else {
            i9 = 1;
        }
        int i12 = i10 >> 3;
        return i9 * (i12 >= 16 ? 2500 << r6 : i12 >= 12 ? PipesConfigBase.DEFAULT_MAX_FILES_PROCESSED_PER_PROCESS << (i12 & 1) : (i12 & 3) == 3 ? 60000 : PipesConfigBase.DEFAULT_MAX_FILES_PROCESSED_PER_PROCESS << r6);
    }

    public static int n(K k2) {
        int i9 = k2.i(4);
        if (i9 == 15) {
            if (k2.b() >= 24) {
                return k2.i(24);
            }
            throw C1342E.a(null, "AAC header insufficient data");
        }
        if (i9 < 13) {
            return f8286a[i9];
        }
        throw C1342E.a(null, "AAC header wrong Sampling Frequency Index");
    }

    public static int o(int i9) {
        int i10 = 0;
        while (i9 > 0) {
            i10++;
            i9 >>>= 1;
        }
        return i10;
    }

    public static C0351c p(K k2) {
        int h9;
        int i9;
        int i10;
        int i11;
        String str;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int g2 = k2.g();
        k2.t(40);
        boolean z8 = k2.i(5) > 10;
        k2.q(g2);
        int[] iArr = f8291f;
        int[] iArr2 = f8289d;
        if (z8) {
            k2.t(16);
            int i21 = k2.i(2);
            if (i21 == 0) {
                r9 = 0;
            } else if (i21 == 1) {
                r9 = 1;
            } else if (i21 == 2) {
                r9 = 2;
            }
            k2.t(3);
            h9 = (k2.i(11) + 1) * 2;
            int i22 = k2.i(2);
            if (i22 == 3) {
                i15 = f8290e[k2.i(2)];
                i14 = 3;
                i16 = 6;
            } else {
                i14 = k2.i(2);
                int i23 = f8288c[i14];
                i15 = iArr2[i22];
                i16 = i23;
            }
            i11 = i16 * 256;
            int i24 = (h9 * i15) / (i16 * 32);
            int i25 = k2.i(3);
            boolean h10 = k2.h();
            i10 = iArr[i25] + (h10 ? 1 : 0);
            k2.t(10);
            if (k2.h()) {
                k2.t(8);
            }
            if (i25 == 0) {
                k2.t(5);
                if (k2.h()) {
                    k2.t(8);
                }
            }
            if (r9 == 1 && k2.h()) {
                k2.t(16);
            }
            if (k2.h()) {
                if (i25 > 2) {
                    k2.t(2);
                }
                if ((i25 & 1) == 0 || i25 <= 2) {
                    i18 = 6;
                } else {
                    i18 = 6;
                    k2.t(6);
                }
                if ((i25 & 4) != 0) {
                    k2.t(i18);
                }
                if (h10 && k2.h()) {
                    k2.t(5);
                }
                if (r9 == 0) {
                    if (k2.h()) {
                        i19 = 6;
                        k2.t(6);
                    } else {
                        i19 = 6;
                    }
                    if (i25 == 0 && k2.h()) {
                        k2.t(i19);
                    }
                    if (k2.h()) {
                        k2.t(i19);
                    }
                    int i26 = k2.i(2);
                    if (i26 == 1) {
                        k2.t(5);
                        i20 = 2;
                    } else {
                        if (i26 == 2) {
                            k2.t(12);
                        } else if (i26 == 3) {
                            int i27 = k2.i(5);
                            if (k2.h()) {
                                k2.t(5);
                                if (k2.h()) {
                                    k2.t(4);
                                }
                                if (k2.h()) {
                                    k2.t(4);
                                }
                                if (k2.h()) {
                                    k2.t(4);
                                }
                                if (k2.h()) {
                                    k2.t(4);
                                }
                                if (k2.h()) {
                                    k2.t(4);
                                }
                                if (k2.h()) {
                                    k2.t(4);
                                }
                                if (k2.h()) {
                                    k2.t(4);
                                }
                                if (k2.h()) {
                                    if (k2.h()) {
                                        k2.t(4);
                                    }
                                    if (k2.h()) {
                                        k2.t(4);
                                    }
                                }
                            }
                            if (k2.h()) {
                                k2.t(5);
                                if (k2.h()) {
                                    k2.t(7);
                                    if (k2.h()) {
                                        k2.t(8);
                                        i20 = 2;
                                        k2.t((i27 + i20) * 8);
                                        k2.c();
                                    }
                                }
                            }
                            i20 = 2;
                            k2.t((i27 + i20) * 8);
                            k2.c();
                        }
                        i20 = 2;
                    }
                    if (i25 < i20) {
                        if (k2.h()) {
                            k2.t(14);
                        }
                        if (i25 == 0 && k2.h()) {
                            k2.t(14);
                        }
                    }
                    if (k2.h()) {
                        if (i14 == 0) {
                            k2.t(5);
                        } else {
                            for (int i28 = 0; i28 < i16; i28++) {
                                if (k2.h()) {
                                    k2.t(5);
                                }
                            }
                        }
                    }
                }
            }
            if (k2.h()) {
                k2.t(5);
                if (i25 == 2) {
                    k2.t(4);
                }
                if (i25 >= 6) {
                    k2.t(2);
                }
                if (k2.h()) {
                    k2.t(8);
                }
                if (i25 == 0 && k2.h()) {
                    k2.t(8);
                }
                if (i22 < 3) {
                    k2.s();
                }
            }
            if (r9 == 0 && i14 != 3) {
                k2.s();
            }
            if (r9 == 2 && (i14 == 3 || k2.h())) {
                i17 = 6;
                k2.t(6);
            } else {
                i17 = 6;
            }
            str = (k2.h() && k2.i(i17) == 1 && k2.i(8) == 1) ? "audio/eac3-joc" : "audio/eac3";
            i13 = i15;
            i12 = i24;
        } else {
            k2.t(32);
            int i29 = k2.i(2);
            String str2 = i29 == 3 ? null : "audio/ac3";
            int i30 = k2.i(6);
            int i31 = f8292g[i30 / 2] * PipesIterator.DEFAULT_QUEUE_SIZE;
            h9 = h(i29, i30);
            k2.t(8);
            int i32 = k2.i(3);
            if ((i32 & 1) == 0 || i32 == 1) {
                i9 = 2;
            } else {
                i9 = 2;
                k2.t(2);
            }
            if ((i32 & 4) != 0) {
                k2.t(i9);
            }
            if (i32 == i9) {
                k2.t(i9);
            }
            r9 = i29 < 3 ? iArr2[i29] : -1;
            i10 = iArr[i32] + (k2.h() ? 1 : 0);
            i11 = 1536;
            str = str2;
            i12 = i31;
            i13 = r9;
        }
        return new C0351c(str, i10, i13, h9, i11, i12);
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0081, code lost:
    
        if (r9 != 11) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0088, code lost:
    
        if (r9 != 11) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x008d, code lost:
    
        if (r9 != 8) goto L47;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Y0.j q(K k2) {
        int i9;
        int i10;
        int i11 = k2.i(16);
        int i12 = k2.i(16);
        if (i12 == 65535) {
            i12 = k2.i(24);
            i9 = 7;
        } else {
            i9 = 4;
        }
        int i13 = i12 + i9;
        if (i11 == 44097) {
            i13 += 2;
        }
        if (k2.i(2) == 3) {
            do {
                k2.i(2);
            } while (k2.h());
        }
        int i14 = k2.i(10);
        if (k2.h() && k2.i(3) > 0) {
            k2.t(2);
        }
        int i15 = k2.h() ? 48000 : 44100;
        int i16 = k2.i(4);
        int[] iArr = f8294i;
        if (i15 == 44100 && i16 == 13) {
            i10 = iArr[i16];
        } else if (i15 != 48000 || i16 >= 14) {
            i10 = 0;
        } else {
            int i17 = iArr[i16];
            int i18 = i14 % 5;
            if (i18 != 1) {
                if (i18 == 2) {
                    if (i16 != 8) {
                    }
                    i10 = i17 + 1;
                } else if (i18 != 3) {
                    if (i18 == 4) {
                        if (i16 != 3) {
                            if (i16 != 8) {
                            }
                        }
                        i10 = i17 + 1;
                    }
                    i10 = i17;
                }
            }
            if (i16 != 3) {
            }
            i10 = i17 + 1;
        }
        return new Y0.j(i15, i13, i10);
    }

    public static C0349a r(K k2, boolean z8) {
        int i9 = k2.i(5);
        if (i9 == 31) {
            i9 = k2.i(6) + 32;
        }
        int n2 = n(k2);
        int i10 = k2.i(4);
        String i11 = h.e.i(i9, "mp4a.40.");
        if (i9 == 5 || i9 == 29) {
            n2 = n(k2);
            int i12 = k2.i(5);
            if (i12 == 31) {
                i12 = k2.i(6) + 32;
            }
            i9 = i12;
            if (i9 == 22) {
                i10 = k2.i(4);
            }
        }
        if (z8) {
            if (i9 != 1 && i9 != 2 && i9 != 3 && i9 != 4 && i9 != 6 && i9 != 7 && i9 != 17) {
                switch (i9) {
                    case 19:
                    case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        throw C1342E.c("Unsupported audio object type: " + i9);
                }
            }
            if (k2.h()) {
                AbstractC1506a.A("AacUtil", "Unexpected frameLengthFlag = 1");
            }
            if (k2.h()) {
                k2.t(14);
            }
            boolean h9 = k2.h();
            if (i10 == 0) {
                throw new UnsupportedOperationException();
            }
            if (i9 == 6 || i9 == 20) {
                k2.t(3);
            }
            if (h9) {
                if (i9 == 22) {
                    k2.t(16);
                }
                if (i9 == 17 || i9 == 19 || i9 == 20 || i9 == 23) {
                    k2.t(3);
                }
                k2.t(1);
            }
            switch (i9) {
                case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                case 19:
                case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                case 21:
                case 22:
                case 23:
                    int i13 = k2.i(2);
                    if (i13 == 2 || i13 == 3) {
                        throw C1342E.c("Unsupported epConfig: " + i13);
                    }
            }
        }
        int i14 = f8287b[i10];
        if (i14 != -1) {
            return new C0349a(n2, i14, i11);
        }
        throw C1342E.a(null, null);
    }

    public static void s(K k2, C0352d c0352d) {
        int i9 = k2.i(5);
        k2.t(2);
        if (k2.h()) {
            k2.t(5);
        }
        if (i9 >= 7 && i9 <= 10) {
            k2.s();
        }
        if (k2.h()) {
            int i10 = k2.i(3);
            if (c0352d.f8316b == -1 && i9 >= 0 && i9 <= 15 && (i10 == 0 || i10 == 1)) {
                c0352d.f8316b = i9;
            }
            if (k2.h()) {
                z(k2);
            }
        }
    }

    public static void t(K k2, C0352d c0352d) {
        k2.t(2);
        boolean h9 = k2.h();
        int i9 = k2.i(8);
        for (int i10 = 0; i10 < i9; i10++) {
            k2.t(2);
            if (k2.h()) {
                k2.t(5);
            }
            if (h9) {
                k2.t(24);
            } else {
                if (k2.h()) {
                    if (!k2.h()) {
                        k2.t(4);
                    }
                    c0352d.f8317c = k2.i(6) + 1;
                }
                k2.t(4);
            }
        }
        if (k2.h()) {
            k2.t(3);
            if (k2.h()) {
                z(k2);
            }
        }
    }

    public static int u(K k2, int[] iArr) {
        int i9 = 0;
        for (int i10 = 0; i10 < 3 && k2.h(); i10++) {
            i9++;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < i9; i12++) {
            i11 += 1 << iArr[i12];
        }
        return k2.i(iArr[i9]) + i11;
    }

    public static C1340C v(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i9 = 0; i9 < list.size(); i9++) {
            String str = (String) list.get(i9);
            String str2 = AbstractC1527v.f17731a;
            String[] split = str.split("=", 2);
            if (split.length != 2) {
                AbstractC1506a.A("VorbisUtil", "Failed to parse Vorbis comment: ".concat(str));
            } else if (split[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(C0986a.d(new C1521p(Base64.decode(split[1], 0))));
                } catch (RuntimeException e9) {
                    AbstractC1506a.B("VorbisUtil", "Failed to parse vorbis picture", e9);
                }
            } else {
                arrayList.add(new C1186a(split[0], split[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new C1340C(arrayList);
    }

    public static int w(int i9, C1521p c1521p) {
        switch (i9) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i9 - 2);
            case 6:
                return c1521p.x() + 1;
            case 7:
                return c1521p.D() + 1;
            case 8:
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
            case 10:
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
            case 12:
            case 13:
            case 14:
            case 15:
                return 256 << (i9 - 8);
            default:
                return -1;
        }
    }

    public static R2.C x(C1521p c1521p) {
        c1521p.K(1);
        int A8 = c1521p.A();
        long j9 = c1521p.f17718b + A8;
        int i9 = A8 / 18;
        long[] jArr = new long[i9];
        long[] jArr2 = new long[i9];
        int i10 = 0;
        while (true) {
            if (i10 >= i9) {
                break;
            }
            long r9 = c1521p.r();
            if (r9 == -1) {
                jArr = Arrays.copyOf(jArr, i10);
                jArr2 = Arrays.copyOf(jArr2, i10);
                break;
            }
            jArr[i10] = r9;
            jArr2[i10] = c1521p.r();
            c1521p.K(2);
            i10++;
        }
        c1521p.K((int) (j9 - c1521p.f17718b));
        return new R2.C(28, jArr, jArr2);
    }

    /* JADX WARN: Type inference failed for: r6v3, types: [java.io.Serializable, java.lang.String[]] */
    public static C1452M y(C1521p c1521p, boolean z8, boolean z9) {
        if (z8) {
            A(3, c1521p, false);
        }
        c1521p.v((int) c1521p.o(), StandardCharsets.UTF_8);
        long o8 = c1521p.o();
        ?? r62 = new String[(int) o8];
        for (int i9 = 0; i9 < o8; i9++) {
            r62[i9] = c1521p.v((int) c1521p.o(), StandardCharsets.UTF_8);
        }
        if (z9 && (c1521p.x() & 1) == 0) {
            throw C1342E.a(null, "framing bit expected to be set");
        }
        C1452M c1452m = new C1452M();
        c1452m.f17500a = r62;
        return c1452m;
    }

    public static void z(K k2) {
        int i9 = k2.i(6);
        if (i9 < 2 || i9 > 42) {
            throw C1342E.c(String.format("Invalid language tag bytes number: %d. Must be between 2 and 42.", Integer.valueOf(i9)));
        }
        k2.t(i9 * 8);
    }
}
