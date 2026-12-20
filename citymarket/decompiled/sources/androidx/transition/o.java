package androidx.transition;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class o {

    /* renamed from: a, reason: collision with root package name */
    private static m f4748a = new b();

    /* renamed from: b, reason: collision with root package name */
    private static ThreadLocal f4749b = new ThreadLocal();

    /* renamed from: c, reason: collision with root package name */
    static ArrayList f4750c = new ArrayList();

    private static class a implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

        /* renamed from: a, reason: collision with root package name */
        m f4751a;

        /* renamed from: b, reason: collision with root package name */
        ViewGroup f4752b;

        /* renamed from: androidx.transition.o$a$a, reason: collision with other inner class name */
        class C0080a extends n {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ androidx.collection.a f4753a;

            C0080a(androidx.collection.a aVar) {
                this.f4753a = aVar;
            }

            @Override // androidx.transition.m.g
            public void onTransitionEnd(m mVar) {
                ((ArrayList) this.f4753a.get(a.this.f4752b)).remove(mVar);
                mVar.removeListener(this);
            }
        }

        a(m mVar, ViewGroup viewGroup) {
            this.f4751a = mVar;
            this.f4752b = viewGroup;
        }

        private void a() {
            this.f4752b.getViewTreeObserver().removeOnPreDrawListener(this);
            this.f4752b.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            a();
            if (!o.f4750c.remove(this.f4752b)) {
                return true;
            }
            androidx.collection.a b10 = o.b();
            ArrayList arrayList = (ArrayList) b10.get(this.f4752b);
            ArrayList arrayList2 = null;
            if (arrayList == null) {
                arrayList = new ArrayList();
                b10.put(this.f4752b, arrayList);
            } else if (arrayList.size() > 0) {
                arrayList2 = new ArrayList(arrayList);
            }
            arrayList.add(this.f4751a);
            this.f4751a.addListener(new C0080a(b10));
            this.f4751a.captureValues(this.f4752b, false);
            if (arrayList2 != null) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((m) it.next()).resume(this.f4752b);
                }
            }
            this.f4751a.playTransition(this.f4752b);
            return true;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            a();
            o.f4750c.remove(this.f4752b);
            ArrayList arrayList = (ArrayList) o.b().get(this.f4752b);
            if (arrayList != null && arrayList.size() > 0) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((m) it.next()).resume(this.f4752b);
                }
            }
            this.f4751a.clearValues(true);
        }
    }

    public static void a(ViewGroup viewGroup, m mVar) {
        if (f4750c.contains(viewGroup) || !androidx.core.view.k0.W(viewGroup)) {
            return;
        }
        f4750c.add(viewGroup);
        if (mVar == null) {
            mVar = f4748a;
        }
        m mo0clone = mVar.mo0clone();
        d(viewGroup, mo0clone);
        l.b(viewGroup, null);
        c(viewGroup, mo0clone);
    }

    static androidx.collection.a b() {
        androidx.collection.a aVar;
        WeakReference weakReference = (WeakReference) f4749b.get();
        if (weakReference != null && (aVar = (androidx.collection.a) weakReference.get()) != null) {
            return aVar;
        }
        androidx.collection.a aVar2 = new androidx.collection.a();
        f4749b.set(new WeakReference(aVar2));
        return aVar2;
    }

    private static void c(ViewGroup viewGroup, m mVar) {
        if (mVar == null || viewGroup == null) {
            return;
        }
        a aVar = new a(mVar, viewGroup);
        viewGroup.addOnAttachStateChangeListener(aVar);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
    }

    private static void d(ViewGroup viewGroup, m mVar) {
        ArrayList arrayList = (ArrayList) b().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((m) it.next()).pause(viewGroup);
            }
        }
        if (mVar != null) {
            mVar.captureValues(viewGroup, true);
        }
        l.a(viewGroup);
    }
}
