package e;

import B0.C;
import B0.C0052o;
import B0.O;
import B0.Y;
import B0.g0;
import android.os.Build;
import android.util.Log;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.ListIterator;
import t5.C1727f;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public final Runnable f7254a;

    /* renamed from: b, reason: collision with root package name */
    public final C1727f f7255b = new C1727f();

    /* renamed from: c, reason: collision with root package name */
    public O f7256c;

    /* renamed from: d, reason: collision with root package name */
    public final OnBackInvokedCallback f7257d;

    /* renamed from: e, reason: collision with root package name */
    public OnBackInvokedDispatcher f7258e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f7259f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f7260g;

    public w(Runnable runnable) {
        OnBackInvokedCallback a6;
        this.f7254a = runnable;
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 33) {
            if (i6 >= 34) {
                a6 = s.f7246a.a(new o(this, 0), new o(this, 1), new p(this, 0), new p(this, 1));
            } else {
                a6 = q.f7241a.a(new p(this, 2));
            }
            this.f7257d = a6;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object] */
    public final void a() {
        O o6;
        O o7 = this.f7256c;
        if (o7 == null) {
            C1727f c1727f = this.f7255b;
            ListIterator listIterator = c1727f.listIterator(c1727f.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    o6 = listIterator.previous();
                    if (((O) o6).f426a) {
                        break;
                    }
                } else {
                    o6 = 0;
                    break;
                }
            }
            o7 = o6;
        }
        this.f7256c = null;
        if (o7 != null) {
            o7.a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.lang.Object] */
    public final void b() {
        O o6;
        O o7 = this.f7256c;
        if (o7 == null) {
            C1727f c1727f = this.f7255b;
            ListIterator listIterator = c1727f.listIterator(c1727f.d());
            while (true) {
                if (listIterator.hasPrevious()) {
                    o6 = listIterator.previous();
                    if (((O) o6).f426a) {
                        break;
                    }
                } else {
                    o6 = 0;
                    break;
                }
            }
            o7 = o6;
        }
        this.f7256c = null;
        if (o7 != null) {
            Y y2 = o7.f429d;
            if (Y.K(3)) {
                Log.d("FragmentManager", "handleOnBackPressed. PREDICTIVE_BACK = true fragment manager " + y2);
            }
            O o8 = y2.f463i;
            ArrayList arrayList = y2.f466m;
            y2.A(true);
            if (y2.f462h != null) {
                if (!arrayList.isEmpty()) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet(Y.F(y2.f462h));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (it.next() == null) {
                            Iterator it2 = linkedHashSet.iterator();
                            if (it2.hasNext()) {
                                throw null;
                            }
                        } else {
                            throw new ClassCastException();
                        }
                    }
                }
                Iterator it3 = y2.f462h.f488a.iterator();
                while (it3.hasNext()) {
                    C c6 = ((g0) it3.next()).f562b;
                    if (c6 != null) {
                        c6.f374f0 = false;
                    }
                }
                Iterator it4 = y2.f(new ArrayList(Collections.singletonList(y2.f462h)), 0, 1).iterator();
                while (it4.hasNext()) {
                    C0052o c0052o = (C0052o) it4.next();
                    ArrayList arrayList2 = c0052o.f606c;
                    if (Y.K(3)) {
                        Log.d("FragmentManager", "SpecialEffectsController: Completing Back ");
                    }
                    c0052o.j(arrayList2);
                    c0052o.c(arrayList2);
                }
                y2.f462h = null;
                y2.f0();
                if (Y.K(3)) {
                    Log.d("FragmentManager", "Op is being set to null");
                    Log.d("FragmentManager", "OnBackPressedCallback enabled=" + o8.f426a + " for  FragmentManager " + y2);
                    return;
                }
                return;
            }
            if (o8.f426a) {
                if (Y.K(3)) {
                    Log.d("FragmentManager", "Calling popBackStackImmediate via onBackPressed callback");
                }
                y2.R();
                return;
            } else {
                if (Y.K(3)) {
                    Log.d("FragmentManager", "Calling onBackPressed via onBackPressed callback");
                }
                y2.f461g.b();
                return;
            }
        }
        this.f7254a.run();
    }

    public final void c(boolean z3) {
        OnBackInvokedCallback onBackInvokedCallback;
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.f7258e;
        if (onBackInvokedDispatcher != null && (onBackInvokedCallback = this.f7257d) != null) {
            q qVar = q.f7241a;
            if (z3 && !this.f7259f) {
                qVar.b(onBackInvokedDispatcher, 0, onBackInvokedCallback);
                this.f7259f = true;
            } else if (!z3 && this.f7259f) {
                qVar.c(onBackInvokedDispatcher, onBackInvokedCallback);
                this.f7259f = false;
            }
        }
    }

    public final void d() {
        boolean z3 = this.f7260g;
        boolean z4 = false;
        C1727f c1727f = this.f7255b;
        if (c1727f == null || !c1727f.isEmpty()) {
            Iterator it = c1727f.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((O) it.next()).f426a) {
                    z4 = true;
                    break;
                }
            }
        }
        this.f7260g = z4;
        if (z4 != z3 && Build.VERSION.SDK_INT >= 33) {
            c(z4);
        }
    }
}
