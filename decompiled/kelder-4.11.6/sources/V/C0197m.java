package V;

import B.B0;
import D.C0075d;
import D.C0079f;
import D.InterfaceC0072b0;
import android.util.Size;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.TreeMap;

/* renamed from: V.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0197m {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f3383a = new LinkedHashMap();

    /* renamed from: b, reason: collision with root package name */
    public final TreeMap f3384b = new TreeMap(new F.f(false));

    /* renamed from: c, reason: collision with root package name */
    public final X.a f3385c;

    /* renamed from: d, reason: collision with root package name */
    public final X.a f3386d;

    public C0197m(B0 b02) {
        C0192h c0192h = C0192h.f3344d;
        Iterator it = new ArrayList(C0192h.f3351l).iterator();
        while (true) {
            X.a aVar = null;
            if (!it.hasNext()) {
                break;
            }
            C0192h c0192h2 = (C0192h) it.next();
            v0.e.g(c0192h2 instanceof C0192h, "Currently only support ConstantQuality");
            InterfaceC0072b0 p6 = b02.p(c0192h2.f3352a);
            if (p6 != null) {
                B5.a.b("CapabilitiesByQuality", "profiles = " + p6);
                if (!p6.c().isEmpty()) {
                    int d4 = p6.d();
                    int a3 = p6.a();
                    List b2 = p6.b();
                    List c6 = p6.c();
                    v0.e.b(!c6.isEmpty(), "Should contain at least one VideoProfile.");
                    aVar = new X.a(d4, a3, Collections.unmodifiableList(new ArrayList(b2)), Collections.unmodifiableList(new ArrayList(c6)), b2.isEmpty() ? null : (C0075d) b2.get(0), (C0079f) c6.get(0));
                }
                if (aVar == null) {
                    B5.a.h("CapabilitiesByQuality", "EncoderProfiles of quality " + c0192h2 + " has no video validated profiles.");
                } else {
                    C0079f c0079f = aVar.f3641f;
                    this.f3384b.put(new Size(c0079f.f1094e, c0079f.f1095f), c0192h2);
                    this.f3383a.put(c0192h2, aVar);
                }
            }
        }
        if (this.f3383a.isEmpty()) {
            B5.a.c("CapabilitiesByQuality", "No supported EncoderProfiles");
            this.f3386d = null;
            this.f3385c = null;
        } else {
            ArrayDeque arrayDeque = new ArrayDeque(this.f3383a.values());
            this.f3385c = (X.a) arrayDeque.peekFirst();
            this.f3386d = (X.a) arrayDeque.peekLast();
        }
    }

    public final X.a a(C0192h c0192h) {
        v0.e.b(C0192h.f3350k.contains(c0192h), "Unknown quality: " + c0192h);
        return c0192h == C0192h.f3349i ? this.f3385c : c0192h == C0192h.f3348h ? this.f3386d : (X.a) this.f3383a.get(c0192h);
    }
}
