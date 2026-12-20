package p382y1;

import A0.d;
import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.fragment.app.I;
import java.util.ArrayList;

/* JADX INFO: renamed from: y1.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentTransitionSupport.java */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"RestrictedApi"})
public class C3359f extends I {

    /* JADX INFO: renamed from: y1.f$a */
    /* JADX INFO: compiled from: FragmentTransitionSupport.java */
    public class a implements n.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f37716a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ArrayList f37717b;

        public a(C3359f c3359f, View view, ArrayList arrayList) {
            this.f37716a = view;
            this.f37717b = arrayList;
        }

        @Override // y1.n.d
        public final void a() {
        }

        @Override // y1.n.d
        public final void b() {
        }

        @Override // y1.n.d
        public final void c(@NonNull n nVar) {
            nVar.w(this);
            this.f37716a.setVisibility(8);
            ArrayList arrayList = this.f37717b;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((View) arrayList.get(i10)).setVisibility(0);
            }
        }

        @Override // y1.n.d
        public final void d() {
        }

        @Override // y1.n.d
        public final void e(@NonNull n nVar) {
            nVar.w(this);
            nVar.a(this);
        }
    }

    /* JADX INFO: renamed from: y1.f$b */
    /* JADX INFO: compiled from: FragmentTransitionSupport.java */
    public class b extends n.c {
        public b(C3359f c3359f, Rect rect) {
        }
    }

    @Override // androidx.fragment.app.I
    public final void a(View view, Object obj) {
        ((n) obj).c(view);
    }

    @Override // androidx.fragment.app.I
    public final void b(Object obj, ArrayList<View> arrayList) {
        n nVar = (n) obj;
        if (nVar == null) {
            return;
        }
        int i10 = 0;
        if (nVar instanceof s) {
            s sVar = (s) nVar;
            int size = sVar.f37774x.size();
            while (i10 < size) {
                b((i10 < 0 || i10 >= sVar.f37774x.size()) ? null : sVar.f37774x.get(i10), arrayList);
                i10++;
            }
            return;
        }
        if (I.h(nVar.f37741e) && I.h(nVar.f37742f)) {
            int size2 = arrayList.size();
            while (i10 < size2) {
                nVar.c(arrayList.get(i10));
                i10++;
            }
        }
    }

    @Override // androidx.fragment.app.I
    public final void c(ViewGroup viewGroup, Object obj) {
        r.a((n) obj, viewGroup);
    }

    @Override // androidx.fragment.app.I
    public final boolean e(Object obj) {
        return obj instanceof n;
    }

    @Override // androidx.fragment.app.I
    public final Object f(Object obj) {
        if (obj != null) {
            return ((n) obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.I
    public final Object j(Object obj, Object obj2, Object obj3) {
        n nVar = (n) obj;
        n nVar2 = (n) obj2;
        n nVar3 = (n) obj3;
        if (nVar != null && nVar2 != null) {
            s sVar = new s();
            sVar.I(nVar);
            sVar.I(nVar2);
            sVar.J(1);
            nVar = sVar;
        } else if (nVar == null) {
            nVar = nVar2 != null ? nVar2 : null;
        }
        if (nVar3 == null) {
            return nVar;
        }
        s sVar2 = new s();
        if (nVar != null) {
            sVar2.I(nVar);
        }
        sVar2.I(nVar3);
        return sVar2;
    }

    @Override // androidx.fragment.app.I
    public final Object k(Object obj, Object obj2) {
        s sVar = new s();
        if (obj != null) {
            sVar.I((n) obj);
        }
        sVar.I((n) obj2);
        return sVar;
    }

    @Override // androidx.fragment.app.I
    public final void l(Object obj, View view, ArrayList<View> arrayList) {
        ((n) obj).a(new a(this, view, arrayList));
    }

    @Override // androidx.fragment.app.I
    public final void m(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2) {
        ((n) obj).a(new C3360g(this, obj2, arrayList, null, null, obj3, arrayList2));
    }

    @Override // androidx.fragment.app.I
    public final void n(View view, Object obj) {
        if (view != null) {
            Rect rect = new Rect();
            I.g(view, rect);
            ((n) obj).B(new C3358e(this, rect));
        }
    }

    @Override // androidx.fragment.app.I
    public final void o(Object obj, Rect rect) {
        ((n) obj).B(new b(this, rect));
    }

    @Override // androidx.fragment.app.I
    public final void p(@NonNull Object obj, @NonNull d dVar, @NonNull Runnable runnable) {
        n nVar = (n) obj;
        C3361h c3361h = new C3361h(this, nVar);
        synchronized (dVar) {
            while (dVar.f71d) {
                try {
                    try {
                        dVar.wait();
                    } catch (InterruptedException unused) {
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (dVar.f69b != c3361h) {
                dVar.f69b = c3361h;
                if (dVar.f68a) {
                    c3361h.f37725a.cancel();
                }
            }
        }
        nVar.a(new C3362i(this, runnable));
    }

    @Override // androidx.fragment.app.I
    public final void q(Object obj, View view, ArrayList<View> arrayList) {
        s sVar = (s) obj;
        ArrayList<View> arrayList2 = sVar.f37742f;
        arrayList2.clear();
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            I.d(arrayList.get(i10), arrayList2);
        }
        arrayList2.add(view);
        arrayList.add(view);
        b(sVar, arrayList);
    }

    @Override // androidx.fragment.app.I
    public final void r(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        s sVar = (s) obj;
        if (sVar != null) {
            ArrayList<View> arrayList3 = sVar.f37742f;
            arrayList3.clear();
            arrayList3.addAll(arrayList2);
            t(sVar, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.I
    public final Object s(Object obj) {
        if (obj == null) {
            return null;
        }
        s sVar = new s();
        sVar.I((n) obj);
        return sVar;
    }

    public final void t(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        n nVar = (n) obj;
        int i10 = 0;
        if (nVar instanceof s) {
            s sVar = (s) nVar;
            int size = sVar.f37774x.size();
            while (i10 < size) {
                t((i10 < 0 || i10 >= sVar.f37774x.size()) ? null : sVar.f37774x.get(i10), arrayList, arrayList2);
                i10++;
            }
            return;
        }
        if (I.h(nVar.f37741e)) {
            ArrayList<View> arrayList3 = nVar.f37742f;
            if (arrayList3.size() == arrayList.size() && arrayList3.containsAll(arrayList)) {
                int size2 = arrayList2 == null ? 0 : arrayList2.size();
                while (i10 < size2) {
                    nVar.c(arrayList2.get(i10));
                    i10++;
                }
                for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                    nVar.x(arrayList.get(size3));
                }
            }
        }
    }
}
