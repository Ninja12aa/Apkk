package O6;

import C0.C0019l;
import android.content.Intent;
import android.net.Uri;
import android.os.Trace;
import android.util.Log;
import android.util.SparseArray;
import io.flutter.embedding.engine.FlutterJNI;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import v7.AbstractC1397a;

/* renamed from: O6.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0203d {

    /* renamed from: a, reason: collision with root package name */
    public ComponentCallbacks2C0210k f5075a;

    /* renamed from: b, reason: collision with root package name */
    public P6.b f5076b;

    /* renamed from: c, reason: collision with root package name */
    public v f5077c;

    /* renamed from: d, reason: collision with root package name */
    public H1.E f5078d;

    /* renamed from: e, reason: collision with root package name */
    public D0.k f5079e;

    /* renamed from: f, reason: collision with root package name */
    public ViewTreeObserverOnPreDrawListenerC0202c f5080f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f5081g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f5082h;

    /* renamed from: j, reason: collision with root package name */
    public boolean f5084j;

    /* renamed from: k, reason: collision with root package name */
    public Integer f5085k;
    public final C0201b l = new C0201b(this, 0);

    /* renamed from: i, reason: collision with root package name */
    public boolean f5083i = false;

    public C0203d(ComponentCallbacks2C0210k componentCallbacks2C0210k) {
        this.f5075a = componentCallbacks2C0210k;
    }

    public final void a(C0019l c0019l) {
        String string = this.f5075a.f13999f.getString("app_bundle_path");
        if (string == null || string.isEmpty()) {
            string = (String) ((T6.e) p2.b.v().f14912b).f6539d.f3946c;
        }
        Q6.a aVar = new Q6.a(string, this.f5075a.f13999f.getString("dart_entrypoint", "main"));
        String string2 = this.f5075a.f13999f.getString("initial_route");
        if (string2 == null && (string2 = d(this.f5075a.o().getIntent())) == null) {
            string2 = "/";
        }
        c0019l.f939d = aVar;
        c0019l.f940e = string2;
        c0019l.f941f = this.f5075a.f13999f.getStringArrayList("dart_entrypoint_args");
    }

    public final void b() {
        if (this.f5075a.b0()) {
            throw new AssertionError("The internal FlutterEngine created by " + this.f5075a + " has been attached to by another activity. To persist a FlutterEngine beyond the ownership of this activity, explicitly create a FlutterEngine");
        }
        ComponentCallbacks2C0210k componentCallbacks2C0210k = this.f5075a;
        componentCallbacks2C0210k.getClass();
        Log.w("FlutterFragment", "FlutterFragment " + componentCallbacks2C0210k + " connection to the engine " + componentCallbacks2C0210k.f5113l0.f5076b + " evicted by another attaching activity");
        C0203d c0203d = componentCallbacks2C0210k.f5113l0;
        if (c0203d != null) {
            c0203d.e();
            componentCallbacks2C0210k.f5113l0.f();
        }
    }

    public final void c() {
        if (this.f5075a == null) {
            throw new IllegalStateException("Cannot execute method on a destroyed FlutterActivityAndFragmentDelegate.");
        }
    }

    public final String d(Intent intent) {
        Uri data;
        if (!this.f5075a.f13999f.getBoolean("handle_deeplinking") || (data = intent.getData()) == null) {
            return null;
        }
        return data.toString();
    }

    public final void e() {
        c();
        if (this.f5080f != null) {
            this.f5077c.getViewTreeObserver().removeOnPreDrawListener(this.f5080f);
            this.f5080f = null;
        }
        v vVar = this.f5077c;
        if (vVar != null) {
            vVar.a();
            v vVar2 = this.f5077c;
            vVar2.f5168u.remove(this.l);
        }
    }

    public final void f() {
        if (this.f5084j) {
            c();
            this.f5075a.f(this.f5076b);
            if (this.f5075a.f13999f.getBoolean("should_attach_engine_to_activity")) {
                if (this.f5075a.o().isChangingConfigurations()) {
                    E0.s sVar = this.f5076b.f5322d;
                    if (sVar.f()) {
                        AbstractC1397a.b("FlutterEngineConnectionRegistry#detachFromActivityForConfigChanges");
                        try {
                            sVar.f1985a = true;
                            Iterator it = ((HashMap) sVar.f1989e).values().iterator();
                            while (it.hasNext()) {
                                ((W6.a) it.next()).onDetachedFromActivityForConfigChanges();
                            }
                            sVar.d();
                            Trace.endSection();
                        } finally {
                        }
                    } else {
                        Log.e("FlutterEngineCxnRegstry", "Attempted to detach plugins from an Activity when no Activity was attached.");
                    }
                } else {
                    this.f5076b.f5322d.c();
                }
            }
            H1.E e9 = this.f5078d;
            if (e9 != null) {
                ((R2.C) e9.f2521d).f5718c = null;
                this.f5078d = null;
            }
            D0.k kVar = this.f5079e;
            if (kVar != null) {
                ((D0.n) kVar.f1286c).f1314b = null;
                kVar.f1285b = null;
                this.f5079e = null;
            }
            this.f5075a.getClass();
            P6.b bVar = this.f5076b;
            if (bVar != null) {
                O0.k kVar2 = bVar.f5325g;
                kVar2.e(1, kVar2.f4881c);
            }
            if (this.f5075a.b0()) {
                P6.b bVar2 = this.f5076b;
                Iterator it2 = bVar2.f5337u.iterator();
                while (it2.hasNext()) {
                    ((P6.a) it2.next()).a();
                }
                E0.s sVar2 = bVar2.f5322d;
                sVar2.e();
                HashMap hashMap = (HashMap) sVar2.f1986b;
                Iterator it3 = new HashSet(hashMap.keySet()).iterator();
                while (it3.hasNext()) {
                    Class cls = (Class) it3.next();
                    V6.b bVar3 = (V6.b) hashMap.get(cls);
                    if (bVar3 != null) {
                        AbstractC1397a.b("FlutterEngineConnectionRegistry#remove ".concat(cls.getSimpleName()));
                        try {
                            if (bVar3 instanceof W6.a) {
                                if (sVar2.f()) {
                                    ((W6.a) bVar3).onDetachedFromActivity();
                                }
                                ((HashMap) sVar2.f1989e).remove(cls);
                            }
                            bVar3.onDetachedFromEngine((V6.a) sVar2.f1988d);
                            hashMap.remove(cls);
                            Trace.endSection();
                        } finally {
                        }
                    }
                }
                hashMap.clear();
                while (true) {
                    io.flutter.plugin.platform.p pVar = bVar2.f5334r;
                    SparseArray sparseArray = pVar.f12841y;
                    if (sparseArray.size() <= 0) {
                        break;
                    }
                    pVar.f12829J.q(sparseArray.keyAt(0));
                }
                while (true) {
                    io.flutter.plugin.platform.o oVar = bVar2.f5335s;
                    SparseArray sparseArray2 = oVar.f12814v;
                    if (sparseArray2.size() <= 0) {
                        break;
                    }
                    oVar.f12805C.q(sparseArray2.keyAt(0));
                }
                ((FlutterJNI) bVar2.f5321c.f5470c).setPlatformMessageHandler(null);
                C6.g gVar = bVar2.f5339w;
                FlutterJNI flutterJNI = bVar2.f5319a;
                flutterJNI.removeEngineLifecycleListener(gVar);
                flutterJNI.setDeferredComponentManager(null);
                flutterJNI.detachFromNativeAndReleaseResources();
                p2.b.v().getClass();
                P6.b.f5318y.remove(Long.valueOf(bVar2.f5338v));
                if (this.f5075a.Z() != null) {
                    if (P6.c.f5340b == null) {
                        P6.c.f5340b = new P6.c(0);
                    }
                    P6.c cVar = P6.c.f5340b;
                    cVar.f5341a.remove(this.f5075a.Z());
                }
                this.f5076b = null;
            }
            this.f5084j = false;
        }
    }
}
