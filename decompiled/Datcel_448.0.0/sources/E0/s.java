package E0;

import O6.C0203d;
import android.content.Context;
import android.os.Trace;
import android.util.Log;
import android.view.Surface;
import androidx.lifecycle.C0410v;
import io.flutter.embedding.engine.plugins.lifecycle.HiddenLifecycleReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import l0.AbstractActivityC0918A;
import q.f1;
import v7.AbstractC1397a;

/* loaded from: classes.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public boolean f1985a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f1986b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f1987c;

    /* renamed from: d, reason: collision with root package name */
    public Object f1988d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f1989e;

    /* renamed from: f, reason: collision with root package name */
    public Object f1990f;

    /* renamed from: g, reason: collision with root package name */
    public Object f1991g;

    public s(Context context, P6.b bVar, T6.e eVar) {
        this.f1986b = new HashMap();
        this.f1989e = new HashMap();
        this.f1985a = false;
        new HashMap();
        new HashMap();
        new HashMap();
        this.f1987c = bVar;
        io.flutter.plugin.platform.m mVar = bVar.f5334r.f12830a;
        L5.c cVar = new L5.c(eVar);
        this.f1988d = new V6.a(context, bVar, bVar.f5321c, bVar.f5320b, mVar, cVar);
    }

    public void a(V6.b bVar) {
        AbstractC1397a.b("FlutterEngineConnectionRegistry#add ".concat(bVar.getClass().getSimpleName()));
        try {
            Class<?> cls = bVar.getClass();
            HashMap hashMap = (HashMap) this.f1986b;
            if (hashMap.containsKey(cls)) {
                Log.w("FlutterEngineCxnRegstry", "Attempted to register plugin (" + bVar + ") but it was already registered with this FlutterEngine (" + ((P6.b) this.f1987c) + ").");
                Trace.endSection();
                return;
            }
            bVar.toString();
            hashMap.put(bVar.getClass(), bVar);
            bVar.onAttachedToEngine((V6.a) this.f1988d);
            if (bVar instanceof W6.a) {
                W6.a aVar = (W6.a) bVar;
                ((HashMap) this.f1989e).put(bVar.getClass(), aVar);
                if (f()) {
                    aVar.onAttachedToActivity((f1) this.f1991g);
                }
            }
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public void b(AbstractActivityC0918A abstractActivityC0918A, C0410v c0410v) {
        f1 f1Var = new f1();
        f1Var.f15290c = new HashSet();
        f1Var.f15291d = new HashSet();
        f1Var.f15292e = new HashSet();
        f1Var.f15293f = new HashSet();
        new HashSet();
        f1Var.f15294t = new HashSet();
        f1Var.f15288a = abstractActivityC0918A;
        f1Var.f15289b = new HiddenLifecycleReference(c0410v);
        this.f1991g = f1Var;
        boolean booleanExtra = abstractActivityC0918A.getIntent() != null ? abstractActivityC0918A.getIntent().getBooleanExtra("enable-software-rendering", false) : false;
        P6.b bVar = (P6.b) this.f1987c;
        bVar.f5334r.f12828I = booleanExtra;
        b5.m mVar = bVar.f5336t;
        io.flutter.plugin.platform.p pVar = (io.flutter.plugin.platform.p) mVar.f9451b;
        if (pVar.f12832c != null) {
            throw new AssertionError("A PlatformViewsController can only be attached to a single output target.\nattach was called while the PlatformViewsController was already attached.");
        }
        pVar.f12832c = abstractActivityC0918A;
        pVar.f12835f = bVar.f5320b;
        Q6.b bVar2 = bVar.f5321c;
        pVar.f12837u = new R2.C(bVar2, 17);
        io.flutter.plugin.platform.o oVar = (io.flutter.plugin.platform.o) mVar.f9452c;
        if (oVar.f12808c != null) {
            throw new AssertionError("A PlatformViewsController can only be attached to a single output target.\nattach was called while the PlatformViewsController was already attached.");
        }
        oVar.f12808c = abstractActivityC0918A;
        R2.C c3 = new R2.C(bVar2, 16);
        oVar.f12812t = c3;
        c3.f5718c = oVar.f12805C;
        pVar.f12837u.f5718c = mVar;
        for (W6.a aVar : ((HashMap) this.f1989e).values()) {
            if (this.f1985a) {
                aVar.onReattachedToActivityForConfigChanges((f1) this.f1991g);
            } else {
                aVar.onAttachedToActivity((f1) this.f1991g);
            }
        }
        this.f1985a = false;
    }

    public void c() {
        if (!f()) {
            Log.e("FlutterEngineCxnRegstry", "Attempted to detach plugins from an Activity when no Activity was attached.");
            return;
        }
        AbstractC1397a.b("FlutterEngineConnectionRegistry#detachFromActivity");
        try {
            Iterator it = ((HashMap) this.f1989e).values().iterator();
            while (it.hasNext()) {
                ((W6.a) it.next()).onDetachedFromActivity();
            }
            d();
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public void d() {
        P6.b bVar = (P6.b) this.f1987c;
        io.flutter.plugin.platform.p pVar = bVar.f5334r;
        R2.C c3 = pVar.f12837u;
        if (c3 != null) {
            c3.f5718c = null;
        }
        pVar.c();
        pVar.f12837u = null;
        pVar.f12832c = null;
        pVar.f12835f = null;
        io.flutter.plugin.platform.o oVar = bVar.f5335s;
        R2.C c9 = oVar.f12812t;
        if (c9 != null) {
            c9.f5718c = null;
        }
        Surface surface = oVar.f12803A;
        if (surface != null) {
            surface.release();
            oVar.f12803A = null;
            oVar.f12804B = null;
        }
        oVar.f12812t = null;
        oVar.f12808c = null;
        this.f1990f = null;
        this.f1991g = null;
    }

    public void e() {
        if (f()) {
            c();
        }
    }

    public boolean f() {
        return ((C0203d) this.f1990f) != null;
    }

    public s(Context context) {
        this.f1986b = context;
        this.f1987c = C0037b.f1896c;
        this.f1989e = B.f1854a;
        this.f1990f = B.f1855b;
    }
}
