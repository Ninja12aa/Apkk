package X0;

import F4.p;
import X2.AbstractC0316r4;
import X2.B2;
import android.adservices.measurement.MeasurementManager;
import android.net.Uri;
import android.view.InputEvent;
import c5.C0754h;
import h5.r;
import kotlin.jvm.internal.l;
import s0.C1728c;

/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public final MeasurementManager f3647a;

    public e(MeasurementManager mMeasurementManager) {
        l.f(mMeasurementManager, "mMeasurementManager");
        this.f3647a = mMeasurementManager;
    }

    public static Object b(e eVar, a aVar, I4.f fVar) {
        new C0754h(1, B2.b(fVar)).r();
        MeasurementManager measurementManager = eVar.f3647a;
        throw null;
    }

    public static Object d(e eVar, I4.f fVar) {
        C0754h c0754h = new C0754h(1, B2.b(fVar));
        c0754h.r();
        eVar.f3647a.getMeasurementApiStatus(new c(), new C1728c(c0754h));
        Object q2 = c0754h.q();
        J4.a aVar = J4.a.f2168S;
        return q2;
    }

    public static Object g(e eVar, f fVar, I4.f fVar2) {
        d dVar = new d(eVar, null);
        r rVar = new r(fVar2, fVar2.getContext());
        Object a3 = AbstractC0316r4.a(rVar, rVar, dVar);
        return a3 == J4.a.f2168S ? a3 : p.f1660a;
    }

    public static Object h(e eVar, Uri uri, InputEvent inputEvent, I4.f fVar) {
        C0754h c0754h = new C0754h(1, B2.b(fVar));
        c0754h.r();
        eVar.f3647a.registerSource(uri, inputEvent, new c(), new C1728c(c0754h));
        Object q2 = c0754h.q();
        return q2 == J4.a.f2168S ? q2 : p.f1660a;
    }

    public static Object j(e eVar, Uri uri, I4.f fVar) {
        C0754h c0754h = new C0754h(1, B2.b(fVar));
        c0754h.r();
        eVar.f3647a.registerTrigger(uri, new c(), new C1728c(c0754h));
        Object q2 = c0754h.q();
        return q2 == J4.a.f2168S ? q2 : p.f1660a;
    }

    public static Object l(e eVar, g gVar, I4.f fVar) {
        new C0754h(1, B2.b(fVar)).r();
        MeasurementManager measurementManager = eVar.f3647a;
        throw null;
    }

    public static Object n(e eVar, h hVar, I4.f fVar) {
        new C0754h(1, B2.b(fVar)).r();
        MeasurementManager measurementManager = eVar.f3647a;
        throw null;
    }

    public Object a(a aVar, I4.f fVar) {
        return b(this, aVar, fVar);
    }

    public Object c(I4.f fVar) {
        return d(this, fVar);
    }

    public Object e(f fVar, I4.f fVar2) {
        return g(this, fVar, fVar2);
    }

    public Object f(Uri uri, InputEvent inputEvent, I4.f fVar) {
        return h(this, uri, inputEvent, fVar);
    }

    public Object i(Uri uri, I4.f fVar) {
        return j(this, uri, fVar);
    }

    public Object k(g gVar, I4.f fVar) {
        return l(this, gVar, fVar);
    }

    public Object m(h hVar, I4.f fVar) {
        return n(this, hVar, fVar);
    }
}
