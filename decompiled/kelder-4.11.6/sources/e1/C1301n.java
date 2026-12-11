package e1;

import U2.C0184d;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.A0;
import androidx.fragment.app.RunnableC0662l;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import mx.kelder.R;
import s0.C1727b;
import w0.I;

/* renamed from: e1.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1301n extends A0 {
    @Override // androidx.fragment.app.A0
    public final void a(Object obj, View view) {
        ((s) obj).e(view);
    }

    @Override // androidx.fragment.app.A0
    public final void b(Object obj, ArrayList arrayList) {
        s sVar = (s) obj;
        if (sVar == null) {
            return;
        }
        int i5 = 0;
        if (sVar instanceof x) {
            x xVar = (x) sVar;
            int size = xVar.f8609n0.size();
            while (i5 < size) {
                b((i5 < 0 || i5 >= xVar.f8609n0.size()) ? null : (s) xVar.f8609n0.get(i5), arrayList);
                i5++;
            }
            return;
        }
        if (A0.h(sVar.f8586U) && A0.h(sVar.f8587V)) {
            int size2 = arrayList.size();
            while (i5 < size2) {
                sVar.e((View) arrayList.get(i5));
                i5++;
            }
        }
    }

    @Override // androidx.fragment.app.A0
    public final void c(ViewGroup viewGroup, Object obj) {
        s sVar = (s) obj;
        ArrayList arrayList = w.f8608c;
        if (arrayList.contains(viewGroup)) {
            return;
        }
        Field field = I.f12291a;
        if (viewGroup.isLaidOut()) {
            arrayList.add(viewGroup);
            if (sVar == null) {
                sVar = w.f8606a;
            }
            s clone = sVar.clone();
            ArrayList arrayList2 = (ArrayList) w.a().get(viewGroup);
            if (arrayList2 != null && arrayList2.size() > 0) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((s) it.next()).y(viewGroup);
                }
            }
            if (clone != null) {
                clone.l(viewGroup, true);
            }
            if (viewGroup.getTag(R.id.transition_current_scene) != null) {
                throw new ClassCastException();
            }
            viewGroup.setTag(R.id.transition_current_scene, null);
            if (clone != null) {
                v vVar = new v();
                vVar.f8604S = clone;
                vVar.f8605T = viewGroup;
                viewGroup.addOnAttachStateChangeListener(vVar);
                viewGroup.getViewTreeObserver().addOnPreDrawListener(vVar);
            }
        }
    }

    @Override // androidx.fragment.app.A0
    public final boolean e(Object obj) {
        return obj instanceof s;
    }

    @Override // androidx.fragment.app.A0
    public final Object f(Object obj) {
        if (obj != null) {
            return ((s) obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.A0
    public final Object j(Object obj, Object obj2, Object obj3) {
        s sVar = (s) obj;
        s sVar2 = (s) obj2;
        s sVar3 = (s) obj3;
        if (sVar != null && sVar2 != null) {
            x xVar = new x();
            xVar.K(sVar);
            xVar.K(sVar2);
            xVar.f8610o0 = false;
            sVar = xVar;
        } else if (sVar == null) {
            sVar = sVar2 != null ? sVar2 : null;
        }
        if (sVar3 == null) {
            return sVar;
        }
        x xVar2 = new x();
        if (sVar != null) {
            xVar2.K(sVar);
        }
        xVar2.K(sVar3);
        return xVar2;
    }

    @Override // androidx.fragment.app.A0
    public final Object k(Object obj, Object obj2) {
        x xVar = new x();
        if (obj != null) {
            xVar.K((s) obj);
        }
        xVar.K((s) obj2);
        return xVar;
    }

    @Override // androidx.fragment.app.A0
    public final void l(Object obj, View view, ArrayList arrayList) {
        ((s) obj).b(new C1298k(view, arrayList));
    }

    @Override // androidx.fragment.app.A0
    public final void m(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2) {
        ((s) obj).b(new C1299l(this, obj2, arrayList, obj3, arrayList2));
    }

    @Override // androidx.fragment.app.A0
    public final void n(Object obj, Rect rect) {
        ((s) obj).D(new C1297j());
    }

    @Override // androidx.fragment.app.A0
    public final void o(Object obj, View view) {
        if (view != null) {
            A0.g(view, new Rect());
            ((s) obj).D(new C1297j());
        }
    }

    @Override // androidx.fragment.app.A0
    public final void p(Object obj, C1727b c1727b, RunnableC0662l runnableC0662l) {
        s sVar = (s) obj;
        C0184d c0184d = new C0184d(18, sVar);
        synchronized (c1727b) {
            while (c1727b.f11710c) {
                try {
                    try {
                        c1727b.wait();
                    } catch (InterruptedException unused) {
                    }
                } finally {
                }
            }
            if (c1727b.f11709b != c0184d) {
                c1727b.f11709b = c0184d;
                if (c1727b.f11708a) {
                    ((s) c0184d.f3142T).g();
                }
            }
        }
        sVar.b(new C1300m(runnableC0662l));
    }

    @Override // androidx.fragment.app.A0
    public final void q(Object obj, View view, ArrayList arrayList) {
        x xVar = (x) obj;
        ArrayList arrayList2 = xVar.f8587V;
        arrayList2.clear();
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            A0.d((View) arrayList.get(i5), arrayList2);
        }
        arrayList2.add(view);
        arrayList.add(view);
        b(xVar, arrayList);
    }

    @Override // androidx.fragment.app.A0
    public final void r(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        x xVar = (x) obj;
        if (xVar != null) {
            ArrayList arrayList3 = xVar.f8587V;
            arrayList3.clear();
            arrayList3.addAll(arrayList2);
            t(xVar, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.A0
    public final Object s(Object obj) {
        if (obj == null) {
            return null;
        }
        x xVar = new x();
        xVar.K((s) obj);
        return xVar;
    }

    public final void t(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        s sVar = (s) obj;
        int i5 = 0;
        if (sVar instanceof x) {
            x xVar = (x) sVar;
            int size = xVar.f8609n0.size();
            while (i5 < size) {
                t((i5 < 0 || i5 >= xVar.f8609n0.size()) ? null : (s) xVar.f8609n0.get(i5), arrayList, arrayList2);
                i5++;
            }
            return;
        }
        if (A0.h(sVar.f8586U)) {
            ArrayList arrayList3 = sVar.f8587V;
            if (arrayList3.size() == arrayList.size() && arrayList3.containsAll(arrayList)) {
                int size2 = arrayList2 == null ? 0 : arrayList2.size();
                while (i5 < size2) {
                    sVar.e((View) arrayList2.get(i5));
                    i5++;
                }
                for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                    sVar.A((View) arrayList.get(size3));
                }
            }
        }
    }
}
