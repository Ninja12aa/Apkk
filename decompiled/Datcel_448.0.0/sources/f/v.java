package f;

import O6.C0207h;
import O6.ComponentCallbacks2C0210k;
import android.os.Build;
import android.util.Log;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.C0410v;
import androidx.lifecycle.EnumC0403n;
import androidx.lifecycle.InterfaceC0408t;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.ListIterator;
import l0.AbstractComponentCallbacksC0965x;
import l0.C0930M;
import l0.C0939W;
import l0.C0942a;
import l0.C0954m;

/* loaded from: classes.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public final Runnable f11908a;

    /* renamed from: b, reason: collision with root package name */
    public final y7.e f11909b = new y7.e();

    /* renamed from: c, reason: collision with root package name */
    public C0207h f11910c;

    /* renamed from: d, reason: collision with root package name */
    public final OnBackInvokedCallback f11911d;

    /* renamed from: e, reason: collision with root package name */
    public OnBackInvokedDispatcher f11912e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f11913f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f11914g;

    public v(Runnable runnable) {
        this.f11908a = runnable;
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 33) {
            this.f11911d = i9 >= 34 ? new r(new o(this, 0), new o(this, 1), new p(this, 0), new p(this, 1)) : new q(new p(this, 2), 0);
        }
    }

    public final void a(InterfaceC0408t interfaceC0408t, C0207h onBackPressedCallback) {
        kotlin.jvm.internal.k.f(onBackPressedCallback, "onBackPressedCallback");
        C0410v k2 = interfaceC0408t.k();
        if (k2.f9115c == EnumC0403n.f9104a) {
            return;
        }
        onBackPressedCallback.f5088b.add(new s(this, k2, onBackPressedCallback));
        e();
        onBackPressedCallback.f5089c = new u(0, this, v.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object] */
    public final void b() {
        C0207h c0207h;
        C0207h c0207h2 = this.f11910c;
        if (c0207h2 == null) {
            y7.e eVar = this.f11909b;
            ListIterator listIterator = eVar.listIterator(eVar.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    c0207h = 0;
                    break;
                } else {
                    c0207h = listIterator.previous();
                    if (((C0207h) c0207h).f5087a) {
                        break;
                    }
                }
            }
            c0207h2 = c0207h;
        }
        this.f11910c = null;
        if (c0207h2 != null) {
            c0207h2.a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17, types: [java.lang.Object] */
    public final void c() {
        C0207h c0207h;
        C0207h c0207h2 = this.f11910c;
        if (c0207h2 == null) {
            y7.e eVar = this.f11909b;
            eVar.getClass();
            ListIterator listIterator = eVar.listIterator(eVar.f17857c);
            while (true) {
                if (!listIterator.hasPrevious()) {
                    c0207h = 0;
                    break;
                } else {
                    c0207h = listIterator.previous();
                    if (((C0207h) c0207h).f5087a) {
                        break;
                    }
                }
            }
            c0207h2 = c0207h;
        }
        this.f11910c = null;
        if (c0207h2 == null) {
            this.f11908a.run();
            return;
        }
        switch (c0207h2.f5090d) {
            case 0:
                ((ComponentCallbacks2C0210k) c0207h2.f5091e).a0();
                return;
            default:
                boolean J8 = C0930M.J(3);
                C0930M c0930m = (C0930M) c0207h2.f5091e;
                if (J8) {
                    Log.d("FragmentManager", "handleOnBackPressed. PREDICTIVE_BACK = true fragment manager " + c0930m);
                }
                c0930m.f13778i = true;
                c0930m.z(true);
                c0930m.f13778i = false;
                C0942a c0942a = c0930m.f13777h;
                C0207h c0207h3 = c0930m.f13779j;
                if (c0942a == null) {
                    if (c0207h3.f5087a) {
                        if (C0930M.J(3)) {
                            Log.d("FragmentManager", "Calling popBackStackImmediate via onBackPressed callback");
                        }
                        c0930m.R();
                        return;
                    } else {
                        if (C0930M.J(3)) {
                            Log.d("FragmentManager", "Calling onBackPressed via onBackPressed callback");
                        }
                        c0930m.f13776g.c();
                        return;
                    }
                }
                ArrayList arrayList = c0930m.f13781n;
                if (!arrayList.isEmpty()) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet(C0930M.E(c0930m.f13777h));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (it.next() != null) {
                            throw new ClassCastException();
                        }
                        Iterator it2 = linkedHashSet.iterator();
                        if (it2.hasNext()) {
                            throw null;
                        }
                    }
                }
                Iterator it3 = c0930m.f13777h.f13854a.iterator();
                while (it3.hasNext()) {
                    AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = ((C0939W) it3.next()).f13837b;
                    if (abstractComponentCallbacksC0965x != null) {
                        abstractComponentCallbacksC0965x.f14010z = false;
                    }
                }
                Iterator it4 = c0930m.f(new ArrayList(Collections.singletonList(c0930m.f13777h)), 0, 1).iterator();
                while (it4.hasNext()) {
                    C0954m c0954m = (C0954m) it4.next();
                    c0954m.getClass();
                    if (C0930M.J(3)) {
                        Log.d("FragmentManager", "SpecialEffectsController: Completing Back ");
                    }
                    ArrayList arrayList2 = c0954m.f13921c;
                    c0954m.k(arrayList2);
                    c0954m.c(arrayList2);
                }
                Iterator it5 = c0930m.f13777h.f13854a.iterator();
                while (it5.hasNext()) {
                    AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x2 = ((C0939W) it5.next()).f13837b;
                    if (abstractComponentCallbacksC0965x2 != null && abstractComponentCallbacksC0965x2.f13983T == null) {
                        c0930m.g(abstractComponentCallbacksC0965x2).k();
                    }
                }
                c0930m.f13777h = null;
                c0930m.g0();
                if (C0930M.J(3)) {
                    Log.d("FragmentManager", "Op is being set to null");
                    Log.d("FragmentManager", "OnBackPressedCallback enabled=" + c0207h3.f5087a + " for  FragmentManager " + c0930m);
                    return;
                }
                return;
        }
    }

    public final void d(boolean z8) {
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.f11912e;
        OnBackInvokedCallback onBackInvokedCallback = this.f11911d;
        if (onBackInvokedDispatcher == null || onBackInvokedCallback == null) {
            return;
        }
        if (z8 && !this.f11913f) {
            Q.a.f(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f11913f = true;
        } else {
            if (z8 || !this.f11913f) {
                return;
            }
            Q.a.g(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f11913f = false;
        }
    }

    public final void e() {
        boolean z8 = this.f11914g;
        boolean z9 = false;
        y7.e eVar = this.f11909b;
        if (eVar == null || !eVar.isEmpty()) {
            Iterator it = eVar.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((C0207h) it.next()).f5087a) {
                    z9 = true;
                    break;
                }
            }
        }
        this.f11914g = z9;
        if (z9 == z8 || Build.VERSION.SDK_INT < 33) {
            return;
        }
        d(z9);
    }
}
