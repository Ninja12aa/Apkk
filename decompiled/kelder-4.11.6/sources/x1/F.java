package x1;

import B.InterfaceC0027o;
import C0.C0058o;
import D.C0073c;
import D.C0100p0;
import D.C0111v0;
import D.InterfaceC0084h0;
import D.J0;
import D.K0;
import V.C0185a;
import V.C0187c;
import V.C0189e;
import V.C0192h;
import V.C0196l;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import io.flutter.plugin.common.EventChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public final class F implements EventChannel.StreamHandler, A1.a {

    /* renamed from: S, reason: collision with root package name */
    public final U.h f12411S;

    /* renamed from: T, reason: collision with root package name */
    public final Map f12412T;

    /* renamed from: U, reason: collision with root package name */
    public List f12413U;

    /* renamed from: V, reason: collision with root package name */
    public final List f12414V;

    /* renamed from: W, reason: collision with root package name */
    public final Map f12415W;

    /* renamed from: X, reason: collision with root package name */
    public ArrayList f12416X;

    /* renamed from: Y, reason: collision with root package name */
    public B.D f12417Y;

    /* renamed from: Z, reason: collision with root package name */
    public U.b f12418Z;

    /* renamed from: a0, reason: collision with root package name */
    public G f12419a0;

    /* renamed from: b0, reason: collision with root package name */
    public boolean f12420b0;

    /* renamed from: c0, reason: collision with root package name */
    public ArrayList f12421c0;

    /* renamed from: d0, reason: collision with root package name */
    public boolean f12422d0;

    /* renamed from: e0, reason: collision with root package name */
    public Size f12423e0;

    /* renamed from: f0, reason: collision with root package name */
    public Size f12424f0;

    /* renamed from: g0, reason: collision with root package name */
    public Integer f12425g0;

    /* renamed from: h0, reason: collision with root package name */
    public Rational f12426h0;

    /* renamed from: i0, reason: collision with root package name */
    public int f12427i0;

    /* renamed from: j0, reason: collision with root package name */
    public final G4.a f12428j0;

    /* renamed from: k0, reason: collision with root package name */
    public boolean f12429k0;

    /* renamed from: l0, reason: collision with root package name */
    public final c0 f12430l0;
    public final C1863j m0;

    /* renamed from: n0, reason: collision with root package name */
    public O f12431n0;

    /* renamed from: o0, reason: collision with root package name */
    public B.P f12432o0;

    public F(U.h hVar, Map map, List list, G currentCaptureMode, boolean z2, G4.a aVar, boolean z6, c0 c0Var, C1863j c1863j) {
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Rational rational = new Rational(3, 4);
        kotlin.jvm.internal.l.f(currentCaptureMode, "currentCaptureMode");
        android.support.v4.media.session.a.p(1, "flashMode");
        this.f12411S = hVar;
        this.f12412T = map;
        this.f12413U = list;
        this.f12414V = arrayList;
        this.f12415W = linkedHashMap;
        this.f12416X = null;
        this.f12417Y = null;
        this.f12418Z = null;
        this.f12419a0 = currentCaptureMode;
        this.f12420b0 = true;
        this.f12421c0 = null;
        this.f12422d0 = z2;
        this.f12423e0 = null;
        this.f12424f0 = null;
        this.f12425g0 = null;
        this.f12426h0 = rational;
        this.f12427i0 = 1;
        this.f12428j0 = aVar;
        this.f12429k0 = z6;
        this.f12430l0 = c0Var;
        this.m0 = c1863j;
    }

    @Override // A1.a
    public final void a(int i5) {
        D.F d4;
        B.P p6 = this.f12432o0;
        if (p6 != null) {
            if (!p6.A((225 > i5 || i5 >= 315) ? (135 > i5 || i5 >= 225) ? (45 > i5 || i5 >= 135) ? 0 : 3 : 2 : 1) || (d4 = p6.d()) == null) {
                return;
            }
            p6.f125o.f147T = p6.i(d4, false);
        }
    }

    public final V.O b(C1863j c1863j) {
        H1.u uVar = V.E.f3217i0;
        C0185a d4 = C0185a.a().d();
        C0196l n4 = C0196l.a().n();
        c0 c0Var = this.f12430l0;
        if (c0Var != null) {
            int i5 = E.f12410a[c0Var.ordinal()];
            C0192h c0192h = i5 != 1 ? i5 != 2 ? i5 != 3 ? i5 != 4 ? i5 != 5 ? C0192h.f3349i : C0192h.f3347g : C0192h.f3346f : C0192h.f3345e : C0192h.f3344d : C0192h.f3348h;
            C0187c c0187c = (c1863j != null ? c1863j.f12534b : null) == a0.f12501U ? new C0187c(c0192h, 3) : new C0187c(c0192h, 1);
            v0.e.f(c0192h, "quality cannot be null");
            v0.e.b(C0192h.f3350k.contains(c0192h), "Invalid quality: " + c0192h);
            U.g gVar = new U.g(Collections.singletonList(c0192h), c0187c);
            C0058o c0058o = new C0058o();
            c0058o.f700S = n4.f3379a;
            c0058o.f701T = n4.f3380b;
            c0058o.f702U = n4.f3381c;
            c0058o.f703V = Integer.valueOf(n4.f3382d);
            c0058o.f700S = gVar;
            n4 = c0058o.n();
        }
        if ((c1863j != null ? c1863j.f12533a : null) != null) {
            int longValue = (int) c1863j.f12533a.longValue();
            if (longValue <= 0) {
                throw new IllegalArgumentException(AbstractC1781v.c(longValue, "The requested target bitrate ", " is not supported. Target bitrate must be greater than 0."));
            }
            C0058o c0058o2 = new C0058o();
            c0058o2.f700S = n4.f3379a;
            c0058o2.f701T = n4.f3380b;
            c0058o2.f702U = n4.f3381c;
            c0058o2.f703V = Integer.valueOf(n4.f3382d);
            c0058o2.f702U = new Range(Integer.valueOf(longValue), Integer.valueOf(longValue));
            n4 = c0058o2.n();
        }
        B.M m6 = new B.M(new V.E(new C0189e(n4, d4, -1), uVar, uVar));
        int i6 = this.f12429k0 ? 2 : 0;
        C0073c c0073c = InterfaceC0084h0.f1116l;
        Integer valueOf = Integer.valueOf(i6);
        C0100p0 c0100p0 = m6.f122b;
        c0100p0.x(c0073c, valueOf);
        return new V.O(new W.a(C0111v0.q(c0100p0)));
    }

    public final D.C c() {
        ArrayList arrayList;
        InterfaceC0027o interfaceC0027o;
        J0 j02;
        U.b bVar = this.f12418Z;
        if (bVar == null && this.f12417Y == null) {
            throw new Exception("Trying to access main camera control before setting the preview");
        }
        if (bVar != null && (j02 = bVar.f3112U.f2086i0) != null) {
            return j02;
        }
        B.D d4 = this.f12417Y;
        D.C a3 = (d4 == null || (arrayList = d4.f69a) == null || (interfaceC0027o = (InterfaceC0027o) G4.k.m(arrayList)) == null) ? null : interfaceC0027o.a();
        kotlin.jvm.internal.l.c(a3);
        return a3;
    }

    public final D.D d() {
        ArrayList arrayList;
        InterfaceC0027o interfaceC0027o;
        K0 k02;
        U.b bVar = this.f12418Z;
        if (bVar == null && this.f12417Y == null) {
            throw new Exception("Trying to access main camera infos before setting the preview");
        }
        if (bVar != null && (k02 = bVar.f3112U.f2087j0) != null) {
            return k02;
        }
        B.D d4 = this.f12417Y;
        D.D b2 = (d4 == null || (arrayList = d4.f69a) == null || (interfaceC0027o = (InterfaceC0027o) G4.k.m(arrayList)) == null) ? null : interfaceC0027o.b();
        kotlin.jvm.internal.l.c(b2);
        return b2;
    }

    public final void e(String str) {
        this.f12425g0 = str.equals("RATIO_16_9") ? 1 : 0;
        this.f12426h0 = str.equals("RATIO_16_9") ? new Rational(9, 16) : str.equals("RATIO_1_1") ? new Rational(1, 1) : new Rational(3, 4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof F)) {
            return false;
        }
        F f6 = (F) obj;
        return kotlin.jvm.internal.l.a(this.f12411S, f6.f12411S) && kotlin.jvm.internal.l.a(this.f12412T, f6.f12412T) && kotlin.jvm.internal.l.a(this.f12413U, f6.f12413U) && kotlin.jvm.internal.l.a(this.f12414V, f6.f12414V) && kotlin.jvm.internal.l.a(this.f12415W, f6.f12415W) && kotlin.jvm.internal.l.a(this.f12416X, f6.f12416X) && kotlin.jvm.internal.l.a(this.f12417Y, f6.f12417Y) && kotlin.jvm.internal.l.a(this.f12418Z, f6.f12418Z) && this.f12419a0 == f6.f12419a0 && this.f12420b0 == f6.f12420b0 && kotlin.jvm.internal.l.a(this.f12421c0, f6.f12421c0) && this.f12422d0 == f6.f12422d0 && kotlin.jvm.internal.l.a(this.f12423e0, f6.f12423e0) && kotlin.jvm.internal.l.a(this.f12424f0, f6.f12424f0) && kotlin.jvm.internal.l.a(this.f12425g0, f6.f12425g0) && kotlin.jvm.internal.l.a(this.f12426h0, f6.f12426h0) && this.f12427i0 == f6.f12427i0 && kotlin.jvm.internal.l.a(this.f12428j0, f6.f12428j0) && this.f12429k0 == f6.f12429k0 && this.f12430l0 == f6.f12430l0 && kotlin.jvm.internal.l.a(this.m0, f6.m0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:168:0x0347, code lost:
    
        if ((r15.f103f.h(r11) && r15.f103f.i() == r4) != false) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00e2, code lost:
    
        if (r3 != 3) goto L42;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:143:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x03cd A[Catch: all -> 0x032b, TryCatch #3 {all -> 0x032b, blocks: (B:88:0x03dd, B:146:0x02e0, B:148:0x02e7, B:152:0x030c, B:157:0x031f, B:160:0x0349, B:141:0x03c8, B:144:0x03cd, B:161:0x032d, B:163:0x0331, B:165:0x033c, B:134:0x0378, B:135:0x037c, B:137:0x0382, B:139:0x038d), top: B:145:0x02e0 }] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x031f A[Catch: all -> 0x032b, TRY_ENTER, TryCatch #3 {all -> 0x032b, blocks: (B:88:0x03dd, B:146:0x02e0, B:148:0x02e7, B:152:0x030c, B:157:0x031f, B:160:0x0349, B:141:0x03c8, B:144:0x03cd, B:161:0x032d, B:163:0x0331, B:165:0x033c, B:134:0x0378, B:135:0x037c, B:137:0x0382, B:139:0x038d), top: B:145:0x02e0 }] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0331 A[Catch: all -> 0x032b, TryCatch #3 {all -> 0x032b, blocks: (B:88:0x03dd, B:146:0x02e0, B:148:0x02e7, B:152:0x030c, B:157:0x031f, B:160:0x0349, B:141:0x03c8, B:144:0x03cd, B:161:0x032d, B:163:0x0331, B:165:0x033c, B:134:0x0378, B:135:0x037c, B:137:0x0382, B:139:0x038d), top: B:145:0x02e0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f(android.app.Activity r22) {
        /*
            Method dump skipped, instructions count: 1507
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x1.F.f(android.app.Activity):void");
    }

    public final int hashCode() {
        int hashCode = (this.f12415W.hashCode() + ((this.f12414V.hashCode() + ((this.f12413U.hashCode() + ((this.f12412T.hashCode() + (this.f12411S.hashCode() * 31)) * 31)) * 31)) * 31)) * 31;
        ArrayList arrayList = this.f12416X;
        int hashCode2 = (hashCode + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        B.D d4 = this.f12417Y;
        int hashCode3 = (hashCode2 + (d4 == null ? 0 : d4.hashCode())) * 31;
        U.b bVar = this.f12418Z;
        int hashCode4 = (Boolean.hashCode(this.f12420b0) + ((this.f12419a0.hashCode() + ((hashCode3 + (bVar == null ? 0 : bVar.hashCode())) * 31)) * 31)) * 31;
        ArrayList arrayList2 = this.f12421c0;
        int hashCode5 = (Boolean.hashCode(this.f12422d0) + ((hashCode4 + (arrayList2 == null ? 0 : arrayList2.hashCode())) * 31)) * 31;
        Size size = this.f12423e0;
        int hashCode6 = (hashCode5 + (size == null ? 0 : size.hashCode())) * 31;
        Size size2 = this.f12424f0;
        int hashCode7 = (hashCode6 + (size2 == null ? 0 : size2.hashCode())) * 31;
        Integer num = this.f12425g0;
        int hashCode8 = (Boolean.hashCode(this.f12429k0) + ((this.f12428j0.hashCode() + ((AbstractC1781v.j(this.f12427i0) + ((this.f12426h0.hashCode() + ((hashCode7 + (num == null ? 0 : num.hashCode())) * 31)) * 31)) * 31)) * 31)) * 31;
        c0 c0Var = this.f12430l0;
        int hashCode9 = (hashCode8 + (c0Var == null ? 0 : c0Var.hashCode())) * 31;
        C1863j c1863j = this.m0;
        return hashCode9 + (c1863j != null ? c1863j.hashCode() : 0);
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public final void onCancel(Object obj) {
        EventChannel.EventSink eventSink;
        O o6 = this.f12431n0;
        if (o6 != null && (eventSink = o6.f12461e) != null) {
            eventSink.endOfStream();
        }
        O o7 = this.f12431n0;
        if (o7 != null) {
            o7.f12461e = null;
        }
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public final void onListen(Object obj, EventChannel.EventSink eventSink) {
        O o6 = this.f12431n0;
        EventChannel.EventSink eventSink2 = o6 != null ? o6.f12461e : null;
        if (o6 != null) {
            o6.f12461e = eventSink;
        }
        if (eventSink2 != null || eventSink == null) {
            return;
        }
        this.f12428j0.invoke(this);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CameraXState(cameraProvider=");
        sb.append(this.f12411S);
        sb.append(", textureEntries=");
        sb.append(this.f12412T);
        sb.append(", sensors=");
        sb.append(this.f12413U);
        sb.append(", imageCaptures=");
        sb.append(this.f12414V);
        sb.append(", videoCaptures=");
        sb.append(this.f12415W);
        sb.append(", previews=");
        sb.append(this.f12416X);
        sb.append(", concurrentCamera=");
        sb.append(this.f12417Y);
        sb.append(", previewCamera=");
        sb.append(this.f12418Z);
        sb.append(", currentCaptureMode=");
        sb.append(this.f12419a0);
        sb.append(", enableAudioRecording=");
        sb.append(this.f12420b0);
        sb.append(", recordings=");
        sb.append(this.f12421c0);
        sb.append(", enableImageStream=");
        sb.append(this.f12422d0);
        sb.append(", photoSize=");
        sb.append(this.f12423e0);
        sb.append(", previewSize=");
        sb.append(this.f12424f0);
        sb.append(", aspectRatio=");
        sb.append(this.f12425g0);
        sb.append(", rational=");
        sb.append(this.f12426h0);
        sb.append(", flashMode=");
        int i5 = this.f12427i0;
        sb.append(i5 != 1 ? i5 != 2 ? i5 != 3 ? i5 != 4 ? "null" : "ALWAYS" : "AUTO" : "ON" : "NONE");
        sb.append(", onStreamReady=");
        sb.append(this.f12428j0);
        sb.append(", mirrorFrontCamera=");
        sb.append(this.f12429k0);
        sb.append(", videoRecordingQuality=");
        sb.append(this.f12430l0);
        sb.append(", videoOptions=");
        sb.append(this.m0);
        sb.append(')');
        return sb.toString();
    }
}
