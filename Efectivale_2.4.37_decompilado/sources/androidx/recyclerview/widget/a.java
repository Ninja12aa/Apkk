package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class a extends androidx.recyclerview.widget.j {

    /* renamed from: s, reason: collision with root package name */
    private static TimeInterpolator f4187s;

    /* renamed from: h, reason: collision with root package name */
    private ArrayList f4188h = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    private ArrayList f4189i = new ArrayList();

    /* renamed from: j, reason: collision with root package name */
    private ArrayList f4190j = new ArrayList();

    /* renamed from: k, reason: collision with root package name */
    private ArrayList f4191k = new ArrayList();

    /* renamed from: l, reason: collision with root package name */
    ArrayList f4192l = new ArrayList();

    /* renamed from: m, reason: collision with root package name */
    ArrayList f4193m = new ArrayList();

    /* renamed from: n, reason: collision with root package name */
    ArrayList f4194n = new ArrayList();

    /* renamed from: o, reason: collision with root package name */
    ArrayList f4195o = new ArrayList();

    /* renamed from: p, reason: collision with root package name */
    ArrayList f4196p = new ArrayList();

    /* renamed from: q, reason: collision with root package name */
    ArrayList f4197q = new ArrayList();

    /* renamed from: r, reason: collision with root package name */
    ArrayList f4198r = new ArrayList();

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: androidx.recyclerview.widget.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class RunnableC0049a implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList f4199b;

        RunnableC0049a(ArrayList arrayList) {
            this.f4199b = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList arrayList = this.f4199b;
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                j jVar = (j) obj;
                a.this.S(jVar.f4233a, jVar.f4234b, jVar.f4235c, jVar.f4236d, jVar.f4237e);
            }
            this.f4199b.clear();
            a.this.f4193m.remove(this.f4199b);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class b implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList f4201b;

        b(ArrayList arrayList) {
            this.f4201b = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList arrayList = this.f4201b;
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                a.this.R((i) obj);
            }
            this.f4201b.clear();
            a.this.f4194n.remove(this.f4201b);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class c implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList f4203b;

        c(ArrayList arrayList) {
            this.f4203b = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList arrayList = this.f4203b;
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                a.this.Q((RecyclerView.u) obj);
            }
            this.f4203b.clear();
            a.this.f4192l.remove(this.f4203b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class d extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ RecyclerView.u f4205a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f4206b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f4207c;

        d(RecyclerView.u uVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f4205a = uVar;
            this.f4206b = viewPropertyAnimator;
            this.f4207c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f4206b.setListener(null);
            this.f4207c.setAlpha(1.0f);
            a.this.G(this.f4205a);
            a.this.f4197q.remove(this.f4205a);
            a.this.V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            a.this.H(this.f4205a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class e extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ RecyclerView.u f4209a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f4210b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f4211c;

        e(RecyclerView.u uVar, View view, ViewPropertyAnimator viewPropertyAnimator) {
            this.f4209a = uVar;
            this.f4210b = view;
            this.f4211c = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f4210b.setAlpha(1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f4211c.setListener(null);
            a.this.A(this.f4209a);
            a.this.f4195o.remove(this.f4209a);
            a.this.V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            a.this.B(this.f4209a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class f extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ RecyclerView.u f4213a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f4214b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f4215c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f4216d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f4217e;

        f(RecyclerView.u uVar, int i6, View view, int i7, ViewPropertyAnimator viewPropertyAnimator) {
            this.f4213a = uVar;
            this.f4214b = i6;
            this.f4215c = view;
            this.f4216d = i7;
            this.f4217e = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (this.f4214b != 0) {
                this.f4215c.setTranslationX(0.0f);
            }
            if (this.f4216d != 0) {
                this.f4215c.setTranslationY(0.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f4217e.setListener(null);
            a.this.E(this.f4213a);
            a.this.f4196p.remove(this.f4213a);
            a.this.V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            a.this.F(this.f4213a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class g extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ i f4219a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f4220b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f4221c;

        g(i iVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f4219a = iVar;
            this.f4220b = viewPropertyAnimator;
            this.f4221c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f4220b.setListener(null);
            this.f4221c.setAlpha(1.0f);
            this.f4221c.setTranslationX(0.0f);
            this.f4221c.setTranslationY(0.0f);
            a.this.C(this.f4219a.f4227a, true);
            a.this.f4198r.remove(this.f4219a.f4227a);
            a.this.V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            a.this.D(this.f4219a.f4227a, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class h extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ i f4223a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f4224b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f4225c;

        h(i iVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f4223a = iVar;
            this.f4224b = viewPropertyAnimator;
            this.f4225c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f4224b.setListener(null);
            this.f4225c.setAlpha(1.0f);
            this.f4225c.setTranslationX(0.0f);
            this.f4225c.setTranslationY(0.0f);
            a.this.C(this.f4223a.f4228b, false);
            a.this.f4198r.remove(this.f4223a.f4228b);
            a.this.V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            a.this.D(this.f4223a.f4228b, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class j {

        /* renamed from: a, reason: collision with root package name */
        public RecyclerView.u f4233a;

        /* renamed from: b, reason: collision with root package name */
        public int f4234b;

        /* renamed from: c, reason: collision with root package name */
        public int f4235c;

        /* renamed from: d, reason: collision with root package name */
        public int f4236d;

        /* renamed from: e, reason: collision with root package name */
        public int f4237e;

        j(RecyclerView.u uVar, int i6, int i7, int i8, int i9) {
            this.f4233a = uVar;
            this.f4234b = i6;
            this.f4235c = i7;
            this.f4236d = i8;
            this.f4237e = i9;
        }
    }

    private void T(RecyclerView.u uVar) {
        View view = uVar.itemView;
        ViewPropertyAnimator animate = view.animate();
        this.f4197q.add(uVar);
        animate.setDuration(o()).alpha(0.0f).setListener(new d(uVar, animate, view)).start();
    }

    private void W(List list, RecyclerView.u uVar) {
        for (int size = list.size() - 1; size >= 0; size--) {
            i iVar = (i) list.get(size);
            if (Y(iVar, uVar) && iVar.f4227a == null && iVar.f4228b == null) {
                list.remove(iVar);
            }
        }
    }

    private void X(i iVar) {
        RecyclerView.u uVar = iVar.f4227a;
        if (uVar != null) {
            Y(iVar, uVar);
        }
        RecyclerView.u uVar2 = iVar.f4228b;
        if (uVar2 != null) {
            Y(iVar, uVar2);
        }
    }

    private boolean Y(i iVar, RecyclerView.u uVar) {
        boolean z6 = false;
        if (iVar.f4228b == uVar) {
            iVar.f4228b = null;
        } else {
            if (iVar.f4227a != uVar) {
                return false;
            }
            iVar.f4227a = null;
            z6 = true;
        }
        uVar.itemView.setAlpha(1.0f);
        uVar.itemView.setTranslationX(0.0f);
        uVar.itemView.setTranslationY(0.0f);
        C(uVar, z6);
        return true;
    }

    private void Z(RecyclerView.u uVar) {
        if (f4187s == null) {
            f4187s = new ValueAnimator().getInterpolator();
        }
        uVar.itemView.animate().setInterpolator(f4187s);
        j(uVar);
    }

    void Q(RecyclerView.u uVar) {
        View view = uVar.itemView;
        ViewPropertyAnimator animate = view.animate();
        this.f4195o.add(uVar);
        animate.alpha(1.0f).setDuration(l()).setListener(new e(uVar, view, animate)).start();
    }

    void R(i iVar) {
        View view;
        RecyclerView.u uVar = iVar.f4227a;
        View view2 = null;
        if (uVar == null) {
            view = null;
        } else {
            view = uVar.itemView;
        }
        RecyclerView.u uVar2 = iVar.f4228b;
        if (uVar2 != null) {
            view2 = uVar2.itemView;
        }
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(m());
            this.f4198r.add(iVar.f4227a);
            duration.translationX(iVar.f4231e - iVar.f4229c);
            duration.translationY(iVar.f4232f - iVar.f4230d);
            duration.alpha(0.0f).setListener(new g(iVar, duration, view)).start();
        }
        if (view2 != null) {
            ViewPropertyAnimator animate = view2.animate();
            this.f4198r.add(iVar.f4228b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(m()).alpha(1.0f).setListener(new h(iVar, animate, view2)).start();
        }
    }

    void S(RecyclerView.u uVar, int i6, int i7, int i8, int i9) {
        View view = uVar.itemView;
        int i10 = i8 - i6;
        int i11 = i9 - i7;
        if (i10 != 0) {
            view.animate().translationX(0.0f);
        }
        if (i11 != 0) {
            view.animate().translationY(0.0f);
        }
        ViewPropertyAnimator animate = view.animate();
        this.f4196p.add(uVar);
        animate.setDuration(n()).setListener(new f(uVar, i10, view, i11, animate)).start();
    }

    void U(List list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            ((RecyclerView.u) list.get(size)).itemView.animate().cancel();
        }
    }

    void V() {
        if (!p()) {
            i();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public boolean g(RecyclerView.u uVar, List list) {
        if (list.isEmpty() && !super.g(uVar, list)) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public void j(RecyclerView.u uVar) {
        View view = uVar.itemView;
        view.animate().cancel();
        int size = this.f4190j.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((j) this.f4190j.get(size)).f4233a == uVar) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                E(uVar);
                this.f4190j.remove(size);
            }
        }
        W(this.f4191k, uVar);
        if (this.f4188h.remove(uVar)) {
            view.setAlpha(1.0f);
            G(uVar);
        }
        if (this.f4189i.remove(uVar)) {
            view.setAlpha(1.0f);
            A(uVar);
        }
        for (int size2 = this.f4194n.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList = (ArrayList) this.f4194n.get(size2);
            W(arrayList, uVar);
            if (arrayList.isEmpty()) {
                this.f4194n.remove(size2);
            }
        }
        for (int size3 = this.f4193m.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList2 = (ArrayList) this.f4193m.get(size3);
            int size4 = arrayList2.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                }
                if (((j) arrayList2.get(size4)).f4233a == uVar) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    E(uVar);
                    arrayList2.remove(size4);
                    if (arrayList2.isEmpty()) {
                        this.f4193m.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        for (int size5 = this.f4192l.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList3 = (ArrayList) this.f4192l.get(size5);
            if (arrayList3.remove(uVar)) {
                view.setAlpha(1.0f);
                A(uVar);
                if (arrayList3.isEmpty()) {
                    this.f4192l.remove(size5);
                }
            }
        }
        this.f4197q.remove(uVar);
        this.f4195o.remove(uVar);
        this.f4198r.remove(uVar);
        this.f4196p.remove(uVar);
        V();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public void k() {
        int size = this.f4190j.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            j jVar = (j) this.f4190j.get(size);
            View view = jVar.f4233a.itemView;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            E(jVar.f4233a);
            this.f4190j.remove(size);
        }
        for (int size2 = this.f4188h.size() - 1; size2 >= 0; size2--) {
            G((RecyclerView.u) this.f4188h.get(size2));
            this.f4188h.remove(size2);
        }
        int size3 = this.f4189i.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.u uVar = (RecyclerView.u) this.f4189i.get(size3);
            uVar.itemView.setAlpha(1.0f);
            A(uVar);
            this.f4189i.remove(size3);
        }
        for (int size4 = this.f4191k.size() - 1; size4 >= 0; size4--) {
            X((i) this.f4191k.get(size4));
        }
        this.f4191k.clear();
        if (!p()) {
            return;
        }
        for (int size5 = this.f4193m.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList = (ArrayList) this.f4193m.get(size5);
            for (int size6 = arrayList.size() - 1; size6 >= 0; size6--) {
                j jVar2 = (j) arrayList.get(size6);
                View view2 = jVar2.f4233a.itemView;
                view2.setTranslationY(0.0f);
                view2.setTranslationX(0.0f);
                E(jVar2.f4233a);
                arrayList.remove(size6);
                if (arrayList.isEmpty()) {
                    this.f4193m.remove(arrayList);
                }
            }
        }
        for (int size7 = this.f4192l.size() - 1; size7 >= 0; size7--) {
            ArrayList arrayList2 = (ArrayList) this.f4192l.get(size7);
            for (int size8 = arrayList2.size() - 1; size8 >= 0; size8--) {
                RecyclerView.u uVar2 = (RecyclerView.u) arrayList2.get(size8);
                uVar2.itemView.setAlpha(1.0f);
                A(uVar2);
                arrayList2.remove(size8);
                if (arrayList2.isEmpty()) {
                    this.f4192l.remove(arrayList2);
                }
            }
        }
        for (int size9 = this.f4194n.size() - 1; size9 >= 0; size9--) {
            ArrayList arrayList3 = (ArrayList) this.f4194n.get(size9);
            for (int size10 = arrayList3.size() - 1; size10 >= 0; size10--) {
                X((i) arrayList3.get(size10));
                if (arrayList3.isEmpty()) {
                    this.f4194n.remove(arrayList3);
                }
            }
        }
        U(this.f4197q);
        U(this.f4196p);
        U(this.f4195o);
        U(this.f4198r);
        i();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public boolean p() {
        if (this.f4189i.isEmpty() && this.f4191k.isEmpty() && this.f4190j.isEmpty() && this.f4188h.isEmpty() && this.f4196p.isEmpty() && this.f4197q.isEmpty() && this.f4195o.isEmpty() && this.f4198r.isEmpty() && this.f4193m.isEmpty() && this.f4192l.isEmpty() && this.f4194n.isEmpty()) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public void u() {
        long j6;
        long j7;
        boolean isEmpty = this.f4188h.isEmpty();
        boolean isEmpty2 = this.f4190j.isEmpty();
        boolean isEmpty3 = this.f4191k.isEmpty();
        boolean isEmpty4 = this.f4189i.isEmpty();
        if (!isEmpty || !isEmpty2 || !isEmpty4 || !isEmpty3) {
            ArrayList arrayList = this.f4188h;
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                T((RecyclerView.u) obj);
            }
            this.f4188h.clear();
            if (!isEmpty2) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(this.f4190j);
                this.f4193m.add(arrayList2);
                this.f4190j.clear();
                RunnableC0049a runnableC0049a = new RunnableC0049a(arrayList2);
                if (!isEmpty) {
                    ViewCompat.i0(((j) arrayList2.get(0)).f4233a.itemView, runnableC0049a, o());
                } else {
                    runnableC0049a.run();
                }
            }
            if (!isEmpty3) {
                ArrayList arrayList3 = new ArrayList();
                arrayList3.addAll(this.f4191k);
                this.f4194n.add(arrayList3);
                this.f4191k.clear();
                b bVar = new b(arrayList3);
                if (!isEmpty) {
                    ViewCompat.i0(((i) arrayList3.get(0)).f4227a.itemView, bVar, o());
                } else {
                    bVar.run();
                }
            }
            if (!isEmpty4) {
                ArrayList arrayList4 = new ArrayList();
                arrayList4.addAll(this.f4189i);
                this.f4192l.add(arrayList4);
                this.f4189i.clear();
                c cVar = new c(arrayList4);
                if (isEmpty && isEmpty2 && isEmpty3) {
                    cVar.run();
                    return;
                }
                long j8 = 0;
                if (!isEmpty) {
                    j6 = o();
                } else {
                    j6 = 0;
                }
                if (!isEmpty2) {
                    j7 = n();
                } else {
                    j7 = 0;
                }
                if (!isEmpty3) {
                    j8 = m();
                }
                ViewCompat.i0(((RecyclerView.u) arrayList4.get(0)).itemView, cVar, j6 + Math.max(j7, j8));
            }
        }
    }

    @Override // androidx.recyclerview.widget.j
    public boolean w(RecyclerView.u uVar) {
        Z(uVar);
        uVar.itemView.setAlpha(0.0f);
        this.f4189i.add(uVar);
        return true;
    }

    @Override // androidx.recyclerview.widget.j
    public boolean x(RecyclerView.u uVar, RecyclerView.u uVar2, int i6, int i7, int i8, int i9) {
        if (uVar == uVar2) {
            return y(uVar, i6, i7, i8, i9);
        }
        float translationX = uVar.itemView.getTranslationX();
        float translationY = uVar.itemView.getTranslationY();
        float alpha = uVar.itemView.getAlpha();
        Z(uVar);
        int i10 = (int) ((i8 - i6) - translationX);
        int i11 = (int) ((i9 - i7) - translationY);
        uVar.itemView.setTranslationX(translationX);
        uVar.itemView.setTranslationY(translationY);
        uVar.itemView.setAlpha(alpha);
        if (uVar2 != null) {
            Z(uVar2);
            uVar2.itemView.setTranslationX(-i10);
            uVar2.itemView.setTranslationY(-i11);
            uVar2.itemView.setAlpha(0.0f);
        }
        this.f4191k.add(new i(uVar, uVar2, i6, i7, i8, i9));
        return true;
    }

    @Override // androidx.recyclerview.widget.j
    public boolean y(RecyclerView.u uVar, int i6, int i7, int i8, int i9) {
        View view = uVar.itemView;
        int translationX = i6 + ((int) view.getTranslationX());
        int translationY = i7 + ((int) uVar.itemView.getTranslationY());
        Z(uVar);
        int i10 = i8 - translationX;
        int i11 = i9 - translationY;
        if (i10 == 0 && i11 == 0) {
            E(uVar);
            return false;
        }
        if (i10 != 0) {
            view.setTranslationX(-i10);
        }
        if (i11 != 0) {
            view.setTranslationY(-i11);
        }
        this.f4190j.add(new j(uVar, translationX, translationY, i8, i9));
        return true;
    }

    @Override // androidx.recyclerview.widget.j
    public boolean z(RecyclerView.u uVar) {
        Z(uVar);
        this.f4188h.add(uVar);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class i {

        /* renamed from: a, reason: collision with root package name */
        public RecyclerView.u f4227a;

        /* renamed from: b, reason: collision with root package name */
        public RecyclerView.u f4228b;

        /* renamed from: c, reason: collision with root package name */
        public int f4229c;

        /* renamed from: d, reason: collision with root package name */
        public int f4230d;

        /* renamed from: e, reason: collision with root package name */
        public int f4231e;

        /* renamed from: f, reason: collision with root package name */
        public int f4232f;

        private i(RecyclerView.u uVar, RecyclerView.u uVar2) {
            this.f4227a = uVar;
            this.f4228b = uVar2;
        }

        public String toString() {
            return "ChangeInfo{oldHolder=" + this.f4227a + ", newHolder=" + this.f4228b + ", fromX=" + this.f4229c + ", fromY=" + this.f4230d + ", toX=" + this.f4231e + ", toY=" + this.f4232f + '}';
        }

        i(RecyclerView.u uVar, RecyclerView.u uVar2, int i6, int i7, int i8, int i9) {
            this(uVar, uVar2);
            this.f4229c = i6;
            this.f4230d = i7;
            this.f4231e = i8;
            this.f4232f = i9;
        }
    }
}
