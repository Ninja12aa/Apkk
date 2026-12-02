package H;

import B.t0;
import H.C0081j;
import T.e;
import android.hardware.camera2.params.InputConfiguration;
import android.media.MediaCodec;
import android.util.Range;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class F0 extends A0 {
    public final N.b j = new N.b(0);

    /* renamed from: k, reason: collision with root package name */
    public boolean f1147k = true;

    /* renamed from: l, reason: collision with root package name */
    public final StringBuilder f1148l = new StringBuilder();

    /* renamed from: m, reason: collision with root package name */
    public boolean f1149m = false;

    /* renamed from: n, reason: collision with root package name */
    public final ArrayList f1150n = new ArrayList();

    public final void a(G0 g02) {
        S s6 = g02.f1167g;
        int i6 = s6.f1221c;
        B.w0 w0Var = this.f1134b;
        if (i6 != -1) {
            this.f1149m = true;
            int i7 = w0Var.f325H;
            List list = G0.j;
            if (list.indexOf(Integer.valueOf(i6)) < list.indexOf(Integer.valueOf(i7))) {
                i6 = i7;
            }
            w0Var.f325H = i6;
        }
        Range a6 = s6.a();
        Range range = C0085l.f1337h;
        boolean equals = a6.equals(range);
        StringBuilder sb = this.f1148l;
        if (!equals) {
            if (w0Var.e().equals(range)) {
                ((C0090n0) w0Var.f328Q).r(S.j, a6);
            } else if (!w0Var.e().equals(a6)) {
                this.f1147k = false;
                String str = "Different ExpectedFrameRateRange values; current = " + w0Var.e() + ", new = " + a6;
                E1.x.c("ValidatingBuilder", str);
                sb.append(str);
            }
        }
        int b6 = s6.b();
        if (b6 != 0) {
            w0Var.getClass();
            if (b6 != 0) {
                ((C0090n0) w0Var.f328Q).r(W0.f1241E, Integer.valueOf(b6));
            }
        }
        int c6 = s6.c();
        if (c6 != 0) {
            w0Var.getClass();
            if (c6 != 0) {
                ((C0090n0) w0Var.f328Q).r(W0.f1242F, Integer.valueOf(c6));
            }
        }
        R0 r02 = s6.f1224f;
        C0094p0 c0094p0 = (C0094p0) w0Var.f330Y;
        HashSet hashSet = (HashSet) w0Var.f327M;
        c0094p0.f1216a.putAll((Map) r02.f1216a);
        this.f1135c.addAll(g02.f1163c);
        this.f1136d.addAll(g02.f1164d);
        w0Var.a(s6.f1222d);
        this.f1137e.addAll(g02.f1165e);
        D0 d02 = g02.f1166f;
        if (d02 != null) {
            this.f1150n.add(d02);
        }
        InputConfiguration inputConfiguration = g02.f1169i;
        if (inputConfiguration != null) {
            this.f1139g = inputConfiguration;
        }
        ArrayList arrayList = g02.f1161a;
        LinkedHashSet<C0081j> linkedHashSet = this.f1133a;
        linkedHashSet.addAll(arrayList);
        hashSet.addAll(Collections.unmodifiableList(s6.f1219a));
        ArrayList arrayList2 = new ArrayList();
        for (C0081j c0081j : linkedHashSet) {
            arrayList2.add(c0081j.f1331a);
            Iterator it = c0081j.f1332b.iterator();
            while (it.hasNext()) {
                arrayList2.add((Y) it.next());
            }
        }
        if (!arrayList2.containsAll(hashSet)) {
            E1.x.a("ValidatingBuilder", "Invalid configuration due to capture request surfaces are not a subset of surfaces");
            this.f1147k = false;
            sb.append("Invalid configuration due to capture request surfaces are not a subset of surfaces");
        }
        int i8 = g02.f1168h;
        int i9 = this.f1140h;
        if (i8 != i9 && i8 != 0 && i9 != 0) {
            E1.x.a("ValidatingBuilder", "Invalid configuration due to that two non-default session types are set");
            this.f1147k = false;
            sb.append("Invalid configuration due to that two non-default session types are set");
        } else if (i8 != 0) {
            this.f1140h = i8;
        }
        C0081j c0081j2 = g02.f1162b;
        if (c0081j2 != null) {
            C0081j c0081j3 = this.f1141i;
            if (c0081j3 != c0081j2 && c0081j3 != null) {
                E1.x.a("ValidatingBuilder", "Invalid configuration due to that two different postview output configs are set");
                this.f1147k = false;
                sb.append("Invalid configuration due to that two different postview output configs are set");
            } else {
                this.f1141i = c0081j2;
            }
        }
        w0Var.c(s6.f1220b);
    }

    public final G0 b() {
        if (this.f1147k) {
            ArrayList arrayList = new ArrayList(this.f1133a);
            final N.b bVar = this.j;
            if (bVar.f2191a) {
                Collections.sort(arrayList, new Comparator() { // from class: N.a
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        int i6;
                        C0081j c0081j = (C0081j) obj2;
                        b.this.getClass();
                        Class cls = ((C0081j) obj).f1331a.j;
                        int i7 = 0;
                        if (cls == MediaCodec.class) {
                            i6 = 2;
                        } else if (cls != t0.class && cls != e.class) {
                            i6 = 1;
                        } else {
                            i6 = 0;
                        }
                        Class cls2 = c0081j.f1331a.j;
                        if (cls2 == MediaCodec.class) {
                            i7 = 2;
                        } else if (cls2 != t0.class && cls2 != e.class) {
                            i7 = 1;
                        }
                        return i6 - i7;
                    }
                });
            }
            int i6 = this.f1140h;
            B.Y y2 = null;
            B.w0 w0Var = this.f1134b;
            if (i6 == 1) {
                G5.i.f("repeatingConfigBuilder", w0Var);
                if (arrayList.size() == 2 && !arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Y y6 = ((C0081j) it.next()).f1331a;
                        G5.i.e("getSurface(...)", y6);
                        if (G5.i.a(y6.j, MediaCodec.class)) {
                            HashSet hashSet = (HashSet) w0Var.f327M;
                            G5.i.e("getSurfaces(...)", hashSet);
                            if (!hashSet.isEmpty()) {
                                Iterator it2 = hashSet.iterator();
                                while (it2.hasNext()) {
                                    Y y7 = (Y) it2.next();
                                    G5.i.c(y7);
                                    if (G5.i.a(y7.j, MediaCodec.class)) {
                                        break;
                                    }
                                }
                            }
                            Range e5 = w0Var.e();
                            if (e5 != null) {
                                if (((Number) e5.getUpper()).intValue() < 120 || !G5.i.a(e5.getLower(), e5.getUpper())) {
                                    e5 = null;
                                }
                                if (e5 != null) {
                                    Range range = new Range(30, e5.getUpper());
                                    E1.x.a("HighSpeedFpsModifier", "Modified high-speed FPS range from " + e5 + " to " + range);
                                    ((C0090n0) w0Var.f328Q).r(S.j, range);
                                }
                            }
                        }
                    }
                }
            }
            if (!this.f1150n.isEmpty()) {
                y2 = new B.Y(2, this);
            }
            return new G0(arrayList, new ArrayList(this.f1135c), new ArrayList(this.f1136d), new ArrayList(this.f1137e), w0Var.d(), y2, this.f1139g, this.f1140h, this.f1141i);
        }
        throw new IllegalArgumentException("Unsupported session configuration combination");
    }

    public final boolean c() {
        if (this.f1149m && this.f1147k) {
            return true;
        }
        return false;
    }
}
