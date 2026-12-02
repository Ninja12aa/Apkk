package androidx.transition;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.k0;
import androidx.transition.Transition;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class d extends k0 {

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a extends Transition.e {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Rect f4619a;

        a(Rect rect) {
            this.f4619a = rect;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class c extends k {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f4624a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList f4625b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f4626c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ ArrayList f4627d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ Object f4628e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ ArrayList f4629f;

        c(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.f4624a = obj;
            this.f4625b = arrayList;
            this.f4626c = obj2;
            this.f4627d = arrayList2;
            this.f4628e = obj3;
            this.f4629f = arrayList3;
        }

        @Override // androidx.transition.k, androidx.transition.Transition.TransitionListener
        public void a(Transition transition) {
            Object obj = this.f4624a;
            if (obj != null) {
                d.this.w(obj, this.f4625b, null);
            }
            Object obj2 = this.f4626c;
            if (obj2 != null) {
                d.this.w(obj2, this.f4627d, null);
            }
            Object obj3 = this.f4628e;
            if (obj3 != null) {
                d.this.w(obj3, this.f4629f, null);
            }
        }

        @Override // androidx.transition.Transition.TransitionListener
        public void c(Transition transition) {
            transition.O(this);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: androidx.transition.d$d, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0059d extends Transition.e {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Rect f4631a;

        C0059d(Rect rect) {
            this.f4631a = rect;
        }
    }

    private static boolean v(Transition transition) {
        if (k0.i(transition.y()) && k0.i(transition.z()) && k0.i(transition.A())) {
            return false;
        }
        return true;
    }

    @Override // androidx.fragment.app.k0
    public void a(Object obj, View view) {
        if (obj != null) {
            ((Transition) obj).b(view);
        }
    }

    @Override // androidx.fragment.app.k0
    public void b(Object obj, ArrayList arrayList) {
        Transition transition = (Transition) obj;
        if (transition != null) {
            int i6 = 0;
            if (transition instanceof n) {
                n nVar = (n) transition;
                int g02 = nVar.g0();
                while (i6 < g02) {
                    b(nVar.f0(i6), arrayList);
                    i6++;
                }
                return;
            }
            if (!v(transition) && k0.i(transition.B())) {
                int size = arrayList.size();
                while (i6 < size) {
                    transition.b((View) arrayList.get(i6));
                    i6++;
                }
            }
        }
    }

    @Override // androidx.fragment.app.k0
    public void c(ViewGroup viewGroup, Object obj) {
        l.a(viewGroup, (Transition) obj);
    }

    @Override // androidx.fragment.app.k0
    public boolean e(Object obj) {
        return obj instanceof Transition;
    }

    @Override // androidx.fragment.app.k0
    public Object f(Object obj) {
        if (obj != null) {
            return ((Transition) obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.k0
    public Object j(Object obj, Object obj2, Object obj3) {
        Transition transition = (Transition) obj;
        Transition transition2 = (Transition) obj2;
        Transition transition3 = (Transition) obj3;
        if (transition != null && transition2 != null) {
            transition = new n().d0(transition).d0(transition2).l0(1);
        } else if (transition == null) {
            if (transition2 != null) {
                transition = transition2;
            } else {
                transition = null;
            }
        }
        if (transition3 != null) {
            n nVar = new n();
            if (transition != null) {
                nVar.d0(transition);
            }
            nVar.d0(transition3);
            return nVar;
        }
        return transition;
    }

    @Override // androidx.fragment.app.k0
    public Object k(Object obj, Object obj2, Object obj3) {
        n nVar = new n();
        if (obj != null) {
            nVar.d0((Transition) obj);
        }
        if (obj2 != null) {
            nVar.d0((Transition) obj2);
        }
        if (obj3 != null) {
            nVar.d0((Transition) obj3);
        }
        return nVar;
    }

    @Override // androidx.fragment.app.k0
    public void m(Object obj, View view, ArrayList arrayList) {
        ((Transition) obj).a(new b(view, arrayList));
    }

    @Override // androidx.fragment.app.k0
    public void n(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2, Object obj4, ArrayList arrayList3) {
        ((Transition) obj).a(new c(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // androidx.fragment.app.k0
    public void o(Object obj, Rect rect) {
        if (obj != null) {
            ((Transition) obj).U(new C0059d(rect));
        }
    }

    @Override // androidx.fragment.app.k0
    public void p(Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            h(view, rect);
            ((Transition) obj).U(new a(rect));
        }
    }

    @Override // androidx.fragment.app.k0
    public void s(Object obj, View view, ArrayList arrayList) {
        n nVar = (n) obj;
        List B = nVar.B();
        B.clear();
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            k0.d(B, (View) arrayList.get(i6));
        }
        B.add(view);
        arrayList.add(view);
        b(nVar, arrayList);
    }

    @Override // androidx.fragment.app.k0
    public void t(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        n nVar = (n) obj;
        if (nVar != null) {
            nVar.B().clear();
            nVar.B().addAll(arrayList2);
            w(nVar, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.k0
    public Object u(Object obj) {
        if (obj == null) {
            return null;
        }
        n nVar = new n();
        nVar.d0((Transition) obj);
        return nVar;
    }

    public void w(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        int size;
        Transition transition = (Transition) obj;
        int i6 = 0;
        if (transition instanceof n) {
            n nVar = (n) transition;
            int g02 = nVar.g0();
            while (i6 < g02) {
                w(nVar.f0(i6), arrayList, arrayList2);
                i6++;
            }
            return;
        }
        if (!v(transition)) {
            List B = transition.B();
            if (B.size() == arrayList.size() && B.containsAll(arrayList)) {
                if (arrayList2 == null) {
                    size = 0;
                } else {
                    size = arrayList2.size();
                }
                while (i6 < size) {
                    transition.b((View) arrayList2.get(i6));
                    i6++;
                }
                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                    transition.P((View) arrayList.get(size2));
                }
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class b implements Transition.TransitionListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f4621a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList f4622b;

        b(View view, ArrayList arrayList) {
            this.f4621a = view;
            this.f4622b = arrayList;
        }

        @Override // androidx.transition.Transition.TransitionListener
        public void c(Transition transition) {
            transition.O(this);
            this.f4621a.setVisibility(8);
            int size = this.f4622b.size();
            for (int i6 = 0; i6 < size; i6++) {
                ((View) this.f4622b.get(i6)).setVisibility(0);
            }
        }

        @Override // androidx.transition.Transition.TransitionListener
        public void a(Transition transition) {
        }

        @Override // androidx.transition.Transition.TransitionListener
        public void b(Transition transition) {
        }

        @Override // androidx.transition.Transition.TransitionListener
        public void d(Transition transition) {
        }

        @Override // androidx.transition.Transition.TransitionListener
        public void e(Transition transition) {
        }
    }
}
