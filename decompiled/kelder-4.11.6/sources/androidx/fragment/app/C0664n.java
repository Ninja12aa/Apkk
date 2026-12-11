package androidx.fragment.app;

import U2.C0184d;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import e.C1276a;
import h0.C1434e;
import java.util.ArrayList;
import java.util.Iterator;
import s0.C1727b;

/* renamed from: androidx.fragment.app.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0664n extends E0 {

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f6016c;

    /* renamed from: d, reason: collision with root package name */
    public final F0 f6017d;

    /* renamed from: e, reason: collision with root package name */
    public final F0 f6018e;

    /* renamed from: f, reason: collision with root package name */
    public final A0 f6019f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f6020g;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f6021h;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f6022i;
    public final C1434e j;

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList f6023k;

    /* renamed from: l, reason: collision with root package name */
    public final ArrayList f6024l;

    /* renamed from: m, reason: collision with root package name */
    public final C1434e f6025m;

    /* renamed from: n, reason: collision with root package name */
    public final C1434e f6026n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f6027o;

    /* renamed from: p, reason: collision with root package name */
    public final C1727b f6028p = new C1727b();

    public C0664n(ArrayList arrayList, F0 f02, F0 f03, A0 a02, Object obj, ArrayList arrayList2, ArrayList arrayList3, C1434e c1434e, ArrayList arrayList4, ArrayList arrayList5, C1434e c1434e2, C1434e c1434e3, boolean z2) {
        this.f6016c = arrayList;
        this.f6017d = f02;
        this.f6018e = f03;
        this.f6019f = a02;
        this.f6020g = obj;
        this.f6021h = arrayList2;
        this.f6022i = arrayList3;
        this.j = c1434e;
        this.f6023k = arrayList4;
        this.f6024l = arrayList5;
        this.f6025m = c1434e2;
        this.f6026n = c1434e3;
        this.f6027o = z2;
    }

    public static void f(View view, ArrayList arrayList) {
        if (!(view instanceof ViewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int i5 = w0.K.f12295a;
        if (viewGroup.isTransitionGroup()) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = viewGroup.getChildAt(i6);
            if (childAt.getVisibility() == 0) {
                f(childAt, arrayList);
            }
        }
    }

    @Override // androidx.fragment.app.E0
    public final boolean a() {
        this.f6019f.i();
        return false;
    }

    @Override // androidx.fragment.app.E0
    public final void b(ViewGroup container) {
        kotlin.jvm.internal.l.f(container, "container");
        C1727b c1727b = this.f6028p;
        synchronized (c1727b) {
            try {
                if (c1727b.f11708a) {
                    return;
                }
                c1727b.f11708a = true;
                c1727b.f11710c = true;
                C0184d c0184d = c1727b.f11709b;
                if (c0184d != null) {
                    try {
                        ((e1.s) c0184d.f3142T).g();
                    } catch (Throwable th) {
                        synchronized (c1727b) {
                            c1727b.f11710c = false;
                            c1727b.notifyAll();
                            throw th;
                        }
                    }
                }
                synchronized (c1727b) {
                    c1727b.f11710c = false;
                    c1727b.notifyAll();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0285 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0271 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0229  */
    /* JADX WARN: Type inference failed for: r14v4, types: [h0.j] */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    @Override // androidx.fragment.app.E0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(android.view.ViewGroup r35) {
        /*
            Method dump skipped, instructions count: 1142
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.C0664n.c(android.view.ViewGroup):void");
    }

    @Override // androidx.fragment.app.E0
    public final void d(C1276a c1276a, ViewGroup container) {
        kotlin.jvm.internal.l.f(container, "container");
    }

    @Override // androidx.fragment.app.E0
    public final void e(ViewGroup container) {
        boolean z2;
        Object obj;
        kotlin.jvm.internal.l.f(container, "container");
        boolean isLaidOut = container.isLaidOut();
        ArrayList arrayList = this.f6016c;
        if (!isLaidOut) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                F0 f02 = ((C0665o) it.next()).f5995a;
                if (j0.J(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Container " + container + " has not been laid out. Skipping onStart for operation " + f02);
                }
            }
            return;
        }
        ArrayList arrayList2 = this.f6016c;
        if (!arrayList2.isEmpty()) {
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                if (!((C0665o) it2.next()).f5995a.f5853c.mTransitioning) {
                    z2 = false;
                    break;
                }
            }
        }
        z2 = true;
        if (z2 && (obj = this.f6020g) != null) {
            a();
            Log.i("FragmentManager", "Ignoring shared elements transition " + obj + " between " + this.f6017d + " and " + this.f6018e + " as neither fragment has set a Transition. In order to run a SharedElementTransition, you must also set either an enter or exit transition on a fragment involved in the transaction. The sharedElementTransition will run after the back gesture has been committed.");
        }
        a();
    }
}
