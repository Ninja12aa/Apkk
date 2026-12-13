package v0;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import u7.AbstractC1330t;
import u7.C1303K;
import x4.AbstractC1451L;
import x4.AbstractC1484t;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import z4.AbstractC1557c;

/* renamed from: v0.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1372o {

    /* renamed from: A, reason: collision with root package name */
    public final float f16944A;

    /* renamed from: B, reason: collision with root package name */
    public final byte[] f16945B;

    /* renamed from: C, reason: collision with root package name */
    public final int f16946C;

    /* renamed from: D, reason: collision with root package name */
    public final C1364g f16947D;

    /* renamed from: E, reason: collision with root package name */
    public final int f16948E;

    /* renamed from: F, reason: collision with root package name */
    public final int f16949F;

    /* renamed from: G, reason: collision with root package name */
    public final int f16950G;

    /* renamed from: H, reason: collision with root package name */
    public final int f16951H;

    /* renamed from: I, reason: collision with root package name */
    public final int f16952I;

    /* renamed from: J, reason: collision with root package name */
    public final int f16953J;

    /* renamed from: K, reason: collision with root package name */
    public final int f16954K;

    /* renamed from: L, reason: collision with root package name */
    public final int f16955L;

    /* renamed from: M, reason: collision with root package name */
    public final int f16956M;

    /* renamed from: N, reason: collision with root package name */
    public final int f16957N;

    /* renamed from: O, reason: collision with root package name */
    public final int f16958O;
    public int P;

    /* renamed from: a, reason: collision with root package name */
    public final String f16959a;

    /* renamed from: b, reason: collision with root package name */
    public final String f16960b;

    /* renamed from: c, reason: collision with root package name */
    public final AbstractC1451L f16961c;

    /* renamed from: d, reason: collision with root package name */
    public final String f16962d;

    /* renamed from: e, reason: collision with root package name */
    public final int f16963e;

    /* renamed from: f, reason: collision with root package name */
    public final int f16964f;

    /* renamed from: g, reason: collision with root package name */
    public final int f16965g;

    /* renamed from: h, reason: collision with root package name */
    public final int f16966h;

    /* renamed from: i, reason: collision with root package name */
    public final int f16967i;

    /* renamed from: j, reason: collision with root package name */
    public final int f16968j;

    /* renamed from: k, reason: collision with root package name */
    public final String f16969k;
    public final C1340C l;
    public final String m;

    /* renamed from: n, reason: collision with root package name */
    public final String f16970n;

    /* renamed from: o, reason: collision with root package name */
    public final int f16971o;

    /* renamed from: p, reason: collision with root package name */
    public final int f16972p;

    /* renamed from: q, reason: collision with root package name */
    public final List f16973q;

    /* renamed from: r, reason: collision with root package name */
    public final C1369l f16974r;

    /* renamed from: s, reason: collision with root package name */
    public final long f16975s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f16976t;

    /* renamed from: u, reason: collision with root package name */
    public final int f16977u;

    /* renamed from: v, reason: collision with root package name */
    public final int f16978v;

    /* renamed from: w, reason: collision with root package name */
    public final int f16979w;

    /* renamed from: x, reason: collision with root package name */
    public final int f16980x;

    /* renamed from: y, reason: collision with root package name */
    public final float f16981y;

    /* renamed from: z, reason: collision with root package name */
    public final int f16982z;

    static {
        new C1371n().a();
        AbstractC1527v.F(0);
        AbstractC1527v.F(1);
        AbstractC1527v.F(2);
        AbstractC1527v.F(3);
        AbstractC1527v.F(4);
        AbstractC1330t.g(5, 6, 7, 8, 9);
        AbstractC1330t.g(10, 11, 12, 13, 14);
        AbstractC1330t.g(15, 16, 17, 18, 19);
        AbstractC1330t.g(20, 21, 22, 23, 24);
        AbstractC1330t.g(25, 26, 27, 28, 29);
        AbstractC1330t.g(30, 31, 32, 33, 34);
        AbstractC1527v.F(35);
        AbstractC1527v.F(36);
    }

    public C1372o(C1371n c1371n) {
        boolean z8;
        String str;
        this.f16959a = c1371n.f16920a;
        String N8 = AbstractC1527v.N(c1371n.f16923d);
        this.f16962d = N8;
        if (c1371n.f16922c.isEmpty() && c1371n.f16921b != null) {
            this.f16961c = AbstractC1451L.H(new C1373p(N8, c1371n.f16921b));
            this.f16960b = c1371n.f16921b;
        } else if (c1371n.f16922c.isEmpty() || c1371n.f16921b != null) {
            if (!c1371n.f16922c.isEmpty() || c1371n.f16921b != null) {
                for (int i9 = 0; i9 < c1371n.f16922c.size(); i9++) {
                    if (!((C1373p) c1371n.f16922c.get(i9)).f16984b.equals(c1371n.f16921b)) {
                    }
                }
                z8 = false;
                AbstractC1506a.i(z8);
                this.f16961c = c1371n.f16922c;
                this.f16960b = c1371n.f16921b;
            }
            z8 = true;
            AbstractC1506a.i(z8);
            this.f16961c = c1371n.f16922c;
            this.f16960b = c1371n.f16921b;
        } else {
            AbstractC1451L abstractC1451L = c1371n.f16922c;
            this.f16961c = abstractC1451L;
            Iterator it = abstractC1451L.iterator();
            while (true) {
                if (!it.hasNext()) {
                    str = ((C1373p) abstractC1451L.get(0)).f16984b;
                    break;
                }
                C1373p c1373p = (C1373p) it.next();
                if (TextUtils.equals(c1373p.f16983a, N8)) {
                    str = c1373p.f16984b;
                    break;
                }
            }
            this.f16960b = str;
        }
        this.f16963e = c1371n.f16924e;
        AbstractC1506a.h("Auxiliary track type must only be set to a value other than AUXILIARY_TRACK_TYPE_UNDEFINED only when ROLE_FLAG_AUXILIARY is set", c1371n.f16926g == 0 || (c1371n.f16925f & 32768) != 0);
        this.f16964f = c1371n.f16925f;
        this.f16965g = c1371n.f16926g;
        int i10 = c1371n.f16927h;
        this.f16966h = i10;
        int i11 = c1371n.f16928i;
        this.f16967i = i11;
        this.f16968j = i11 != -1 ? i11 : i10;
        this.f16969k = c1371n.f16929j;
        this.l = c1371n.f16930k;
        this.m = c1371n.l;
        this.f16970n = c1371n.m;
        this.f16971o = c1371n.f16931n;
        this.f16972p = c1371n.f16932o;
        List list = c1371n.f16933p;
        this.f16973q = list == null ? Collections.EMPTY_LIST : list;
        C1369l c1369l = c1371n.f16934q;
        this.f16974r = c1369l;
        this.f16975s = c1371n.f16935r;
        this.f16976t = c1371n.f16936s;
        this.f16977u = c1371n.f16937t;
        this.f16978v = c1371n.f16938u;
        this.f16979w = c1371n.f16939v;
        this.f16980x = c1371n.f16940w;
        this.f16981y = c1371n.f16941x;
        int i12 = c1371n.f16942y;
        this.f16982z = i12 == -1 ? 0 : i12;
        float f9 = c1371n.f16943z;
        this.f16944A = f9 == -1.0f ? 1.0f : f9;
        this.f16945B = c1371n.f16906A;
        this.f16946C = c1371n.f16907B;
        this.f16947D = c1371n.f16908C;
        this.f16948E = c1371n.f16909D;
        this.f16949F = c1371n.f16910E;
        this.f16950G = c1371n.f16911F;
        this.f16951H = c1371n.f16912G;
        int i13 = c1371n.f16913H;
        this.f16952I = i13 == -1 ? 0 : i13;
        int i14 = c1371n.f16914I;
        this.f16953J = i14 != -1 ? i14 : 0;
        this.f16954K = c1371n.f16915J;
        this.f16955L = c1371n.f16916K;
        this.f16956M = c1371n.f16917L;
        this.f16957N = c1371n.f16918M;
        int i15 = c1371n.f16919N;
        if (i15 != 0 || c1369l == null) {
            this.f16958O = i15;
        } else {
            this.f16958O = 1;
        }
    }

    public static String c(C1372o c1372o) {
        String str;
        String str2;
        int i9;
        int i10;
        int i11 = 4;
        if (c1372o == null) {
            return "null";
        }
        p5.e eVar = new p5.e(String.valueOf(','), 2);
        StringBuilder b9 = B.j.b("id=");
        b9.append(c1372o.f16959a);
        b9.append(", mimeType=");
        b9.append(c1372o.f16970n);
        String str3 = c1372o.m;
        if (str3 != null) {
            b9.append(", container=");
            b9.append(str3);
        }
        int i12 = c1372o.f16968j;
        if (i12 != -1) {
            b9.append(", bitrate=");
            b9.append(i12);
        }
        String str4 = c1372o.f16969k;
        if (str4 != null) {
            b9.append(", codecs=");
            b9.append(str4);
        }
        C1369l c1369l = c1372o.f16974r;
        if (c1369l != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (int i13 = 0; i13 < c1369l.f16904d; i13++) {
                UUID uuid = c1369l.f16901a[i13].f16897b;
                if (uuid.equals(AbstractC1363f.f16880b)) {
                    linkedHashSet.add("cenc");
                } else if (uuid.equals(AbstractC1363f.f16881c)) {
                    linkedHashSet.add("clearkey");
                } else if (uuid.equals(AbstractC1363f.f16883e)) {
                    linkedHashSet.add("playready");
                } else if (uuid.equals(AbstractC1363f.f16882d)) {
                    linkedHashSet.add("widevine");
                } else if (uuid.equals(AbstractC1363f.f16879a)) {
                    linkedHashSet.add("universal");
                } else {
                    linkedHashSet.add("unknown (" + uuid + ")");
                }
            }
            b9.append(", drm=[");
            eVar.a(b9, linkedHashSet.iterator());
            b9.append(']');
        }
        int i14 = c1372o.f16977u;
        if (i14 != -1 && (i10 = c1372o.f16978v) != -1) {
            b9.append(", res=");
            b9.append(i14);
            b9.append("x");
            b9.append(i10);
        }
        int i15 = c1372o.f16979w;
        if (i15 != -1 && (i9 = c1372o.f16980x) != -1) {
            b9.append(", decRes=");
            b9.append(i15);
            b9.append("x");
            b9.append(i9);
        }
        float f9 = c1372o.f16944A;
        double d4 = f9;
        int i16 = AbstractC1557c.f18047a;
        if (Math.copySign(d4 - 1.0d, 1.0d) > 0.001d && d4 != 1.0d && (!Double.isNaN(d4) || !Double.isNaN(1.0d))) {
            b9.append(", par=");
            Object[] objArr = {Float.valueOf(f9)};
            String str5 = AbstractC1527v.f17731a;
            b9.append(String.format(Locale.US, "%.3f", objArr));
        }
        C1364g c1364g = c1372o.f16947D;
        if (c1364g != null) {
            int i17 = c1364g.f16890f;
            int i18 = c1364g.f16889e;
            if ((i18 != -1 && i17 != -1) || c1364g.d()) {
                b9.append(", color=");
                if (c1364g.d()) {
                    String b10 = C1364g.b(c1364g.f16885a);
                    String a2 = C1364g.a(c1364g.f16886b);
                    String c3 = C1364g.c(c1364g.f16887c);
                    Locale locale = Locale.US;
                    str2 = b10 + "/" + a2 + "/" + c3;
                } else {
                    str2 = "NA/NA/NA";
                }
                b9.append(str2 + "/" + ((i18 == -1 || i17 == -1) ? "NA/NA" : i18 + "/" + i17));
            }
        }
        float f10 = c1372o.f16981y;
        if (f10 != -1.0f) {
            b9.append(", fps=");
            b9.append(f10);
        }
        int i19 = c1372o.f16948E;
        if (i19 != -1) {
            b9.append(", maxSubLayers=");
            b9.append(i19);
        }
        int i20 = c1372o.f16949F;
        if (i20 != -1) {
            b9.append(", channels=");
            b9.append(i20);
        }
        int i21 = c1372o.f16950G;
        if (i21 != -1) {
            b9.append(", sample_rate=");
            b9.append(i21);
        }
        String str6 = c1372o.f16962d;
        if (str6 != null) {
            b9.append(", language=");
            b9.append(str6);
        }
        AbstractC1451L abstractC1451L = c1372o.f16961c;
        if (!abstractC1451L.isEmpty()) {
            b9.append(", labels=[");
            eVar.a(b9, AbstractC1484t.u(abstractC1451L, new C1303K(i11)).iterator());
            b9.append("]");
        }
        int i22 = c1372o.f16963e;
        if (i22 != 0) {
            b9.append(", selectionFlags=[");
            String str7 = AbstractC1527v.f17731a;
            ArrayList arrayList = new ArrayList();
            if ((i22 & 4) != 0) {
                arrayList.add("auto");
            }
            if ((i22 & 1) != 0) {
                arrayList.add("default");
            }
            if ((i22 & 2) != 0) {
                arrayList.add("forced");
            }
            eVar.a(b9, arrayList.iterator());
            b9.append("]");
        }
        int i23 = c1372o.f16964f;
        if (i23 != 0) {
            b9.append(", roleFlags=[");
            String str8 = AbstractC1527v.f17731a;
            ArrayList arrayList2 = new ArrayList();
            if ((i23 & 1) != 0) {
                arrayList2.add("main");
            }
            if ((i23 & 2) != 0) {
                arrayList2.add("alt");
            }
            if ((i23 & 4) != 0) {
                arrayList2.add("supplementary");
            }
            if ((i23 & 8) != 0) {
                arrayList2.add("commentary");
            }
            if ((i23 & 16) != 0) {
                arrayList2.add("dub");
            }
            if ((i23 & 32) != 0) {
                arrayList2.add("emergency");
            }
            if ((i23 & 64) != 0) {
                arrayList2.add("caption");
            }
            if ((i23 & 128) != 0) {
                arrayList2.add("subtitle");
            }
            if ((i23 & 256) != 0) {
                arrayList2.add("sign");
            }
            if ((i23 & 512) != 0) {
                arrayList2.add("describes-video");
            }
            if ((i23 & 1024) != 0) {
                arrayList2.add("describes-music");
            }
            if ((i23 & 2048) != 0) {
                arrayList2.add("enhanced-intelligibility");
            }
            if ((i23 & 4096) != 0) {
                arrayList2.add("transcribes-dialog");
            }
            if ((i23 & 8192) != 0) {
                arrayList2.add("easy-read");
            }
            if ((i23 & 16384) != 0) {
                arrayList2.add("trick-play");
            }
            if ((i23 & 32768) != 0) {
                arrayList2.add("auxiliary");
            }
            eVar.a(b9, arrayList2.iterator());
            b9.append("]");
        }
        if ((i23 & 32768) != 0) {
            b9.append(", auxiliaryTrackType=");
            String str9 = AbstractC1527v.f17731a;
            int i24 = c1372o.f16965g;
            if (i24 == 0) {
                str = "undefined";
            } else if (i24 == 1) {
                str = "original";
            } else if (i24 == 2) {
                str = "depth-linear";
            } else if (i24 == 3) {
                str = "depth-inverse";
            } else {
                if (i24 != 4) {
                    throw new IllegalStateException("Unsupported auxiliary track type");
                }
                str = "depth metadata";
            }
            b9.append(str);
        }
        return b9.toString();
    }

    public final C1371n a() {
        C1371n c1371n = new C1371n();
        c1371n.f16920a = this.f16959a;
        c1371n.f16921b = this.f16960b;
        c1371n.f16922c = this.f16961c;
        c1371n.f16923d = this.f16962d;
        c1371n.f16924e = this.f16963e;
        c1371n.f16925f = this.f16964f;
        c1371n.f16927h = this.f16966h;
        c1371n.f16928i = this.f16967i;
        c1371n.f16929j = this.f16969k;
        c1371n.f16930k = this.l;
        c1371n.l = this.m;
        c1371n.m = this.f16970n;
        c1371n.f16931n = this.f16971o;
        c1371n.f16932o = this.f16972p;
        c1371n.f16933p = this.f16973q;
        c1371n.f16934q = this.f16974r;
        c1371n.f16935r = this.f16975s;
        c1371n.f16936s = this.f16976t;
        c1371n.f16937t = this.f16977u;
        c1371n.f16938u = this.f16978v;
        c1371n.f16939v = this.f16979w;
        c1371n.f16940w = this.f16980x;
        c1371n.f16941x = this.f16981y;
        c1371n.f16942y = this.f16982z;
        c1371n.f16943z = this.f16944A;
        c1371n.f16906A = this.f16945B;
        c1371n.f16907B = this.f16946C;
        c1371n.f16908C = this.f16947D;
        c1371n.f16909D = this.f16948E;
        c1371n.f16910E = this.f16949F;
        c1371n.f16911F = this.f16950G;
        c1371n.f16912G = this.f16951H;
        c1371n.f16913H = this.f16952I;
        c1371n.f16914I = this.f16953J;
        c1371n.f16915J = this.f16954K;
        c1371n.f16916K = this.f16955L;
        c1371n.f16917L = this.f16956M;
        c1371n.f16918M = this.f16957N;
        c1371n.f16919N = this.f16958O;
        return c1371n;
    }

    public final boolean b(C1372o c1372o) {
        List list = this.f16973q;
        if (list.size() != c1372o.f16973q.size()) {
            return false;
        }
        for (int i9 = 0; i9 < list.size(); i9++) {
            if (!Arrays.equals((byte[]) list.get(i9), (byte[]) c1372o.f16973q.get(i9))) {
                return false;
            }
        }
        return true;
    }

    public final C1372o d(C1372o c1372o) {
        String str;
        AbstractC1451L abstractC1451L;
        String str2;
        C1368k[] c1368kArr;
        if (this == c1372o) {
            return this;
        }
        int h9 = AbstractC1341D.h(this.f16970n);
        String str3 = c1372o.f16959a;
        String str4 = c1372o.f16960b;
        if (str4 == null) {
            str4 = this.f16960b;
        }
        AbstractC1451L abstractC1451L2 = c1372o.f16961c;
        if (abstractC1451L2.isEmpty()) {
            abstractC1451L2 = this.f16961c;
        }
        if ((h9 != 3 && h9 != 1) || (str = c1372o.f16962d) == null) {
            str = this.f16962d;
        }
        int i9 = this.f16966h;
        if (i9 == -1) {
            i9 = c1372o.f16966h;
        }
        int i10 = this.f16967i;
        if (i10 == -1) {
            i10 = c1372o.f16967i;
        }
        String str5 = this.f16969k;
        if (str5 == null) {
            String u6 = AbstractC1527v.u(h9, c1372o.f16969k);
            if (AbstractC1527v.W(u6).length == 1) {
                str5 = u6;
            }
        }
        C1340C c1340c = c1372o.l;
        C1340C c1340c2 = this.l;
        if (c1340c2 != null) {
            c1340c = c1340c2.b(c1340c);
        }
        float f9 = this.f16981y;
        if (f9 == -1.0f && h9 == 2) {
            f9 = c1372o.f16981y;
        }
        int i11 = this.f16963e | c1372o.f16963e;
        int i12 = this.f16964f | c1372o.f16964f;
        ArrayList arrayList = new ArrayList();
        C1369l c1369l = c1372o.f16974r;
        if (c1369l != null) {
            C1368k[] c1368kArr2 = c1369l.f16901a;
            abstractC1451L = abstractC1451L2;
            int length = c1368kArr2.length;
            int i13 = 0;
            while (i13 < length) {
                int i14 = length;
                C1368k c1368k = c1368kArr2[i13];
                int i15 = i13;
                if (c1368k.f16900e != null) {
                    arrayList.add(c1368k);
                }
                i13 = i15 + 1;
                length = i14;
            }
            str2 = c1369l.f16903c;
        } else {
            abstractC1451L = abstractC1451L2;
            str2 = null;
        }
        C1369l c1369l2 = this.f16974r;
        if (c1369l2 != null) {
            if (str2 == null) {
                str2 = c1369l2.f16903c;
            }
            int size = arrayList.size();
            C1368k[] c1368kArr3 = c1369l2.f16901a;
            int length2 = c1368kArr3.length;
            String str6 = str2;
            int i16 = 0;
            while (i16 < length2) {
                int i17 = length2;
                C1368k c1368k2 = c1368kArr3[i16];
                int i18 = i16;
                if (c1368k2.f16900e != null) {
                    int i19 = 0;
                    while (true) {
                        if (i19 >= size) {
                            c1368kArr = c1368kArr3;
                            arrayList.add(c1368k2);
                            break;
                        }
                        int i20 = i19;
                        c1368kArr = c1368kArr3;
                        if (((C1368k) arrayList.get(i19)).f16897b.equals(c1368k2.f16897b)) {
                            break;
                        }
                        i19 = i20 + 1;
                        c1368kArr3 = c1368kArr;
                    }
                } else {
                    c1368kArr = c1368kArr3;
                }
                i16 = i18 + 1;
                length2 = i17;
                c1368kArr3 = c1368kArr;
            }
            str2 = str6;
        }
        C1369l c1369l3 = arrayList.isEmpty() ? null : new C1369l(str2, arrayList);
        C1371n a2 = a();
        a2.f16920a = str3;
        a2.f16921b = str4;
        a2.f16922c = AbstractC1451L.D(abstractC1451L);
        a2.f16923d = str;
        a2.f16924e = i11;
        a2.f16925f = i12;
        a2.f16927h = i9;
        a2.f16928i = i10;
        a2.f16929j = str5;
        a2.f16930k = c1340c;
        a2.f16934q = c1369l3;
        a2.f16941x = f9;
        a2.f16917L = c1372o.f16956M;
        a2.f16918M = c1372o.f16957N;
        return new C1372o(a2);
    }

    public final boolean equals(Object obj) {
        int i9;
        if (this == obj) {
            return true;
        }
        if (obj == null || C1372o.class != obj.getClass()) {
            return false;
        }
        C1372o c1372o = (C1372o) obj;
        int i10 = this.P;
        return (i10 == 0 || (i9 = c1372o.P) == 0 || i10 == i9) && this.f16963e == c1372o.f16963e && this.f16964f == c1372o.f16964f && this.f16965g == c1372o.f16965g && this.f16966h == c1372o.f16966h && this.f16967i == c1372o.f16967i && this.f16971o == c1372o.f16971o && this.f16975s == c1372o.f16975s && this.f16977u == c1372o.f16977u && this.f16978v == c1372o.f16978v && this.f16979w == c1372o.f16979w && this.f16980x == c1372o.f16980x && this.f16982z == c1372o.f16982z && this.f16946C == c1372o.f16946C && this.f16948E == c1372o.f16948E && this.f16949F == c1372o.f16949F && this.f16950G == c1372o.f16950G && this.f16951H == c1372o.f16951H && this.f16952I == c1372o.f16952I && this.f16953J == c1372o.f16953J && this.f16954K == c1372o.f16954K && this.f16956M == c1372o.f16956M && this.f16957N == c1372o.f16957N && this.f16958O == c1372o.f16958O && Float.compare(this.f16981y, c1372o.f16981y) == 0 && Float.compare(this.f16944A, c1372o.f16944A) == 0 && Objects.equals(this.f16959a, c1372o.f16959a) && Objects.equals(this.f16960b, c1372o.f16960b) && this.f16961c.equals(c1372o.f16961c) && Objects.equals(this.f16969k, c1372o.f16969k) && Objects.equals(this.m, c1372o.m) && Objects.equals(this.f16970n, c1372o.f16970n) && Objects.equals(this.f16962d, c1372o.f16962d) && Arrays.equals(this.f16945B, c1372o.f16945B) && Objects.equals(this.l, c1372o.l) && Objects.equals(this.f16947D, c1372o.f16947D) && Objects.equals(this.f16974r, c1372o.f16974r) && b(c1372o);
    }

    public final int hashCode() {
        if (this.P == 0) {
            String str = this.f16959a;
            int hashCode = (527 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f16960b;
            int hashCode2 = (this.f16961c.hashCode() + ((hashCode + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
            String str3 = this.f16962d;
            int hashCode3 = (((((((((((hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.f16963e) * 31) + this.f16964f) * 31) + this.f16965g) * 31) + this.f16966h) * 31) + this.f16967i) * 31;
            String str4 = this.f16969k;
            int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            C1340C c1340c = this.l;
            int hashCode5 = (hashCode4 + (c1340c == null ? 0 : c1340c.hashCode())) * 961;
            String str5 = this.m;
            int hashCode6 = (hashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.f16970n;
            this.P = ((((((((((((((((((((((Float.floatToIntBits(this.f16944A) + ((((Float.floatToIntBits(this.f16981y) + ((((((((((((((hashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.f16971o) * 31) + ((int) this.f16975s)) * 31) + this.f16977u) * 31) + this.f16978v) * 31) + this.f16979w) * 31) + this.f16980x) * 31)) * 31) + this.f16982z) * 31)) * 31) + this.f16946C) * 31) + this.f16948E) * 31) + this.f16949F) * 31) + this.f16950G) * 31) + this.f16951H) * 31) + this.f16952I) * 31) + this.f16953J) * 31) + this.f16954K) * 31) + this.f16956M) * 31) + this.f16957N) * 31) + this.f16958O;
        }
        return this.P;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Format(");
        sb.append(this.f16959a);
        sb.append(", ");
        sb.append(this.f16960b);
        sb.append(", ");
        sb.append(this.m);
        sb.append(", ");
        sb.append(this.f16970n);
        sb.append(", ");
        sb.append(this.f16969k);
        sb.append(", ");
        sb.append(this.f16968j);
        sb.append(", ");
        sb.append(this.f16962d);
        sb.append(", [");
        sb.append(this.f16977u);
        sb.append(", ");
        sb.append(this.f16978v);
        sb.append(", ");
        sb.append(this.f16981y);
        sb.append(", ");
        sb.append(this.f16947D);
        sb.append("], [");
        sb.append(this.f16949F);
        sb.append(", ");
        return B2.v.m(sb, this.f16950G, "])");
    }
}
