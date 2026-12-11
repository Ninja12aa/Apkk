package x1;

import B.InterfaceC0021i0;
import B.v0;
import D.C0078e0;
import D.C0111v0;
import D.InterfaceC0084h0;
import android.media.Image;
import android.util.Size;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import io.flutter.plugin.common.EventChannel;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class O {

    /* renamed from: a, reason: collision with root package name */
    public final Q f12457a;

    /* renamed from: b, reason: collision with root package name */
    public final int f12458b;

    /* renamed from: c, reason: collision with root package name */
    public final int f12459c;

    /* renamed from: d, reason: collision with root package name */
    public final Executor f12460d;

    /* renamed from: f, reason: collision with root package name */
    public final Double f12462f;

    /* renamed from: g, reason: collision with root package name */
    public Long f12463g;

    /* renamed from: e, reason: collision with root package name */
    public EventChannel.EventSink f12461e = null;

    /* renamed from: h, reason: collision with root package name */
    public final J3.c f12464h = new J3.c(10);

    public O(Q q2, int i5, int i6, Executor executor, Double d4) {
        this.f12457a = q2;
        this.f12458b = i5;
        this.f12459c = i6;
        this.f12460d = executor;
        this.f12462f = d4;
    }

    public static Map b(v0 v0Var) {
        return G4.v.e(new F4.h(ViewHierarchyConstants.DIMENSION_LEFT_KEY, Integer.valueOf(v0Var.c().left)), new F4.h(ViewHierarchyConstants.DIMENSION_TOP_KEY, Integer.valueOf(v0Var.c().top)), new F4.h("right", Integer.valueOf(v0Var.c().right)), new F4.h("bottom", Integer.valueOf(v0Var.c().bottom)));
    }

    public static ArrayList c(v0 v0Var) {
        Image l6 = v0Var.f115T.l();
        kotlin.jvm.internal.l.c(l6);
        Image.Plane[] planes = l6.getPlanes();
        kotlin.jvm.internal.l.e(planes, "getPlanes(...)");
        ArrayList arrayList = new ArrayList(planes.length);
        for (Image.Plane plane : planes) {
            int remaining = plane.getBuffer().remaining();
            byte[] bArr = new byte[remaining];
            plane.getBuffer().get(bArr, 0, remaining);
            arrayList.add(G4.v.e(new F4.h("bytes", bArr), new F4.h("rowStride", Integer.valueOf(plane.getRowStride())), new F4.h("pixelStride", Integer.valueOf(plane.getPixelStride()))));
        }
        return arrayList;
    }

    public final B.P a() {
        int i5 = 0;
        int i6 = this.f12457a == Q.f12469V ? 2 : 1;
        ((B1.a) this.f12464h.f2167T).b();
        B.M m6 = new B.M(0);
        m6.f122b.x(InterfaceC0084h0.f1117m, new Size(this.f12458b, this.f12459c));
        m6.f122b.x(C0078e0.f1083T, 0);
        m6.f122b.x(C0078e0.f1086W, Integer.valueOf(i6));
        C0078e0 c0078e0 = new C0078e0(C0111v0.q(m6.f122b));
        InterfaceC0084h0.u(c0078e0);
        B.P p6 = new B.P(c0078e0);
        j5.e eVar = c5.E.f6563a;
        j5.d dVar = j5.d.f10381U;
        Executor executor = dVar != null ? dVar : null;
        if (executor == null) {
            executor = new c5.D(dVar);
        }
        k2.b bVar = new k2.b(17, this);
        synchronized (p6.f126p) {
            try {
                B.T t3 = p6.f125o;
                B.J j = new B.J(i5, bVar);
                synchronized (t3.f163j0) {
                    t3.f146S = j;
                    t3.f152Y = executor;
                }
                if (p6.f127q == null) {
                    p6.o();
                }
                p6.f127q = bVar;
            } catch (Throwable th) {
                throw th;
            }
        }
        return p6;
    }

    public final LinkedHashMap d(v0 v0Var) {
        InterfaceC0021i0 interfaceC0021i0 = v0Var.f115T;
        Image l6 = interfaceC0021i0.l();
        kotlin.jvm.internal.l.c(l6);
        F4.h hVar = new F4.h(ViewHierarchyConstants.DIMENSION_HEIGHT_KEY, Integer.valueOf(l6.getHeight()));
        Image l7 = interfaceC0021i0.l();
        kotlin.jvm.internal.l.c(l7);
        F4.h hVar2 = new F4.h(ViewHierarchyConstants.DIMENSION_WIDTH_KEY, Integer.valueOf(l7.getWidth()));
        String lowerCase = this.f12457a.name().toLowerCase(Locale.ROOT);
        kotlin.jvm.internal.l.e(lowerCase, "toLowerCase(...)");
        F4.h[] hVarArr = {hVar, hVar2, new F4.h("format", lowerCase), new F4.h("rotation", "rotation" + v0Var.f290W.d() + "deg")};
        LinkedHashMap linkedHashMap = new LinkedHashMap(G4.v.c(4));
        G4.v.f(linkedHashMap, hVarArr);
        return linkedHashMap;
    }
}
