package V4;

import B.n0;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Trace;
import android.util.Log;
import android.util.SparseArray;
import c5.InterfaceC0783a;
import f5.C0984g;
import f5.EnumC0983f;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import k5.C1374a;
import q2.C1567k;
import q5.AbstractC1625a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: V4.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0634h {

    /* renamed from: a, reason: collision with root package name */
    public AbstractActivityC0630d f4712a;

    /* renamed from: b, reason: collision with root package name */
    public W4.c f4713b;

    /* renamed from: c, reason: collision with root package name */
    public u f4714c;

    /* renamed from: d, reason: collision with root package name */
    public io.flutter.plugin.platform.i f4715d;

    /* renamed from: e, reason: collision with root package name */
    public C1374a f4716e;

    /* renamed from: f, reason: collision with root package name */
    public ViewTreeObserverOnPreDrawListenerC0632f f4717f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f4718g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f4719h;
    public boolean j;

    /* renamed from: k, reason: collision with root package name */
    public Integer f4721k;

    /* renamed from: l, reason: collision with root package name */
    public final C0631e f4722l = new C0631e(0, this);

    /* renamed from: i, reason: collision with root package name */
    public boolean f4720i = false;

    public C0634h(AbstractActivityC0630d abstractActivityC0630d) {
        this.f4712a = abstractActivityC0630d;
    }

    public final void a(W4.h hVar) {
        String d6 = this.f4712a.d();
        if (d6 == null || d6.isEmpty()) {
            d6 = (String) ((a5.d) C1567k.B().f12438L).f5515e.f3251c;
        }
        X4.a aVar = new X4.a(d6, this.f4712a.g());
        String h6 = this.f4712a.h();
        if (h6 == null) {
            AbstractActivityC0630d abstractActivityC0630d = this.f4712a;
            abstractActivityC0630d.getClass();
            h6 = d(abstractActivityC0630d.getIntent());
            if (h6 == null) {
                h6 = "/";
            }
        }
        hVar.f4976b = aVar;
        hVar.f4977c = h6;
        hVar.f4978d = (List) this.f4712a.getIntent().getSerializableExtra("dart_entrypoint_args");
    }

    public final void b() {
        if (!this.f4712a.k()) {
            AbstractActivityC0630d abstractActivityC0630d = this.f4712a;
            abstractActivityC0630d.getClass();
            Log.w("FlutterActivity", "FlutterActivity " + abstractActivityC0630d + " connection to the engine " + abstractActivityC0630d.f4704L.f4713b + " evicted by another attaching activity");
            C0634h c0634h = abstractActivityC0630d.f4704L;
            if (c0634h != null) {
                c0634h.e();
                abstractActivityC0630d.f4704L.f();
                return;
            }
            return;
        }
        throw new AssertionError("The internal FlutterEngine created by " + this.f4712a + " has been attached to by another activity. To persist a FlutterEngine beyond the ownership of this activity, explicitly create a FlutterEngine");
    }

    public final void c() {
        if (this.f4712a != null) {
        } else {
            throw new IllegalStateException("Cannot execute method on a destroyed FlutterActivityAndFragmentDelegate.");
        }
    }

    public final String d(Intent intent) {
        boolean z3;
        Uri data;
        AbstractActivityC0630d abstractActivityC0630d = this.f4712a;
        abstractActivityC0630d.getClass();
        try {
            Bundle i6 = abstractActivityC0630d.i();
            int i7 = AbstractC0636j.f4723a;
            if (i6 != null && i6.containsKey("flutter_deeplinking_enabled")) {
                z3 = i6.getBoolean("flutter_deeplinking_enabled");
            } else {
                z3 = true;
            }
        } catch (PackageManager.NameNotFoundException unused) {
            z3 = false;
        }
        if (z3 && (data = intent.getData()) != null) {
            return data.toString();
        }
        return null;
    }

    public final void e() {
        c();
        if (this.f4717f != null) {
            this.f4714c.getViewTreeObserver().removeOnPreDrawListener(this.f4717f);
            this.f4717f = null;
        }
        u uVar = this.f4714c;
        if (uVar != null) {
            uVar.a();
            u uVar2 = this.f4714c;
            uVar2.f4755c0.remove(this.f4722l);
        }
    }

    public final void f() {
        if (!this.j) {
            return;
        }
        c();
        this.f4712a.getClass();
        this.f4712a.getClass();
        AbstractActivityC0630d abstractActivityC0630d = this.f4712a;
        abstractActivityC0630d.getClass();
        if (abstractActivityC0630d.isChangingConfigurations()) {
            n0 n0Var = this.f4713b.f4930d;
            if (n0Var.g()) {
                AbstractC1625a.b("FlutterEngineConnectionRegistry#detachFromActivityForConfigChanges");
                try {
                    n0Var.f272a = true;
                    Iterator it = ((HashMap) n0Var.f277f).values().iterator();
                    while (it.hasNext()) {
                        ((d5.a) it.next()).onDetachedFromActivityForConfigChanges();
                    }
                    n0Var.d();
                    Trace.endSection();
                } finally {
                }
            } else {
                Log.e("FlutterEngineCxnRegstry", "Attempted to detach plugins from an Activity when no Activity was attached.");
            }
        } else {
            this.f4713b.f4930d.c();
        }
        io.flutter.plugin.platform.i iVar = this.f4715d;
        if (iVar != null) {
            iVar.f7920b.f4559M = null;
            this.f4715d = null;
        }
        C1374a c1374a = this.f4716e;
        if (c1374a != null) {
            c1374a.f11427c.f3867L = null;
            c1374a.f11425a = null;
            this.f4716e = null;
        }
        this.f4712a.getClass();
        W4.c cVar = this.f4713b;
        if (cVar != null) {
            C0984g c0984g = cVar.f4933g;
            c0984g.b(EnumC0983f.DETACHED, c0984g.f7541a);
        }
        if (this.f4712a.k()) {
            W4.c cVar2 = this.f4713b;
            FlutterJNI flutterJNI = cVar2.f4927a;
            Iterator it2 = cVar2.f4947v.iterator();
            while (it2.hasNext()) {
                ((W4.b) it2.next()).a();
            }
            n0 n0Var2 = cVar2.f4930d;
            n0Var2.e();
            HashMap hashMap = (HashMap) n0Var2.f273b;
            Iterator it3 = new HashSet(hashMap.keySet()).iterator();
            while (it3.hasNext()) {
                Class cls = (Class) it3.next();
                InterfaceC0783a interfaceC0783a = (InterfaceC0783a) hashMap.get(cls);
                if (interfaceC0783a != null) {
                    AbstractC1625a.b("FlutterEngineConnectionRegistry#remove ".concat(cls.getSimpleName()));
                    try {
                        if (interfaceC0783a instanceof d5.a) {
                            if (n0Var2.g()) {
                                ((d5.a) interfaceC0783a).onDetachedFromActivity();
                            }
                            ((HashMap) n0Var2.f277f).remove(cls);
                        }
                        interfaceC0783a.onDetachedFromEngine((FlutterPlugin$FlutterPluginBinding) n0Var2.f276e);
                        hashMap.remove(cls);
                        Trace.endSection();
                    } finally {
                    }
                }
            }
            hashMap.clear();
            io.flutter.plugin.platform.u uVar = cVar2.f4944s;
            SparseArray sparseArray = uVar.f7974e0;
            while (sparseArray.size() > 0) {
                uVar.f7984p0.G(sparseArray.keyAt(0));
            }
            io.flutter.plugin.platform.t tVar = cVar2.f4945t;
            SparseArray sparseArray2 = tVar.f7954b0;
            while (sparseArray2.size() > 0) {
                tVar.f7961j0.G(sparseArray2.keyAt(0));
            }
            cVar2.f4929c.f5179H.setPlatformMessageHandler(null);
            flutterJNI.removeEngineLifecycleListener(cVar2.f4949x);
            flutterJNI.setDeferredComponentManager(null);
            flutterJNI.detachFromNativeAndReleaseResources();
            C1567k.B().getClass();
            W4.c.f4926z.remove(Long.valueOf(cVar2.f4948w));
            if (this.f4712a.f() != null) {
                if (W4.j.f4983c == null) {
                    W4.j.f4983c = new W4.j(1);
                }
                W4.j jVar = W4.j.f4983c;
                jVar.f4984a.remove(this.f4712a.f());
            }
            this.f4713b = null;
        }
        this.j = false;
    }
}
