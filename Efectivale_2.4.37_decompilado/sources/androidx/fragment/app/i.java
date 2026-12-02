package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.core.os.CancellationSignal;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.i;
import androidx.fragment.app.p0;
import androidx.fragment.app.r;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class i extends p0 {

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a extends b {

        /* renamed from: c, reason: collision with root package name */
        private final boolean f3567c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f3568d;

        /* renamed from: e, reason: collision with root package name */
        private r.a f3569e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(p0.c cVar, CancellationSignal cancellationSignal, boolean z6) {
            super(cVar, cancellationSignal);
            s5.h.f(cVar, "operation");
            s5.h.f(cancellationSignal, "signal");
            this.f3567c = z6;
        }

        public final r.a e(Context context) {
            boolean z6;
            s5.h.f(context, "context");
            if (this.f3568d) {
                return this.f3569e;
            }
            Fragment h6 = b().h();
            if (b().g() == p0.c.b.VISIBLE) {
                z6 = true;
            } else {
                z6 = false;
            }
            r.a b7 = r.b(context, h6, z6, this.f3567c);
            this.f3569e = b7;
            this.f3568d = true;
            return b7;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private final p0.c f3570a;

        /* renamed from: b, reason: collision with root package name */
        private final CancellationSignal f3571b;

        public b(p0.c cVar, CancellationSignal cancellationSignal) {
            s5.h.f(cVar, "operation");
            s5.h.f(cancellationSignal, "signal");
            this.f3570a = cVar;
            this.f3571b = cancellationSignal;
        }

        public final void a() {
            this.f3570a.f(this.f3571b);
        }

        public final p0.c b() {
            return this.f3570a;
        }

        public final CancellationSignal c() {
            return this.f3571b;
        }

        public final boolean d() {
            p0.c.b.a aVar = p0.c.b.f3670b;
            View view = this.f3570a.h().mView;
            s5.h.e(view, "operation.fragment.mView");
            p0.c.b a7 = aVar.a(view);
            p0.c.b g6 = this.f3570a.g();
            if (a7 != g6) {
                p0.c.b bVar = p0.c.b.VISIBLE;
                if (a7 == bVar || g6 == bVar) {
                    return false;
                }
                return true;
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class c extends b {

        /* renamed from: c, reason: collision with root package name */
        private final Object f3572c;

        /* renamed from: d, reason: collision with root package name */
        private final boolean f3573d;

        /* renamed from: e, reason: collision with root package name */
        private final Object f3574e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(p0.c cVar, CancellationSignal cancellationSignal, boolean z6, boolean z7) {
            super(cVar, cancellationSignal);
            Object exitTransition;
            boolean z8;
            Object obj;
            s5.h.f(cVar, "operation");
            s5.h.f(cancellationSignal, "signal");
            p0.c.b g6 = cVar.g();
            p0.c.b bVar = p0.c.b.VISIBLE;
            if (g6 == bVar) {
                Fragment h6 = cVar.h();
                if (z6) {
                    exitTransition = h6.getReenterTransition();
                } else {
                    exitTransition = h6.getEnterTransition();
                }
            } else {
                Fragment h7 = cVar.h();
                if (z6) {
                    exitTransition = h7.getReturnTransition();
                } else {
                    exitTransition = h7.getExitTransition();
                }
            }
            this.f3572c = exitTransition;
            if (cVar.g() == bVar) {
                if (z6) {
                    z8 = cVar.h().getAllowReturnTransitionOverlap();
                } else {
                    z8 = cVar.h().getAllowEnterTransitionOverlap();
                }
            } else {
                z8 = true;
            }
            this.f3573d = z8;
            if (z7) {
                if (z6) {
                    obj = cVar.h().getSharedElementReturnTransition();
                } else {
                    obj = cVar.h().getSharedElementEnterTransition();
                }
            } else {
                obj = null;
            }
            this.f3574e = obj;
        }

        private final k0 f(Object obj) {
            if (obj == null) {
                return null;
            }
            k0 k0Var = i0.f3586b;
            if (k0Var != null && k0Var.e(obj)) {
                return k0Var;
            }
            k0 k0Var2 = i0.f3587c;
            if (k0Var2 != null && k0Var2.e(obj)) {
                return k0Var2;
            }
            throw new IllegalArgumentException("Transition " + obj + " for fragment " + b().h() + " is not a valid framework Transition or AndroidX Transition");
        }

        public final k0 e() {
            k0 f6 = f(this.f3572c);
            k0 f7 = f(this.f3574e);
            if (f6 != null && f7 != null && f6 != f7) {
                throw new IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + b().h() + " returned Transition " + this.f3572c + " which uses a different Transition  type than its shared element transition " + this.f3574e).toString());
            }
            if (f6 == null) {
                return f7;
            }
            return f6;
        }

        public final Object g() {
            return this.f3574e;
        }

        public final Object h() {
            return this.f3572c;
        }

        public final boolean i() {
            if (this.f3574e != null) {
                return true;
            }
            return false;
        }

        public final boolean j() {
            return this.f3573d;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class d extends s5.i implements Function1 {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Collection f3575b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Collection collection) {
            super(1);
            this.f3575b = collection;
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Map.Entry entry) {
            s5.h.f(entry, "entry");
            return Boolean.valueOf(kotlin.collections.m.D(this.f3575b, ViewCompat.K((View) entry.getValue())));
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class e extends AnimatorListenerAdapter {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f3577b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f3578c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ p0.c f3579d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ a f3580e;

        e(View view, boolean z6, p0.c cVar, a aVar) {
            this.f3577b = view;
            this.f3578c = z6;
            this.f3579d = cVar;
            this.f3580e = aVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            s5.h.f(animator, "anim");
            i.this.q().endViewTransition(this.f3577b);
            if (this.f3578c) {
                p0.c.b g6 = this.f3579d.g();
                View view = this.f3577b;
                s5.h.e(view, "viewToAnimate");
                g6.b(view);
            }
            this.f3580e.a();
            if (FragmentManager.K0(2)) {
                Objects.toString(this.f3579d);
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class f implements Animation.AnimationListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ p0.c f3581a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ i f3582b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f3583c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ a f3584d;

        f(p0.c cVar, i iVar, View view, a aVar) {
            this.f3581a = cVar;
            this.f3582b = iVar;
            this.f3583c = view;
            this.f3584d = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(i iVar, View view, a aVar) {
            s5.h.f(iVar, "this$0");
            s5.h.f(aVar, "$animationInfo");
            iVar.q().endViewTransition(view);
            aVar.a();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            s5.h.f(animation, "animation");
            ViewGroup q6 = this.f3582b.q();
            final i iVar = this.f3582b;
            final View view = this.f3583c;
            final a aVar = this.f3584d;
            q6.post(new Runnable() { // from class: androidx.fragment.app.j
                @Override // java.lang.Runnable
                public final void run() {
                    i.f.b(i.this, view, aVar);
                }
            });
            if (FragmentManager.K0(2)) {
                Objects.toString(this.f3581a);
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
            s5.h.f(animation, "animation");
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            s5.h.f(animation, "animation");
            if (FragmentManager.K0(2)) {
                Objects.toString(this.f3581a);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(ViewGroup viewGroup) {
        super(viewGroup);
        s5.h.f(viewGroup, "container");
    }

    private final void D(p0.c cVar) {
        View view = cVar.h().mView;
        p0.c.b g6 = cVar.g();
        s5.h.e(view, "view");
        g6.b(view);
    }

    private final void E(ArrayList arrayList, View view) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (androidx.core.view.r.a(viewGroup)) {
                if (!arrayList.contains(view)) {
                    arrayList.add(view);
                    return;
                }
                return;
            }
            int childCount = viewGroup.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = viewGroup.getChildAt(i6);
                if (childAt.getVisibility() == 0) {
                    s5.h.e(childAt, "child");
                    E(arrayList, childAt);
                }
            }
            return;
        }
        if (!arrayList.contains(view)) {
            arrayList.add(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F(List list, p0.c cVar, i iVar) {
        s5.h.f(list, "$awaitingContainerChanges");
        s5.h.f(cVar, "$operation");
        s5.h.f(iVar, "this$0");
        if (list.contains(cVar)) {
            list.remove(cVar);
            iVar.D(cVar);
        }
    }

    private final void G(Map map, View view) {
        String K = ViewCompat.K(view);
        if (K != null) {
            map.put(K, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = viewGroup.getChildAt(i6);
                if (childAt.getVisibility() == 0) {
                    s5.h.e(childAt, "child");
                    G(map, childAt);
                }
            }
        }
    }

    private final void H(k.a aVar, Collection collection) {
        Set entrySet = aVar.entrySet();
        s5.h.e(entrySet, "entries");
        kotlin.collections.m.A(entrySet, new d(collection));
    }

    private final void I(List list, List list2, boolean z6, Map map) {
        boolean z7;
        Context context = q().getContext();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        int i6 = 0;
        boolean z8 = false;
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (aVar.d()) {
                aVar.a();
            } else {
                s5.h.e(context, "context");
                r.a e6 = aVar.e(context);
                if (e6 == null) {
                    aVar.a();
                } else {
                    final Animator animator = e6.f3682b;
                    if (animator == null) {
                        arrayList.add(aVar);
                    } else {
                        final p0.c b7 = aVar.b();
                        Fragment h6 = b7.h();
                        if (s5.h.a(map.get(b7), Boolean.TRUE)) {
                            if (FragmentManager.K0(2)) {
                                Objects.toString(h6);
                            }
                            aVar.a();
                        } else {
                            if (b7.g() == p0.c.b.GONE) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            if (z7) {
                                list2.remove(b7);
                            }
                            View view = h6.mView;
                            q().startViewTransition(view);
                            animator.addListener(new e(view, z7, b7, aVar));
                            animator.setTarget(view);
                            animator.start();
                            if (FragmentManager.K0(2)) {
                                b7.toString();
                            }
                            aVar.c().c(new CancellationSignal.OnCancelListener() { // from class: androidx.fragment.app.c
                                @Override // androidx.core.os.CancellationSignal.OnCancelListener
                                public final void onCancel() {
                                    i.J(animator, b7);
                                }
                            });
                            z8 = true;
                        }
                    }
                }
            }
        }
        int size = arrayList.size();
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            final a aVar2 = (a) obj;
            final p0.c b8 = aVar2.b();
            Fragment h7 = b8.h();
            if (z6) {
                if (FragmentManager.K0(2)) {
                    Objects.toString(h7);
                }
                aVar2.a();
            } else if (z8) {
                if (FragmentManager.K0(2)) {
                    Objects.toString(h7);
                }
                aVar2.a();
            } else {
                final View view2 = h7.mView;
                s5.h.e(context, "context");
                r.a e7 = aVar2.e(context);
                if (e7 != null) {
                    Animation animation = e7.f3681a;
                    if (animation != null) {
                        if (b8.g() != p0.c.b.REMOVED) {
                            view2.startAnimation(animation);
                            aVar2.a();
                        } else {
                            q().startViewTransition(view2);
                            r.b bVar = new r.b(animation, q(), view2);
                            bVar.setAnimationListener(new f(b8, this, view2, aVar2));
                            view2.startAnimation(bVar);
                            if (FragmentManager.K0(2)) {
                                b8.toString();
                            }
                        }
                        aVar2.c().c(new CancellationSignal.OnCancelListener() { // from class: androidx.fragment.app.d
                            @Override // androidx.core.os.CancellationSignal.OnCancelListener
                            public final void onCancel() {
                                i.K(view2, this, aVar2, b8);
                            }
                        });
                    } else {
                        throw new IllegalStateException("Required value was null.");
                    }
                } else {
                    throw new IllegalStateException("Required value was null.");
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J(Animator animator, p0.c cVar) {
        s5.h.f(cVar, "$operation");
        animator.end();
        if (FragmentManager.K0(2)) {
            Objects.toString(cVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K(View view, i iVar, a aVar, p0.c cVar) {
        s5.h.f(iVar, "this$0");
        s5.h.f(aVar, "$animationInfo");
        s5.h.f(cVar, "$operation");
        view.clearAnimation();
        iVar.q().endViewTransition(view);
        aVar.a();
        if (FragmentManager.K0(2)) {
            Objects.toString(cVar);
        }
    }

    private final Map L(List list, List list2, final boolean z6, final p0.c cVar, final p0.c cVar2) {
        Object obj;
        ArrayList arrayList;
        Object obj2;
        Object obj3;
        View view;
        Object obj4;
        LinkedHashMap linkedHashMap;
        boolean z7;
        ArrayList arrayList2;
        View view2;
        ArrayList arrayList3;
        Object obj5;
        p0.c cVar3;
        ArrayList arrayList4;
        LinkedHashMap linkedHashMap2;
        View view3;
        g5.k a7;
        int i6;
        View view4;
        final View view5;
        i iVar = this;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        ArrayList arrayList5 = new ArrayList();
        for (Object obj6 : list) {
            if (!((c) obj6).d()) {
                arrayList5.add(obj6);
            }
        }
        ArrayList arrayList6 = new ArrayList();
        int size = arrayList5.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj7 = arrayList5.get(i7);
            i7++;
            if (((c) obj7).e() != null) {
                arrayList6.add(obj7);
            }
        }
        int size2 = arrayList6.size();
        final k0 k0Var = null;
        int i8 = 0;
        while (i8 < size2) {
            Object obj8 = arrayList6.get(i8);
            i8++;
            c cVar4 = (c) obj8;
            k0 e6 = cVar4.e();
            if (k0Var != null && e6 != k0Var) {
                throw new IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + cVar4.b().h() + " returned Transition " + cVar4.h() + " which uses a different Transition type than other Fragments.").toString());
            }
            k0Var = e6;
        }
        if (k0Var == null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                c cVar5 = (c) it.next();
                linkedHashMap3.put(cVar5.b(), Boolean.FALSE);
                cVar5.a();
            }
        } else {
            View view6 = new View(iVar.q().getContext());
            final Rect rect = new Rect();
            ArrayList arrayList7 = new ArrayList();
            ArrayList arrayList8 = new ArrayList();
            k.a aVar = new k.a();
            Iterator it2 = list.iterator();
            Object obj9 = null;
            View view7 = null;
            boolean z8 = false;
            while (true) {
                obj = obj9;
                if (!it2.hasNext()) {
                    break;
                }
                c cVar6 = (c) it2.next();
                if (!cVar6.i() || cVar == null || cVar2 == null) {
                    arrayList4 = arrayList8;
                    linkedHashMap2 = linkedHashMap3;
                    view3 = view6;
                    arrayList7 = arrayList7;
                    obj9 = obj;
                    view7 = view7;
                    aVar = aVar;
                } else {
                    Object u6 = k0Var.u(k0Var.f(cVar6.g()));
                    ArrayList<String> sharedElementSourceNames = cVar2.h().getSharedElementSourceNames();
                    s5.h.e(sharedElementSourceNames, "lastIn.fragment.sharedElementSourceNames");
                    ArrayList<String> sharedElementSourceNames2 = cVar.h().getSharedElementSourceNames();
                    s5.h.e(sharedElementSourceNames2, "firstOut.fragment.sharedElementSourceNames");
                    ArrayList<String> sharedElementTargetNames = cVar.h().getSharedElementTargetNames();
                    View view8 = view7;
                    s5.h.e(sharedElementTargetNames, "firstOut.fragment.sharedElementTargetNames");
                    int size3 = sharedElementTargetNames.size();
                    LinkedHashMap linkedHashMap4 = linkedHashMap3;
                    int i9 = 0;
                    while (i9 < size3) {
                        int i10 = size3;
                        int indexOf = sharedElementSourceNames.indexOf(sharedElementTargetNames.get(i9));
                        ArrayList<String> arrayList9 = sharedElementTargetNames;
                        if (indexOf != -1) {
                            sharedElementSourceNames.set(indexOf, sharedElementSourceNames2.get(i9));
                        }
                        i9++;
                        size3 = i10;
                        sharedElementTargetNames = arrayList9;
                    }
                    ArrayList<String> sharedElementTargetNames2 = cVar2.h().getSharedElementTargetNames();
                    s5.h.e(sharedElementTargetNames2, "lastIn.fragment.sharedElementTargetNames");
                    if (!z6) {
                        cVar.h().getExitTransitionCallback();
                        cVar2.h().getEnterTransitionCallback();
                        a7 = g5.o.a(null, null);
                    } else {
                        cVar.h().getEnterTransitionCallback();
                        cVar2.h().getExitTransitionCallback();
                        a7 = g5.o.a(null, null);
                    }
                    android.support.v4.media.session.a.a(a7.a());
                    android.support.v4.media.session.a.a(a7.b());
                    int i11 = 0;
                    for (int size4 = sharedElementSourceNames.size(); i11 < size4; size4 = size4) {
                        aVar.put(sharedElementSourceNames.get(i11), sharedElementTargetNames2.get(i11));
                        i11++;
                    }
                    if (FragmentManager.K0(2)) {
                        int size5 = sharedElementTargetNames2.size();
                        for (int i12 = 0; i12 < size5; i12++) {
                            sharedElementTargetNames2.get(i12);
                        }
                        int size6 = sharedElementSourceNames.size();
                        for (int i13 = 0; i13 < size6; i13++) {
                            sharedElementSourceNames.get(i13);
                        }
                    }
                    k.a aVar2 = new k.a();
                    View view9 = cVar.h().mView;
                    s5.h.e(view9, "firstOut.fragment.mView");
                    iVar.G(aVar2, view9);
                    aVar2.o(sharedElementSourceNames);
                    aVar.o(aVar2.keySet());
                    final k.a aVar3 = new k.a();
                    View view10 = cVar2.h().mView;
                    View view11 = view6;
                    s5.h.e(view10, "lastIn.fragment.mView");
                    iVar.G(aVar3, view10);
                    aVar3.o(sharedElementTargetNames2);
                    aVar3.o(aVar.values());
                    i0.c(aVar, aVar3);
                    Set keySet = aVar.keySet();
                    s5.h.e(keySet, "sharedElementNameMapping.keys");
                    iVar.H(aVar2, keySet);
                    Collection values = aVar.values();
                    s5.h.e(values, "sharedElementNameMapping.values");
                    iVar.H(aVar3, values);
                    if (aVar.isEmpty()) {
                        arrayList7.clear();
                        arrayList8.clear();
                        view7 = view8;
                        linkedHashMap3 = linkedHashMap4;
                        view6 = view11;
                        obj9 = null;
                    } else {
                        k.a aVar4 = aVar;
                        i0.a(cVar2.h(), cVar.h(), z6, aVar2, true);
                        androidx.core.view.n.a(iVar.q(), new Runnable() { // from class: androidx.fragment.app.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                i.P(p0.c.this, cVar, z6, aVar3);
                            }
                        });
                        arrayList7.addAll(aVar2.values());
                        if (sharedElementSourceNames.isEmpty()) {
                            i6 = 0;
                            view4 = view8;
                        } else {
                            i6 = 0;
                            view4 = (View) aVar2.get(sharedElementSourceNames.get(0));
                            k0Var.p(u6, view4);
                        }
                        arrayList8.addAll(aVar3.values());
                        if (!sharedElementTargetNames2.isEmpty() && (view5 = (View) aVar3.get(sharedElementTargetNames2.get(i6))) != null) {
                            androidx.core.view.n.a(iVar.q(), new Runnable() { // from class: androidx.fragment.app.f
                                @Override // java.lang.Runnable
                                public final void run() {
                                    i.M(k0.this, view5, rect);
                                }
                            });
                            z8 = true;
                        }
                        view3 = view11;
                        k0Var.s(u6, view3, arrayList7);
                        ArrayList arrayList10 = arrayList8;
                        k0Var.n(u6, null, null, null, null, u6, arrayList10);
                        arrayList4 = arrayList10;
                        Boolean bool = Boolean.TRUE;
                        linkedHashMap2 = linkedHashMap4;
                        linkedHashMap2.put(cVar, bool);
                        linkedHashMap2.put(cVar2, bool);
                        view7 = view4;
                        obj9 = u6;
                        aVar = aVar4;
                        arrayList7 = arrayList7;
                    }
                }
                view6 = view3;
                linkedHashMap3 = linkedHashMap2;
                arrayList8 = arrayList4;
            }
            k.a aVar5 = aVar;
            ArrayList arrayList11 = arrayList8;
            View view12 = view7;
            boolean z9 = true;
            LinkedHashMap linkedHashMap5 = linkedHashMap3;
            View view13 = view6;
            ArrayList arrayList12 = arrayList7;
            ArrayList arrayList13 = new ArrayList();
            Iterator it3 = list.iterator();
            Object obj10 = null;
            Object obj11 = null;
            while (it3.hasNext()) {
                c cVar7 = (c) it3.next();
                if (cVar7.d()) {
                    linkedHashMap5.put(cVar7.b(), Boolean.FALSE);
                    cVar7.a();
                } else {
                    Object f6 = k0Var.f(cVar7.h());
                    p0.c b7 = cVar7.b();
                    boolean z10 = (obj == null || !(b7 == cVar || b7 == cVar2)) ? false : z9;
                    if (f6 != null) {
                        LinkedHashMap linkedHashMap6 = linkedHashMap5;
                        final ArrayList arrayList14 = new ArrayList();
                        View view14 = b7.h().mView;
                        Iterator it4 = it3;
                        s5.h.e(view14, "operation.fragment.mView");
                        iVar.E(arrayList14, view14);
                        if (z10) {
                            if (b7 == cVar) {
                                arrayList14.removeAll(kotlin.collections.m.X(arrayList12));
                            } else {
                                arrayList14.removeAll(kotlin.collections.m.X(arrayList11));
                            }
                        }
                        if (arrayList14.isEmpty()) {
                            k0Var.a(f6, view13);
                            view = view13;
                            obj3 = obj10;
                            obj4 = obj11;
                            obj2 = f6;
                            cVar3 = b7;
                            linkedHashMap = linkedHashMap6;
                            z7 = true;
                            arrayList2 = arrayList11;
                            view2 = view12;
                            arrayList3 = arrayList12;
                            obj5 = obj;
                        } else {
                            k0Var.b(f6, arrayList14);
                            Object obj12 = obj10;
                            obj2 = f6;
                            obj3 = obj12;
                            view = view13;
                            obj4 = obj11;
                            linkedHashMap = linkedHashMap6;
                            z7 = true;
                            arrayList2 = arrayList11;
                            view2 = view12;
                            arrayList3 = arrayList12;
                            obj5 = obj;
                            k0Var.n(obj2, obj2, arrayList14, null, null, null, null);
                            if (b7.g() == p0.c.b.GONE) {
                                cVar3 = b7;
                                list2.remove(cVar3);
                                ArrayList arrayList15 = new ArrayList(arrayList14);
                                arrayList15.remove(cVar3.h().mView);
                                k0Var.m(obj2, cVar3.h().mView, arrayList15);
                                androidx.core.view.n.a(q(), new Runnable() { // from class: androidx.fragment.app.g
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        i.N(arrayList14);
                                    }
                                });
                            } else {
                                cVar3 = b7;
                            }
                        }
                        if (cVar3.g() == p0.c.b.VISIBLE) {
                            arrayList13.addAll(arrayList14);
                            if (z8) {
                                k0Var.o(obj2, rect);
                            }
                        } else {
                            k0Var.p(obj2, view2);
                        }
                        linkedHashMap.put(cVar3, Boolean.TRUE);
                        if (cVar7.j()) {
                            obj10 = k0Var.k(obj3, obj2, null);
                            it3 = it4;
                            obj11 = obj4;
                            linkedHashMap5 = linkedHashMap;
                            obj = obj5;
                            z9 = z7;
                            arrayList12 = arrayList3;
                            view13 = view;
                            iVar = this;
                        } else {
                            obj11 = k0Var.k(obj4, obj2, null);
                            iVar = this;
                            linkedHashMap5 = linkedHashMap;
                            obj = obj5;
                            obj10 = obj3;
                            z9 = z7;
                            arrayList12 = arrayList3;
                            view13 = view;
                            it3 = it4;
                        }
                        view12 = view2;
                        arrayList11 = arrayList2;
                    } else if (!z10) {
                        linkedHashMap5.put(b7, Boolean.FALSE);
                        cVar7.a();
                    }
                }
            }
            ArrayList arrayList16 = arrayList12;
            ArrayList arrayList17 = arrayList11;
            boolean z11 = z9;
            linkedHashMap3 = linkedHashMap5;
            Object obj13 = obj;
            Object j6 = k0Var.j(obj10, obj11, obj13);
            if (j6 != null) {
                ArrayList arrayList18 = new ArrayList();
                for (Object obj14 : list) {
                    if (!((c) obj14).d()) {
                        arrayList18.add(obj14);
                    }
                }
                int size7 = arrayList18.size();
                int i14 = 0;
                while (i14 < size7) {
                    Object obj15 = arrayList18.get(i14);
                    i14++;
                    final c cVar8 = (c) obj15;
                    Object h6 = cVar8.h();
                    final p0.c b8 = cVar8.b();
                    boolean z12 = (obj13 == null || !(b8 == cVar || b8 == cVar2)) ? false : z11;
                    if (h6 != null || z12) {
                        if (!ViewCompat.U(q())) {
                            if (FragmentManager.K0(2)) {
                                Objects.toString(q());
                                Objects.toString(b8);
                            }
                            cVar8.a();
                        } else {
                            k0Var.q(cVar8.b().h(), j6, cVar8.c(), new Runnable() { // from class: androidx.fragment.app.h
                                @Override // java.lang.Runnable
                                public final void run() {
                                    i.O(i.c.this, b8);
                                }
                            });
                        }
                    }
                }
                if (ViewCompat.U(q())) {
                    i0.d(arrayList13, 4);
                    ArrayList l6 = k0Var.l(arrayList17);
                    if (FragmentManager.K0(2)) {
                        int size8 = arrayList16.size();
                        int i15 = 0;
                        while (i15 < size8) {
                            Object obj16 = arrayList16.get(i15);
                            i15++;
                            s5.h.e(obj16, "sharedElementFirstOutViews");
                            View view15 = (View) obj16;
                            Objects.toString(view15);
                            ViewCompat.K(view15);
                        }
                        arrayList = arrayList16;
                        int size9 = arrayList17.size();
                        int i16 = 0;
                        while (i16 < size9) {
                            Object obj17 = arrayList17.get(i16);
                            i16++;
                            s5.h.e(obj17, "sharedElementLastInViews");
                            View view16 = (View) obj17;
                            Objects.toString(view16);
                            ViewCompat.K(view16);
                        }
                    } else {
                        arrayList = arrayList16;
                    }
                    k0Var.c(q(), j6);
                    k0Var.r(q(), arrayList, arrayList17, l6, aVar5);
                    i0.d(arrayList13, 0);
                    k0Var.t(obj13, arrayList, arrayList17);
                    return linkedHashMap3;
                }
            }
        }
        return linkedHashMap3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M(k0 k0Var, View view, Rect rect) {
        s5.h.f(k0Var, "$impl");
        s5.h.f(rect, "$lastInEpicenterRect");
        k0Var.h(view, rect);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N(ArrayList arrayList) {
        s5.h.f(arrayList, "$transitioningViews");
        i0.d(arrayList, 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O(c cVar, p0.c cVar2) {
        s5.h.f(cVar, "$transitionInfo");
        s5.h.f(cVar2, "$operation");
        cVar.a();
        if (FragmentManager.K0(2)) {
            Objects.toString(cVar2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P(p0.c cVar, p0.c cVar2, boolean z6, k.a aVar) {
        s5.h.f(aVar, "$lastInViews");
        i0.a(cVar.h(), cVar2.h(), z6, aVar, false);
    }

    private final void Q(List list) {
        Fragment h6 = ((p0.c) kotlin.collections.m.M(list)).h();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            p0.c cVar = (p0.c) it.next();
            cVar.h().mAnimationInfo.f3401c = h6.mAnimationInfo.f3401c;
            cVar.h().mAnimationInfo.f3402d = h6.mAnimationInfo.f3402d;
            cVar.h().mAnimationInfo.f3403e = h6.mAnimationInfo.f3403e;
            cVar.h().mAnimationInfo.f3404f = h6.mAnimationInfo.f3404f;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object] */
    @Override // androidx.fragment.app.p0
    public void j(List list, boolean z6) {
        p0.c cVar;
        p0.c cVar2;
        s5.h.f(list, "operations");
        Iterator it = list.iterator();
        while (true) {
            cVar = null;
            if (it.hasNext()) {
                cVar2 = it.next();
                p0.c cVar3 = (p0.c) cVar2;
                p0.c.b.a aVar = p0.c.b.f3670b;
                View view = cVar3.h().mView;
                s5.h.e(view, "operation.fragment.mView");
                p0.c.b a7 = aVar.a(view);
                p0.c.b bVar = p0.c.b.VISIBLE;
                if (a7 == bVar && cVar3.g() != bVar) {
                    break;
                }
            } else {
                cVar2 = 0;
                break;
            }
        }
        p0.c cVar4 = cVar2;
        ListIterator listIterator = list.listIterator(list.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                break;
            }
            ?? previous = listIterator.previous();
            p0.c cVar5 = (p0.c) previous;
            p0.c.b.a aVar2 = p0.c.b.f3670b;
            View view2 = cVar5.h().mView;
            s5.h.e(view2, "operation.fragment.mView");
            p0.c.b a8 = aVar2.a(view2);
            p0.c.b bVar2 = p0.c.b.VISIBLE;
            if (a8 != bVar2 && cVar5.g() == bVar2) {
                cVar = previous;
                break;
            }
        }
        p0.c cVar6 = cVar;
        if (FragmentManager.K0(2)) {
            Objects.toString(cVar4);
            Objects.toString(cVar6);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        final List V = kotlin.collections.m.V(list);
        Q(list);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            final p0.c cVar7 = (p0.c) it2.next();
            CancellationSignal cancellationSignal = new CancellationSignal();
            cVar7.l(cancellationSignal);
            arrayList.add(new a(cVar7, cancellationSignal, z6));
            CancellationSignal cancellationSignal2 = new CancellationSignal();
            cVar7.l(cancellationSignal2);
            boolean z7 = false;
            if (z6) {
                if (cVar7 != cVar4) {
                    arrayList2.add(new c(cVar7, cancellationSignal2, z6, z7));
                    cVar7.c(new Runnable() { // from class: androidx.fragment.app.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            i.F(V, cVar7, this);
                        }
                    });
                }
                z7 = true;
                arrayList2.add(new c(cVar7, cancellationSignal2, z6, z7));
                cVar7.c(new Runnable() { // from class: androidx.fragment.app.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        i.F(V, cVar7, this);
                    }
                });
            } else {
                if (cVar7 != cVar6) {
                    arrayList2.add(new c(cVar7, cancellationSignal2, z6, z7));
                    cVar7.c(new Runnable() { // from class: androidx.fragment.app.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            i.F(V, cVar7, this);
                        }
                    });
                }
                z7 = true;
                arrayList2.add(new c(cVar7, cancellationSignal2, z6, z7));
                cVar7.c(new Runnable() { // from class: androidx.fragment.app.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        i.F(V, cVar7, this);
                    }
                });
            }
        }
        Map L = L(arrayList2, V, z6, cVar4, cVar6);
        I(arrayList, V, L.containsValue(Boolean.TRUE), L);
        Iterator it3 = V.iterator();
        while (it3.hasNext()) {
            D((p0.c) it3.next());
        }
        V.clear();
        if (FragmentManager.K0(2)) {
            Objects.toString(cVar4);
            Objects.toString(cVar6);
        }
    }
}
