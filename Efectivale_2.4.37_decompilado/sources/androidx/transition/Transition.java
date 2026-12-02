package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.graphics.Path;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class Transition implements Cloneable {
    private static final int[] J = {2, 1, 3, 4};
    private static final f K = new a();
    private static ThreadLocal L = new ThreadLocal();
    private e G;
    private k.a H;

    /* renamed from: w, reason: collision with root package name */
    private ArrayList f4558w;

    /* renamed from: x, reason: collision with root package name */
    private ArrayList f4559x;

    /* renamed from: b, reason: collision with root package name */
    private String f4539b = getClass().getName();

    /* renamed from: e, reason: collision with root package name */
    private long f4540e = -1;

    /* renamed from: f, reason: collision with root package name */
    long f4541f = -1;

    /* renamed from: g, reason: collision with root package name */
    private TimeInterpolator f4542g = null;

    /* renamed from: h, reason: collision with root package name */
    ArrayList f4543h = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    ArrayList f4544i = new ArrayList();

    /* renamed from: j, reason: collision with root package name */
    private ArrayList f4545j = null;

    /* renamed from: k, reason: collision with root package name */
    private ArrayList f4546k = null;

    /* renamed from: l, reason: collision with root package name */
    private ArrayList f4547l = null;

    /* renamed from: m, reason: collision with root package name */
    private ArrayList f4548m = null;

    /* renamed from: n, reason: collision with root package name */
    private ArrayList f4549n = null;

    /* renamed from: o, reason: collision with root package name */
    private ArrayList f4550o = null;

    /* renamed from: p, reason: collision with root package name */
    private ArrayList f4551p = null;

    /* renamed from: q, reason: collision with root package name */
    private ArrayList f4552q = null;

    /* renamed from: r, reason: collision with root package name */
    private ArrayList f4553r = null;

    /* renamed from: s, reason: collision with root package name */
    private q f4554s = new q();

    /* renamed from: t, reason: collision with root package name */
    private q f4555t = new q();

    /* renamed from: u, reason: collision with root package name */
    n f4556u = null;

    /* renamed from: v, reason: collision with root package name */
    private int[] f4557v = J;

    /* renamed from: y, reason: collision with root package name */
    private ViewGroup f4560y = null;

    /* renamed from: z, reason: collision with root package name */
    boolean f4561z = false;
    ArrayList A = new ArrayList();
    private int B = 0;
    private boolean C = false;
    private boolean D = false;
    private ArrayList E = null;
    private ArrayList F = new ArrayList();
    private f I = K;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes.dex */
    public @interface MatchOrder {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface TransitionListener {
        void a(Transition transition);

        void b(Transition transition);

        void c(Transition transition);

        void d(Transition transition);

        void e(Transition transition);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static class a extends f {
        a() {
        }

        @Override // androidx.transition.f
        public Path a(float f6, float f7, float f8, float f9) {
            Path path = new Path();
            path.moveTo(f6, f7);
            path.lineTo(f8, f9);
            return path;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class b extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ k.a f4562a;

        b(k.a aVar) {
            this.f4562a = aVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f4562a.remove(animator);
            Transition.this.A.remove(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            Transition.this.A.add(animator);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class c extends AnimatorListenerAdapter {
        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            Transition.this.o();
            animator.removeListener(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a, reason: collision with root package name */
        View f4565a;

        /* renamed from: b, reason: collision with root package name */
        String f4566b;

        /* renamed from: c, reason: collision with root package name */
        p f4567c;

        /* renamed from: d, reason: collision with root package name */
        WindowIdImpl f4568d;

        /* renamed from: e, reason: collision with root package name */
        Transition f4569e;

        d(View view, String str, Transition transition, WindowIdImpl windowIdImpl, p pVar) {
            this.f4565a = view;
            this.f4566b = str;
            this.f4567c = pVar;
            this.f4568d = windowIdImpl;
            this.f4569e = transition;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static abstract class e {
    }

    private static boolean G(p pVar, p pVar2, String str) {
        Object obj = pVar.f4649a.get(str);
        Object obj2 = pVar2.f4649a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    private void H(k.a aVar, k.a aVar2, SparseArray sparseArray, SparseArray sparseArray2) {
        View view;
        int size = sparseArray.size();
        for (int i6 = 0; i6 < size; i6++) {
            View view2 = (View) sparseArray.valueAt(i6);
            if (view2 != null && F(view2) && (view = (View) sparseArray2.get(sparseArray.keyAt(i6))) != null && F(view)) {
                p pVar = (p) aVar.get(view2);
                p pVar2 = (p) aVar2.get(view);
                if (pVar != null && pVar2 != null) {
                    this.f4558w.add(pVar);
                    this.f4559x.add(pVar2);
                    aVar.remove(view2);
                    aVar2.remove(view);
                }
            }
        }
    }

    private void I(k.a aVar, k.a aVar2) {
        p pVar;
        for (int size = aVar.size() - 1; size >= 0; size--) {
            View view = (View) aVar.i(size);
            if (view != null && F(view) && (pVar = (p) aVar2.remove(view)) != null && F(pVar.f4650b)) {
                this.f4558w.add((p) aVar.k(size));
                this.f4559x.add(pVar);
            }
        }
    }

    private void J(k.a aVar, k.a aVar2, k.d dVar, k.d dVar2) {
        View view;
        int l6 = dVar.l();
        for (int i6 = 0; i6 < l6; i6++) {
            View view2 = (View) dVar.m(i6);
            if (view2 != null && F(view2) && (view = (View) dVar2.e(dVar.h(i6))) != null && F(view)) {
                p pVar = (p) aVar.get(view2);
                p pVar2 = (p) aVar2.get(view);
                if (pVar != null && pVar2 != null) {
                    this.f4558w.add(pVar);
                    this.f4559x.add(pVar2);
                    aVar.remove(view2);
                    aVar2.remove(view);
                }
            }
        }
    }

    private void K(k.a aVar, k.a aVar2, k.a aVar3, k.a aVar4) {
        View view;
        int size = aVar3.size();
        for (int i6 = 0; i6 < size; i6++) {
            View view2 = (View) aVar3.m(i6);
            if (view2 != null && F(view2) && (view = (View) aVar4.get(aVar3.i(i6))) != null && F(view)) {
                p pVar = (p) aVar.get(view2);
                p pVar2 = (p) aVar2.get(view);
                if (pVar != null && pVar2 != null) {
                    this.f4558w.add(pVar);
                    this.f4559x.add(pVar2);
                    aVar.remove(view2);
                    aVar2.remove(view);
                }
            }
        }
    }

    private void L(q qVar, q qVar2) {
        k.a aVar = new k.a(qVar.f4652a);
        k.a aVar2 = new k.a(qVar2.f4652a);
        int i6 = 0;
        while (true) {
            int[] iArr = this.f4557v;
            if (i6 < iArr.length) {
                int i7 = iArr[i6];
                if (i7 != 1) {
                    if (i7 != 2) {
                        if (i7 != 3) {
                            if (i7 == 4) {
                                J(aVar, aVar2, qVar.f4654c, qVar2.f4654c);
                            }
                        } else {
                            H(aVar, aVar2, qVar.f4653b, qVar2.f4653b);
                        }
                    } else {
                        K(aVar, aVar2, qVar.f4655d, qVar2.f4655d);
                    }
                } else {
                    I(aVar, aVar2);
                }
                i6++;
            } else {
                c(aVar, aVar2);
                return;
            }
        }
    }

    private void R(Animator animator, k.a aVar) {
        if (animator != null) {
            animator.addListener(new b(aVar));
            e(animator);
        }
    }

    private void c(k.a aVar, k.a aVar2) {
        for (int i6 = 0; i6 < aVar.size(); i6++) {
            p pVar = (p) aVar.m(i6);
            if (F(pVar.f4650b)) {
                this.f4558w.add(pVar);
                this.f4559x.add(null);
            }
        }
        for (int i7 = 0; i7 < aVar2.size(); i7++) {
            p pVar2 = (p) aVar2.m(i7);
            if (F(pVar2.f4650b)) {
                this.f4559x.add(pVar2);
                this.f4558w.add(null);
            }
        }
    }

    private static void d(q qVar, View view, p pVar) {
        qVar.f4652a.put(view, pVar);
        int id = view.getId();
        if (id >= 0) {
            if (qVar.f4653b.indexOfKey(id) >= 0) {
                qVar.f4653b.put(id, null);
            } else {
                qVar.f4653b.put(id, view);
            }
        }
        String K2 = ViewCompat.K(view);
        if (K2 != null) {
            if (qVar.f4655d.containsKey(K2)) {
                qVar.f4655d.put(K2, null);
            } else {
                qVar.f4655d.put(K2, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (qVar.f4654c.g(itemIdAtPosition) >= 0) {
                    View view2 = (View) qVar.f4654c.e(itemIdAtPosition);
                    if (view2 != null) {
                        ViewCompat.y0(view2, false);
                        qVar.f4654c.i(itemIdAtPosition, null);
                        return;
                    }
                    return;
                }
                ViewCompat.y0(view, true);
                qVar.f4654c.i(itemIdAtPosition, view);
            }
        }
    }

    private void g(View view, boolean z6) {
        if (view != null) {
            int id = view.getId();
            ArrayList arrayList = this.f4547l;
            if (arrayList == null || !arrayList.contains(Integer.valueOf(id))) {
                ArrayList arrayList2 = this.f4548m;
                if (arrayList2 == null || !arrayList2.contains(view)) {
                    ArrayList arrayList3 = this.f4549n;
                    if (arrayList3 != null) {
                        int size = arrayList3.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            if (((Class) this.f4549n.get(i6)).isInstance(view)) {
                                return;
                            }
                        }
                    }
                    if (view.getParent() instanceof ViewGroup) {
                        p pVar = new p(view);
                        if (z6) {
                            i(pVar);
                        } else {
                            f(pVar);
                        }
                        pVar.f4651c.add(this);
                        h(pVar);
                        if (z6) {
                            d(this.f4554s, view, pVar);
                        } else {
                            d(this.f4555t, view, pVar);
                        }
                    }
                    if (view instanceof ViewGroup) {
                        ArrayList arrayList4 = this.f4551p;
                        if (arrayList4 == null || !arrayList4.contains(Integer.valueOf(id))) {
                            ArrayList arrayList5 = this.f4552q;
                            if (arrayList5 == null || !arrayList5.contains(view)) {
                                ArrayList arrayList6 = this.f4553r;
                                if (arrayList6 != null) {
                                    int size2 = arrayList6.size();
                                    for (int i7 = 0; i7 < size2; i7++) {
                                        if (((Class) this.f4553r.get(i7)).isInstance(view)) {
                                            return;
                                        }
                                    }
                                }
                                ViewGroup viewGroup = (ViewGroup) view;
                                for (int i8 = 0; i8 < viewGroup.getChildCount(); i8++) {
                                    g(viewGroup.getChildAt(i8), z6);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private static k.a w() {
        k.a aVar = (k.a) L.get();
        if (aVar == null) {
            k.a aVar2 = new k.a();
            L.set(aVar2);
            return aVar2;
        }
        return aVar;
    }

    public List A() {
        return this.f4546k;
    }

    public List B() {
        return this.f4544i;
    }

    public String[] C() {
        return null;
    }

    public p D(View view, boolean z6) {
        q qVar;
        n nVar = this.f4556u;
        if (nVar != null) {
            return nVar.D(view, z6);
        }
        if (z6) {
            qVar = this.f4554s;
        } else {
            qVar = this.f4555t;
        }
        return (p) qVar.f4652a.get(view);
    }

    public boolean E(p pVar, p pVar2) {
        if (pVar != null && pVar2 != null) {
            String[] C = C();
            if (C != null) {
                for (String str : C) {
                    if (G(pVar, pVar2, str)) {
                        return true;
                    }
                }
            } else {
                Iterator it = pVar.f4649a.keySet().iterator();
                while (it.hasNext()) {
                    if (G(pVar, pVar2, (String) it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean F(View view) {
        ArrayList arrayList;
        ArrayList arrayList2;
        int id = view.getId();
        ArrayList arrayList3 = this.f4547l;
        if (arrayList3 != null && arrayList3.contains(Integer.valueOf(id))) {
            return false;
        }
        ArrayList arrayList4 = this.f4548m;
        if (arrayList4 != null && arrayList4.contains(view)) {
            return false;
        }
        ArrayList arrayList5 = this.f4549n;
        if (arrayList5 != null) {
            int size = arrayList5.size();
            for (int i6 = 0; i6 < size; i6++) {
                if (((Class) this.f4549n.get(i6)).isInstance(view)) {
                    return false;
                }
            }
        }
        if (this.f4550o != null && ViewCompat.K(view) != null && this.f4550o.contains(ViewCompat.K(view))) {
            return false;
        }
        if ((this.f4543h.size() == 0 && this.f4544i.size() == 0 && (((arrayList = this.f4546k) == null || arrayList.isEmpty()) && ((arrayList2 = this.f4545j) == null || arrayList2.isEmpty()))) || this.f4543h.contains(Integer.valueOf(id)) || this.f4544i.contains(view)) {
            return true;
        }
        ArrayList arrayList6 = this.f4545j;
        if (arrayList6 != null && arrayList6.contains(ViewCompat.K(view))) {
            return true;
        }
        if (this.f4546k != null) {
            for (int i7 = 0; i7 < this.f4546k.size(); i7++) {
                if (((Class) this.f4546k.get(i7)).isInstance(view)) {
                    return true;
                }
            }
        }
        return false;
    }

    public void M(View view) {
        if (!this.D) {
            k.a w6 = w();
            int size = w6.size();
            WindowIdImpl d6 = u.d(view);
            for (int i6 = size - 1; i6 >= 0; i6--) {
                d dVar = (d) w6.m(i6);
                if (dVar.f4565a != null && d6.equals(dVar.f4568d)) {
                    AnimatorUtils.b((Animator) w6.i(i6));
                }
            }
            ArrayList arrayList = this.E;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.E.clone();
                int size2 = arrayList2.size();
                for (int i7 = 0; i7 < size2; i7++) {
                    ((TransitionListener) arrayList2.get(i7)).b(this);
                }
            }
            this.C = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void N(ViewGroup viewGroup) {
        d dVar;
        this.f4558w = new ArrayList();
        this.f4559x = new ArrayList();
        L(this.f4554s, this.f4555t);
        k.a w6 = w();
        int size = w6.size();
        WindowIdImpl d6 = u.d(viewGroup);
        for (int i6 = size - 1; i6 >= 0; i6--) {
            Animator animator = (Animator) w6.i(i6);
            if (animator != null && (dVar = (d) w6.get(animator)) != null && dVar.f4565a != null && d6.equals(dVar.f4568d)) {
                p pVar = dVar.f4567c;
                View view = dVar.f4565a;
                p D = D(view, true);
                p s6 = s(view, true);
                if (D == null && s6 == null) {
                    s6 = (p) this.f4555t.f4652a.get(view);
                }
                if ((D != null || s6 != null) && dVar.f4569e.E(pVar, s6)) {
                    if (!animator.isRunning() && !animator.isStarted()) {
                        w6.remove(animator);
                    } else {
                        animator.cancel();
                    }
                }
            }
        }
        n(viewGroup, this.f4554s, this.f4555t, this.f4558w, this.f4559x);
        S();
    }

    public Transition O(TransitionListener transitionListener) {
        ArrayList arrayList = this.E;
        if (arrayList != null) {
            arrayList.remove(transitionListener);
            if (this.E.size() == 0) {
                this.E = null;
            }
        }
        return this;
    }

    public Transition P(View view) {
        this.f4544i.remove(view);
        return this;
    }

    public void Q(View view) {
        if (this.C) {
            if (!this.D) {
                k.a w6 = w();
                int size = w6.size();
                WindowIdImpl d6 = u.d(view);
                for (int i6 = size - 1; i6 >= 0; i6--) {
                    d dVar = (d) w6.m(i6);
                    if (dVar.f4565a != null && d6.equals(dVar.f4568d)) {
                        AnimatorUtils.c((Animator) w6.i(i6));
                    }
                }
                ArrayList arrayList = this.E;
                if (arrayList != null && arrayList.size() > 0) {
                    ArrayList arrayList2 = (ArrayList) this.E.clone();
                    int size2 = arrayList2.size();
                    for (int i7 = 0; i7 < size2; i7++) {
                        ((TransitionListener) arrayList2.get(i7)).e(this);
                    }
                }
            }
            this.C = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void S() {
        Z();
        k.a w6 = w();
        ArrayList arrayList = this.F;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            Animator animator = (Animator) obj;
            if (w6.containsKey(animator)) {
                Z();
                R(animator, w6);
            }
        }
        this.F.clear();
        o();
    }

    public Transition T(long j6) {
        this.f4541f = j6;
        return this;
    }

    public void U(e eVar) {
        this.G = eVar;
    }

    public Transition V(TimeInterpolator timeInterpolator) {
        this.f4542g = timeInterpolator;
        return this;
    }

    public void W(f fVar) {
        if (fVar == null) {
            this.I = K;
        } else {
            this.I = fVar;
        }
    }

    public Transition Y(long j6) {
        this.f4540e = j6;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void Z() {
        if (this.B == 0) {
            ArrayList arrayList = this.E;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.E.clone();
                int size = arrayList2.size();
                for (int i6 = 0; i6 < size; i6++) {
                    ((TransitionListener) arrayList2.get(i6)).a(this);
                }
            }
            this.D = false;
        }
        this.B++;
    }

    public Transition a(TransitionListener transitionListener) {
        if (this.E == null) {
            this.E = new ArrayList();
        }
        this.E.add(transitionListener);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String a0(String str) {
        String str2 = str + getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + ": ";
        if (this.f4541f != -1) {
            str2 = str2 + "dur(" + this.f4541f + ") ";
        }
        if (this.f4540e != -1) {
            str2 = str2 + "dly(" + this.f4540e + ") ";
        }
        if (this.f4542g != null) {
            str2 = str2 + "interp(" + this.f4542g + ") ";
        }
        if (this.f4543h.size() <= 0 && this.f4544i.size() <= 0) {
            return str2;
        }
        String str3 = str2 + "tgts(";
        if (this.f4543h.size() > 0) {
            for (int i6 = 0; i6 < this.f4543h.size(); i6++) {
                if (i6 > 0) {
                    str3 = str3 + ", ";
                }
                str3 = str3 + this.f4543h.get(i6);
            }
        }
        if (this.f4544i.size() > 0) {
            for (int i7 = 0; i7 < this.f4544i.size(); i7++) {
                if (i7 > 0) {
                    str3 = str3 + ", ";
                }
                str3 = str3 + this.f4544i.get(i7);
            }
        }
        return str3 + ")";
    }

    public Transition b(View view) {
        this.f4544i.add(view);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void cancel() {
        for (int size = this.A.size() - 1; size >= 0; size--) {
            ((Animator) this.A.get(size)).cancel();
        }
        ArrayList arrayList = this.E;
        if (arrayList != null && arrayList.size() > 0) {
            ArrayList arrayList2 = (ArrayList) this.E.clone();
            int size2 = arrayList2.size();
            for (int i6 = 0; i6 < size2; i6++) {
                ((TransitionListener) arrayList2.get(i6)).d(this);
            }
        }
    }

    protected void e(Animator animator) {
        if (animator == null) {
            o();
            return;
        }
        if (p() >= 0) {
            animator.setDuration(p());
        }
        if (x() >= 0) {
            animator.setStartDelay(x() + animator.getStartDelay());
        }
        if (r() != null) {
            animator.setInterpolator(r());
        }
        animator.addListener(new c());
        animator.start();
    }

    public abstract void f(p pVar);

    public abstract void i(p pVar);

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j(ViewGroup viewGroup, boolean z6) {
        ArrayList arrayList;
        ArrayList arrayList2;
        k.a aVar;
        k(z6);
        if ((this.f4543h.size() <= 0 && this.f4544i.size() <= 0) || (((arrayList = this.f4545j) != null && !arrayList.isEmpty()) || ((arrayList2 = this.f4546k) != null && !arrayList2.isEmpty()))) {
            g(viewGroup, z6);
        } else {
            for (int i6 = 0; i6 < this.f4543h.size(); i6++) {
                View findViewById = viewGroup.findViewById(((Integer) this.f4543h.get(i6)).intValue());
                if (findViewById != null) {
                    p pVar = new p(findViewById);
                    if (z6) {
                        i(pVar);
                    } else {
                        f(pVar);
                    }
                    pVar.f4651c.add(this);
                    h(pVar);
                    if (z6) {
                        d(this.f4554s, findViewById, pVar);
                    } else {
                        d(this.f4555t, findViewById, pVar);
                    }
                }
            }
            for (int i7 = 0; i7 < this.f4544i.size(); i7++) {
                View view = (View) this.f4544i.get(i7);
                p pVar2 = new p(view);
                if (z6) {
                    i(pVar2);
                } else {
                    f(pVar2);
                }
                pVar2.f4651c.add(this);
                h(pVar2);
                if (z6) {
                    d(this.f4554s, view, pVar2);
                } else {
                    d(this.f4555t, view, pVar2);
                }
            }
        }
        if (!z6 && (aVar = this.H) != null) {
            int size = aVar.size();
            ArrayList arrayList3 = new ArrayList(size);
            for (int i8 = 0; i8 < size; i8++) {
                arrayList3.add(this.f4554s.f4655d.remove((String) this.H.i(i8)));
            }
            for (int i9 = 0; i9 < size; i9++) {
                View view2 = (View) arrayList3.get(i9);
                if (view2 != null) {
                    this.f4554s.f4655d.put((String) this.H.m(i9), view2);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k(boolean z6) {
        if (z6) {
            this.f4554s.f4652a.clear();
            this.f4554s.f4653b.clear();
            this.f4554s.f4654c.b();
        } else {
            this.f4555t.f4652a.clear();
            this.f4555t.f4653b.clear();
            this.f4555t.f4654c.b();
        }
    }

    @Override // 
    /* renamed from: l */
    public Transition clone() {
        try {
            Transition transition = (Transition) super.clone();
            transition.F = new ArrayList();
            transition.f4554s = new q();
            transition.f4555t = new q();
            transition.f4558w = null;
            transition.f4559x = null;
            return transition;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public Animator m(ViewGroup viewGroup, p pVar, p pVar2) {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void n(ViewGroup viewGroup, q qVar, q qVar2, ArrayList arrayList, ArrayList arrayList2) {
        View view;
        Animator animator;
        p pVar;
        View view2;
        Animator animator2;
        k.a w6 = w();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            p pVar2 = (p) arrayList.get(i6);
            p pVar3 = (p) arrayList2.get(i6);
            if (pVar2 != null && !pVar2.f4651c.contains(this)) {
                pVar2 = null;
            }
            if (pVar3 != null && !pVar3.f4651c.contains(this)) {
                pVar3 = null;
            }
            if ((pVar2 != null || pVar3 != null) && (pVar2 == null || pVar3 == null || E(pVar2, pVar3))) {
                Animator m6 = m(viewGroup, pVar2, pVar3);
                if (m6 != null) {
                    if (pVar3 != null) {
                        View view3 = pVar3.f4650b;
                        String[] C = C();
                        if (C != null && C.length > 0) {
                            pVar = new p(view3);
                            p pVar4 = (p) qVar2.f4652a.get(view3);
                            if (pVar4 != null) {
                                int i7 = 0;
                                while (i7 < C.length) {
                                    Map map = pVar.f4649a;
                                    String[] strArr = C;
                                    String str = strArr[i7];
                                    map.put(str, pVar4.f4649a.get(str));
                                    i7++;
                                    C = strArr;
                                }
                            }
                            int size2 = w6.size();
                            int i8 = 0;
                            while (true) {
                                if (i8 < size2) {
                                    d dVar = (d) w6.get((Animator) w6.i(i8));
                                    if (dVar.f4567c != null && dVar.f4565a == view3) {
                                        view2 = view3;
                                        if (dVar.f4566b.equals(t()) && dVar.f4567c.equals(pVar)) {
                                            animator2 = null;
                                            break;
                                        }
                                    } else {
                                        view2 = view3;
                                    }
                                    i8++;
                                    view3 = view2;
                                } else {
                                    view2 = view3;
                                    animator2 = m6;
                                    break;
                                }
                            }
                        } else {
                            view2 = view3;
                            animator2 = m6;
                            pVar = null;
                        }
                        animator = animator2;
                        view = view2;
                    } else {
                        view = pVar2.f4650b;
                        animator = m6;
                        pVar = null;
                    }
                    if (animator != null) {
                        w6.put(animator, new d(view, t(), this, u.d(viewGroup), pVar));
                        this.F.add(animator);
                    }
                }
            }
        }
        if (sparseIntArray.size() != 0) {
            for (int i9 = 0; i9 < sparseIntArray.size(); i9++) {
                Animator animator3 = (Animator) this.F.get(sparseIntArray.keyAt(i9));
                animator3.setStartDelay((sparseIntArray.valueAt(i9) - Long.MAX_VALUE) + animator3.getStartDelay());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void o() {
        int i6 = this.B - 1;
        this.B = i6;
        if (i6 == 0) {
            ArrayList arrayList = this.E;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.E.clone();
                int size = arrayList2.size();
                for (int i7 = 0; i7 < size; i7++) {
                    ((TransitionListener) arrayList2.get(i7)).c(this);
                }
            }
            for (int i8 = 0; i8 < this.f4554s.f4654c.l(); i8++) {
                View view = (View) this.f4554s.f4654c.m(i8);
                if (view != null) {
                    ViewCompat.y0(view, false);
                }
            }
            for (int i9 = 0; i9 < this.f4555t.f4654c.l(); i9++) {
                View view2 = (View) this.f4555t.f4654c.m(i9);
                if (view2 != null) {
                    ViewCompat.y0(view2, false);
                }
            }
            this.D = true;
        }
    }

    public long p() {
        return this.f4541f;
    }

    public e q() {
        return this.G;
    }

    public TimeInterpolator r() {
        return this.f4542g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public p s(View view, boolean z6) {
        ArrayList arrayList;
        ArrayList arrayList2;
        n nVar = this.f4556u;
        if (nVar != null) {
            return nVar.s(view, z6);
        }
        if (z6) {
            arrayList = this.f4558w;
        } else {
            arrayList = this.f4559x;
        }
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i6 = 0;
        while (true) {
            if (i6 < size) {
                p pVar = (p) arrayList.get(i6);
                if (pVar == null) {
                    return null;
                }
                if (pVar.f4650b == view) {
                    break;
                }
                i6++;
            } else {
                i6 = -1;
                break;
            }
        }
        if (i6 < 0) {
            return null;
        }
        if (z6) {
            arrayList2 = this.f4559x;
        } else {
            arrayList2 = this.f4558w;
        }
        return (p) arrayList2.get(i6);
    }

    public String t() {
        return this.f4539b;
    }

    public String toString() {
        return a0("");
    }

    public f u() {
        return this.I;
    }

    public m v() {
        return null;
    }

    public long x() {
        return this.f4540e;
    }

    public List y() {
        return this.f4543h;
    }

    public List z() {
        return this.f4545j;
    }

    public void X(m mVar) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h(p pVar) {
    }
}
