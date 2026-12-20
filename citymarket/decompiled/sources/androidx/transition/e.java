package androidx.transition;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.m;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class e extends androidx.fragment.app.z {

    class a extends m.f {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Rect f4711a;

        a(Rect rect) {
            this.f4711a = rect;
        }

        @Override // androidx.transition.m.f
        public Rect a(m mVar) {
            return this.f4711a;
        }
    }

    class b implements m.g {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f4713a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList f4714b;

        b(View view, ArrayList arrayList) {
            this.f4713a = view;
            this.f4714b = arrayList;
        }

        @Override // androidx.transition.m.g
        public void onTransitionCancel(m mVar) {
        }

        @Override // androidx.transition.m.g
        public void onTransitionEnd(m mVar) {
            mVar.removeListener(this);
            this.f4713a.setVisibility(8);
            int size = this.f4714b.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((View) this.f4714b.get(i10)).setVisibility(0);
            }
        }

        @Override // androidx.transition.m.g
        public void onTransitionPause(m mVar) {
        }

        @Override // androidx.transition.m.g
        public void onTransitionResume(m mVar) {
        }

        @Override // androidx.transition.m.g
        public void onTransitionStart(m mVar) {
        }
    }

    class c extends n {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f4716a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList f4717b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f4718c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ ArrayList f4719d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ Object f4720e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ ArrayList f4721f;

        c(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.f4716a = obj;
            this.f4717b = arrayList;
            this.f4718c = obj2;
            this.f4719d = arrayList2;
            this.f4720e = obj3;
            this.f4721f = arrayList3;
        }

        @Override // androidx.transition.m.g
        public void onTransitionEnd(m mVar) {
            mVar.removeListener(this);
        }

        @Override // androidx.transition.n, androidx.transition.m.g
        public void onTransitionStart(m mVar) {
            Object obj = this.f4716a;
            if (obj != null) {
                e.this.q(obj, this.f4717b, null);
            }
            Object obj2 = this.f4718c;
            if (obj2 != null) {
                e.this.q(obj2, this.f4719d, null);
            }
            Object obj3 = this.f4720e;
            if (obj3 != null) {
                e.this.q(obj3, this.f4721f, null);
            }
        }
    }

    class d extends m.f {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Rect f4723a;

        d(Rect rect) {
            this.f4723a = rect;
        }

        @Override // androidx.transition.m.f
        public Rect a(m mVar) {
            Rect rect = this.f4723a;
            if (rect == null || rect.isEmpty()) {
                return null;
            }
            return this.f4723a;
        }
    }

    private static boolean C(m mVar) {
        return (androidx.fragment.app.z.l(mVar.getTargetIds()) && androidx.fragment.app.z.l(mVar.getTargetNames()) && androidx.fragment.app.z.l(mVar.getTargetTypes())) ? false : true;
    }

    @Override // androidx.fragment.app.z
    public void A(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        q qVar = (q) obj;
        if (qVar != null) {
            qVar.getTargets().clear();
            qVar.getTargets().addAll(arrayList2);
            q(qVar, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.z
    public Object B(Object obj) {
        if (obj == null) {
            return null;
        }
        q qVar = new q();
        qVar.w((m) obj);
        return qVar;
    }

    @Override // androidx.fragment.app.z
    public void a(Object obj, View view) {
        if (obj != null) {
            ((m) obj).addTarget(view);
        }
    }

    @Override // androidx.fragment.app.z
    public void b(Object obj, ArrayList arrayList) {
        m mVar = (m) obj;
        if (mVar == null) {
            return;
        }
        int i10 = 0;
        if (mVar instanceof q) {
            q qVar = (q) mVar;
            int z10 = qVar.z();
            while (i10 < z10) {
                b(qVar.y(i10), arrayList);
                i10++;
            }
            return;
        }
        if (C(mVar) || !androidx.fragment.app.z.l(mVar.getTargets())) {
            return;
        }
        int size = arrayList.size();
        while (i10 < size) {
            mVar.addTarget((View) arrayList.get(i10));
            i10++;
        }
    }

    @Override // androidx.fragment.app.z
    public void c(ViewGroup viewGroup, Object obj) {
        o.a(viewGroup, (m) obj);
    }

    @Override // androidx.fragment.app.z
    public boolean e(Object obj) {
        return obj instanceof m;
    }

    @Override // androidx.fragment.app.z
    public Object g(Object obj) {
        if (obj != null) {
            return ((m) obj).mo0clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.z
    public Object m(Object obj, Object obj2, Object obj3) {
        m mVar = (m) obj;
        m mVar2 = (m) obj2;
        m mVar3 = (m) obj3;
        if (mVar != null && mVar2 != null) {
            mVar = new q().w(mVar).w(mVar2).I(1);
        } else if (mVar == null) {
            mVar = mVar2 != null ? mVar2 : null;
        }
        if (mVar3 == null) {
            return mVar;
        }
        q qVar = new q();
        if (mVar != null) {
            qVar.w(mVar);
        }
        qVar.w(mVar3);
        return qVar;
    }

    @Override // androidx.fragment.app.z
    public Object n(Object obj, Object obj2, Object obj3) {
        q qVar = new q();
        if (obj != null) {
            qVar.w((m) obj);
        }
        if (obj2 != null) {
            qVar.w((m) obj2);
        }
        if (obj3 != null) {
            qVar.w((m) obj3);
        }
        return qVar;
    }

    @Override // androidx.fragment.app.z
    public void p(Object obj, View view) {
        if (obj != null) {
            ((m) obj).removeTarget(view);
        }
    }

    @Override // androidx.fragment.app.z
    public void q(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        m mVar = (m) obj;
        int i10 = 0;
        if (mVar instanceof q) {
            q qVar = (q) mVar;
            int z10 = qVar.z();
            while (i10 < z10) {
                q(qVar.y(i10), arrayList, arrayList2);
                i10++;
            }
            return;
        }
        if (C(mVar)) {
            return;
        }
        List<View> targets = mVar.getTargets();
        if (targets.size() == arrayList.size() && targets.containsAll(arrayList)) {
            int size = arrayList2 == null ? 0 : arrayList2.size();
            while (i10 < size) {
                mVar.addTarget((View) arrayList2.get(i10));
                i10++;
            }
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                mVar.removeTarget((View) arrayList.get(size2));
            }
        }
    }

    @Override // androidx.fragment.app.z
    public void r(Object obj, View view, ArrayList arrayList) {
        ((m) obj).addListener(new b(view, arrayList));
    }

    @Override // androidx.fragment.app.z
    public void t(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2, Object obj4, ArrayList arrayList3) {
        ((m) obj).addListener(new c(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // androidx.fragment.app.z
    public void u(Object obj, Rect rect) {
        if (obj != null) {
            ((m) obj).setEpicenterCallback(new d(rect));
        }
    }

    @Override // androidx.fragment.app.z
    public void v(Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            k(view, rect);
            ((m) obj).setEpicenterCallback(new a(rect));
        }
    }

    @Override // androidx.fragment.app.z
    public void z(Object obj, View view, ArrayList arrayList) {
        q qVar = (q) obj;
        List<View> targets = qVar.getTargets();
        targets.clear();
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            androidx.fragment.app.z.d(targets, (View) arrayList.get(i10));
        }
        targets.add(view);
        arrayList.add(view);
        b(qVar, arrayList);
    }
}
