package s1;

import C0.C0010c;
import L0.w;
import a1.AbstractC0350b;
import a1.C;
import a1.C0349a;
import a1.C0353e;
import a1.H;
import a1.I;
import a1.J;
import a1.K;
import a1.l;
import a1.n;
import a1.q;
import a1.r;
import a1.s;
import a1.u;
import a1.v;
import a1.z;
import android.util.Pair;
import android.util.SparseArray;
import androidx.lifecycle.G;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.fork.ForkServer;
import org.apache.tika.pipes.PipesServer;
import org.apache.tika.pipes.pipesiterator.PipesIterator;
import org.apache.tika.utils.StringUtils;
import org.apache.tika.utils.XMLReaderUtils;
import u7.AbstractC1330t;
import v0.AbstractC1341D;
import v0.AbstractC1363f;
import v0.C1342E;
import v0.C1364g;
import v0.C1368k;
import v0.C1369l;
import v0.C1371n;
import v0.C1372o;
import x1.j;
import x4.AbstractC1451L;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import y0.C1521p;
import z0.o;

/* renamed from: s1.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1231d implements q {

    /* renamed from: f0, reason: collision with root package name */
    public static final byte[] f15913f0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};

    /* renamed from: g0, reason: collision with root package name */
    public static final byte[] f15914g0;

    /* renamed from: h0, reason: collision with root package name */
    public static final byte[] f15915h0;

    /* renamed from: i0, reason: collision with root package name */
    public static final byte[] f15916i0;

    /* renamed from: j0, reason: collision with root package name */
    public static final UUID f15917j0;

    /* renamed from: k0, reason: collision with root package name */
    public static final Map f15918k0;

    /* renamed from: A, reason: collision with root package name */
    public long f15919A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f15920B;

    /* renamed from: C, reason: collision with root package name */
    public long f15921C;

    /* renamed from: D, reason: collision with root package name */
    public long f15922D;

    /* renamed from: E, reason: collision with root package name */
    public long f15923E;

    /* renamed from: F, reason: collision with root package name */
    public w f15924F;

    /* renamed from: G, reason: collision with root package name */
    public w f15925G;

    /* renamed from: H, reason: collision with root package name */
    public boolean f15926H;

    /* renamed from: I, reason: collision with root package name */
    public boolean f15927I;

    /* renamed from: J, reason: collision with root package name */
    public int f15928J;

    /* renamed from: K, reason: collision with root package name */
    public long f15929K;

    /* renamed from: L, reason: collision with root package name */
    public long f15930L;

    /* renamed from: M, reason: collision with root package name */
    public int f15931M;

    /* renamed from: N, reason: collision with root package name */
    public int f15932N;

    /* renamed from: O, reason: collision with root package name */
    public int[] f15933O;
    public int P;

    /* renamed from: Q, reason: collision with root package name */
    public int f15934Q;

    /* renamed from: R, reason: collision with root package name */
    public int f15935R;

    /* renamed from: S, reason: collision with root package name */
    public int f15936S;

    /* renamed from: T, reason: collision with root package name */
    public boolean f15937T;

    /* renamed from: U, reason: collision with root package name */
    public long f15938U;

    /* renamed from: V, reason: collision with root package name */
    public int f15939V;

    /* renamed from: W, reason: collision with root package name */
    public int f15940W;

    /* renamed from: X, reason: collision with root package name */
    public int f15941X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f15942Y;

    /* renamed from: Z, reason: collision with root package name */
    public boolean f15943Z;

    /* renamed from: a, reason: collision with root package name */
    public final C1229b f15944a;

    /* renamed from: a0, reason: collision with root package name */
    public boolean f15945a0;

    /* renamed from: b, reason: collision with root package name */
    public final C1232e f15946b;

    /* renamed from: b0, reason: collision with root package name */
    public int f15947b0;

    /* renamed from: c, reason: collision with root package name */
    public final SparseArray f15948c;

    /* renamed from: c0, reason: collision with root package name */
    public byte f15949c0;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f15950d;
    public boolean d0;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f15951e;

    /* renamed from: e0, reason: collision with root package name */
    public s f15952e0;

    /* renamed from: f, reason: collision with root package name */
    public final j f15953f;

    /* renamed from: g, reason: collision with root package name */
    public final C1521p f15954g;

    /* renamed from: h, reason: collision with root package name */
    public final C1521p f15955h;

    /* renamed from: i, reason: collision with root package name */
    public final C1521p f15956i;

    /* renamed from: j, reason: collision with root package name */
    public final C1521p f15957j;

    /* renamed from: k, reason: collision with root package name */
    public final C1521p f15958k;
    public final C1521p l;
    public final C1521p m;

    /* renamed from: n, reason: collision with root package name */
    public final C1521p f15959n;

    /* renamed from: o, reason: collision with root package name */
    public final C1521p f15960o;

    /* renamed from: p, reason: collision with root package name */
    public final C1521p f15961p;

    /* renamed from: q, reason: collision with root package name */
    public ByteBuffer f15962q;

    /* renamed from: r, reason: collision with root package name */
    public long f15963r;

    /* renamed from: s, reason: collision with root package name */
    public long f15964s;

    /* renamed from: t, reason: collision with root package name */
    public long f15965t;

    /* renamed from: u, reason: collision with root package name */
    public long f15966u;

    /* renamed from: v, reason: collision with root package name */
    public long f15967v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f15968w;

    /* renamed from: x, reason: collision with root package name */
    public C1230c f15969x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f15970y;

    /* renamed from: z, reason: collision with root package name */
    public int f15971z;

    static {
        String str = AbstractC1527v.f17731a;
        f15914g0 = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(StandardCharsets.UTF_8);
        f15915h0 = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        f15916i0 = new byte[]{87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
        f15917j0 = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap hashMap = new HashMap();
        AbstractC1330t.h(0, hashMap, "htc_video_rotA-000", 90, "htc_video_rotA-090");
        AbstractC1330t.h(180, hashMap, "htc_video_rotA-180", 270, "htc_video_rotA-270");
        f15918k0 = Collections.unmodifiableMap(hashMap);
    }

    public C1231d(j jVar, int i9) {
        C1229b c1229b = new C1229b();
        this.f15964s = -1L;
        this.f15965t = -9223372036854775807L;
        this.f15966u = -9223372036854775807L;
        this.f15967v = -9223372036854775807L;
        this.f15921C = -1L;
        this.f15922D = -1L;
        this.f15923E = -9223372036854775807L;
        this.f15944a = c1229b;
        c1229b.f15859d = new G(this, 28);
        this.f15953f = jVar;
        this.f15950d = (i9 & 1) == 0;
        this.f15951e = (i9 & 2) == 0;
        this.f15946b = new C1232e();
        this.f15948c = new SparseArray();
        this.f15956i = new C1521p(4);
        this.f15957j = new C1521p(ByteBuffer.allocate(4).putInt(-1).array());
        this.f15958k = new C1521p(4);
        this.f15954g = new C1521p(o.f17962a);
        this.f15955h = new C1521p(4);
        this.l = new C1521p();
        this.m = new C1521p();
        this.f15959n = new C1521p(8);
        this.f15960o = new C1521p();
        this.f15961p = new C1521p();
        this.f15933O = new int[1];
    }

    public static byte[] g(long j9, long j10, String str) {
        AbstractC1506a.c(j9 != -9223372036854775807L);
        int i9 = (int) (j9 / 3600000000L);
        long j11 = j9 - (i9 * 3600000000L);
        int i10 = (int) (j11 / 60000000);
        long j12 = j11 - (i10 * 60000000);
        int i11 = (int) (j12 / 1000000);
        String format = String.format(Locale.US, str, Integer.valueOf(i9), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf((int) ((j12 - (i11 * 1000000)) / j10)));
        String str2 = AbstractC1527v.f17731a;
        return format.getBytes(StandardCharsets.UTF_8);
    }

    @Override // a1.q
    public final void a(long j9, long j10) {
        this.f15923E = -9223372036854775807L;
        this.f15928J = 0;
        C1229b c1229b = this.f15944a;
        c1229b.f15860e = 0;
        c1229b.f15857b.clear();
        C1232e c1232e = c1229b.f15858c;
        c1232e.f15974b = 0;
        c1232e.f15975c = 0;
        C1232e c1232e2 = this.f15946b;
        c1232e2.f15974b = 0;
        c1232e2.f15975c = 0;
        j();
        int i9 = 0;
        while (true) {
            SparseArray sparseArray = this.f15948c;
            if (i9 >= sparseArray.size()) {
                return;
            }
            J j11 = ((C1230c) sparseArray.valueAt(i9)).f15883V;
            if (j11 != null) {
                j11.f8272b = false;
                j11.f8273c = 0;
            }
            i9++;
        }
    }

    public final void b(int i9) {
        if (this.f15924F == null || this.f15925G == null) {
            throw C1342E.a(null, "Element " + i9 + " must be in a Cues");
        }
    }

    public final void c(int i9) {
        if (this.f15969x != null) {
            return;
        }
        throw C1342E.a(null, "Element " + i9 + " must be in a TrackEntry");
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x114e, code lost:
    
        if (r22 == false) goto L834;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x1150, code lost:
    
        r0 = ((a1.n) r53).C();
        r4 = r52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x115c, code lost:
    
        if (r4.f15920B == false) goto L828;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x116f, code lost:
    
        if (r4.f15970y == false) goto L883;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x1171, code lost:
    
        r0 = r4.f15922D;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x1175, code lost:
    
        if (r0 == (-1)) goto L884;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x1177, code lost:
    
        r54.f8384a = r0;
        r4.f15922D = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x117d, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x1182, code lost:
    
        r0 = r9;
        r9 = r5;
        r5 = r6;
        r6 = r7;
        r7 = r0;
        r0 = r4;
        r4 = r40;
        r2 = r42;
        r3 = r43;
        r18 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x1182, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:561:0x0af8, code lost:
    
        if (r1.r() == r8.getLeastSignificantBits()) goto L536;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x115e, code lost:
    
        r4.f15922D = r0;
        r54.f8384a = r4.f15921C;
        r4.f15920B = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x1169, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x117e, code lost:
    
        r4 = r52;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0b53  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0b6a  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0b7d  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0d68  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0d7c  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0d7f  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0b8c  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x0b6c  */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r2v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v52 */
    /* JADX WARN: Type inference failed for: r4v24, types: [a1.n] */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v32, types: [java.lang.RuntimeException] */
    /* JADX WARN: Type inference failed for: r8v33 */
    /* JADX WARN: Type inference failed for: r8v39 */
    @Override // a1.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int d(r rVar, u uVar) {
        String str;
        String str2;
        String str3;
        String str4;
        boolean z8;
        String str5;
        String str6;
        String str7;
        boolean z9;
        int i9;
        String str8;
        ?? r42;
        int b9;
        int a2;
        String str9;
        boolean z10;
        boolean z11;
        int i10;
        String str10;
        char c3;
        char c9;
        char c10;
        String str11;
        List singletonList;
        int i11;
        int i12;
        ?? r82;
        ArrayList arrayList;
        int i13;
        char c11;
        String str12;
        RuntimeException runtimeException;
        char c12;
        Pair pair;
        String str13;
        RuntimeException runtimeException2;
        List H8;
        boolean i14;
        int i15;
        int i16;
        C1364g c1364g;
        byte[] bArr;
        int i17;
        String str14;
        C1231d c1231d;
        p5.e c13;
        String str15;
        String str16;
        String str17;
        C vVar;
        int i18;
        C1231d c1231d2 = this;
        String str18 = "A_MPEG/L2";
        String str19 = "A_VORBIS";
        String str20 = "A_TRUEHD";
        String str21 = "A_MS/ACM";
        String str22 = "V_MPEG4/ISO/SP";
        String str23 = "V_MPEG4/ISO/AP";
        String str24 = "A_OPUS";
        char c14 = 2;
        c1231d2.f15927I = false;
        boolean z12 = true;
        while (z12 && !c1231d2.f15927I) {
            C1229b c1229b = c1231d2.f15944a;
            AbstractC1506a.j(c1229b.f15859d);
            while (true) {
                ArrayDeque arrayDeque = c1229b.f15857b;
                C1228a c1228a = (C1228a) arrayDeque.peek();
                if (c1228a != null) {
                    String str25 = str24;
                    z8 = true;
                    if (((n) rVar).f8368d >= c1228a.f15855b) {
                        G g2 = c1229b.f15859d;
                        int i19 = ((C1228a) arrayDeque.pop()).f15854a;
                        C1231d c1231d3 = (C1231d) g2.f9048b;
                        AbstractC1506a.j(c1231d3.f15952e0);
                        SparseArray sparseArray = c1231d3.f15948c;
                        if (i19 != 160) {
                            if (i19 == 174) {
                                String str26 = str21;
                                String str27 = str22;
                                String str28 = str23;
                                C1230c c1230c = c1231d3.f15969x;
                                AbstractC1506a.j(c1230c);
                                String str29 = c1230c.f15891c;
                                if (str29 == null) {
                                    throw C1342E.a(null, "CodecId is missing in TrackEntry element");
                                }
                                switch (str29.hashCode()) {
                                    case -2095576542:
                                        str10 = str25;
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        if (str29.equals(str3)) {
                                            c3 = 0;
                                            break;
                                        }
                                        c3 = 65535;
                                        break;
                                    case -2095575984:
                                        str10 = str25;
                                        str = str26;
                                        str4 = str27;
                                        if (str29.equals(str4)) {
                                            str3 = str28;
                                            c3 = 1;
                                            break;
                                        } else {
                                            str3 = str28;
                                            c3 = 65535;
                                            break;
                                        }
                                    case -1985379776:
                                        str10 = str25;
                                        str = str26;
                                        if (str29.equals(str)) {
                                            c3 = c14;
                                            str3 = str28;
                                            str4 = str27;
                                            break;
                                        } else {
                                            str3 = str28;
                                            str4 = str27;
                                            c3 = 65535;
                                            break;
                                        }
                                    case -1784763192:
                                        str10 = str25;
                                        if (str29.equals(str20)) {
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            c3 = 3;
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c3 = 65535;
                                        break;
                                    case -1730367663:
                                        str10 = str25;
                                        if (str29.equals(str19)) {
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            c3 = 4;
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c3 = 65535;
                                        break;
                                    case -1482641358:
                                        str10 = str25;
                                        if (str29.equals(str18)) {
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            c3 = 5;
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c3 = 65535;
                                        break;
                                    case -1482641357:
                                        str10 = str25;
                                        if (str29.equals("A_MPEG/L3")) {
                                            c9 = 6;
                                            c3 = c9;
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c3 = 65535;
                                        break;
                                    case -1373388978:
                                        str10 = str25;
                                        if (str29.equals("V_MS/VFW/FOURCC")) {
                                            c9 = 7;
                                            c3 = c9;
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c3 = 65535;
                                        break;
                                    case -933872740:
                                        str10 = str25;
                                        if (str29.equals("S_DVBSUB")) {
                                            c3 = '\b';
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c3 = 65535;
                                        break;
                                    case -538363189:
                                        str10 = str25;
                                        if (str29.equals("V_MPEG4/ISO/ASP")) {
                                            c9 = '\t';
                                            c3 = c9;
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c3 = 65535;
                                        break;
                                    case -538363109:
                                        str10 = str25;
                                        if (str29.equals("V_MPEG4/ISO/AVC")) {
                                            c9 = '\n';
                                            c3 = c9;
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c3 = 65535;
                                        break;
                                    case -425012669:
                                        str10 = str25;
                                        if (str29.equals("S_VOBSUB")) {
                                            c9 = 11;
                                            c3 = c9;
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c3 = 65535;
                                        break;
                                    case -356037306:
                                        str10 = str25;
                                        if (str29.equals("A_DTS/LOSSLESS")) {
                                            c9 = '\f';
                                            c3 = c9;
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c3 = 65535;
                                        break;
                                    case 62923557:
                                        str10 = str25;
                                        if (str29.equals("A_AAC")) {
                                            c9 = '\r';
                                            c3 = c9;
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c3 = 65535;
                                        break;
                                    case 62923603:
                                        str10 = str25;
                                        if (str29.equals("A_AC3")) {
                                            c9 = 14;
                                            c3 = c9;
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c3 = 65535;
                                        break;
                                    case 62927045:
                                        str10 = str25;
                                        if (str29.equals("A_DTS")) {
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            c3 = 15;
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c3 = 65535;
                                        break;
                                    case 82318131:
                                        str10 = str25;
                                        if (str29.equals("V_AV1")) {
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            c3 = 16;
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c3 = 65535;
                                        break;
                                    case 82338133:
                                        str10 = str25;
                                        if (str29.equals("V_VP8")) {
                                            c9 = 17;
                                            c3 = c9;
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c3 = 65535;
                                        break;
                                    case 82338134:
                                        str10 = str25;
                                        if (str29.equals("V_VP9")) {
                                            c9 = 18;
                                            c3 = c9;
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c3 = 65535;
                                        break;
                                    case 99146302:
                                        str10 = str25;
                                        if (str29.equals("S_HDMV/PGS")) {
                                            c9 = 19;
                                            c3 = c9;
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c3 = 65535;
                                        break;
                                    case 444813526:
                                        str10 = str25;
                                        if (str29.equals("V_THEORA")) {
                                            c3 = 20;
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c3 = 65535;
                                        break;
                                    case 542569478:
                                        str10 = str25;
                                        if (str29.equals("A_DTS/EXPRESS")) {
                                            c9 = 21;
                                            c3 = c9;
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c3 = 65535;
                                        break;
                                    case 635596514:
                                        str10 = str25;
                                        if (str29.equals("A_PCM/FLOAT/IEEE")) {
                                            c9 = 22;
                                            c3 = c9;
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c3 = 65535;
                                        break;
                                    case 725948237:
                                        str10 = str25;
                                        if (str29.equals("A_PCM/INT/BIG")) {
                                            c9 = 23;
                                            c3 = c9;
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c3 = 65535;
                                        break;
                                    case 725957860:
                                        str10 = str25;
                                        if (str29.equals("A_PCM/INT/LIT")) {
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            c3 = 24;
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c3 = 65535;
                                        break;
                                    case 738597099:
                                        str10 = str25;
                                        if (str29.equals("S_TEXT/ASS")) {
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            c3 = 25;
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c3 = 65535;
                                        break;
                                    case 738614379:
                                        str10 = str25;
                                        if (str29.equals("S_TEXT/SSA")) {
                                            c9 = 26;
                                            c3 = c9;
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c3 = 65535;
                                        break;
                                    case 855502857:
                                        str10 = str25;
                                        if (str29.equals("V_MPEGH/ISO/HEVC")) {
                                            c9 = 27;
                                            c3 = c9;
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c3 = 65535;
                                        break;
                                    case 1045209816:
                                        str10 = str25;
                                        if (str29.equals("S_TEXT/WEBVTT")) {
                                            c9 = 28;
                                            c3 = c9;
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c3 = 65535;
                                        break;
                                    case 1422270023:
                                        str10 = str25;
                                        if (str29.equals("S_TEXT/UTF8")) {
                                            c9 = 29;
                                            c3 = c9;
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c3 = 65535;
                                        break;
                                    case 1809237540:
                                        str10 = str25;
                                        if (str29.equals("V_MPEG2")) {
                                            c9 = 30;
                                            c3 = c9;
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c3 = 65535;
                                        break;
                                    case 1950749482:
                                        str10 = str25;
                                        if (str29.equals("A_EAC3")) {
                                            c9 = 31;
                                            c3 = c9;
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c3 = 65535;
                                        break;
                                    case 1950789798:
                                        str10 = str25;
                                        if (str29.equals("A_FLAC")) {
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            c3 = ' ';
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c3 = 65535;
                                        break;
                                    case 1951062397:
                                        str10 = str25;
                                        if (str29.equals(str10)) {
                                            c9 = '!';
                                            c3 = c9;
                                            str3 = str28;
                                            str = str26;
                                            str4 = str27;
                                            break;
                                        }
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c3 = 65535;
                                        break;
                                    default:
                                        str10 = str25;
                                        str3 = str28;
                                        str = str26;
                                        str4 = str27;
                                        c3 = 65535;
                                        break;
                                }
                                switch (c3) {
                                    case 0:
                                    case 1:
                                    case 2:
                                    case 3:
                                    case 4:
                                    case 5:
                                    case 6:
                                    case 7:
                                    case '\b':
                                    case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                                    case '\n':
                                    case ModuleDescriptor.MODULE_VERSION /* 11 */:
                                    case '\f':
                                    case '\r':
                                    case 14:
                                    case 15:
                                    case 16:
                                    case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                                    case 18:
                                    case 19:
                                    case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                                    case 21:
                                    case 22:
                                    case 23:
                                    case 24:
                                    case 25:
                                    case 26:
                                    case 27:
                                    case 28:
                                    case 29:
                                    case 30:
                                    case 31:
                                    case ' ':
                                    case '!':
                                        s sVar = c1231d3.f15952e0;
                                        int i20 = c1230c.f15892d;
                                        String str30 = "video/x-unknown";
                                        switch (str29.hashCode()) {
                                            case -2095576542:
                                                str9 = str10;
                                                if (str29.equals(str3)) {
                                                    c10 = 0;
                                                    break;
                                                }
                                                c10 = 65535;
                                                break;
                                            case -2095575984:
                                                str9 = str10;
                                                if (str29.equals(str4)) {
                                                    c10 = 1;
                                                    break;
                                                }
                                                c10 = 65535;
                                                break;
                                            case -1985379776:
                                                str9 = str10;
                                                if (str29.equals(str)) {
                                                    c10 = c14;
                                                    break;
                                                }
                                                c10 = 65535;
                                                break;
                                            case -1784763192:
                                                str9 = str10;
                                                if (str29.equals(str20)) {
                                                    c10 = 3;
                                                    break;
                                                }
                                                c10 = 65535;
                                                break;
                                            case -1730367663:
                                                str9 = str10;
                                                if (str29.equals(str19)) {
                                                    c10 = 4;
                                                    break;
                                                }
                                                c10 = 65535;
                                                break;
                                            case -1482641358:
                                                str9 = str10;
                                                if (str29.equals(str18)) {
                                                    c10 = 5;
                                                    break;
                                                }
                                                c10 = 65535;
                                                break;
                                            case -1482641357:
                                                str9 = str10;
                                                if (str29.equals("A_MPEG/L3")) {
                                                    c10 = 6;
                                                    break;
                                                }
                                                c10 = 65535;
                                                break;
                                            case -1373388978:
                                                str9 = str10;
                                                if (str29.equals("V_MS/VFW/FOURCC")) {
                                                    c10 = 7;
                                                    break;
                                                }
                                                c10 = 65535;
                                                break;
                                            case -933872740:
                                                str9 = str10;
                                                if (str29.equals("S_DVBSUB")) {
                                                    c10 = '\b';
                                                    break;
                                                }
                                                c10 = 65535;
                                                break;
                                            case -538363189:
                                                str9 = str10;
                                                if (str29.equals("V_MPEG4/ISO/ASP")) {
                                                    c10 = '\t';
                                                    break;
                                                }
                                                c10 = 65535;
                                                break;
                                            case -538363109:
                                                str9 = str10;
                                                if (str29.equals("V_MPEG4/ISO/AVC")) {
                                                    c10 = '\n';
                                                    break;
                                                }
                                                c10 = 65535;
                                                break;
                                            case -425012669:
                                                str9 = str10;
                                                if (str29.equals("S_VOBSUB")) {
                                                    c10 = 11;
                                                    break;
                                                }
                                                c10 = 65535;
                                                break;
                                            case -356037306:
                                                str9 = str10;
                                                if (str29.equals("A_DTS/LOSSLESS")) {
                                                    c10 = '\f';
                                                    break;
                                                }
                                                c10 = 65535;
                                                break;
                                            case 62923557:
                                                str9 = str10;
                                                if (str29.equals("A_AAC")) {
                                                    c10 = '\r';
                                                    break;
                                                }
                                                c10 = 65535;
                                                break;
                                            case 62923603:
                                                str9 = str10;
                                                if (str29.equals("A_AC3")) {
                                                    c10 = 14;
                                                    break;
                                                }
                                                c10 = 65535;
                                                break;
                                            case 62927045:
                                                str9 = str10;
                                                if (str29.equals("A_DTS")) {
                                                    c10 = 15;
                                                    break;
                                                }
                                                c10 = 65535;
                                                break;
                                            case 82318131:
                                                str9 = str10;
                                                if (str29.equals("V_AV1")) {
                                                    c10 = 16;
                                                    break;
                                                }
                                                c10 = 65535;
                                                break;
                                            case 82338133:
                                                str9 = str10;
                                                if (str29.equals("V_VP8")) {
                                                    c10 = 17;
                                                    break;
                                                }
                                                c10 = 65535;
                                                break;
                                            case 82338134:
                                                str9 = str10;
                                                if (str29.equals("V_VP9")) {
                                                    c10 = 18;
                                                    break;
                                                }
                                                c10 = 65535;
                                                break;
                                            case 99146302:
                                                str9 = str10;
                                                if (str29.equals("S_HDMV/PGS")) {
                                                    c10 = 19;
                                                    break;
                                                }
                                                c10 = 65535;
                                                break;
                                            case 444813526:
                                                str9 = str10;
                                                if (str29.equals("V_THEORA")) {
                                                    c10 = 20;
                                                    break;
                                                }
                                                c10 = 65535;
                                                break;
                                            case 542569478:
                                                str9 = str10;
                                                if (str29.equals("A_DTS/EXPRESS")) {
                                                    c10 = 21;
                                                    break;
                                                }
                                                c10 = 65535;
                                                break;
                                            case 635596514:
                                                str9 = str10;
                                                if (str29.equals("A_PCM/FLOAT/IEEE")) {
                                                    c10 = 22;
                                                    break;
                                                }
                                                c10 = 65535;
                                                break;
                                            case 725948237:
                                                str9 = str10;
                                                if (str29.equals("A_PCM/INT/BIG")) {
                                                    c10 = 23;
                                                    break;
                                                }
                                                c10 = 65535;
                                                break;
                                            case 725957860:
                                                str9 = str10;
                                                if (str29.equals("A_PCM/INT/LIT")) {
                                                    c10 = 24;
                                                    break;
                                                }
                                                c10 = 65535;
                                                break;
                                            case 738597099:
                                                str9 = str10;
                                                if (str29.equals("S_TEXT/ASS")) {
                                                    c10 = 25;
                                                    break;
                                                }
                                                c10 = 65535;
                                                break;
                                            case 738614379:
                                                str9 = str10;
                                                if (str29.equals("S_TEXT/SSA")) {
                                                    c10 = 26;
                                                    break;
                                                }
                                                c10 = 65535;
                                                break;
                                            case 855502857:
                                                str9 = str10;
                                                if (str29.equals("V_MPEGH/ISO/HEVC")) {
                                                    c10 = 27;
                                                    break;
                                                }
                                                c10 = 65535;
                                                break;
                                            case 1045209816:
                                                str9 = str10;
                                                if (str29.equals("S_TEXT/WEBVTT")) {
                                                    c10 = 28;
                                                    break;
                                                }
                                                c10 = 65535;
                                                break;
                                            case 1422270023:
                                                str9 = str10;
                                                if (str29.equals("S_TEXT/UTF8")) {
                                                    c10 = 29;
                                                    break;
                                                }
                                                c10 = 65535;
                                                break;
                                            case 1809237540:
                                                str9 = str10;
                                                if (str29.equals("V_MPEG2")) {
                                                    c10 = 30;
                                                    break;
                                                }
                                                c10 = 65535;
                                                break;
                                            case 1950749482:
                                                str9 = str10;
                                                if (str29.equals("A_EAC3")) {
                                                    c10 = 31;
                                                    break;
                                                }
                                                c10 = 65535;
                                                break;
                                            case 1950789798:
                                                str9 = str10;
                                                if (str29.equals("A_FLAC")) {
                                                    c10 = ' ';
                                                    break;
                                                }
                                                c10 = 65535;
                                                break;
                                            case 1951062397:
                                                if (str29.equals(str10)) {
                                                    str9 = str10;
                                                    c10 = '!';
                                                    break;
                                                }
                                            default:
                                                str9 = str10;
                                                c10 = 65535;
                                                break;
                                        }
                                        switch (c10) {
                                            case 0:
                                            case 1:
                                            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                                                str6 = str18;
                                                str5 = str19;
                                                str11 = str20;
                                                byte[] bArr2 = c1230c.l;
                                                str30 = "video/mp4v-es";
                                                singletonList = bArr2 == null ? null : Collections.singletonList(bArr2);
                                                i11 = -1;
                                                i12 = -1;
                                                str12 = null;
                                                if (c1230c.P != null && (c13 = p5.e.c(new C1521p(c1230c.P))) != null) {
                                                    str12 = c13.f14960a;
                                                    str30 = "video/dolby-vision";
                                                }
                                                int i21 = (c1230c.f15885X ? 1 : 0) | (!c1230c.f15884W ? 2 : 0);
                                                C1371n c1371n = new C1371n();
                                                i14 = AbstractC1341D.i(str30);
                                                str7 = str11;
                                                Map map = f15918k0;
                                                if (i14) {
                                                    if (!AbstractC1341D.m(str30)) {
                                                        if (!"application/x-subrip".equals(str30) && !"text/x-ssa".equals(str30) && !"text/vtt".equals(str30) && !"application/vobsub".equals(str30) && !"application/pgs".equals(str30) && !"application/dvbsubs".equals(str30)) {
                                                            throw C1342E.a(null, "Unexpected MIME type.");
                                                        }
                                                        i15 = 3;
                                                        str14 = c1230c.f15890b;
                                                        if (str14 != null && !map.containsKey(str14)) {
                                                            c1371n.f16921b = c1230c.f15890b;
                                                        }
                                                        c1371n.f16920a = Integer.toString(i20);
                                                        c1371n.l = AbstractC1341D.n(c1230c.f15888a ? "video/webm" : "video/x-matroska");
                                                        c1371n.m = AbstractC1341D.n(str30);
                                                        c1371n.f16931n = i12;
                                                        c1371n.f16923d = c1230c.f15886Y;
                                                        c1371n.f16924e = i21;
                                                        c1371n.f16933p = singletonList;
                                                        c1371n.f16929j = str12;
                                                        c1371n.f16934q = c1230c.m;
                                                        C1372o c1372o = new C1372o(c1371n);
                                                        I w9 = sVar.w(c1230c.f15892d, i15);
                                                        c1230c.f15887Z = w9;
                                                        w9.c(c1372o);
                                                        sparseArray.put(c1230c.f15892d, c1230c);
                                                        c1231d = c1231d3;
                                                        break;
                                                    } else {
                                                        if (c1230c.f15905s == 0) {
                                                            int i22 = c1230c.f15903q;
                                                            i16 = -1;
                                                            if (i22 == -1) {
                                                                i22 = c1230c.f15900n;
                                                            }
                                                            c1230c.f15903q = i22;
                                                            int i23 = c1230c.f15904r;
                                                            if (i23 == -1) {
                                                                i23 = c1230c.f15901o;
                                                            }
                                                            c1230c.f15904r = i23;
                                                        } else {
                                                            i16 = -1;
                                                        }
                                                        float f9 = (c1230c.f15903q == i16 || (i17 = c1230c.f15904r) == i16) ? -1.0f : (c1230c.f15901o * r1) / (c1230c.f15900n * i17);
                                                        if (c1230c.f15912z) {
                                                            if (c1230c.f15868F == -1.0f || c1230c.f15869G == -1.0f || c1230c.f15870H == -1.0f || c1230c.f15871I == -1.0f || c1230c.f15872J == -1.0f || c1230c.f15873K == -1.0f || c1230c.f15874L == -1.0f || c1230c.f15875M == -1.0f || c1230c.f15876N == -1.0f || c1230c.f15877O == -1.0f) {
                                                                bArr = null;
                                                            } else {
                                                                byte[] bArr3 = new byte[25];
                                                                ByteBuffer order = ByteBuffer.wrap(bArr3).order(ByteOrder.LITTLE_ENDIAN);
                                                                order.put((byte) 0);
                                                                order.putShort((short) ((c1230c.f15868F * 50000.0f) + 0.5f));
                                                                order.putShort((short) ((c1230c.f15869G * 50000.0f) + 0.5f));
                                                                order.putShort((short) ((c1230c.f15870H * 50000.0f) + 0.5f));
                                                                order.putShort((short) ((c1230c.f15871I * 50000.0f) + 0.5f));
                                                                order.putShort((short) ((c1230c.f15872J * 50000.0f) + 0.5f));
                                                                order.putShort((short) ((c1230c.f15873K * 50000.0f) + 0.5f));
                                                                order.putShort((short) ((c1230c.f15874L * 50000.0f) + 0.5f));
                                                                order.putShort((short) ((c1230c.f15875M * 50000.0f) + 0.5f));
                                                                order.putShort((short) (c1230c.f15876N + 0.5f));
                                                                order.putShort((short) (c1230c.f15877O + 0.5f));
                                                                order.putShort((short) c1230c.f15866D);
                                                                order.putShort((short) c1230c.f15867E);
                                                                bArr = bArr3;
                                                            }
                                                            int i24 = c1230c.f15863A;
                                                            int i25 = c1230c.f15865C;
                                                            int i26 = c1230c.f15864B;
                                                            int i27 = c1230c.f15902p;
                                                            c1364g = new C1364g(i24, i25, i26, bArr, i27, i27);
                                                        } else {
                                                            c1364g = null;
                                                        }
                                                        String str31 = c1230c.f15890b;
                                                        int intValue = (str31 == null || !map.containsKey(str31)) ? -1 : ((Integer) map.get(c1230c.f15890b)).intValue();
                                                        if (c1230c.f15906t == 0 && Float.compare(c1230c.f15907u, 0.0f) == 0 && Float.compare(c1230c.f15908v, 0.0f) == 0) {
                                                            if (Float.compare(c1230c.f15909w, 0.0f) == 0) {
                                                                intValue = 0;
                                                            } else if (Float.compare(c1230c.f15909w, 90.0f) == 0) {
                                                                intValue = 90;
                                                            } else if (Float.compare(c1230c.f15909w, -180.0f) == 0 || Float.compare(c1230c.f15909w, 180.0f) == 0) {
                                                                intValue = 180;
                                                            } else if (Float.compare(c1230c.f15909w, -90.0f) == 0) {
                                                                intValue = 270;
                                                            }
                                                        }
                                                        c1371n.f16937t = c1230c.f15900n;
                                                        c1371n.f16938u = c1230c.f15901o;
                                                        c1371n.f16943z = f9;
                                                        c1371n.f16942y = intValue;
                                                        c1371n.f16906A = c1230c.f15910x;
                                                        c1371n.f16907B = c1230c.f15911y;
                                                        c1371n.f16908C = c1364g;
                                                        i15 = 2;
                                                    }
                                                } else {
                                                    c1371n.f16910E = c1230c.f15878Q;
                                                    c1371n.f16911F = c1230c.f15880S;
                                                    c1371n.f16912G = i11;
                                                    i15 = 1;
                                                }
                                                str14 = c1230c.f15890b;
                                                if (str14 != null) {
                                                    c1371n.f16921b = c1230c.f15890b;
                                                }
                                                c1371n.f16920a = Integer.toString(i20);
                                                c1371n.l = AbstractC1341D.n(c1230c.f15888a ? "video/webm" : "video/x-matroska");
                                                c1371n.m = AbstractC1341D.n(str30);
                                                c1371n.f16931n = i12;
                                                c1371n.f16923d = c1230c.f15886Y;
                                                c1371n.f16924e = i21;
                                                c1371n.f16933p = singletonList;
                                                c1371n.f16929j = str12;
                                                c1371n.f16934q = c1230c.m;
                                                C1372o c1372o2 = new C1372o(c1371n);
                                                I w92 = sVar.w(c1230c.f15892d, i15);
                                                c1230c.f15887Z = w92;
                                                w92.c(c1372o2);
                                                sparseArray.put(c1230c.f15892d, c1230c);
                                                c1231d = c1231d3;
                                                break;
                                            case 2:
                                                str6 = str18;
                                                str5 = str19;
                                                str11 = str20;
                                                C1521p c1521p = new C1521p(c1230c.a(c1230c.f15891c));
                                                try {
                                                    int q4 = c1521p.q();
                                                    if (q4 != 1) {
                                                        if (q4 == 65534) {
                                                            c1521p.J(24);
                                                            long r9 = c1521p.r();
                                                            UUID uuid = f15917j0;
                                                            if (r9 == uuid.getMostSignificantBits()) {
                                                                break;
                                                            }
                                                        }
                                                        AbstractC1506a.A("MatroskaExtractor", "Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown");
                                                        str30 = "audio/x-unknown";
                                                        i11 = -1;
                                                        i12 = -1;
                                                        singletonList = null;
                                                        str12 = null;
                                                        if (c1230c.P != null) {
                                                            str12 = c13.f14960a;
                                                            str30 = "video/dolby-vision";
                                                            break;
                                                        }
                                                        int i212 = (c1230c.f15885X ? 1 : 0) | (!c1230c.f15884W ? 2 : 0);
                                                        C1371n c1371n2 = new C1371n();
                                                        i14 = AbstractC1341D.i(str30);
                                                        str7 = str11;
                                                        Map map2 = f15918k0;
                                                        if (i14) {
                                                        }
                                                        str14 = c1230c.f15890b;
                                                        if (str14 != null) {
                                                        }
                                                        c1371n2.f16920a = Integer.toString(i20);
                                                        c1371n2.l = AbstractC1341D.n(c1230c.f15888a ? "video/webm" : "video/x-matroska");
                                                        c1371n2.m = AbstractC1341D.n(str30);
                                                        c1371n2.f16931n = i12;
                                                        c1371n2.f16923d = c1230c.f15886Y;
                                                        c1371n2.f16924e = i212;
                                                        c1371n2.f16933p = singletonList;
                                                        c1371n2.f16929j = str12;
                                                        c1371n2.f16934q = c1230c.m;
                                                        C1372o c1372o22 = new C1372o(c1371n2);
                                                        I w922 = sVar.w(c1230c.f15892d, i15);
                                                        c1230c.f15887Z = w922;
                                                        w922.c(c1372o22);
                                                        sparseArray.put(c1230c.f15892d, c1230c);
                                                        c1231d = c1231d3;
                                                        break;
                                                    }
                                                    int i28 = c1230c.f15879R;
                                                    String str32 = AbstractC1527v.f17731a;
                                                    i11 = AbstractC1527v.A(i28, ByteOrder.LITTLE_ENDIAN);
                                                    if (i11 == 0) {
                                                        AbstractC1506a.A("MatroskaExtractor", "Unsupported PCM bit depth: " + c1230c.f15879R + ". Setting mimeType to audio/x-unknown");
                                                        str30 = "audio/x-unknown";
                                                        i11 = -1;
                                                        i12 = -1;
                                                        singletonList = null;
                                                        str12 = null;
                                                        if (c1230c.P != null) {
                                                        }
                                                        int i2122 = (c1230c.f15885X ? 1 : 0) | (!c1230c.f15884W ? 2 : 0);
                                                        C1371n c1371n22 = new C1371n();
                                                        i14 = AbstractC1341D.i(str30);
                                                        str7 = str11;
                                                        Map map22 = f15918k0;
                                                        if (i14) {
                                                        }
                                                        str14 = c1230c.f15890b;
                                                        if (str14 != null) {
                                                        }
                                                        c1371n22.f16920a = Integer.toString(i20);
                                                        c1371n22.l = AbstractC1341D.n(c1230c.f15888a ? "video/webm" : "video/x-matroska");
                                                        c1371n22.m = AbstractC1341D.n(str30);
                                                        c1371n22.f16931n = i12;
                                                        c1371n22.f16923d = c1230c.f15886Y;
                                                        c1371n22.f16924e = i2122;
                                                        c1371n22.f16933p = singletonList;
                                                        c1371n22.f16929j = str12;
                                                        c1371n22.f16934q = c1230c.m;
                                                        C1372o c1372o222 = new C1372o(c1371n22);
                                                        I w9222 = sVar.w(c1230c.f15892d, i15);
                                                        c1230c.f15887Z = w9222;
                                                        w9222.c(c1372o222);
                                                        sparseArray.put(c1230c.f15892d, c1230c);
                                                        c1231d = c1231d3;
                                                    } else {
                                                        str30 = "audio/raw";
                                                        i12 = -1;
                                                        singletonList = null;
                                                        str12 = null;
                                                        if (c1230c.P != null) {
                                                        }
                                                        int i21222 = (c1230c.f15885X ? 1 : 0) | (!c1230c.f15884W ? 2 : 0);
                                                        C1371n c1371n222 = new C1371n();
                                                        i14 = AbstractC1341D.i(str30);
                                                        str7 = str11;
                                                        Map map222 = f15918k0;
                                                        if (i14) {
                                                        }
                                                        str14 = c1230c.f15890b;
                                                        if (str14 != null) {
                                                        }
                                                        c1371n222.f16920a = Integer.toString(i20);
                                                        c1371n222.l = AbstractC1341D.n(c1230c.f15888a ? "video/webm" : "video/x-matroska");
                                                        c1371n222.m = AbstractC1341D.n(str30);
                                                        c1371n222.f16931n = i12;
                                                        c1371n222.f16923d = c1230c.f15886Y;
                                                        c1371n222.f16924e = i21222;
                                                        c1371n222.f16933p = singletonList;
                                                        c1371n222.f16929j = str12;
                                                        c1371n222.f16934q = c1230c.m;
                                                        C1372o c1372o2222 = new C1372o(c1371n222);
                                                        I w92222 = sVar.w(c1230c.f15892d, i15);
                                                        c1230c.f15887Z = w92222;
                                                        w92222.c(c1372o2222);
                                                        sparseArray.put(c1230c.f15892d, c1230c);
                                                        c1231d = c1231d3;
                                                    }
                                                } catch (ArrayIndexOutOfBoundsException unused) {
                                                    throw C1342E.a(null, "Error parsing MS/ACM codec private");
                                                }
                                                break;
                                            case 3:
                                                str6 = str18;
                                                str5 = str19;
                                                str11 = str20;
                                                c1230c.f15883V = new J();
                                                str30 = "audio/true-hd";
                                                i11 = -1;
                                                i12 = -1;
                                                singletonList = null;
                                                str12 = null;
                                                if (c1230c.P != null) {
                                                }
                                                int i212222 = (c1230c.f15885X ? 1 : 0) | (!c1230c.f15884W ? 2 : 0);
                                                C1371n c1371n2222 = new C1371n();
                                                i14 = AbstractC1341D.i(str30);
                                                str7 = str11;
                                                Map map2222 = f15918k0;
                                                if (i14) {
                                                }
                                                str14 = c1230c.f15890b;
                                                if (str14 != null) {
                                                }
                                                c1371n2222.f16920a = Integer.toString(i20);
                                                c1371n2222.l = AbstractC1341D.n(c1230c.f15888a ? "video/webm" : "video/x-matroska");
                                                c1371n2222.m = AbstractC1341D.n(str30);
                                                c1371n2222.f16931n = i12;
                                                c1371n2222.f16923d = c1230c.f15886Y;
                                                c1371n2222.f16924e = i212222;
                                                c1371n2222.f16933p = singletonList;
                                                c1371n2222.f16929j = str12;
                                                c1371n2222.f16934q = c1230c.m;
                                                C1372o c1372o22222 = new C1372o(c1371n2222);
                                                I w922222 = sVar.w(c1230c.f15892d, i15);
                                                c1230c.f15887Z = w922222;
                                                w922222.c(c1372o22222);
                                                sparseArray.put(c1230c.f15892d, c1230c);
                                                c1231d = c1231d3;
                                                break;
                                            case 4:
                                                str6 = str18;
                                                str5 = str19;
                                                str11 = str20;
                                                byte[] a4 = c1230c.a(str29);
                                                try {
                                                    r82 = a4[0];
                                                    try {
                                                        if (r82 != c14) {
                                                            throw C1342E.a(null, "Error parsing vorbis codec private");
                                                        }
                                                        int i29 = 0;
                                                        int i30 = 1;
                                                        while (true) {
                                                            int i31 = a4[i30] & 255;
                                                            if (i31 != 255) {
                                                                int i32 = i30 + 1;
                                                                int i33 = i29 + i31;
                                                                int i34 = 0;
                                                                while (true) {
                                                                    int i35 = a4[i32] & 255;
                                                                    if (i35 != 255) {
                                                                        int i36 = i32 + 1;
                                                                        int i37 = i34 + i35;
                                                                        if (a4[i36] != 1) {
                                                                            throw C1342E.a(null, "Error parsing vorbis codec private");
                                                                        }
                                                                        byte[] bArr4 = new byte[i33];
                                                                        System.arraycopy(a4, i36, bArr4, 0, i33);
                                                                        int i38 = i36 + i33;
                                                                        if (a4[i38] != 3) {
                                                                            throw C1342E.a(null, "Error parsing vorbis codec private");
                                                                        }
                                                                        int i39 = i38 + i37;
                                                                        if (a4[i39] != 5) {
                                                                            throw C1342E.a(null, "Error parsing vorbis codec private");
                                                                        }
                                                                        byte[] bArr5 = new byte[a4.length - i39];
                                                                        System.arraycopy(a4, i39, bArr5, 0, a4.length - i39);
                                                                        arrayList = new ArrayList(2);
                                                                        arrayList.add(bArr4);
                                                                        arrayList.add(bArr5);
                                                                        str30 = "audio/vorbis";
                                                                        i13 = 8192;
                                                                        singletonList = arrayList;
                                                                        i12 = i13;
                                                                        i11 = -1;
                                                                        str12 = null;
                                                                        if (c1230c.P != null) {
                                                                        }
                                                                        int i2122222 = (c1230c.f15885X ? 1 : 0) | (!c1230c.f15884W ? 2 : 0);
                                                                        C1371n c1371n22222 = new C1371n();
                                                                        i14 = AbstractC1341D.i(str30);
                                                                        str7 = str11;
                                                                        Map map22222 = f15918k0;
                                                                        if (i14) {
                                                                        }
                                                                        str14 = c1230c.f15890b;
                                                                        if (str14 != null) {
                                                                        }
                                                                        c1371n22222.f16920a = Integer.toString(i20);
                                                                        c1371n22222.l = AbstractC1341D.n(c1230c.f15888a ? "video/webm" : "video/x-matroska");
                                                                        c1371n22222.m = AbstractC1341D.n(str30);
                                                                        c1371n22222.f16931n = i12;
                                                                        c1371n22222.f16923d = c1230c.f15886Y;
                                                                        c1371n22222.f16924e = i2122222;
                                                                        c1371n22222.f16933p = singletonList;
                                                                        c1371n22222.f16929j = str12;
                                                                        c1371n22222.f16934q = c1230c.m;
                                                                        C1372o c1372o222222 = new C1372o(c1371n22222);
                                                                        I w9222222 = sVar.w(c1230c.f15892d, i15);
                                                                        c1230c.f15887Z = w9222222;
                                                                        w9222222.c(c1372o222222);
                                                                        sparseArray.put(c1230c.f15892d, c1230c);
                                                                        c1231d = c1231d3;
                                                                        break;
                                                                    } else {
                                                                        i34 += 255;
                                                                        i32++;
                                                                    }
                                                                }
                                                            } else {
                                                                i29 += 255;
                                                                i30++;
                                                            }
                                                        }
                                                    } catch (ArrayIndexOutOfBoundsException unused2) {
                                                        throw C1342E.a(r82, "Error parsing vorbis codec private");
                                                    }
                                                } catch (ArrayIndexOutOfBoundsException unused3) {
                                                    r82 = 0;
                                                }
                                                break;
                                            case 5:
                                                str6 = str18;
                                                str5 = str19;
                                                str11 = str20;
                                                c11 = 15;
                                                str30 = "audio/mpeg-L2";
                                                i11 = -1;
                                                i12 = 4096;
                                                singletonList = null;
                                                str12 = null;
                                                if (c1230c.P != null) {
                                                }
                                                int i21222222 = (c1230c.f15885X ? 1 : 0) | (!c1230c.f15884W ? 2 : 0);
                                                C1371n c1371n222222 = new C1371n();
                                                i14 = AbstractC1341D.i(str30);
                                                str7 = str11;
                                                Map map222222 = f15918k0;
                                                if (i14) {
                                                }
                                                str14 = c1230c.f15890b;
                                                if (str14 != null) {
                                                }
                                                c1371n222222.f16920a = Integer.toString(i20);
                                                c1371n222222.l = AbstractC1341D.n(c1230c.f15888a ? "video/webm" : "video/x-matroska");
                                                c1371n222222.m = AbstractC1341D.n(str30);
                                                c1371n222222.f16931n = i12;
                                                c1371n222222.f16923d = c1230c.f15886Y;
                                                c1371n222222.f16924e = i21222222;
                                                c1371n222222.f16933p = singletonList;
                                                c1371n222222.f16929j = str12;
                                                c1371n222222.f16934q = c1230c.m;
                                                C1372o c1372o2222222 = new C1372o(c1371n222222);
                                                I w92222222 = sVar.w(c1230c.f15892d, i15);
                                                c1230c.f15887Z = w92222222;
                                                w92222222.c(c1372o2222222);
                                                sparseArray.put(c1230c.f15892d, c1230c);
                                                c1231d = c1231d3;
                                                break;
                                            case 6:
                                                str6 = str18;
                                                str5 = str19;
                                                str11 = str20;
                                                c11 = 15;
                                                str30 = "audio/mpeg";
                                                i11 = -1;
                                                i12 = 4096;
                                                singletonList = null;
                                                str12 = null;
                                                if (c1230c.P != null) {
                                                }
                                                int i212222222 = (c1230c.f15885X ? 1 : 0) | (!c1230c.f15884W ? 2 : 0);
                                                C1371n c1371n2222222 = new C1371n();
                                                i14 = AbstractC1341D.i(str30);
                                                str7 = str11;
                                                Map map2222222 = f15918k0;
                                                if (i14) {
                                                }
                                                str14 = c1230c.f15890b;
                                                if (str14 != null) {
                                                }
                                                c1371n2222222.f16920a = Integer.toString(i20);
                                                c1371n2222222.l = AbstractC1341D.n(c1230c.f15888a ? "video/webm" : "video/x-matroska");
                                                c1371n2222222.m = AbstractC1341D.n(str30);
                                                c1371n2222222.f16931n = i12;
                                                c1371n2222222.f16923d = c1230c.f15886Y;
                                                c1371n2222222.f16924e = i212222222;
                                                c1371n2222222.f16933p = singletonList;
                                                c1371n2222222.f16929j = str12;
                                                c1371n2222222.f16934q = c1230c.m;
                                                C1372o c1372o22222222 = new C1372o(c1371n2222222);
                                                I w922222222 = sVar.w(c1230c.f15892d, i15);
                                                c1230c.f15887Z = w922222222;
                                                w922222222.c(c1372o22222222);
                                                sparseArray.put(c1230c.f15892d, c1230c);
                                                c1231d = c1231d3;
                                                break;
                                            case 7:
                                                str6 = str18;
                                                str5 = str19;
                                                str11 = str20;
                                                C1521p c1521p2 = new C1521p(c1230c.a(c1230c.f15891c));
                                                try {
                                                    c1521p2.K(16);
                                                    long o8 = c1521p2.o();
                                                    if (o8 == 1482049860) {
                                                        runtimeException2 = null;
                                                        try {
                                                            pair = new Pair("video/divx", null);
                                                            str13 = null;
                                                            c12 = 15;
                                                        } catch (ArrayIndexOutOfBoundsException unused4) {
                                                            runtimeException = runtimeException2;
                                                            throw C1342E.a(runtimeException, "Error parsing FourCC private data");
                                                        }
                                                    } else if (o8 == 859189832) {
                                                        pair = new Pair("video/3gpp", null);
                                                        str13 = null;
                                                        c12 = 15;
                                                    } else {
                                                        if (o8 == 826496599) {
                                                            byte[] bArr6 = c1521p2.f17717a;
                                                            for (int i40 = c1521p2.f17718b + 20; i40 < bArr6.length - 4; i40++) {
                                                                if (bArr6[i40] == 0 && bArr6[i40 + 1] == 0 && bArr6[i40 + 2] == 1) {
                                                                    c12 = 15;
                                                                    if (bArr6[i40 + 3] == 15) {
                                                                        pair = new Pair("video/wvc1", Collections.singletonList(Arrays.copyOfRange(bArr6, i40, bArr6.length)));
                                                                        str13 = null;
                                                                    }
                                                                }
                                                            }
                                                            runtimeException2 = null;
                                                            throw C1342E.a(null, "Failed to find FourCC VC1 initialization data");
                                                        }
                                                        c12 = 15;
                                                        AbstractC1506a.A("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                                                        str13 = null;
                                                        pair = new Pair("video/x-unknown", null);
                                                    }
                                                    str30 = (String) pair.first;
                                                    List list = (List) pair.second;
                                                    i11 = -1;
                                                    i12 = -1;
                                                    str12 = str13;
                                                    singletonList = list;
                                                    if (c1230c.P != null) {
                                                    }
                                                    int i2122222222 = (c1230c.f15885X ? 1 : 0) | (!c1230c.f15884W ? 2 : 0);
                                                    C1371n c1371n22222222 = new C1371n();
                                                    i14 = AbstractC1341D.i(str30);
                                                    str7 = str11;
                                                    Map map22222222 = f15918k0;
                                                    if (i14) {
                                                    }
                                                    str14 = c1230c.f15890b;
                                                    if (str14 != null) {
                                                    }
                                                    c1371n22222222.f16920a = Integer.toString(i20);
                                                    c1371n22222222.l = AbstractC1341D.n(c1230c.f15888a ? "video/webm" : "video/x-matroska");
                                                    c1371n22222222.m = AbstractC1341D.n(str30);
                                                    c1371n22222222.f16931n = i12;
                                                    c1371n22222222.f16923d = c1230c.f15886Y;
                                                    c1371n22222222.f16924e = i2122222222;
                                                    c1371n22222222.f16933p = singletonList;
                                                    c1371n22222222.f16929j = str12;
                                                    c1371n22222222.f16934q = c1230c.m;
                                                    C1372o c1372o222222222 = new C1372o(c1371n22222222);
                                                    I w9222222222 = sVar.w(c1230c.f15892d, i15);
                                                    c1230c.f15887Z = w9222222222;
                                                    w9222222222.c(c1372o222222222);
                                                    sparseArray.put(c1230c.f15892d, c1230c);
                                                    c1231d = c1231d3;
                                                    break;
                                                } catch (ArrayIndexOutOfBoundsException unused5) {
                                                    runtimeException = null;
                                                }
                                                break;
                                            case '\b':
                                                str6 = str18;
                                                str5 = str19;
                                                str11 = str20;
                                                byte[] bArr7 = new byte[4];
                                                System.arraycopy(c1230c.a(str29), 0, bArr7, 0, 4);
                                                singletonList = AbstractC1451L.H(bArr7);
                                                str30 = "application/dvbsubs";
                                                i11 = -1;
                                                i12 = -1;
                                                str12 = null;
                                                if (c1230c.P != null) {
                                                }
                                                int i21222222222 = (c1230c.f15885X ? 1 : 0) | (!c1230c.f15884W ? 2 : 0);
                                                C1371n c1371n222222222 = new C1371n();
                                                i14 = AbstractC1341D.i(str30);
                                                str7 = str11;
                                                Map map222222222 = f15918k0;
                                                if (i14) {
                                                }
                                                str14 = c1230c.f15890b;
                                                if (str14 != null) {
                                                }
                                                c1371n222222222.f16920a = Integer.toString(i20);
                                                c1371n222222222.l = AbstractC1341D.n(c1230c.f15888a ? "video/webm" : "video/x-matroska");
                                                c1371n222222222.m = AbstractC1341D.n(str30);
                                                c1371n222222222.f16931n = i12;
                                                c1371n222222222.f16923d = c1230c.f15886Y;
                                                c1371n222222222.f16924e = i21222222222;
                                                c1371n222222222.f16933p = singletonList;
                                                c1371n222222222.f16929j = str12;
                                                c1371n222222222.f16934q = c1230c.m;
                                                C1372o c1372o2222222222 = new C1372o(c1371n222222222);
                                                I w92222222222 = sVar.w(c1230c.f15892d, i15);
                                                c1230c.f15887Z = w92222222222;
                                                w92222222222.c(c1372o2222222222);
                                                sparseArray.put(c1230c.f15892d, c1230c);
                                                c1231d = c1231d3;
                                                break;
                                            case '\n':
                                                str6 = str18;
                                                str5 = str19;
                                                str11 = str20;
                                                C0353e a6 = C0353e.a(new C1521p(c1230c.a(c1230c.f15891c)));
                                                c1230c.f15889a0 = a6.f8323b;
                                                ArrayList arrayList2 = a6.f8322a;
                                                str30 = "video/avc";
                                                str12 = a6.l;
                                                singletonList = arrayList2;
                                                i11 = -1;
                                                i12 = -1;
                                                if (c1230c.P != null) {
                                                }
                                                int i212222222222 = (c1230c.f15885X ? 1 : 0) | (!c1230c.f15884W ? 2 : 0);
                                                C1371n c1371n2222222222 = new C1371n();
                                                i14 = AbstractC1341D.i(str30);
                                                str7 = str11;
                                                Map map2222222222 = f15918k0;
                                                if (i14) {
                                                }
                                                str14 = c1230c.f15890b;
                                                if (str14 != null) {
                                                }
                                                c1371n2222222222.f16920a = Integer.toString(i20);
                                                c1371n2222222222.l = AbstractC1341D.n(c1230c.f15888a ? "video/webm" : "video/x-matroska");
                                                c1371n2222222222.m = AbstractC1341D.n(str30);
                                                c1371n2222222222.f16931n = i12;
                                                c1371n2222222222.f16923d = c1230c.f15886Y;
                                                c1371n2222222222.f16924e = i212222222222;
                                                c1371n2222222222.f16933p = singletonList;
                                                c1371n2222222222.f16929j = str12;
                                                c1371n2222222222.f16934q = c1230c.m;
                                                C1372o c1372o22222222222 = new C1372o(c1371n2222222222);
                                                I w922222222222 = sVar.w(c1230c.f15892d, i15);
                                                c1230c.f15887Z = w922222222222;
                                                w922222222222.c(c1372o22222222222);
                                                sparseArray.put(c1230c.f15892d, c1230c);
                                                c1231d = c1231d3;
                                                break;
                                            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                                                str6 = str18;
                                                str5 = str19;
                                                str11 = str20;
                                                singletonList = AbstractC1451L.H(c1230c.a(str29));
                                                str30 = "application/vobsub";
                                                i11 = -1;
                                                i12 = -1;
                                                str12 = null;
                                                if (c1230c.P != null) {
                                                }
                                                int i2122222222222 = (c1230c.f15885X ? 1 : 0) | (!c1230c.f15884W ? 2 : 0);
                                                C1371n c1371n22222222222 = new C1371n();
                                                i14 = AbstractC1341D.i(str30);
                                                str7 = str11;
                                                Map map22222222222 = f15918k0;
                                                if (i14) {
                                                }
                                                str14 = c1230c.f15890b;
                                                if (str14 != null) {
                                                }
                                                c1371n22222222222.f16920a = Integer.toString(i20);
                                                c1371n22222222222.l = AbstractC1341D.n(c1230c.f15888a ? "video/webm" : "video/x-matroska");
                                                c1371n22222222222.m = AbstractC1341D.n(str30);
                                                c1371n22222222222.f16931n = i12;
                                                c1371n22222222222.f16923d = c1230c.f15886Y;
                                                c1371n22222222222.f16924e = i2122222222222;
                                                c1371n22222222222.f16933p = singletonList;
                                                c1371n22222222222.f16929j = str12;
                                                c1371n22222222222.f16934q = c1230c.m;
                                                C1372o c1372o222222222222 = new C1372o(c1371n22222222222);
                                                I w9222222222222 = sVar.w(c1230c.f15892d, i15);
                                                c1230c.f15887Z = w9222222222222;
                                                w9222222222222.c(c1372o222222222222);
                                                sparseArray.put(c1230c.f15892d, c1230c);
                                                c1231d = c1231d3;
                                                break;
                                            case '\f':
                                                str6 = str18;
                                                str5 = str19;
                                                str11 = str20;
                                                str30 = "audio/vnd.dts.hd";
                                                i11 = -1;
                                                i12 = -1;
                                                singletonList = null;
                                                str12 = null;
                                                if (c1230c.P != null) {
                                                }
                                                int i21222222222222 = (c1230c.f15885X ? 1 : 0) | (!c1230c.f15884W ? 2 : 0);
                                                C1371n c1371n222222222222 = new C1371n();
                                                i14 = AbstractC1341D.i(str30);
                                                str7 = str11;
                                                Map map222222222222 = f15918k0;
                                                if (i14) {
                                                }
                                                str14 = c1230c.f15890b;
                                                if (str14 != null) {
                                                }
                                                c1371n222222222222.f16920a = Integer.toString(i20);
                                                c1371n222222222222.l = AbstractC1341D.n(c1230c.f15888a ? "video/webm" : "video/x-matroska");
                                                c1371n222222222222.m = AbstractC1341D.n(str30);
                                                c1371n222222222222.f16931n = i12;
                                                c1371n222222222222.f16923d = c1230c.f15886Y;
                                                c1371n222222222222.f16924e = i21222222222222;
                                                c1371n222222222222.f16933p = singletonList;
                                                c1371n222222222222.f16929j = str12;
                                                c1371n222222222222.f16934q = c1230c.m;
                                                C1372o c1372o2222222222222 = new C1372o(c1371n222222222222);
                                                I w92222222222222 = sVar.w(c1230c.f15892d, i15);
                                                c1230c.f15887Z = w92222222222222;
                                                w92222222222222.c(c1372o2222222222222);
                                                sparseArray.put(c1230c.f15892d, c1230c);
                                                c1231d = c1231d3;
                                                break;
                                            case '\r':
                                                str6 = str18;
                                                str5 = str19;
                                                str11 = str20;
                                                List singletonList2 = Collections.singletonList(c1230c.a(str29));
                                                byte[] bArr8 = c1230c.l;
                                                C0349a r10 = AbstractC0350b.r(new K(bArr8, bArr8.length), false);
                                                c1230c.f15880S = r10.f8284b;
                                                c1230c.f15878Q = r10.f8285c;
                                                str30 = "audio/mp4a-latm";
                                                String str33 = r10.f8283a;
                                                singletonList = singletonList2;
                                                str12 = str33;
                                                i11 = -1;
                                                i12 = -1;
                                                if (c1230c.P != null) {
                                                }
                                                int i212222222222222 = (c1230c.f15885X ? 1 : 0) | (!c1230c.f15884W ? 2 : 0);
                                                C1371n c1371n2222222222222 = new C1371n();
                                                i14 = AbstractC1341D.i(str30);
                                                str7 = str11;
                                                Map map2222222222222 = f15918k0;
                                                if (i14) {
                                                }
                                                str14 = c1230c.f15890b;
                                                if (str14 != null) {
                                                }
                                                c1371n2222222222222.f16920a = Integer.toString(i20);
                                                c1371n2222222222222.l = AbstractC1341D.n(c1230c.f15888a ? "video/webm" : "video/x-matroska");
                                                c1371n2222222222222.m = AbstractC1341D.n(str30);
                                                c1371n2222222222222.f16931n = i12;
                                                c1371n2222222222222.f16923d = c1230c.f15886Y;
                                                c1371n2222222222222.f16924e = i212222222222222;
                                                c1371n2222222222222.f16933p = singletonList;
                                                c1371n2222222222222.f16929j = str12;
                                                c1371n2222222222222.f16934q = c1230c.m;
                                                C1372o c1372o22222222222222 = new C1372o(c1371n2222222222222);
                                                I w922222222222222 = sVar.w(c1230c.f15892d, i15);
                                                c1230c.f15887Z = w922222222222222;
                                                w922222222222222.c(c1372o22222222222222);
                                                sparseArray.put(c1230c.f15892d, c1230c);
                                                c1231d = c1231d3;
                                                break;
                                            case 14:
                                                str6 = str18;
                                                str5 = str19;
                                                str11 = str20;
                                                str30 = "audio/ac3";
                                                i11 = -1;
                                                i12 = -1;
                                                singletonList = null;
                                                str12 = null;
                                                if (c1230c.P != null) {
                                                }
                                                int i2122222222222222 = (c1230c.f15885X ? 1 : 0) | (!c1230c.f15884W ? 2 : 0);
                                                C1371n c1371n22222222222222 = new C1371n();
                                                i14 = AbstractC1341D.i(str30);
                                                str7 = str11;
                                                Map map22222222222222 = f15918k0;
                                                if (i14) {
                                                }
                                                str14 = c1230c.f15890b;
                                                if (str14 != null) {
                                                }
                                                c1371n22222222222222.f16920a = Integer.toString(i20);
                                                c1371n22222222222222.l = AbstractC1341D.n(c1230c.f15888a ? "video/webm" : "video/x-matroska");
                                                c1371n22222222222222.m = AbstractC1341D.n(str30);
                                                c1371n22222222222222.f16931n = i12;
                                                c1371n22222222222222.f16923d = c1230c.f15886Y;
                                                c1371n22222222222222.f16924e = i2122222222222222;
                                                c1371n22222222222222.f16933p = singletonList;
                                                c1371n22222222222222.f16929j = str12;
                                                c1371n22222222222222.f16934q = c1230c.m;
                                                C1372o c1372o222222222222222 = new C1372o(c1371n22222222222222);
                                                I w9222222222222222 = sVar.w(c1230c.f15892d, i15);
                                                c1230c.f15887Z = w9222222222222222;
                                                w9222222222222222.c(c1372o222222222222222);
                                                sparseArray.put(c1230c.f15892d, c1230c);
                                                c1231d = c1231d3;
                                                break;
                                            case 15:
                                            case 21:
                                                str6 = str18;
                                                str5 = str19;
                                                str11 = str20;
                                                str30 = "audio/vnd.dts";
                                                i11 = -1;
                                                i12 = -1;
                                                singletonList = null;
                                                str12 = null;
                                                if (c1230c.P != null) {
                                                }
                                                int i21222222222222222 = (c1230c.f15885X ? 1 : 0) | (!c1230c.f15884W ? 2 : 0);
                                                C1371n c1371n222222222222222 = new C1371n();
                                                i14 = AbstractC1341D.i(str30);
                                                str7 = str11;
                                                Map map222222222222222 = f15918k0;
                                                if (i14) {
                                                }
                                                str14 = c1230c.f15890b;
                                                if (str14 != null) {
                                                }
                                                c1371n222222222222222.f16920a = Integer.toString(i20);
                                                c1371n222222222222222.l = AbstractC1341D.n(c1230c.f15888a ? "video/webm" : "video/x-matroska");
                                                c1371n222222222222222.m = AbstractC1341D.n(str30);
                                                c1371n222222222222222.f16931n = i12;
                                                c1371n222222222222222.f16923d = c1230c.f15886Y;
                                                c1371n222222222222222.f16924e = i21222222222222222;
                                                c1371n222222222222222.f16933p = singletonList;
                                                c1371n222222222222222.f16929j = str12;
                                                c1371n222222222222222.f16934q = c1230c.m;
                                                C1372o c1372o2222222222222222 = new C1372o(c1371n222222222222222);
                                                I w92222222222222222 = sVar.w(c1230c.f15892d, i15);
                                                c1230c.f15887Z = w92222222222222222;
                                                w92222222222222222.c(c1372o2222222222222222);
                                                sparseArray.put(c1230c.f15892d, c1230c);
                                                c1231d = c1231d3;
                                                break;
                                            case 16:
                                                str6 = str18;
                                                str5 = str19;
                                                str11 = str20;
                                                byte[] bArr9 = c1230c.l;
                                                H8 = bArr9 == null ? null : AbstractC1451L.H(bArr9);
                                                str30 = "video/av01";
                                                singletonList = H8;
                                                i11 = -1;
                                                i12 = -1;
                                                str12 = null;
                                                if (c1230c.P != null) {
                                                }
                                                int i212222222222222222 = (c1230c.f15885X ? 1 : 0) | (!c1230c.f15884W ? 2 : 0);
                                                C1371n c1371n2222222222222222 = new C1371n();
                                                i14 = AbstractC1341D.i(str30);
                                                str7 = str11;
                                                Map map2222222222222222 = f15918k0;
                                                if (i14) {
                                                }
                                                str14 = c1230c.f15890b;
                                                if (str14 != null) {
                                                }
                                                c1371n2222222222222222.f16920a = Integer.toString(i20);
                                                c1371n2222222222222222.l = AbstractC1341D.n(c1230c.f15888a ? "video/webm" : "video/x-matroska");
                                                c1371n2222222222222222.m = AbstractC1341D.n(str30);
                                                c1371n2222222222222222.f16931n = i12;
                                                c1371n2222222222222222.f16923d = c1230c.f15886Y;
                                                c1371n2222222222222222.f16924e = i212222222222222222;
                                                c1371n2222222222222222.f16933p = singletonList;
                                                c1371n2222222222222222.f16929j = str12;
                                                c1371n2222222222222222.f16934q = c1230c.m;
                                                C1372o c1372o22222222222222222 = new C1372o(c1371n2222222222222222);
                                                I w922222222222222222 = sVar.w(c1230c.f15892d, i15);
                                                c1230c.f15887Z = w922222222222222222;
                                                w922222222222222222.c(c1372o22222222222222222);
                                                sparseArray.put(c1230c.f15892d, c1230c);
                                                c1231d = c1231d3;
                                                break;
                                            case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                                                str6 = str18;
                                                str5 = str19;
                                                str11 = str20;
                                                str30 = "video/x-vnd.on2.vp8";
                                                i11 = -1;
                                                i12 = -1;
                                                singletonList = null;
                                                str12 = null;
                                                if (c1230c.P != null) {
                                                }
                                                int i2122222222222222222 = (c1230c.f15885X ? 1 : 0) | (!c1230c.f15884W ? 2 : 0);
                                                C1371n c1371n22222222222222222 = new C1371n();
                                                i14 = AbstractC1341D.i(str30);
                                                str7 = str11;
                                                Map map22222222222222222 = f15918k0;
                                                if (i14) {
                                                }
                                                str14 = c1230c.f15890b;
                                                if (str14 != null) {
                                                }
                                                c1371n22222222222222222.f16920a = Integer.toString(i20);
                                                c1371n22222222222222222.l = AbstractC1341D.n(c1230c.f15888a ? "video/webm" : "video/x-matroska");
                                                c1371n22222222222222222.m = AbstractC1341D.n(str30);
                                                c1371n22222222222222222.f16931n = i12;
                                                c1371n22222222222222222.f16923d = c1230c.f15886Y;
                                                c1371n22222222222222222.f16924e = i2122222222222222222;
                                                c1371n22222222222222222.f16933p = singletonList;
                                                c1371n22222222222222222.f16929j = str12;
                                                c1371n22222222222222222.f16934q = c1230c.m;
                                                C1372o c1372o222222222222222222 = new C1372o(c1371n22222222222222222);
                                                I w9222222222222222222 = sVar.w(c1230c.f15892d, i15);
                                                c1230c.f15887Z = w9222222222222222222;
                                                w9222222222222222222.c(c1372o222222222222222222);
                                                sparseArray.put(c1230c.f15892d, c1230c);
                                                c1231d = c1231d3;
                                                break;
                                            case 18:
                                                str6 = str18;
                                                str5 = str19;
                                                str11 = str20;
                                                byte[] bArr10 = c1230c.l;
                                                H8 = bArr10 == null ? null : AbstractC1451L.H(bArr10);
                                                str30 = "video/x-vnd.on2.vp9";
                                                singletonList = H8;
                                                i11 = -1;
                                                i12 = -1;
                                                str12 = null;
                                                if (c1230c.P != null) {
                                                }
                                                int i21222222222222222222 = (c1230c.f15885X ? 1 : 0) | (!c1230c.f15884W ? 2 : 0);
                                                C1371n c1371n222222222222222222 = new C1371n();
                                                i14 = AbstractC1341D.i(str30);
                                                str7 = str11;
                                                Map map222222222222222222 = f15918k0;
                                                if (i14) {
                                                }
                                                str14 = c1230c.f15890b;
                                                if (str14 != null) {
                                                }
                                                c1371n222222222222222222.f16920a = Integer.toString(i20);
                                                c1371n222222222222222222.l = AbstractC1341D.n(c1230c.f15888a ? "video/webm" : "video/x-matroska");
                                                c1371n222222222222222222.m = AbstractC1341D.n(str30);
                                                c1371n222222222222222222.f16931n = i12;
                                                c1371n222222222222222222.f16923d = c1230c.f15886Y;
                                                c1371n222222222222222222.f16924e = i21222222222222222222;
                                                c1371n222222222222222222.f16933p = singletonList;
                                                c1371n222222222222222222.f16929j = str12;
                                                c1371n222222222222222222.f16934q = c1230c.m;
                                                C1372o c1372o2222222222222222222 = new C1372o(c1371n222222222222222222);
                                                I w92222222222222222222 = sVar.w(c1230c.f15892d, i15);
                                                c1230c.f15887Z = w92222222222222222222;
                                                w92222222222222222222.c(c1372o2222222222222222222);
                                                sparseArray.put(c1230c.f15892d, c1230c);
                                                c1231d = c1231d3;
                                                break;
                                            case 19:
                                                str6 = str18;
                                                str5 = str19;
                                                str11 = str20;
                                                str30 = "application/pgs";
                                                i11 = -1;
                                                i12 = -1;
                                                singletonList = null;
                                                str12 = null;
                                                if (c1230c.P != null) {
                                                }
                                                int i212222222222222222222 = (c1230c.f15885X ? 1 : 0) | (!c1230c.f15884W ? 2 : 0);
                                                C1371n c1371n2222222222222222222 = new C1371n();
                                                i14 = AbstractC1341D.i(str30);
                                                str7 = str11;
                                                Map map2222222222222222222 = f15918k0;
                                                if (i14) {
                                                }
                                                str14 = c1230c.f15890b;
                                                if (str14 != null) {
                                                }
                                                c1371n2222222222222222222.f16920a = Integer.toString(i20);
                                                c1371n2222222222222222222.l = AbstractC1341D.n(c1230c.f15888a ? "video/webm" : "video/x-matroska");
                                                c1371n2222222222222222222.m = AbstractC1341D.n(str30);
                                                c1371n2222222222222222222.f16931n = i12;
                                                c1371n2222222222222222222.f16923d = c1230c.f15886Y;
                                                c1371n2222222222222222222.f16924e = i212222222222222222222;
                                                c1371n2222222222222222222.f16933p = singletonList;
                                                c1371n2222222222222222222.f16929j = str12;
                                                c1371n2222222222222222222.f16934q = c1230c.m;
                                                C1372o c1372o22222222222222222222 = new C1372o(c1371n2222222222222222222);
                                                I w922222222222222222222 = sVar.w(c1230c.f15892d, i15);
                                                c1230c.f15887Z = w922222222222222222222;
                                                w922222222222222222222.c(c1372o22222222222222222222);
                                                sparseArray.put(c1230c.f15892d, c1230c);
                                                c1231d = c1231d3;
                                                break;
                                            case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                                                str6 = str18;
                                                str5 = str19;
                                                str11 = str20;
                                                i11 = -1;
                                                i12 = -1;
                                                singletonList = null;
                                                str12 = null;
                                                if (c1230c.P != null) {
                                                }
                                                int i2122222222222222222222 = (c1230c.f15885X ? 1 : 0) | (!c1230c.f15884W ? 2 : 0);
                                                C1371n c1371n22222222222222222222 = new C1371n();
                                                i14 = AbstractC1341D.i(str30);
                                                str7 = str11;
                                                Map map22222222222222222222 = f15918k0;
                                                if (i14) {
                                                }
                                                str14 = c1230c.f15890b;
                                                if (str14 != null) {
                                                }
                                                c1371n22222222222222222222.f16920a = Integer.toString(i20);
                                                c1371n22222222222222222222.l = AbstractC1341D.n(c1230c.f15888a ? "video/webm" : "video/x-matroska");
                                                c1371n22222222222222222222.m = AbstractC1341D.n(str30);
                                                c1371n22222222222222222222.f16931n = i12;
                                                c1371n22222222222222222222.f16923d = c1230c.f15886Y;
                                                c1371n22222222222222222222.f16924e = i2122222222222222222222;
                                                c1371n22222222222222222222.f16933p = singletonList;
                                                c1371n22222222222222222222.f16929j = str12;
                                                c1371n22222222222222222222.f16934q = c1230c.m;
                                                C1372o c1372o222222222222222222222 = new C1372o(c1371n22222222222222222222);
                                                I w9222222222222222222222 = sVar.w(c1230c.f15892d, i15);
                                                c1230c.f15887Z = w9222222222222222222222;
                                                w9222222222222222222222.c(c1372o222222222222222222222);
                                                sparseArray.put(c1230c.f15892d, c1230c);
                                                c1231d = c1231d3;
                                                break;
                                            case 22:
                                                str6 = str18;
                                                str5 = str19;
                                                str11 = str20;
                                                if (c1230c.f15879R == 32) {
                                                    str30 = "audio/raw";
                                                    i11 = 4;
                                                    i12 = -1;
                                                    singletonList = null;
                                                    str12 = null;
                                                    if (c1230c.P != null) {
                                                    }
                                                    int i21222222222222222222222 = (c1230c.f15885X ? 1 : 0) | (!c1230c.f15884W ? 2 : 0);
                                                    C1371n c1371n222222222222222222222 = new C1371n();
                                                    i14 = AbstractC1341D.i(str30);
                                                    str7 = str11;
                                                    Map map222222222222222222222 = f15918k0;
                                                    if (i14) {
                                                    }
                                                    str14 = c1230c.f15890b;
                                                    if (str14 != null) {
                                                    }
                                                    c1371n222222222222222222222.f16920a = Integer.toString(i20);
                                                    c1371n222222222222222222222.l = AbstractC1341D.n(c1230c.f15888a ? "video/webm" : "video/x-matroska");
                                                    c1371n222222222222222222222.m = AbstractC1341D.n(str30);
                                                    c1371n222222222222222222222.f16931n = i12;
                                                    c1371n222222222222222222222.f16923d = c1230c.f15886Y;
                                                    c1371n222222222222222222222.f16924e = i21222222222222222222222;
                                                    c1371n222222222222222222222.f16933p = singletonList;
                                                    c1371n222222222222222222222.f16929j = str12;
                                                    c1371n222222222222222222222.f16934q = c1230c.m;
                                                    C1372o c1372o2222222222222222222222 = new C1372o(c1371n222222222222222222222);
                                                    I w92222222222222222222222 = sVar.w(c1230c.f15892d, i15);
                                                    c1230c.f15887Z = w92222222222222222222222;
                                                    w92222222222222222222222.c(c1372o2222222222222222222222);
                                                    sparseArray.put(c1230c.f15892d, c1230c);
                                                    c1231d = c1231d3;
                                                    break;
                                                } else {
                                                    AbstractC1506a.A("MatroskaExtractor", "Unsupported floating point PCM bit depth: " + c1230c.f15879R + ". Setting mimeType to audio/x-unknown");
                                                    str30 = "audio/x-unknown";
                                                    i11 = -1;
                                                    i12 = -1;
                                                    singletonList = null;
                                                    str12 = null;
                                                    if (c1230c.P != null) {
                                                    }
                                                    int i212222222222222222222222 = (c1230c.f15885X ? 1 : 0) | (!c1230c.f15884W ? 2 : 0);
                                                    C1371n c1371n2222222222222222222222 = new C1371n();
                                                    i14 = AbstractC1341D.i(str30);
                                                    str7 = str11;
                                                    Map map2222222222222222222222 = f15918k0;
                                                    if (i14) {
                                                    }
                                                    str14 = c1230c.f15890b;
                                                    if (str14 != null) {
                                                    }
                                                    c1371n2222222222222222222222.f16920a = Integer.toString(i20);
                                                    c1371n2222222222222222222222.l = AbstractC1341D.n(c1230c.f15888a ? "video/webm" : "video/x-matroska");
                                                    c1371n2222222222222222222222.m = AbstractC1341D.n(str30);
                                                    c1371n2222222222222222222222.f16931n = i12;
                                                    c1371n2222222222222222222222.f16923d = c1230c.f15886Y;
                                                    c1371n2222222222222222222222.f16924e = i212222222222222222222222;
                                                    c1371n2222222222222222222222.f16933p = singletonList;
                                                    c1371n2222222222222222222222.f16929j = str12;
                                                    c1371n2222222222222222222222.f16934q = c1230c.m;
                                                    C1372o c1372o22222222222222222222222 = new C1372o(c1371n2222222222222222222222);
                                                    I w922222222222222222222222 = sVar.w(c1230c.f15892d, i15);
                                                    c1230c.f15887Z = w922222222222222222222222;
                                                    w922222222222222222222222.c(c1372o22222222222222222222222);
                                                    sparseArray.put(c1230c.f15892d, c1230c);
                                                    c1231d = c1231d3;
                                                }
                                                break;
                                            case 23:
                                                str6 = str18;
                                                str5 = str19;
                                                str11 = str20;
                                                int i41 = c1230c.f15879R;
                                                if (i41 == 8) {
                                                    str30 = "audio/raw";
                                                    i11 = 3;
                                                    i12 = -1;
                                                    singletonList = null;
                                                    str12 = null;
                                                    if (c1230c.P != null) {
                                                    }
                                                    int i2122222222222222222222222 = (c1230c.f15885X ? 1 : 0) | (!c1230c.f15884W ? 2 : 0);
                                                    C1371n c1371n22222222222222222222222 = new C1371n();
                                                    i14 = AbstractC1341D.i(str30);
                                                    str7 = str11;
                                                    Map map22222222222222222222222 = f15918k0;
                                                    if (i14) {
                                                    }
                                                    str14 = c1230c.f15890b;
                                                    if (str14 != null) {
                                                    }
                                                    c1371n22222222222222222222222.f16920a = Integer.toString(i20);
                                                    c1371n22222222222222222222222.l = AbstractC1341D.n(c1230c.f15888a ? "video/webm" : "video/x-matroska");
                                                    c1371n22222222222222222222222.m = AbstractC1341D.n(str30);
                                                    c1371n22222222222222222222222.f16931n = i12;
                                                    c1371n22222222222222222222222.f16923d = c1230c.f15886Y;
                                                    c1371n22222222222222222222222.f16924e = i2122222222222222222222222;
                                                    c1371n22222222222222222222222.f16933p = singletonList;
                                                    c1371n22222222222222222222222.f16929j = str12;
                                                    c1371n22222222222222222222222.f16934q = c1230c.m;
                                                    C1372o c1372o222222222222222222222222 = new C1372o(c1371n22222222222222222222222);
                                                    I w9222222222222222222222222 = sVar.w(c1230c.f15892d, i15);
                                                    c1230c.f15887Z = w9222222222222222222222222;
                                                    w9222222222222222222222222.c(c1372o222222222222222222222222);
                                                    sparseArray.put(c1230c.f15892d, c1230c);
                                                    c1231d = c1231d3;
                                                    break;
                                                } else {
                                                    if (i41 == 16) {
                                                        i11 = 268435456;
                                                    } else if (i41 == 24) {
                                                        i11 = 1342177280;
                                                    } else if (i41 == 32) {
                                                        i11 = 1610612736;
                                                    } else {
                                                        AbstractC1506a.A("MatroskaExtractor", "Unsupported big endian PCM bit depth: " + c1230c.f15879R + ". Setting mimeType to audio/x-unknown");
                                                        str30 = "audio/x-unknown";
                                                        i11 = -1;
                                                        i12 = -1;
                                                        singletonList = null;
                                                        str12 = null;
                                                        if (c1230c.P != null) {
                                                        }
                                                        int i21222222222222222222222222 = (c1230c.f15885X ? 1 : 0) | (!c1230c.f15884W ? 2 : 0);
                                                        C1371n c1371n222222222222222222222222 = new C1371n();
                                                        i14 = AbstractC1341D.i(str30);
                                                        str7 = str11;
                                                        Map map222222222222222222222222 = f15918k0;
                                                        if (i14) {
                                                        }
                                                        str14 = c1230c.f15890b;
                                                        if (str14 != null) {
                                                        }
                                                        c1371n222222222222222222222222.f16920a = Integer.toString(i20);
                                                        c1371n222222222222222222222222.l = AbstractC1341D.n(c1230c.f15888a ? "video/webm" : "video/x-matroska");
                                                        c1371n222222222222222222222222.m = AbstractC1341D.n(str30);
                                                        c1371n222222222222222222222222.f16931n = i12;
                                                        c1371n222222222222222222222222.f16923d = c1230c.f15886Y;
                                                        c1371n222222222222222222222222.f16924e = i21222222222222222222222222;
                                                        c1371n222222222222222222222222.f16933p = singletonList;
                                                        c1371n222222222222222222222222.f16929j = str12;
                                                        c1371n222222222222222222222222.f16934q = c1230c.m;
                                                        C1372o c1372o2222222222222222222222222 = new C1372o(c1371n222222222222222222222222);
                                                        I w92222222222222222222222222 = sVar.w(c1230c.f15892d, i15);
                                                        c1230c.f15887Z = w92222222222222222222222222;
                                                        w92222222222222222222222222.c(c1372o2222222222222222222222222);
                                                        sparseArray.put(c1230c.f15892d, c1230c);
                                                        c1231d = c1231d3;
                                                    }
                                                    str30 = "audio/raw";
                                                    i12 = -1;
                                                    singletonList = null;
                                                    str12 = null;
                                                    if (c1230c.P != null) {
                                                    }
                                                    int i212222222222222222222222222 = (c1230c.f15885X ? 1 : 0) | (!c1230c.f15884W ? 2 : 0);
                                                    C1371n c1371n2222222222222222222222222 = new C1371n();
                                                    i14 = AbstractC1341D.i(str30);
                                                    str7 = str11;
                                                    Map map2222222222222222222222222 = f15918k0;
                                                    if (i14) {
                                                    }
                                                    str14 = c1230c.f15890b;
                                                    if (str14 != null) {
                                                    }
                                                    c1371n2222222222222222222222222.f16920a = Integer.toString(i20);
                                                    c1371n2222222222222222222222222.l = AbstractC1341D.n(c1230c.f15888a ? "video/webm" : "video/x-matroska");
                                                    c1371n2222222222222222222222222.m = AbstractC1341D.n(str30);
                                                    c1371n2222222222222222222222222.f16931n = i12;
                                                    c1371n2222222222222222222222222.f16923d = c1230c.f15886Y;
                                                    c1371n2222222222222222222222222.f16924e = i212222222222222222222222222;
                                                    c1371n2222222222222222222222222.f16933p = singletonList;
                                                    c1371n2222222222222222222222222.f16929j = str12;
                                                    c1371n2222222222222222222222222.f16934q = c1230c.m;
                                                    C1372o c1372o22222222222222222222222222 = new C1372o(c1371n2222222222222222222222222);
                                                    I w922222222222222222222222222 = sVar.w(c1230c.f15892d, i15);
                                                    c1230c.f15887Z = w922222222222222222222222222;
                                                    w922222222222222222222222222.c(c1372o22222222222222222222222222);
                                                    sparseArray.put(c1230c.f15892d, c1230c);
                                                    c1231d = c1231d3;
                                                }
                                                break;
                                            case 24:
                                                str6 = str18;
                                                str5 = str19;
                                                str11 = str20;
                                                int i42 = c1230c.f15879R;
                                                String str34 = AbstractC1527v.f17731a;
                                                i11 = AbstractC1527v.A(i42, ByteOrder.LITTLE_ENDIAN);
                                                if (i11 == 0) {
                                                    AbstractC1506a.A("MatroskaExtractor", "Unsupported little endian PCM bit depth: " + c1230c.f15879R + ". Setting mimeType to audio/x-unknown");
                                                    str30 = "audio/x-unknown";
                                                    i11 = -1;
                                                    i12 = -1;
                                                    singletonList = null;
                                                    str12 = null;
                                                    if (c1230c.P != null) {
                                                    }
                                                    int i2122222222222222222222222222 = (c1230c.f15885X ? 1 : 0) | (!c1230c.f15884W ? 2 : 0);
                                                    C1371n c1371n22222222222222222222222222 = new C1371n();
                                                    i14 = AbstractC1341D.i(str30);
                                                    str7 = str11;
                                                    Map map22222222222222222222222222 = f15918k0;
                                                    if (i14) {
                                                    }
                                                    str14 = c1230c.f15890b;
                                                    if (str14 != null) {
                                                    }
                                                    c1371n22222222222222222222222222.f16920a = Integer.toString(i20);
                                                    c1371n22222222222222222222222222.l = AbstractC1341D.n(c1230c.f15888a ? "video/webm" : "video/x-matroska");
                                                    c1371n22222222222222222222222222.m = AbstractC1341D.n(str30);
                                                    c1371n22222222222222222222222222.f16931n = i12;
                                                    c1371n22222222222222222222222222.f16923d = c1230c.f15886Y;
                                                    c1371n22222222222222222222222222.f16924e = i2122222222222222222222222222;
                                                    c1371n22222222222222222222222222.f16933p = singletonList;
                                                    c1371n22222222222222222222222222.f16929j = str12;
                                                    c1371n22222222222222222222222222.f16934q = c1230c.m;
                                                    C1372o c1372o222222222222222222222222222 = new C1372o(c1371n22222222222222222222222222);
                                                    I w9222222222222222222222222222 = sVar.w(c1230c.f15892d, i15);
                                                    c1230c.f15887Z = w9222222222222222222222222222;
                                                    w9222222222222222222222222222.c(c1372o222222222222222222222222222);
                                                    sparseArray.put(c1230c.f15892d, c1230c);
                                                    c1231d = c1231d3;
                                                    break;
                                                }
                                                str30 = "audio/raw";
                                                i12 = -1;
                                                singletonList = null;
                                                str12 = null;
                                                if (c1230c.P != null) {
                                                }
                                                int i21222222222222222222222222222 = (c1230c.f15885X ? 1 : 0) | (!c1230c.f15884W ? 2 : 0);
                                                C1371n c1371n222222222222222222222222222 = new C1371n();
                                                i14 = AbstractC1341D.i(str30);
                                                str7 = str11;
                                                Map map222222222222222222222222222 = f15918k0;
                                                if (i14) {
                                                }
                                                str14 = c1230c.f15890b;
                                                if (str14 != null) {
                                                }
                                                c1371n222222222222222222222222222.f16920a = Integer.toString(i20);
                                                c1371n222222222222222222222222222.l = AbstractC1341D.n(c1230c.f15888a ? "video/webm" : "video/x-matroska");
                                                c1371n222222222222222222222222222.m = AbstractC1341D.n(str30);
                                                c1371n222222222222222222222222222.f16931n = i12;
                                                c1371n222222222222222222222222222.f16923d = c1230c.f15886Y;
                                                c1371n222222222222222222222222222.f16924e = i21222222222222222222222222222;
                                                c1371n222222222222222222222222222.f16933p = singletonList;
                                                c1371n222222222222222222222222222.f16929j = str12;
                                                c1371n222222222222222222222222222.f16934q = c1230c.m;
                                                C1372o c1372o2222222222222222222222222222 = new C1372o(c1371n222222222222222222222222222);
                                                I w92222222222222222222222222222 = sVar.w(c1230c.f15892d, i15);
                                                c1230c.f15887Z = w92222222222222222222222222222;
                                                w92222222222222222222222222222.c(c1372o2222222222222222222222222222);
                                                sparseArray.put(c1230c.f15892d, c1230c);
                                                c1231d = c1231d3;
                                                break;
                                            case 25:
                                            case 26:
                                                str6 = str18;
                                                str5 = str19;
                                                str11 = str20;
                                                singletonList = AbstractC1451L.I(f15914g0, c1230c.a(str29));
                                                str30 = "text/x-ssa";
                                                i11 = -1;
                                                i12 = -1;
                                                str12 = null;
                                                if (c1230c.P != null) {
                                                }
                                                int i212222222222222222222222222222 = (c1230c.f15885X ? 1 : 0) | (!c1230c.f15884W ? 2 : 0);
                                                C1371n c1371n2222222222222222222222222222 = new C1371n();
                                                i14 = AbstractC1341D.i(str30);
                                                str7 = str11;
                                                Map map2222222222222222222222222222 = f15918k0;
                                                if (i14) {
                                                }
                                                str14 = c1230c.f15890b;
                                                if (str14 != null) {
                                                }
                                                c1371n2222222222222222222222222222.f16920a = Integer.toString(i20);
                                                c1371n2222222222222222222222222222.l = AbstractC1341D.n(c1230c.f15888a ? "video/webm" : "video/x-matroska");
                                                c1371n2222222222222222222222222222.m = AbstractC1341D.n(str30);
                                                c1371n2222222222222222222222222222.f16931n = i12;
                                                c1371n2222222222222222222222222222.f16923d = c1230c.f15886Y;
                                                c1371n2222222222222222222222222222.f16924e = i212222222222222222222222222222;
                                                c1371n2222222222222222222222222222.f16933p = singletonList;
                                                c1371n2222222222222222222222222222.f16929j = str12;
                                                c1371n2222222222222222222222222222.f16934q = c1230c.m;
                                                C1372o c1372o22222222222222222222222222222 = new C1372o(c1371n2222222222222222222222222222);
                                                I w922222222222222222222222222222 = sVar.w(c1230c.f15892d, i15);
                                                c1230c.f15887Z = w922222222222222222222222222222;
                                                w922222222222222222222222222222.c(c1372o22222222222222222222222222222);
                                                sparseArray.put(c1230c.f15892d, c1230c);
                                                c1231d = c1231d3;
                                                break;
                                            case 27:
                                                str6 = str18;
                                                str5 = str19;
                                                str11 = str20;
                                                z a9 = z.a(new C1521p(c1230c.a(c1230c.f15891c)), false, null);
                                                c1230c.f15889a0 = a9.f8404b;
                                                str30 = "video/hevc";
                                                List list2 = a9.f8403a;
                                                str12 = a9.f8414n;
                                                singletonList = list2;
                                                i11 = -1;
                                                i12 = -1;
                                                if (c1230c.P != null) {
                                                }
                                                int i2122222222222222222222222222222 = (c1230c.f15885X ? 1 : 0) | (!c1230c.f15884W ? 2 : 0);
                                                C1371n c1371n22222222222222222222222222222 = new C1371n();
                                                i14 = AbstractC1341D.i(str30);
                                                str7 = str11;
                                                Map map22222222222222222222222222222 = f15918k0;
                                                if (i14) {
                                                }
                                                str14 = c1230c.f15890b;
                                                if (str14 != null) {
                                                }
                                                c1371n22222222222222222222222222222.f16920a = Integer.toString(i20);
                                                c1371n22222222222222222222222222222.l = AbstractC1341D.n(c1230c.f15888a ? "video/webm" : "video/x-matroska");
                                                c1371n22222222222222222222222222222.m = AbstractC1341D.n(str30);
                                                c1371n22222222222222222222222222222.f16931n = i12;
                                                c1371n22222222222222222222222222222.f16923d = c1230c.f15886Y;
                                                c1371n22222222222222222222222222222.f16924e = i2122222222222222222222222222222;
                                                c1371n22222222222222222222222222222.f16933p = singletonList;
                                                c1371n22222222222222222222222222222.f16929j = str12;
                                                c1371n22222222222222222222222222222.f16934q = c1230c.m;
                                                C1372o c1372o222222222222222222222222222222 = new C1372o(c1371n22222222222222222222222222222);
                                                I w9222222222222222222222222222222 = sVar.w(c1230c.f15892d, i15);
                                                c1230c.f15887Z = w9222222222222222222222222222222;
                                                w9222222222222222222222222222222.c(c1372o222222222222222222222222222222);
                                                sparseArray.put(c1230c.f15892d, c1230c);
                                                c1231d = c1231d3;
                                                break;
                                            case 28:
                                                str6 = str18;
                                                str5 = str19;
                                                str11 = str20;
                                                str30 = "text/vtt";
                                                i11 = -1;
                                                i12 = -1;
                                                singletonList = null;
                                                str12 = null;
                                                if (c1230c.P != null) {
                                                }
                                                int i21222222222222222222222222222222 = (c1230c.f15885X ? 1 : 0) | (!c1230c.f15884W ? 2 : 0);
                                                C1371n c1371n222222222222222222222222222222 = new C1371n();
                                                i14 = AbstractC1341D.i(str30);
                                                str7 = str11;
                                                Map map222222222222222222222222222222 = f15918k0;
                                                if (i14) {
                                                }
                                                str14 = c1230c.f15890b;
                                                if (str14 != null) {
                                                }
                                                c1371n222222222222222222222222222222.f16920a = Integer.toString(i20);
                                                c1371n222222222222222222222222222222.l = AbstractC1341D.n(c1230c.f15888a ? "video/webm" : "video/x-matroska");
                                                c1371n222222222222222222222222222222.m = AbstractC1341D.n(str30);
                                                c1371n222222222222222222222222222222.f16931n = i12;
                                                c1371n222222222222222222222222222222.f16923d = c1230c.f15886Y;
                                                c1371n222222222222222222222222222222.f16924e = i21222222222222222222222222222222;
                                                c1371n222222222222222222222222222222.f16933p = singletonList;
                                                c1371n222222222222222222222222222222.f16929j = str12;
                                                c1371n222222222222222222222222222222.f16934q = c1230c.m;
                                                C1372o c1372o2222222222222222222222222222222 = new C1372o(c1371n222222222222222222222222222222);
                                                I w92222222222222222222222222222222 = sVar.w(c1230c.f15892d, i15);
                                                c1230c.f15887Z = w92222222222222222222222222222222;
                                                w92222222222222222222222222222222.c(c1372o2222222222222222222222222222222);
                                                sparseArray.put(c1230c.f15892d, c1230c);
                                                c1231d = c1231d3;
                                                break;
                                            case 29:
                                                str6 = str18;
                                                str5 = str19;
                                                str11 = str20;
                                                str30 = "application/x-subrip";
                                                i11 = -1;
                                                i12 = -1;
                                                singletonList = null;
                                                str12 = null;
                                                if (c1230c.P != null) {
                                                }
                                                int i212222222222222222222222222222222 = (c1230c.f15885X ? 1 : 0) | (!c1230c.f15884W ? 2 : 0);
                                                C1371n c1371n2222222222222222222222222222222 = new C1371n();
                                                i14 = AbstractC1341D.i(str30);
                                                str7 = str11;
                                                Map map2222222222222222222222222222222 = f15918k0;
                                                if (i14) {
                                                }
                                                str14 = c1230c.f15890b;
                                                if (str14 != null) {
                                                }
                                                c1371n2222222222222222222222222222222.f16920a = Integer.toString(i20);
                                                c1371n2222222222222222222222222222222.l = AbstractC1341D.n(c1230c.f15888a ? "video/webm" : "video/x-matroska");
                                                c1371n2222222222222222222222222222222.m = AbstractC1341D.n(str30);
                                                c1371n2222222222222222222222222222222.f16931n = i12;
                                                c1371n2222222222222222222222222222222.f16923d = c1230c.f15886Y;
                                                c1371n2222222222222222222222222222222.f16924e = i212222222222222222222222222222222;
                                                c1371n2222222222222222222222222222222.f16933p = singletonList;
                                                c1371n2222222222222222222222222222222.f16929j = str12;
                                                c1371n2222222222222222222222222222222.f16934q = c1230c.m;
                                                C1372o c1372o22222222222222222222222222222222 = new C1372o(c1371n2222222222222222222222222222222);
                                                I w922222222222222222222222222222222 = sVar.w(c1230c.f15892d, i15);
                                                c1230c.f15887Z = w922222222222222222222222222222222;
                                                w922222222222222222222222222222222.c(c1372o22222222222222222222222222222222);
                                                sparseArray.put(c1230c.f15892d, c1230c);
                                                c1231d = c1231d3;
                                                break;
                                            case 30:
                                                str6 = str18;
                                                str5 = str19;
                                                str11 = str20;
                                                str30 = "video/mpeg2";
                                                i11 = -1;
                                                i12 = -1;
                                                singletonList = null;
                                                str12 = null;
                                                if (c1230c.P != null) {
                                                }
                                                int i2122222222222222222222222222222222 = (c1230c.f15885X ? 1 : 0) | (!c1230c.f15884W ? 2 : 0);
                                                C1371n c1371n22222222222222222222222222222222 = new C1371n();
                                                i14 = AbstractC1341D.i(str30);
                                                str7 = str11;
                                                Map map22222222222222222222222222222222 = f15918k0;
                                                if (i14) {
                                                }
                                                str14 = c1230c.f15890b;
                                                if (str14 != null) {
                                                }
                                                c1371n22222222222222222222222222222222.f16920a = Integer.toString(i20);
                                                c1371n22222222222222222222222222222222.l = AbstractC1341D.n(c1230c.f15888a ? "video/webm" : "video/x-matroska");
                                                c1371n22222222222222222222222222222222.m = AbstractC1341D.n(str30);
                                                c1371n22222222222222222222222222222222.f16931n = i12;
                                                c1371n22222222222222222222222222222222.f16923d = c1230c.f15886Y;
                                                c1371n22222222222222222222222222222222.f16924e = i2122222222222222222222222222222222;
                                                c1371n22222222222222222222222222222222.f16933p = singletonList;
                                                c1371n22222222222222222222222222222222.f16929j = str12;
                                                c1371n22222222222222222222222222222222.f16934q = c1230c.m;
                                                C1372o c1372o222222222222222222222222222222222 = new C1372o(c1371n22222222222222222222222222222222);
                                                I w9222222222222222222222222222222222 = sVar.w(c1230c.f15892d, i15);
                                                c1230c.f15887Z = w9222222222222222222222222222222222;
                                                w9222222222222222222222222222222222.c(c1372o222222222222222222222222222222222);
                                                sparseArray.put(c1230c.f15892d, c1230c);
                                                c1231d = c1231d3;
                                                break;
                                            case 31:
                                                str6 = str18;
                                                str5 = str19;
                                                str11 = str20;
                                                str30 = "audio/eac3";
                                                i11 = -1;
                                                i12 = -1;
                                                singletonList = null;
                                                str12 = null;
                                                if (c1230c.P != null) {
                                                }
                                                int i21222222222222222222222222222222222 = (c1230c.f15885X ? 1 : 0) | (!c1230c.f15884W ? 2 : 0);
                                                C1371n c1371n222222222222222222222222222222222 = new C1371n();
                                                i14 = AbstractC1341D.i(str30);
                                                str7 = str11;
                                                Map map222222222222222222222222222222222 = f15918k0;
                                                if (i14) {
                                                }
                                                str14 = c1230c.f15890b;
                                                if (str14 != null) {
                                                }
                                                c1371n222222222222222222222222222222222.f16920a = Integer.toString(i20);
                                                c1371n222222222222222222222222222222222.l = AbstractC1341D.n(c1230c.f15888a ? "video/webm" : "video/x-matroska");
                                                c1371n222222222222222222222222222222222.m = AbstractC1341D.n(str30);
                                                c1371n222222222222222222222222222222222.f16931n = i12;
                                                c1371n222222222222222222222222222222222.f16923d = c1230c.f15886Y;
                                                c1371n222222222222222222222222222222222.f16924e = i21222222222222222222222222222222222;
                                                c1371n222222222222222222222222222222222.f16933p = singletonList;
                                                c1371n222222222222222222222222222222222.f16929j = str12;
                                                c1371n222222222222222222222222222222222.f16934q = c1230c.m;
                                                C1372o c1372o2222222222222222222222222222222222 = new C1372o(c1371n222222222222222222222222222222222);
                                                I w92222222222222222222222222222222222 = sVar.w(c1230c.f15892d, i15);
                                                c1230c.f15887Z = w92222222222222222222222222222222222;
                                                w92222222222222222222222222222222222.c(c1372o2222222222222222222222222222222222);
                                                sparseArray.put(c1230c.f15892d, c1230c);
                                                c1231d = c1231d3;
                                                break;
                                            case ' ':
                                                str6 = str18;
                                                str5 = str19;
                                                str11 = str20;
                                                H8 = Collections.singletonList(c1230c.a(str29));
                                                str30 = "audio/flac";
                                                singletonList = H8;
                                                i11 = -1;
                                                i12 = -1;
                                                str12 = null;
                                                if (c1230c.P != null) {
                                                }
                                                int i212222222222222222222222222222222222 = (c1230c.f15885X ? 1 : 0) | (!c1230c.f15884W ? 2 : 0);
                                                C1371n c1371n2222222222222222222222222222222222 = new C1371n();
                                                i14 = AbstractC1341D.i(str30);
                                                str7 = str11;
                                                Map map2222222222222222222222222222222222 = f15918k0;
                                                if (i14) {
                                                }
                                                str14 = c1230c.f15890b;
                                                if (str14 != null) {
                                                }
                                                c1371n2222222222222222222222222222222222.f16920a = Integer.toString(i20);
                                                c1371n2222222222222222222222222222222222.l = AbstractC1341D.n(c1230c.f15888a ? "video/webm" : "video/x-matroska");
                                                c1371n2222222222222222222222222222222222.m = AbstractC1341D.n(str30);
                                                c1371n2222222222222222222222222222222222.f16931n = i12;
                                                c1371n2222222222222222222222222222222222.f16923d = c1230c.f15886Y;
                                                c1371n2222222222222222222222222222222222.f16924e = i212222222222222222222222222222222222;
                                                c1371n2222222222222222222222222222222222.f16933p = singletonList;
                                                c1371n2222222222222222222222222222222222.f16929j = str12;
                                                c1371n2222222222222222222222222222222222.f16934q = c1230c.m;
                                                C1372o c1372o22222222222222222222222222222222222 = new C1372o(c1371n2222222222222222222222222222222222);
                                                I w922222222222222222222222222222222222 = sVar.w(c1230c.f15892d, i15);
                                                c1230c.f15887Z = w922222222222222222222222222222222222;
                                                w922222222222222222222222222222222222.c(c1372o22222222222222222222222222222222222);
                                                sparseArray.put(c1230c.f15892d, c1230c);
                                                c1231d = c1231d3;
                                                break;
                                            case '!':
                                                arrayList = new ArrayList(3);
                                                arrayList.add(c1230c.a(c1230c.f15891c));
                                                ByteBuffer allocate = ByteBuffer.allocate(8);
                                                ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                                                str6 = str18;
                                                str5 = str19;
                                                arrayList.add(allocate.order(byteOrder).putLong(c1230c.f15881T).array());
                                                str11 = str20;
                                                arrayList.add(ByteBuffer.allocate(8).order(byteOrder).putLong(c1230c.f15882U).array());
                                                str30 = "audio/opus";
                                                i13 = 5760;
                                                singletonList = arrayList;
                                                i12 = i13;
                                                i11 = -1;
                                                str12 = null;
                                                if (c1230c.P != null) {
                                                }
                                                int i2122222222222222222222222222222222222 = (c1230c.f15885X ? 1 : 0) | (!c1230c.f15884W ? 2 : 0);
                                                C1371n c1371n22222222222222222222222222222222222 = new C1371n();
                                                i14 = AbstractC1341D.i(str30);
                                                str7 = str11;
                                                Map map22222222222222222222222222222222222 = f15918k0;
                                                if (i14) {
                                                }
                                                str14 = c1230c.f15890b;
                                                if (str14 != null) {
                                                }
                                                c1371n22222222222222222222222222222222222.f16920a = Integer.toString(i20);
                                                c1371n22222222222222222222222222222222222.l = AbstractC1341D.n(c1230c.f15888a ? "video/webm" : "video/x-matroska");
                                                c1371n22222222222222222222222222222222222.m = AbstractC1341D.n(str30);
                                                c1371n22222222222222222222222222222222222.f16931n = i12;
                                                c1371n22222222222222222222222222222222222.f16923d = c1230c.f15886Y;
                                                c1371n22222222222222222222222222222222222.f16924e = i2122222222222222222222222222222222222;
                                                c1371n22222222222222222222222222222222222.f16933p = singletonList;
                                                c1371n22222222222222222222222222222222222.f16929j = str12;
                                                c1371n22222222222222222222222222222222222.f16934q = c1230c.m;
                                                C1372o c1372o222222222222222222222222222222222222 = new C1372o(c1371n22222222222222222222222222222222222);
                                                I w9222222222222222222222222222222222222 = sVar.w(c1230c.f15892d, i15);
                                                c1230c.f15887Z = w9222222222222222222222222222222222222;
                                                w9222222222222222222222222222222222222.c(c1372o222222222222222222222222222222222222);
                                                sparseArray.put(c1230c.f15892d, c1230c);
                                                c1231d = c1231d3;
                                                break;
                                            default:
                                                throw C1342E.a(null, "Unrecognized codec identifier.");
                                        }
                                    default:
                                        str6 = str18;
                                        str5 = str19;
                                        str7 = str20;
                                        str9 = str10;
                                        c1231d = c1231d3;
                                        break;
                                }
                                c1231d.f15969x = null;
                            } else {
                                if (i19 == 19899) {
                                    str15 = str21;
                                    str16 = str22;
                                    str17 = str23;
                                    int i43 = c1231d3.f15971z;
                                    if (i43 != -1) {
                                        long j9 = c1231d3.f15919A;
                                        if (j9 != -1) {
                                            if (i43 == 475249515) {
                                                c1231d3.f15921C = j9;
                                                str5 = str19;
                                                str2 = str25;
                                                str3 = str17;
                                                str = str15;
                                                str4 = str16;
                                                z11 = true;
                                                str6 = str18;
                                                str7 = str20;
                                                z10 = false;
                                                z9 = z10;
                                                z12 = z11;
                                            }
                                            str5 = str19;
                                            str3 = str17;
                                            str = str15;
                                            str4 = str16;
                                            str6 = str18;
                                            str7 = str20;
                                            str9 = str25;
                                        }
                                    }
                                    throw C1342E.a(null, "Mandatory element SeekID or SeekPosition not found");
                                }
                                if (i19 != 25152) {
                                    if (i19 != 28032) {
                                        if (i19 == 357149030) {
                                            str15 = str21;
                                            str16 = str22;
                                            str17 = str23;
                                            if (c1231d3.f15965t == -9223372036854775807L) {
                                                c1231d3.f15965t = 1000000L;
                                            }
                                            long j10 = c1231d3.f15966u;
                                            if (j10 != -9223372036854775807L) {
                                                c1231d3.f15967v = c1231d3.k(j10);
                                            }
                                        } else if (i19 == 374648427) {
                                            str15 = str21;
                                            str16 = str22;
                                            str17 = str23;
                                            if (sparseArray.size() == 0) {
                                                throw C1342E.a(null, "No valid tracks were found");
                                            }
                                            c1231d3.f15952e0.j();
                                        } else if (i19 != 475249515) {
                                            str6 = str18;
                                            str5 = str19;
                                            str7 = str20;
                                            str3 = str23;
                                            str9 = str25;
                                            str4 = str22;
                                            str = str21;
                                        } else {
                                            if (c1231d3.f15970y) {
                                                str15 = str21;
                                                str16 = str22;
                                                str17 = str23;
                                            } else {
                                                s sVar2 = c1231d3.f15952e0;
                                                w wVar = c1231d3.f15924F;
                                                w wVar2 = c1231d3.f15925G;
                                                if (c1231d3.f15964s == -1 || c1231d3.f15967v == -9223372036854775807L || wVar == null || (i18 = wVar.f4273a) == 0 || wVar2 == null || wVar2.f4273a != i18) {
                                                    str15 = str21;
                                                    str16 = str22;
                                                    str17 = str23;
                                                    vVar = new v(c1231d3.f15967v);
                                                } else {
                                                    int[] iArr = new int[i18];
                                                    long[] jArr = new long[i18];
                                                    long[] jArr2 = new long[i18];
                                                    long[] jArr3 = new long[i18];
                                                    str17 = str23;
                                                    int i44 = 0;
                                                    while (i44 < i18) {
                                                        jArr3[i44] = wVar.i(i44);
                                                        jArr[i44] = wVar2.i(i44) + c1231d3.f15964s;
                                                        i44++;
                                                        wVar = wVar;
                                                        i18 = i18;
                                                    }
                                                    int i45 = i18;
                                                    int i46 = 0;
                                                    while (true) {
                                                        int i47 = i45 - 1;
                                                        if (i46 < i47) {
                                                            int i48 = i46 + 1;
                                                            iArr[i46] = (int) (jArr[i48] - jArr[i46]);
                                                            jArr2[i46] = jArr3[i48] - jArr3[i46];
                                                            i46 = i48;
                                                        } else {
                                                            int i49 = i47;
                                                            while (true) {
                                                                if (i49 > 0) {
                                                                    str15 = str21;
                                                                    str16 = str22;
                                                                    if (jArr3[i49] > c1231d3.f15967v) {
                                                                        i49--;
                                                                        str21 = str15;
                                                                        str22 = str16;
                                                                    }
                                                                } else {
                                                                    str15 = str21;
                                                                    str16 = str22;
                                                                }
                                                            }
                                                            iArr[i49] = (int) ((c1231d3.f15964s + c1231d3.f15963r) - jArr[i49]);
                                                            jArr2[i49] = c1231d3.f15967v - jArr3[i49];
                                                            if (i49 < i47) {
                                                                AbstractC1506a.A("MatroskaExtractor", "Discarding trailing cue points with timestamps greater than total duration");
                                                                int i50 = i49 + 1;
                                                                iArr = Arrays.copyOf(iArr, i50);
                                                                jArr = Arrays.copyOf(jArr, i50);
                                                                jArr2 = Arrays.copyOf(jArr2, i50);
                                                                jArr3 = Arrays.copyOf(jArr3, i50);
                                                            }
                                                            vVar = new l(iArr, jArr, jArr2, jArr3);
                                                        }
                                                    }
                                                }
                                                sVar2.h(vVar);
                                                c1231d3.f15970y = true;
                                            }
                                            c1231d3.f15924F = null;
                                            c1231d3.f15925G = null;
                                        }
                                        str5 = str19;
                                        str2 = str25;
                                        str3 = str17;
                                        str = str15;
                                        str4 = str16;
                                        z11 = true;
                                        str6 = str18;
                                        str7 = str20;
                                        z10 = false;
                                        z9 = z10;
                                        z12 = z11;
                                    } else {
                                        str15 = str21;
                                        str16 = str22;
                                        str17 = str23;
                                        c1231d3.c(i19);
                                        C1230c c1230c2 = c1231d3.f15969x;
                                        if (c1230c2.f15897i && c1230c2.f15898j != null) {
                                            throw C1342E.a(null, "Combining encryption and compression is not supported");
                                        }
                                    }
                                    str5 = str19;
                                    str3 = str17;
                                    str = str15;
                                    str4 = str16;
                                    str6 = str18;
                                    str7 = str20;
                                    str9 = str25;
                                } else {
                                    str15 = str21;
                                    str16 = str22;
                                    str17 = str23;
                                    c1231d3.c(i19);
                                    C1230c c1230c3 = c1231d3.f15969x;
                                    if (c1230c3.f15897i) {
                                        H h9 = c1230c3.f15899k;
                                        if (h9 == null) {
                                            throw C1342E.a(null, "Encrypted Track found but ContentEncKeyID was not found");
                                        }
                                        c1230c3.m = new C1369l(new C1368k(AbstractC1363f.f16879a, null, "video/webm", h9.f8268b));
                                        str5 = str19;
                                        str2 = str25;
                                        str3 = str17;
                                        str = str15;
                                        str4 = str16;
                                        z11 = true;
                                        str6 = str18;
                                        str7 = str20;
                                        z10 = false;
                                        z9 = z10;
                                        z12 = z11;
                                    }
                                    str5 = str19;
                                    str3 = str17;
                                    str = str15;
                                    str4 = str16;
                                    str6 = str18;
                                    str7 = str20;
                                    str9 = str25;
                                }
                            }
                            str2 = str9;
                            z10 = false;
                            z11 = true;
                            z9 = z10;
                            z12 = z11;
                        } else {
                            str6 = str18;
                            str5 = str19;
                            str7 = str20;
                            str3 = str23;
                            str9 = str25;
                            str4 = str22;
                            str = str21;
                            if (c1231d3.f15928J == 2) {
                                C1230c c1230c4 = (C1230c) sparseArray.get(c1231d3.P);
                                c1230c4.f15887Z.getClass();
                                if (c1231d3.f15938U > 0) {
                                    str2 = str9;
                                    if (str2.equals(c1230c4.f15891c)) {
                                        byte[] array = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(c1231d3.f15938U).array();
                                        C1521p c1521p3 = c1231d3.f15961p;
                                        c1521p3.getClass();
                                        c1521p3.H(array, array.length);
                                    }
                                } else {
                                    str2 = str9;
                                }
                                int i51 = 0;
                                for (int i52 = 0; i52 < c1231d3.f15932N; i52++) {
                                    i51 += c1231d3.f15933O[i52];
                                }
                                int i53 = 0;
                                while (i53 < c1231d3.f15932N) {
                                    long j11 = c1231d3.f15929K + ((c1230c4.f15894f * i53) / PipesIterator.DEFAULT_QUEUE_SIZE);
                                    int i54 = c1231d3.f15935R;
                                    if (i53 != 0 || c1231d3.f15937T) {
                                        i10 = 1;
                                    } else {
                                        i10 = 1;
                                        i54 |= 1;
                                    }
                                    int i55 = i54;
                                    int i56 = c1231d3.f15933O[i53];
                                    int i57 = i51 - i56;
                                    c1231d3.f(c1230c4, j11, i55, i56, i57);
                                    i53 += i10;
                                    i51 = i57;
                                }
                                z10 = false;
                                z11 = true;
                                c1231d3.f15928J = 0;
                                z9 = z10;
                                z12 = z11;
                            }
                            str2 = str9;
                            z10 = false;
                            z11 = true;
                            z9 = z10;
                            z12 = z11;
                        }
                    } else {
                        str3 = str23;
                        str4 = str22;
                        str = str21;
                        str2 = str25;
                    }
                } else {
                    String str35 = str22;
                    str = str21;
                    str2 = str24;
                    str3 = str23;
                    str4 = str35;
                    z8 = true;
                }
                str6 = str18;
                str5 = str19;
                str7 = str20;
                ?? r22 = 0;
                int i58 = c1229b.f15860e;
                C1232e c1232e = c1229b.f15858c;
                if (i58 == 0) {
                    n nVar = (n) rVar;
                    int i59 = 4;
                    long c15 = c1232e.c(nVar, z8, false, 4);
                    if (c15 == -2) {
                        nVar.f8370f = 0;
                        while (true) {
                            byte[] bArr11 = c1229b.f15856a;
                            r42 = (n) rVar;
                            r42.y(bArr11, r22, i59);
                            b9 = C1232e.b(bArr11[r22]);
                            if (b9 != -1 && b9 <= i59) {
                                a2 = (int) C1232e.a(b9, r22, bArr11);
                                ((C1231d) c1229b.f15859d.f9048b).getClass();
                                if (a2 == 357149030 || a2 == 524531317 || a2 == 475249515 || a2 == 374648427) {
                                }
                            }
                            r42.p(1);
                            r22 = 0;
                            i59 = 4;
                        }
                        r42.p(b9);
                        c15 = a2;
                    }
                    z8 = true;
                    if (c15 == -1) {
                        z9 = false;
                        z12 = false;
                    } else {
                        c1229b.f15861f = (int) c15;
                        c1229b.f15860e = 1;
                    }
                }
                if (c1229b.f15860e == z8) {
                    c1229b.f15862g = c1232e.c((n) rVar, false, z8, 8);
                    c1229b.f15860e = 2;
                }
                G g9 = c1229b.f15859d;
                int i60 = c1229b.f15861f;
                ((C1231d) g9.f9048b).getClass();
                switch (i60) {
                    case 131:
                    case 136:
                    case 155:
                    case 159:
                    case 176:
                    case 179:
                    case 186:
                    case 215:
                    case 231:
                    case 238:
                    case 241:
                    case 251:
                    case 16871:
                    case 16980:
                    case 17029:
                    case 17143:
                    case 18401:
                    case 18408:
                    case 20529:
                    case 20530:
                    case 21420:
                    case 21432:
                    case 21680:
                    case 21682:
                    case 21690:
                    case 21930:
                    case 21938:
                    case 21945:
                    case 21946:
                    case 21947:
                    case 21948:
                    case 21949:
                    case 21998:
                    case 22186:
                    case 22203:
                    case 25188:
                    case 30114:
                    case 30321:
                    case 2352003:
                    case 2807729:
                        i9 = 2;
                        break;
                    case 134:
                    case 17026:
                    case 21358:
                    case 2274716:
                        i9 = 3;
                        break;
                    case 160:
                    case 166:
                    case 174:
                    case 183:
                    case 187:
                    case 224:
                    case 225:
                    case 16868:
                    case 18407:
                    case 19899:
                    case 20532:
                    case 20533:
                    case 21936:
                    case 21968:
                    case 25152:
                    case 28032:
                    case 30113:
                    case 30320:
                    case 290298740:
                    case 357149030:
                    case 374648427:
                    case 408125543:
                    case 440786851:
                    case 475249515:
                    case 524531317:
                        i9 = 1;
                        break;
                    case 161:
                    case 163:
                    case 165:
                    case 16877:
                    case 16981:
                    case 18402:
                    case 21419:
                    case 25506:
                    case 30322:
                        i9 = 4;
                        break;
                    case 181:
                    case 17545:
                    case 21969:
                    case 21970:
                    case 21971:
                    case 21972:
                    case 21973:
                    case 21974:
                    case 21975:
                    case 21976:
                    case 21977:
                    case 21978:
                    case 30323:
                    case 30324:
                    case 30325:
                        i9 = 5;
                        break;
                    default:
                        i9 = 0;
                        break;
                }
                if (i9 != 0) {
                    if (i9 == 1) {
                        long j12 = ((n) rVar).f8368d;
                        arrayDeque.push(new C1228a(c1229b.f15861f, c1229b.f15862g + j12));
                        c1229b.f15859d.s(c1229b.f15861f, j12, c1229b.f15862g);
                        z9 = false;
                        c1229b.f15860e = 0;
                    } else if (i9 == 2) {
                        long j13 = c1229b.f15862g;
                        if (j13 > 8) {
                            throw C1342E.a(null, "Invalid integer size: " + c1229b.f15862g);
                        }
                        c1229b.f15859d.q(c1229b.f15861f, c1229b.a((n) rVar, (int) j13));
                        z9 = false;
                        c1229b.f15860e = 0;
                    } else if (i9 == 3) {
                        long j14 = c1229b.f15862g;
                        if (j14 > 2147483647L) {
                            throw C1342E.a(null, "String element size: " + c1229b.f15862g);
                        }
                        G g10 = c1229b.f15859d;
                        int i61 = c1229b.f15861f;
                        int i62 = (int) j14;
                        if (i62 == 0) {
                            str8 = StringUtils.EMPTY;
                        } else {
                            byte[] bArr12 = new byte[i62];
                            ((n) rVar).readFully(bArr12, 0, i62);
                            while (i62 > 0 && bArr12[i62 - 1] == 0) {
                                i62--;
                            }
                            str8 = new String(bArr12, 0, i62);
                        }
                        C1231d c1231d4 = (C1231d) g10.f9048b;
                        c1231d4.getClass();
                        if (i61 == 134) {
                            c1231d4.c(i61);
                            c1231d4.f15969x.f15891c = str8;
                        } else if (i61 == 17026) {
                            if (!"webm".equals(str8) && !"matroska".equals(str8)) {
                                throw C1342E.a(null, "DocType " + str8 + " not supported");
                            }
                            c1231d4.f15968w = str8.equals("webm");
                        } else if (i61 == 21358) {
                            c1231d4.c(i61);
                            c1231d4.f15969x.f15890b = str8;
                        } else if (i61 == 2274716) {
                            c1231d4.c(i61);
                            c1231d4.f15969x.f15886Y = str8;
                        }
                        z9 = false;
                        c1229b.f15860e = 0;
                    } else if (i9 == 4) {
                        c1229b.f15859d.o(c1229b.f15861f, (int) c1229b.f15862g, (n) rVar);
                        z9 = false;
                        c1229b.f15860e = 0;
                    } else {
                        if (i9 != 5) {
                            throw C1342E.a(null, "Invalid element type " + i9);
                        }
                        long j15 = c1229b.f15862g;
                        if (j15 != 4 && j15 != 8) {
                            throw C1342E.a(null, "Invalid float size: " + c1229b.f15862g);
                        }
                        G g11 = c1229b.f15859d;
                        int i63 = c1229b.f15861f;
                        int i64 = (int) j15;
                        double intBitsToFloat = i64 == 4 ? Float.intBitsToFloat((int) r10) : Double.longBitsToDouble(c1229b.a((n) rVar, i64));
                        C1231d c1231d5 = (C1231d) g11.f9048b;
                        if (i63 == 181) {
                            c1231d5.c(i63);
                            c1231d5.f15969x.f15880S = (int) intBitsToFloat;
                        } else if (i63 != 17545) {
                            switch (i63) {
                                case 21969:
                                    c1231d5.c(i63);
                                    c1231d5.f15969x.f15868F = (float) intBitsToFloat;
                                    break;
                                case 21970:
                                    c1231d5.c(i63);
                                    c1231d5.f15969x.f15869G = (float) intBitsToFloat;
                                    break;
                                case 21971:
                                    c1231d5.c(i63);
                                    c1231d5.f15969x.f15870H = (float) intBitsToFloat;
                                    break;
                                case 21972:
                                    c1231d5.c(i63);
                                    c1231d5.f15969x.f15871I = (float) intBitsToFloat;
                                    break;
                                case 21973:
                                    c1231d5.c(i63);
                                    c1231d5.f15969x.f15872J = (float) intBitsToFloat;
                                    break;
                                case 21974:
                                    c1231d5.c(i63);
                                    c1231d5.f15969x.f15873K = (float) intBitsToFloat;
                                    break;
                                case 21975:
                                    c1231d5.c(i63);
                                    c1231d5.f15969x.f15874L = (float) intBitsToFloat;
                                    break;
                                case 21976:
                                    c1231d5.c(i63);
                                    c1231d5.f15969x.f15875M = (float) intBitsToFloat;
                                    break;
                                case 21977:
                                    c1231d5.c(i63);
                                    c1231d5.f15969x.f15876N = (float) intBitsToFloat;
                                    break;
                                case 21978:
                                    c1231d5.c(i63);
                                    c1231d5.f15969x.f15877O = (float) intBitsToFloat;
                                    break;
                                default:
                                    switch (i63) {
                                        case 30323:
                                            c1231d5.c(i63);
                                            c1231d5.f15969x.f15907u = (float) intBitsToFloat;
                                            break;
                                        case 30324:
                                            c1231d5.c(i63);
                                            c1231d5.f15969x.f15908v = (float) intBitsToFloat;
                                            break;
                                        case 30325:
                                            c1231d5.c(i63);
                                            c1231d5.f15969x.f15909w = (float) intBitsToFloat;
                                            break;
                                        default:
                                            c1231d5.getClass();
                                            break;
                                    }
                            }
                        } else {
                            c1231d5.f15966u = (long) intBitsToFloat;
                        }
                        z9 = false;
                        c1229b.f15860e = 0;
                    }
                    z12 = true;
                } else {
                    ((n) rVar).p((int) c1229b.f15862g);
                    c1229b.f15860e = 0;
                    String str36 = str3;
                    str24 = str2;
                    str21 = str;
                    str22 = str4;
                    str23 = str36;
                    str20 = str7;
                    str18 = str6;
                    str19 = str5;
                    c14 = 2;
                }
            }
        }
        C1231d c1231d6 = c1231d2;
        if (z12) {
            return 0;
        }
        int i65 = 0;
        while (true) {
            SparseArray sparseArray2 = c1231d6.f15948c;
            if (i65 >= sparseArray2.size()) {
                return -1;
            }
            C1230c c1230c5 = (C1230c) sparseArray2.valueAt(i65);
            c1230c5.f15887Z.getClass();
            J j16 = c1230c5.f15883V;
            if (j16 != null) {
                j16.a(c1230c5.f15887Z, c1230c5.f15899k);
            }
            i65++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(C1230c c1230c, long j9, int i9, int i10, int i11) {
        boolean z8;
        byte[] g2;
        int i12;
        int i13;
        J j10 = c1230c.f15883V;
        if (j10 != null) {
            j10.b(c1230c.f15887Z, j9, i9, i10, i11, c1230c.f15899k);
            z8 = true;
        } else {
            z8 = true;
            if ("S_TEXT/UTF8".equals(c1230c.f15891c) || "S_TEXT/ASS".equals(c1230c.f15891c) || "S_TEXT/SSA".equals(c1230c.f15891c) || "S_TEXT/WEBVTT".equals(c1230c.f15891c)) {
                if (this.f15932N > 1) {
                    AbstractC1506a.A("MatroskaExtractor", "Skipping subtitle sample in laced block.");
                } else {
                    long j11 = this.f15930L;
                    if (j11 == -9223372036854775807L) {
                        AbstractC1506a.A("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                    } else {
                        String str = c1230c.f15891c;
                        C1521p c1521p = this.m;
                        byte[] bArr = c1521p.f17717a;
                        str.getClass();
                        switch (str) {
                            case "S_TEXT/ASS":
                            case "S_TEXT/SSA":
                                g2 = g(j11, 10000L, "%01d:%02d:%02d:%02d");
                                i12 = 21;
                                break;
                            case "S_TEXT/WEBVTT":
                                g2 = g(j11, 1000L, "%02d:%02d:%02d.%03d");
                                i12 = 25;
                                break;
                            case "S_TEXT/UTF8":
                                g2 = g(j11, 1000L, "%02d:%02d:%02d,%03d");
                                i12 = 19;
                                break;
                            default:
                                throw new IllegalArgumentException();
                        }
                        System.arraycopy(g2, 0, bArr, i12, g2.length);
                        int i14 = c1521p.f17718b;
                        while (true) {
                            if (i14 < c1521p.f17719c) {
                                if (c1521p.f17717a[i14] == 0) {
                                    c1521p.I(i14);
                                } else {
                                    i14++;
                                }
                            }
                        }
                        c1230c.f15887Z.d(c1521p, c1521p.f17719c, 0);
                        i13 = i10 + c1521p.f17719c;
                        if ((i9 & 268435456) != 0) {
                            int i15 = this.f15932N;
                            C1521p c1521p2 = this.f15961p;
                            if (i15 > 1) {
                                c1521p2.G(0);
                            } else {
                                int i16 = c1521p2.f17719c;
                                c1230c.f15887Z.d(c1521p2, i16, 2);
                                i13 += i16;
                            }
                        }
                        c1230c.f15887Z.b(j9, i9, i13, i11, c1230c.f15899k);
                    }
                }
            }
            i13 = i10;
            if ((i9 & 268435456) != 0) {
            }
            c1230c.f15887Z.b(j9, i9, i13, i11, c1230c.f15899k);
        }
        this.f15927I = z8;
    }

    public final void h(n nVar, int i9) {
        C1521p c1521p = this.f15956i;
        if (c1521p.f17719c >= i9) {
            return;
        }
        byte[] bArr = c1521p.f17717a;
        if (bArr.length < i9) {
            c1521p.c(Math.max(bArr.length * 2, i9));
        }
        byte[] bArr2 = c1521p.f17717a;
        int i10 = c1521p.f17719c;
        nVar.d(bArr2, i10, i9 - i10, false);
        c1521p.I(i9);
    }

    @Override // a1.q
    public final boolean i(r rVar) {
        w wVar = new w(11, (byte) 0);
        n nVar = (n) rVar;
        long j9 = nVar.f8367c;
        long j10 = 1024;
        if (j9 != -1 && j9 <= 1024) {
            j10 = j9;
        }
        int i9 = (int) j10;
        C1521p c1521p = (C1521p) wVar.f4274b;
        nVar.t(c1521p.f17717a, 0, 4, false);
        long z8 = c1521p.z();
        wVar.f4273a = 4;
        while (true) {
            if (z8 != 440786851) {
                int i10 = wVar.f4273a + 1;
                wVar.f4273a = i10;
                if (i10 == i9) {
                    break;
                }
                nVar.t(c1521p.f17717a, 0, 1, false);
                z8 = ((z8 << 8) & (-256)) | (c1521p.f17717a[0] & ForkServer.ERROR);
            } else {
                long k2 = wVar.k(nVar);
                long j11 = wVar.f4273a;
                if (k2 != Long.MIN_VALUE && (j9 == -1 || j11 + k2 < j9)) {
                    while (true) {
                        long j12 = wVar.f4273a;
                        long j13 = j11 + k2;
                        if (j12 < j13) {
                            if (wVar.k(nVar) != Long.MIN_VALUE) {
                                long k8 = wVar.k(nVar);
                                if (k8 < 0 || k8 > 2147483647L) {
                                    break;
                                }
                                if (k8 != 0) {
                                    int i11 = (int) k8;
                                    nVar.b(i11, false);
                                    wVar.f4273a += i11;
                                }
                            } else {
                                break;
                            }
                        } else if (j12 == j13) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void j() {
        this.f15939V = 0;
        this.f15940W = 0;
        this.f15941X = 0;
        this.f15942Y = false;
        this.f15943Z = false;
        this.f15945a0 = false;
        this.f15947b0 = 0;
        this.f15949c0 = (byte) 0;
        this.d0 = false;
        this.l.G(0);
    }

    public final long k(long j9) {
        long j10 = this.f15965t;
        if (j10 == -9223372036854775807L) {
            throw C1342E.a(null, "Can't scale timecode prior to timecodeScale being set.");
        }
        String str = AbstractC1527v.f17731a;
        return AbstractC1527v.U(j9, j10, 1000L, RoundingMode.DOWN);
    }

    @Override // a1.q
    public final void l(s sVar) {
        if (this.f15951e) {
            sVar = new C0010c(sVar, this.f15953f);
        }
        this.f15952e0 = sVar;
    }

    public final int m(n nVar, C1230c c1230c, int i9, boolean z8) {
        int a2;
        int a4;
        int i10;
        if ("S_TEXT/UTF8".equals(c1230c.f15891c)) {
            n(nVar, f15913f0, i9);
            int i11 = this.f15940W;
            j();
            return i11;
        }
        if ("S_TEXT/ASS".equals(c1230c.f15891c) || "S_TEXT/SSA".equals(c1230c.f15891c)) {
            n(nVar, f15915h0, i9);
            int i12 = this.f15940W;
            j();
            return i12;
        }
        if ("S_TEXT/WEBVTT".equals(c1230c.f15891c)) {
            n(nVar, f15916i0, i9);
            int i13 = this.f15940W;
            j();
            return i13;
        }
        I i14 = c1230c.f15887Z;
        boolean z9 = this.f15942Y;
        C1521p c1521p = this.l;
        if (!z9) {
            boolean z10 = c1230c.f15897i;
            C1521p c1521p2 = this.f15956i;
            if (z10) {
                this.f15935R &= -1073741825;
                if (!this.f15943Z) {
                    nVar.d(c1521p2.f17717a, 0, 1, false);
                    this.f15939V++;
                    byte b9 = c1521p2.f17717a[0];
                    if ((b9 & 128) == 128) {
                        throw C1342E.a(null, "Extension bit is set in signal byte");
                    }
                    this.f15949c0 = b9;
                    this.f15943Z = true;
                }
                byte b10 = this.f15949c0;
                if ((b10 & 1) == 1) {
                    boolean z11 = (b10 & 2) == 2;
                    this.f15935R |= 1073741824;
                    if (!this.d0) {
                        C1521p c1521p3 = this.f15959n;
                        nVar.d(c1521p3.f17717a, 0, 8, false);
                        this.f15939V += 8;
                        this.d0 = true;
                        c1521p2.f17717a[0] = (byte) ((z11 ? 128 : 0) | 8);
                        c1521p2.J(0);
                        i14.d(c1521p2, 1, 1);
                        this.f15940W++;
                        c1521p3.J(0);
                        i14.d(c1521p3, 8, 1);
                        this.f15940W += 8;
                    }
                    if (z11) {
                        if (!this.f15945a0) {
                            nVar.d(c1521p2.f17717a, 0, 1, false);
                            this.f15939V++;
                            c1521p2.J(0);
                            this.f15947b0 = c1521p2.x();
                            this.f15945a0 = true;
                        }
                        int i15 = this.f15947b0 * 4;
                        c1521p2.G(i15);
                        nVar.d(c1521p2.f17717a, 0, i15, false);
                        this.f15939V += i15;
                        short s5 = (short) ((this.f15947b0 / 2) + 1);
                        int i16 = (s5 * 6) + 2;
                        ByteBuffer byteBuffer = this.f15962q;
                        if (byteBuffer == null || byteBuffer.capacity() < i16) {
                            this.f15962q = ByteBuffer.allocate(i16);
                        }
                        this.f15962q.position(0);
                        this.f15962q.putShort(s5);
                        int i17 = 0;
                        int i18 = 0;
                        while (true) {
                            i10 = this.f15947b0;
                            if (i17 >= i10) {
                                break;
                            }
                            int B8 = c1521p2.B();
                            if (i17 % 2 == 0) {
                                this.f15962q.putShort((short) (B8 - i18));
                            } else {
                                this.f15962q.putInt(B8 - i18);
                            }
                            i17++;
                            i18 = B8;
                        }
                        int i19 = (i9 - this.f15939V) - i18;
                        if (i10 % 2 == 1) {
                            this.f15962q.putInt(i19);
                        } else {
                            this.f15962q.putShort((short) i19);
                            this.f15962q.putInt(0);
                        }
                        byte[] array = this.f15962q.array();
                        C1521p c1521p4 = this.f15960o;
                        c1521p4.H(array, i16);
                        i14.d(c1521p4, i16, 1);
                        this.f15940W += i16;
                    }
                }
            } else {
                byte[] bArr = c1230c.f15898j;
                if (bArr != null) {
                    c1521p.H(bArr, bArr.length);
                }
            }
            if ("A_OPUS".equals(c1230c.f15891c) ? z8 : c1230c.f15895g > 0) {
                this.f15935R |= 268435456;
                this.f15961p.G(0);
                int i20 = (c1521p.f17719c + i9) - this.f15939V;
                c1521p2.G(4);
                byte[] bArr2 = c1521p2.f17717a;
                bArr2[0] = (byte) ((i20 >> 24) & 255);
                bArr2[1] = (byte) ((i20 >> 16) & 255);
                bArr2[2] = (byte) ((i20 >> 8) & 255);
                bArr2[3] = (byte) (i20 & 255);
                i14.d(c1521p2, 4, 2);
                this.f15940W += 4;
            }
            this.f15942Y = true;
        }
        int i21 = i9 + c1521p.f17719c;
        if (!"V_MPEG4/ISO/AVC".equals(c1230c.f15891c) && !"V_MPEGH/ISO/HEVC".equals(c1230c.f15891c)) {
            if (c1230c.f15883V != null) {
                AbstractC1506a.i(c1521p.f17719c == 0);
                c1230c.f15883V.c(nVar);
            }
            while (true) {
                int i22 = this.f15939V;
                if (i22 >= i21) {
                    break;
                }
                int i23 = i21 - i22;
                int a6 = c1521p.a();
                if (a6 > 0) {
                    a4 = Math.min(i23, a6);
                    i14.d(c1521p, a4, 0);
                } else {
                    a4 = i14.a(nVar, i23, false);
                }
                this.f15939V += a4;
                this.f15940W += a4;
            }
        } else {
            C1521p c1521p5 = this.f15955h;
            byte[] bArr3 = c1521p5.f17717a;
            bArr3[0] = 0;
            bArr3[1] = 0;
            bArr3[2] = 0;
            int i24 = c1230c.f15889a0;
            int i25 = 4 - i24;
            while (this.f15939V < i21) {
                int i26 = this.f15941X;
                if (i26 == 0) {
                    int min = Math.min(i24, c1521p.a());
                    nVar.d(bArr3, i25 + min, i24 - min, false);
                    if (min > 0) {
                        c1521p.i(bArr3, i25, min);
                    }
                    this.f15939V += i24;
                    c1521p5.J(0);
                    this.f15941X = c1521p5.B();
                    C1521p c1521p6 = this.f15954g;
                    c1521p6.J(0);
                    i14.d(c1521p6, 4, 0);
                    this.f15940W += 4;
                } else {
                    int a9 = c1521p.a();
                    if (a9 > 0) {
                        a2 = Math.min(i26, a9);
                        i14.d(c1521p, a2, 0);
                    } else {
                        a2 = i14.a(nVar, i26, false);
                    }
                    this.f15939V += a2;
                    this.f15940W += a2;
                    this.f15941X -= a2;
                }
            }
        }
        if ("A_VORBIS".equals(c1230c.f15891c)) {
            C1521p c1521p7 = this.f15957j;
            c1521p7.J(0);
            i14.d(c1521p7, 4, 0);
            this.f15940W += 4;
        }
        int i27 = this.f15940W;
        j();
        return i27;
    }

    public final void n(n nVar, byte[] bArr, int i9) {
        int length = bArr.length + i9;
        C1521p c1521p = this.m;
        byte[] bArr2 = c1521p.f17717a;
        if (bArr2.length < length) {
            byte[] copyOf = Arrays.copyOf(bArr, length + i9);
            c1521p.H(copyOf, copyOf.length);
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
        nVar.d(c1521p.f17717a, bArr.length, i9, false);
        c1521p.J(0);
        c1521p.I(length);
    }

    @Override // a1.q
    public final void release() {
    }
}
