package androidx.transition;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.core.view.ViewCompat;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class l {

    /* renamed from: a, reason: collision with root package name */
    private static Transition f4636a = new androidx.transition.a();

    /* renamed from: b, reason: collision with root package name */
    private static ThreadLocal f4637b = new ThreadLocal();

    /* renamed from: c, reason: collision with root package name */
    static ArrayList f4638c = new ArrayList();

    public static void a(ViewGroup viewGroup, Transition transition) {
        if (!f4638c.contains(viewGroup) && ViewCompat.U(viewGroup)) {
            f4638c.add(viewGroup);
            if (transition == null) {
                transition = f4636a;
            }
            Transition clone = transition.clone();
            d(viewGroup, clone);
            j.b(viewGroup, null);
            c(viewGroup, clone);
        }
    }

    static k.a b() {
        k.a aVar;
        WeakReference weakReference = (WeakReference) f4637b.get();
        if (weakReference != null && (aVar = (k.a) weakReference.get()) != null) {
            return aVar;
        }
        k.a aVar2 = new k.a();
        f4637b.set(new WeakReference(aVar2));
        return aVar2;
    }

    private static void c(ViewGroup viewGroup, Transition transition) {
        if (transition != null && viewGroup != null) {
            a aVar = new a(transition, viewGroup);
            viewGroup.addOnAttachStateChangeListener(aVar);
            viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
        }
    }

    private static void d(ViewGroup viewGroup, Transition transition) {
        ArrayList arrayList = (ArrayList) b().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                ((Transition) obj).M(viewGroup);
            }
        }
        if (transition != null) {
            transition.j(viewGroup, true);
        }
        j.a(viewGroup);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

        /* renamed from: b, reason: collision with root package name */
        Transition f4639b;

        /* renamed from: e, reason: collision with root package name */
        ViewGroup f4640e;

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* renamed from: androidx.transition.l$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0060a extends k {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ k.a f4641a;

            C0060a(k.a aVar) {
                this.f4641a = aVar;
            }

            @Override // androidx.transition.Transition.TransitionListener
            public void c(Transition transition) {
                ((ArrayList) this.f4641a.get(a.this.f4640e)).remove(transition);
                transition.O(this);
            }
        }

        a(Transition transition, ViewGroup viewGroup) {
            this.f4639b = transition;
            this.f4640e = viewGroup;
        }

        private void a() {
            this.f4640e.getViewTreeObserver().removeOnPreDrawListener(this);
            this.f4640e.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            a();
            if (!l.f4638c.remove(this.f4640e)) {
                return true;
            }
            k.a b7 = l.b();
            ArrayList arrayList = (ArrayList) b7.get(this.f4640e);
            ArrayList arrayList2 = null;
            if (arrayList == null) {
                arrayList = new ArrayList();
                b7.put(this.f4640e, arrayList);
            } else if (arrayList.size() > 0) {
                arrayList2 = new ArrayList(arrayList);
            }
            arrayList.add(this.f4639b);
            this.f4639b.a(new C0060a(b7));
            int i6 = 0;
            this.f4639b.j(this.f4640e, false);
            if (arrayList2 != null) {
                int size = arrayList2.size();
                while (i6 < size) {
                    Object obj = arrayList2.get(i6);
                    i6++;
                    ((Transition) obj).Q(this.f4640e);
                }
            }
            this.f4639b.N(this.f4640e);
            return true;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            a();
            l.f4638c.remove(this.f4640e);
            ArrayList arrayList = (ArrayList) l.b().get(this.f4640e);
            if (arrayList != null && arrayList.size() > 0) {
                int size = arrayList.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList.get(i6);
                    i6++;
                    ((Transition) obj).Q(this.f4640e);
                }
            }
            this.f4639b.k(true);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }
    }
}
