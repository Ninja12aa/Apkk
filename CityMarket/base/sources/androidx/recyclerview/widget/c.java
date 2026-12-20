package androidx.recyclerview.widget;

import E0.L;
import E0.V;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: DefaultItemAnimator.java */
/* JADX INFO: loaded from: classes.dex */
public class c extends v {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static TimeInterpolator f15766s;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList<RecyclerView.A> f15767h = new ArrayList<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList<RecyclerView.A> f15768i = new ArrayList<>();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList<e> f15769j = new ArrayList<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList<d> f15770k = new ArrayList<>();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList<ArrayList<RecyclerView.A>> f15771l = new ArrayList<>();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList<ArrayList<e>> f15772m = new ArrayList<>();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ArrayList<ArrayList<d>> f15773n = new ArrayList<>();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ArrayList<RecyclerView.A> f15774o = new ArrayList<>();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ArrayList<RecyclerView.A> f15775p = new ArrayList<>();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ArrayList<RecyclerView.A> f15776q = new ArrayList<>();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ArrayList<RecyclerView.A> f15777r = new ArrayList<>();

    /* JADX INFO: compiled from: DefaultItemAnimator.java */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ArrayList f15778a;

        public a(ArrayList arrayList) {
            this.f15778a = arrayList;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ArrayList arrayList = this.f15778a;
            Iterator it = arrayList.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                c cVar = c.this;
                if (!zHasNext) {
                    arrayList.clear();
                    cVar.f15772m.remove(arrayList);
                    return;
                }
                e eVar = (e) it.next();
                RecyclerView.A a10 = eVar.f15790a;
                cVar.getClass();
                View view = a10.f15585a;
                int i10 = eVar.f15793d - eVar.f15791b;
                int i11 = eVar.f15794e - eVar.f15792c;
                if (i10 != 0) {
                    view.animate().translationX(0.0f);
                }
                if (i11 != 0) {
                    view.animate().translationY(0.0f);
                }
                ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                cVar.f15775p.add(a10);
                viewPropertyAnimatorAnimate.setDuration(cVar.f15615e).setListener(new f(cVar, a10, i10, view, i11, viewPropertyAnimatorAnimate)).start();
            }
        }
    }

    /* JADX INFO: compiled from: DefaultItemAnimator.java */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ArrayList f15780a;

        public b(ArrayList arrayList) {
            this.f15780a = arrayList;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ArrayList arrayList = this.f15780a;
            Iterator it = arrayList.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                c cVar = c.this;
                if (!zHasNext) {
                    arrayList.clear();
                    cVar.f15773n.remove(arrayList);
                    return;
                }
                d dVar = (d) it.next();
                cVar.getClass();
                RecyclerView.A a10 = dVar.f15784a;
                View view = a10 == null ? null : a10.f15585a;
                RecyclerView.A a11 = dVar.f15785b;
                View view2 = a11 != null ? a11.f15585a : null;
                ArrayList<RecyclerView.A> arrayList2 = cVar.f15777r;
                long j10 = cVar.f15616f;
                if (view != null) {
                    ViewPropertyAnimator duration = view.animate().setDuration(j10);
                    arrayList2.add(dVar.f15784a);
                    duration.translationX(dVar.f15788e - dVar.f15786c);
                    duration.translationY(dVar.f15789f - dVar.f15787d);
                    duration.alpha(0.0f).setListener(new g(cVar, dVar, duration, view)).start();
                }
                if (view2 != null) {
                    ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
                    arrayList2.add(dVar.f15785b);
                    viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(j10).alpha(1.0f).setListener(new h(cVar, dVar, viewPropertyAnimatorAnimate, view2)).start();
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DefaultItemAnimator.java */
    public class RunnableC0199c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ArrayList f15782a;

        public RunnableC0199c(ArrayList arrayList) {
            this.f15782a = arrayList;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ArrayList arrayList = this.f15782a;
            Iterator it = arrayList.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                c cVar = c.this;
                if (!zHasNext) {
                    arrayList.clear();
                    cVar.f15771l.remove(arrayList);
                    return;
                }
                RecyclerView.A a10 = (RecyclerView.A) it.next();
                cVar.getClass();
                View view = a10.f15585a;
                ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                cVar.f15774o.add(a10);
                viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(cVar.f15613c).setListener(new androidx.recyclerview.widget.e(cVar, a10, view, viewPropertyAnimatorAnimate)).start();
            }
        }
    }

    /* JADX INFO: compiled from: DefaultItemAnimator.java */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public RecyclerView.A f15784a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public RecyclerView.A f15785b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f15786c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f15787d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f15788e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f15789f;

        private d(RecyclerView.A a10, RecyclerView.A a11) {
            this.f15784a = a10;
            this.f15785b = a11;
        }

        public d(RecyclerView.A a10, RecyclerView.A a11, int i10, int i11, int i12, int i13) {
            this(a10, a11);
            this.f15786c = i10;
            this.f15787d = i11;
            this.f15788e = i12;
            this.f15789f = i13;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("ChangeInfo{oldHolder=");
            sb2.append(this.f15784a);
            sb2.append(", newHolder=");
            sb2.append(this.f15785b);
            sb2.append(", fromX=");
            sb2.append(this.f15786c);
            sb2.append(", fromY=");
            sb2.append(this.f15787d);
            sb2.append(", toX=");
            sb2.append(this.f15788e);
            sb2.append(", toY=");
            return androidx.camera.camera2.pipe.internal.j.o(sb2, this.f15789f, '}');
        }
    }

    /* JADX INFO: compiled from: DefaultItemAnimator.java */
    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final RecyclerView.A f15790a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f15791b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f15792c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f15793d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f15794e;

        public e(RecyclerView.A a10, int i10, int i11, int i12, int i13) {
            this.f15790a = a10;
            this.f15791b = i10;
            this.f15792c = i11;
            this.f15793d = i12;
            this.f15794e = i13;
        }
    }

    public static void q(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((RecyclerView.A) arrayList.get(size)).f15585a.animate().cancel();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.j
    public final boolean g(@NonNull RecyclerView.A a10, @NonNull List<Object> list) {
        return !list.isEmpty() || f(a10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.j
    public final void i(RecyclerView.A a10) {
        View view = a10.f15585a;
        view.animate().cancel();
        ArrayList<e> arrayList = this.f15769j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (arrayList.get(size).f15790a == a10) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                h(a10);
                arrayList.remove(size);
            }
        }
        s(this.f15770k, a10);
        if (this.f15767h.remove(a10)) {
            view.setAlpha(1.0f);
            h(a10);
        }
        if (this.f15768i.remove(a10)) {
            view.setAlpha(1.0f);
            h(a10);
        }
        ArrayList<ArrayList<d>> arrayList2 = this.f15773n;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ArrayList<d> arrayList3 = arrayList2.get(size2);
            s(arrayList3, a10);
            if (arrayList3.isEmpty()) {
                arrayList2.remove(size2);
            }
        }
        ArrayList<ArrayList<e>> arrayList4 = this.f15772m;
        for (int size3 = arrayList4.size() - 1; size3 >= 0; size3--) {
            ArrayList<e> arrayList5 = arrayList4.get(size3);
            for (int size4 = arrayList5.size() - 1; size4 >= 0; size4--) {
                if (arrayList5.get(size4).f15790a == a10) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    h(a10);
                    arrayList5.remove(size4);
                    if (!arrayList5.isEmpty()) {
                        break;
                    }
                    arrayList4.remove(size3);
                    break;
                }
            }
        }
        ArrayList<ArrayList<RecyclerView.A>> arrayList6 = this.f15771l;
        for (int size5 = arrayList6.size() - 1; size5 >= 0; size5--) {
            ArrayList<RecyclerView.A> arrayList7 = arrayList6.get(size5);
            if (arrayList7.remove(a10)) {
                view.setAlpha(1.0f);
                h(a10);
                if (arrayList7.isEmpty()) {
                    arrayList6.remove(size5);
                }
            }
        }
        this.f15776q.remove(a10);
        this.f15774o.remove(a10);
        this.f15777r.remove(a10);
        this.f15775p.remove(a10);
        r();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.j
    public final void j() {
        ArrayList<e> arrayList = this.f15769j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            e eVar = arrayList.get(size);
            View view = eVar.f15790a.f15585a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            h(eVar.f15790a);
            arrayList.remove(size);
        }
        ArrayList<RecyclerView.A> arrayList2 = this.f15767h;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            h(arrayList2.get(size2));
            arrayList2.remove(size2);
        }
        ArrayList<RecyclerView.A> arrayList3 = this.f15768i;
        int size3 = arrayList3.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.A a10 = arrayList3.get(size3);
            a10.f15585a.setAlpha(1.0f);
            h(a10);
            arrayList3.remove(size3);
        }
        ArrayList<d> arrayList4 = this.f15770k;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            d dVar = arrayList4.get(size4);
            RecyclerView.A a11 = dVar.f15784a;
            if (a11 != null) {
                t(dVar, a11);
            }
            RecyclerView.A a12 = dVar.f15785b;
            if (a12 != null) {
                t(dVar, a12);
            }
        }
        arrayList4.clear();
        if (k()) {
            ArrayList<ArrayList<e>> arrayList5 = this.f15772m;
            for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
                ArrayList<e> arrayList6 = arrayList5.get(size5);
                for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                    e eVar2 = arrayList6.get(size6);
                    View view2 = eVar2.f15790a.f15585a;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    h(eVar2.f15790a);
                    arrayList6.remove(size6);
                    if (arrayList6.isEmpty()) {
                        arrayList5.remove(arrayList6);
                    }
                }
            }
            ArrayList<ArrayList<RecyclerView.A>> arrayList7 = this.f15771l;
            for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                ArrayList<RecyclerView.A> arrayList8 = arrayList7.get(size7);
                for (int size8 = arrayList8.size() - 1; size8 >= 0; size8--) {
                    RecyclerView.A a13 = arrayList8.get(size8);
                    a13.f15585a.setAlpha(1.0f);
                    h(a13);
                    arrayList8.remove(size8);
                    if (arrayList8.isEmpty()) {
                        arrayList7.remove(arrayList8);
                    }
                }
            }
            ArrayList<ArrayList<d>> arrayList9 = this.f15773n;
            for (int size9 = arrayList9.size() - 1; size9 >= 0; size9--) {
                ArrayList<d> arrayList10 = arrayList9.get(size9);
                for (int size10 = arrayList10.size() - 1; size10 >= 0; size10--) {
                    d dVar2 = arrayList10.get(size10);
                    RecyclerView.A a14 = dVar2.f15784a;
                    if (a14 != null) {
                        t(dVar2, a14);
                    }
                    RecyclerView.A a15 = dVar2.f15785b;
                    if (a15 != null) {
                        t(dVar2, a15);
                    }
                    if (arrayList10.isEmpty()) {
                        arrayList9.remove(arrayList10);
                    }
                }
            }
            q(this.f15776q);
            q(this.f15775p);
            q(this.f15774o);
            q(this.f15777r);
            ArrayList<RecyclerView.j.a> arrayList11 = this.f15612b;
            int size11 = arrayList11.size();
            for (int i10 = 0; i10 < size11; i10++) {
                arrayList11.get(i10).a();
            }
            arrayList11.clear();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.j
    public final boolean k() {
        return (this.f15768i.isEmpty() && this.f15770k.isEmpty() && this.f15769j.isEmpty() && this.f15767h.isEmpty() && this.f15775p.isEmpty() && this.f15776q.isEmpty() && this.f15774o.isEmpty() && this.f15777r.isEmpty() && this.f15772m.isEmpty() && this.f15771l.isEmpty() && this.f15773n.isEmpty()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.j
    public final void l() {
        long j10;
        ArrayList<RecyclerView.A> arrayList = this.f15767h;
        boolean zIsEmpty = arrayList.isEmpty();
        ArrayList<e> arrayList2 = this.f15769j;
        boolean zIsEmpty2 = arrayList2.isEmpty();
        ArrayList<d> arrayList3 = this.f15770k;
        boolean zIsEmpty3 = arrayList3.isEmpty();
        ArrayList<RecyclerView.A> arrayList4 = this.f15768i;
        boolean zIsEmpty4 = arrayList4.isEmpty();
        if (zIsEmpty && zIsEmpty2 && zIsEmpty4 && zIsEmpty3) {
            return;
        }
        Iterator<RecyclerView.A> it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            j10 = this.f15614d;
            if (!zHasNext) {
                break;
            }
            RecyclerView.A next = it.next();
            View view = next.f15585a;
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
            this.f15776q.add(next);
            viewPropertyAnimatorAnimate.setDuration(j10).alpha(0.0f).setListener(new androidx.recyclerview.widget.d(this, next, viewPropertyAnimatorAnimate, view)).start();
        }
        arrayList.clear();
        if (!zIsEmpty2) {
            ArrayList<e> arrayList5 = new ArrayList<>();
            arrayList5.addAll(arrayList2);
            this.f15772m.add(arrayList5);
            arrayList2.clear();
            a aVar = new a(arrayList5);
            if (zIsEmpty) {
                aVar.run();
            } else {
                View view2 = arrayList5.get(0).f15790a.f15585a;
                WeakHashMap<View, V> weakHashMap = L.f1469a;
                view2.postOnAnimationDelayed(aVar, j10);
            }
        }
        if (!zIsEmpty3) {
            ArrayList<d> arrayList6 = new ArrayList<>();
            arrayList6.addAll(arrayList3);
            this.f15773n.add(arrayList6);
            arrayList3.clear();
            b bVar = new b(arrayList6);
            if (zIsEmpty) {
                bVar.run();
            } else {
                View view3 = arrayList6.get(0).f15784a.f15585a;
                WeakHashMap<View, V> weakHashMap2 = L.f1469a;
                view3.postOnAnimationDelayed(bVar, j10);
            }
        }
        if (zIsEmpty4) {
            return;
        }
        ArrayList<RecyclerView.A> arrayList7 = new ArrayList<>();
        arrayList7.addAll(arrayList4);
        this.f15771l.add(arrayList7);
        arrayList4.clear();
        RunnableC0199c runnableC0199c = new RunnableC0199c(arrayList7);
        if (zIsEmpty && zIsEmpty2 && zIsEmpty3) {
            runnableC0199c.run();
            return;
        }
        if (zIsEmpty) {
            j10 = 0;
        }
        long jMax = Math.max(!zIsEmpty2 ? this.f15615e : 0L, zIsEmpty3 ? 0L : this.f15616f) + j10;
        View view4 = arrayList7.get(0).f15585a;
        WeakHashMap<View, V> weakHashMap3 = L.f1469a;
        view4.postOnAnimationDelayed(runnableC0199c, jMax);
    }

    @Override // androidx.recyclerview.widget.v
    public final void m(RecyclerView.A a10) {
        u(a10);
        a10.f15585a.setAlpha(0.0f);
        this.f15768i.add(a10);
    }

    @Override // androidx.recyclerview.widget.v
    public final boolean n(RecyclerView.A a10, RecyclerView.A a11, int i10, int i11, int i12, int i13) {
        if (a10 == a11) {
            return o(a10, i10, i11, i12, i13);
        }
        View view = a10.f15585a;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        u(a10);
        view.setTranslationX(translationX);
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        u(a11);
        float f10 = -((int) ((i12 - i10) - translationX));
        View view2 = a11.f15585a;
        view2.setTranslationX(f10);
        view2.setTranslationY(-((int) ((i13 - i11) - translationY)));
        view2.setAlpha(0.0f);
        this.f15770k.add(new d(a10, a11, i10, i11, i12, i13));
        return true;
    }

    @Override // androidx.recyclerview.widget.v
    public final boolean o(RecyclerView.A a10, int i10, int i11, int i12, int i13) {
        View view = a10.f15585a;
        int translationX = i10 + ((int) view.getTranslationX());
        int translationY = i11 + ((int) a10.f15585a.getTranslationY());
        u(a10);
        int i14 = i12 - translationX;
        int i15 = i13 - translationY;
        if (i14 == 0 && i15 == 0) {
            h(a10);
            return false;
        }
        if (i14 != 0) {
            view.setTranslationX(-i14);
        }
        if (i15 != 0) {
            view.setTranslationY(-i15);
        }
        this.f15769j.add(new e(a10, translationX, translationY, i12, i13));
        return true;
    }

    @Override // androidx.recyclerview.widget.v
    public final void p(RecyclerView.A a10) {
        u(a10);
        this.f15767h.add(a10);
    }

    public final void r() {
        if (k()) {
            return;
        }
        ArrayList<RecyclerView.j.a> arrayList = this.f15612b;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.get(i10).a();
        }
        arrayList.clear();
    }

    public final void s(ArrayList arrayList, RecyclerView.A a10) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            d dVar = (d) arrayList.get(size);
            if (t(dVar, a10) && dVar.f15784a == null && dVar.f15785b == null) {
                arrayList.remove(dVar);
            }
        }
    }

    public final boolean t(d dVar, RecyclerView.A a10) {
        if (dVar.f15785b == a10) {
            dVar.f15785b = null;
        } else {
            if (dVar.f15784a != a10) {
                return false;
            }
            dVar.f15784a = null;
        }
        a10.f15585a.setAlpha(1.0f);
        View view = a10.f15585a;
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        h(a10);
        return true;
    }

    public final void u(RecyclerView.A a10) {
        if (f15766s == null) {
            f15766s = new ValueAnimator().getInterpolator();
        }
        a10.f15585a.animate().setInterpolator(f15766s);
        i(a10);
    }
}
