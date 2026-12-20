package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.core.os.e;
import androidx.core.view.g0;
import androidx.core.view.k0;
import androidx.core.view.n0;
import androidx.fragment.app.c0;
import androidx.fragment.app.f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
class c extends c0 {

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f3509a;

        static {
            int[] iArr = new int[c0.e.c.values().length];
            f3509a = iArr;
            try {
                iArr[c0.e.c.GONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3509a[c0.e.c.INVISIBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3509a[c0.e.c.REMOVED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3509a[c0.e.c.VISIBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f3510a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ c0.e f3511b;

        b(List list, c0.e eVar) {
            this.f3510a = list;
            this.f3511b = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f3510a.contains(this.f3511b)) {
                this.f3510a.remove(this.f3511b);
                c.this.s(this.f3511b);
            }
        }
    }

    /* renamed from: androidx.fragment.app.c$c, reason: collision with other inner class name */
    class C0053c extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewGroup f3513a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f3514b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f3515c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ c0.e f3516d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ k f3517e;

        C0053c(ViewGroup viewGroup, View view, boolean z10, c0.e eVar, k kVar) {
            this.f3513a = viewGroup;
            this.f3514b = view;
            this.f3515c = z10;
            this.f3516d = eVar;
            this.f3517e = kVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f3513a.endViewTransition(this.f3514b);
            if (this.f3515c) {
                this.f3516d.e().a(this.f3514b);
            }
            this.f3517e.a();
        }
    }

    class d implements e.b {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Animator f3519a;

        d(Animator animator) {
            this.f3519a = animator;
        }

        @Override // androidx.core.os.e.b
        public void onCancel() {
            this.f3519a.end();
        }
    }

    class e implements Animation.AnimationListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewGroup f3521a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f3522b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ k f3523c;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                e eVar = e.this;
                eVar.f3521a.endViewTransition(eVar.f3522b);
                e.this.f3523c.a();
            }
        }

        e(ViewGroup viewGroup, View view, k kVar) {
            this.f3521a = viewGroup;
            this.f3522b = view;
            this.f3523c = kVar;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.f3521a.post(new a());
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    class f implements e.b {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f3526a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewGroup f3527b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ k f3528c;

        f(View view, ViewGroup viewGroup, k kVar) {
            this.f3526a = view;
            this.f3527b = viewGroup;
            this.f3528c = kVar;
        }

        @Override // androidx.core.os.e.b
        public void onCancel() {
            this.f3526a.clearAnimation();
            this.f3527b.endViewTransition(this.f3526a);
            this.f3528c.a();
        }
    }

    class g implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ c0.e f3530a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ c0.e f3531b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f3532c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.collection.a f3533d;

        g(c0.e eVar, c0.e eVar2, boolean z10, androidx.collection.a aVar) {
            this.f3530a = eVar;
            this.f3531b = eVar2;
            this.f3532c = z10;
            this.f3533d = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            x.f(this.f3530a.f(), this.f3531b.f(), this.f3532c, this.f3533d, false);
        }
    }

    class h implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ z f3535a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f3536b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Rect f3537c;

        h(z zVar, View view, Rect rect) {
            this.f3535a = zVar;
            this.f3536b = view;
            this.f3537c = rect;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f3535a.k(this.f3536b, this.f3537c);
        }
    }

    class i implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f3539a;

        i(ArrayList arrayList) {
            this.f3539a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            x.A(this.f3539a, 4);
        }
    }

    class j implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ m f3541a;

        j(m mVar) {
            this.f3541a = mVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f3541a.a();
        }
    }

    private static class k extends l {

        /* renamed from: c, reason: collision with root package name */
        private boolean f3543c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f3544d;

        /* renamed from: e, reason: collision with root package name */
        private f.d f3545e;

        k(c0.e eVar, androidx.core.os.e eVar2, boolean z10) {
            super(eVar, eVar2);
            this.f3544d = false;
            this.f3543c = z10;
        }

        f.d e(Context context) {
            if (this.f3544d) {
                return this.f3545e;
            }
            f.d c10 = androidx.fragment.app.f.c(context, b().f(), b().e() == c0.e.c.VISIBLE, this.f3543c);
            this.f3545e = c10;
            this.f3544d = true;
            return c10;
        }
    }

    private static class l {

        /* renamed from: a, reason: collision with root package name */
        private final c0.e f3546a;

        /* renamed from: b, reason: collision with root package name */
        private final androidx.core.os.e f3547b;

        l(c0.e eVar, androidx.core.os.e eVar2) {
            this.f3546a = eVar;
            this.f3547b = eVar2;
        }

        void a() {
            this.f3546a.d(this.f3547b);
        }

        c0.e b() {
            return this.f3546a;
        }

        androidx.core.os.e c() {
            return this.f3547b;
        }

        boolean d() {
            c0.e.c cVar;
            c0.e.c c10 = c0.e.c.c(this.f3546a.f().mView);
            c0.e.c e10 = this.f3546a.e();
            return c10 == e10 || !(c10 == (cVar = c0.e.c.VISIBLE) || e10 == cVar);
        }
    }

    private static class m extends l {

        /* renamed from: c, reason: collision with root package name */
        private final Object f3548c;

        /* renamed from: d, reason: collision with root package name */
        private final boolean f3549d;

        /* renamed from: e, reason: collision with root package name */
        private final Object f3550e;

        m(c0.e eVar, androidx.core.os.e eVar2, boolean z10, boolean z11) {
            super(eVar, eVar2);
            boolean z12;
            Object obj;
            if (eVar.e() == c0.e.c.VISIBLE) {
                Fragment f10 = eVar.f();
                this.f3548c = z10 ? f10.getReenterTransition() : f10.getEnterTransition();
                Fragment f11 = eVar.f();
                z12 = z10 ? f11.getAllowReturnTransitionOverlap() : f11.getAllowEnterTransitionOverlap();
            } else {
                Fragment f12 = eVar.f();
                this.f3548c = z10 ? f12.getReturnTransition() : f12.getExitTransition();
                z12 = true;
            }
            this.f3549d = z12;
            if (z11) {
                Fragment f13 = eVar.f();
                obj = z10 ? f13.getSharedElementReturnTransition() : f13.getSharedElementEnterTransition();
            } else {
                obj = null;
            }
            this.f3550e = obj;
        }

        private z f(Object obj) {
            if (obj == null) {
                return null;
            }
            z zVar = x.f3746b;
            if (zVar != null && zVar.e(obj)) {
                return zVar;
            }
            z zVar2 = x.f3747c;
            if (zVar2 != null && zVar2.e(obj)) {
                return zVar2;
            }
            throw new IllegalArgumentException("Transition " + obj + " for fragment " + b().f() + " is not a valid framework Transition or AndroidX Transition");
        }

        z e() {
            z f10 = f(this.f3548c);
            z f11 = f(this.f3550e);
            if (f10 == null || f11 == null || f10 == f11) {
                return f10 != null ? f10 : f11;
            }
            throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + b().f() + " returned Transition " + this.f3548c + " which uses a different Transition  type than its shared element transition " + this.f3550e);
        }

        public Object g() {
            return this.f3550e;
        }

        Object h() {
            return this.f3548c;
        }

        public boolean i() {
            return this.f3550e != null;
        }

        boolean j() {
            return this.f3549d;
        }
    }

    c(ViewGroup viewGroup) {
        super(viewGroup);
    }

    private void w(List list, List list2, boolean z10, Map map) {
        StringBuilder sb2;
        String str;
        f.d e10;
        ViewGroup m10 = m();
        Context context = m10.getContext();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        boolean z11 = false;
        while (it.hasNext()) {
            k kVar = (k) it.next();
            if (kVar.d() || (e10 = kVar.e(context)) == null) {
                kVar.a();
            } else {
                Animator animator = e10.f3601b;
                if (animator == null) {
                    arrayList.add(kVar);
                } else {
                    c0.e b10 = kVar.b();
                    Fragment f10 = b10.f();
                    if (Boolean.TRUE.equals(map.get(b10))) {
                        if (n.F0(2)) {
                            Log.v("FragmentManager", "Ignoring Animator set on " + f10 + " as this Fragment was involved in a Transition.");
                        }
                        kVar.a();
                    } else {
                        boolean z12 = b10.e() == c0.e.c.GONE;
                        if (z12) {
                            list2.remove(b10);
                        }
                        View view = f10.mView;
                        m10.startViewTransition(view);
                        animator.addListener(new C0053c(m10, view, z12, b10, kVar));
                        animator.setTarget(view);
                        animator.start();
                        kVar.c().d(new d(animator));
                        z11 = true;
                    }
                }
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            k kVar2 = (k) it2.next();
            c0.e b11 = kVar2.b();
            Fragment f11 = b11.f();
            if (z10) {
                if (n.F0(2)) {
                    sb2 = new StringBuilder();
                    sb2.append("Ignoring Animation set on ");
                    sb2.append(f11);
                    str = " as Animations cannot run alongside Transitions.";
                    sb2.append(str);
                    Log.v("FragmentManager", sb2.toString());
                }
                kVar2.a();
            } else if (z11) {
                if (n.F0(2)) {
                    sb2 = new StringBuilder();
                    sb2.append("Ignoring Animation set on ");
                    sb2.append(f11);
                    str = " as Animations cannot run alongside Animators.";
                    sb2.append(str);
                    Log.v("FragmentManager", sb2.toString());
                }
                kVar2.a();
            } else {
                View view2 = f11.mView;
                Animation animation = (Animation) androidx.core.util.h.g(((f.d) androidx.core.util.h.g(kVar2.e(context))).f3600a);
                if (b11.e() != c0.e.c.REMOVED) {
                    view2.startAnimation(animation);
                    kVar2.a();
                } else {
                    m10.startViewTransition(view2);
                    f.e eVar = new f.e(animation, m10, view2);
                    eVar.setAnimationListener(new e(m10, view2, kVar2));
                    view2.startAnimation(eVar);
                }
                kVar2.c().d(new f(view2, m10, kVar2));
            }
        }
    }

    private Map x(List list, List list2, boolean z10, c0.e eVar, c0.e eVar2) {
        View view;
        Object obj;
        ArrayList arrayList;
        Object obj2;
        ArrayList arrayList2;
        c0.e eVar3;
        c0.e eVar4;
        View view2;
        Object n10;
        androidx.collection.a aVar;
        ArrayList arrayList3;
        c0.e eVar5;
        ArrayList arrayList4;
        Rect rect;
        View view3;
        z zVar;
        c0.e eVar6;
        View view4;
        boolean z11 = z10;
        c0.e eVar7 = eVar;
        c0.e eVar8 = eVar2;
        HashMap hashMap = new HashMap();
        Iterator it = list.iterator();
        z zVar2 = null;
        while (it.hasNext()) {
            m mVar = (m) it.next();
            if (!mVar.d()) {
                z e10 = mVar.e();
                if (zVar2 == null) {
                    zVar2 = e10;
                } else if (e10 != null && zVar2 != e10) {
                    throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + mVar.b().f() + " returned Transition " + mVar.h() + " which uses a different Transition  type than other Fragments.");
                }
            }
        }
        if (zVar2 == null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                m mVar2 = (m) it2.next();
                hashMap.put(mVar2.b(), Boolean.FALSE);
                mVar2.a();
            }
            return hashMap;
        }
        View view5 = new View(m().getContext());
        Rect rect2 = new Rect();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        androidx.collection.a aVar2 = new androidx.collection.a();
        Iterator it3 = list.iterator();
        Object obj3 = null;
        View view6 = null;
        boolean z12 = false;
        while (it3.hasNext()) {
            m mVar3 = (m) it3.next();
            if (!mVar3.i() || eVar7 == null || eVar8 == null) {
                aVar = aVar2;
                arrayList3 = arrayList6;
                eVar5 = eVar7;
                arrayList4 = arrayList5;
                rect = rect2;
                view3 = view5;
                zVar = zVar2;
                eVar6 = eVar8;
                view6 = view6;
            } else {
                Object B = zVar2.B(zVar2.g(mVar3.g()));
                ArrayList<String> sharedElementSourceNames = eVar2.f().getSharedElementSourceNames();
                ArrayList<String> sharedElementSourceNames2 = eVar.f().getSharedElementSourceNames();
                ArrayList<String> sharedElementTargetNames = eVar.f().getSharedElementTargetNames();
                View view7 = view6;
                int i10 = 0;
                while (i10 < sharedElementTargetNames.size()) {
                    int indexOf = sharedElementSourceNames.indexOf(sharedElementTargetNames.get(i10));
                    ArrayList<String> arrayList7 = sharedElementTargetNames;
                    if (indexOf != -1) {
                        sharedElementSourceNames.set(indexOf, sharedElementSourceNames2.get(i10));
                    }
                    i10++;
                    sharedElementTargetNames = arrayList7;
                }
                ArrayList<String> sharedElementTargetNames2 = eVar2.f().getSharedElementTargetNames();
                Fragment f10 = eVar.f();
                if (z11) {
                    f10.getEnterTransitionCallback();
                    eVar2.f().getExitTransitionCallback();
                } else {
                    f10.getExitTransitionCallback();
                    eVar2.f().getEnterTransitionCallback();
                }
                int i11 = 0;
                for (int size = sharedElementSourceNames.size(); i11 < size; size = size) {
                    aVar2.put(sharedElementSourceNames.get(i11), sharedElementTargetNames2.get(i11));
                    i11++;
                }
                androidx.collection.a aVar3 = new androidx.collection.a();
                u(aVar3, eVar.f().mView);
                aVar3.o(sharedElementSourceNames);
                aVar2.o(aVar3.keySet());
                androidx.collection.a aVar4 = new androidx.collection.a();
                u(aVar4, eVar2.f().mView);
                aVar4.o(sharedElementTargetNames2);
                aVar4.o(aVar2.values());
                x.x(aVar2, aVar4);
                v(aVar3, aVar2.keySet());
                v(aVar4, aVar2.values());
                if (aVar2.isEmpty()) {
                    arrayList5.clear();
                    arrayList6.clear();
                    aVar = aVar2;
                    arrayList3 = arrayList6;
                    eVar5 = eVar7;
                    arrayList4 = arrayList5;
                    rect = rect2;
                    view3 = view5;
                    zVar = zVar2;
                    view6 = view7;
                    obj3 = null;
                    eVar6 = eVar8;
                } else {
                    x.f(eVar2.f(), eVar.f(), z11, aVar3, true);
                    aVar = aVar2;
                    ArrayList arrayList8 = arrayList6;
                    g0.a(m(), new g(eVar2, eVar, z10, aVar4));
                    arrayList5.addAll(aVar3.values());
                    if (sharedElementSourceNames.isEmpty()) {
                        view6 = view7;
                    } else {
                        view6 = (View) aVar3.get((String) sharedElementSourceNames.get(0));
                        zVar2.v(B, view6);
                    }
                    arrayList3 = arrayList8;
                    arrayList3.addAll(aVar4.values());
                    if (!sharedElementTargetNames2.isEmpty() && (view4 = (View) aVar4.get((String) sharedElementTargetNames2.get(0))) != null) {
                        g0.a(m(), new h(zVar2, view4, rect2));
                        z12 = true;
                    }
                    zVar2.z(B, view5, arrayList5);
                    arrayList4 = arrayList5;
                    rect = rect2;
                    view3 = view5;
                    zVar = zVar2;
                    zVar2.t(B, null, null, null, null, B, arrayList3);
                    Boolean bool = Boolean.TRUE;
                    eVar5 = eVar;
                    hashMap.put(eVar5, bool);
                    eVar6 = eVar2;
                    hashMap.put(eVar6, bool);
                    obj3 = B;
                }
            }
            eVar7 = eVar5;
            arrayList5 = arrayList4;
            rect2 = rect;
            view5 = view3;
            eVar8 = eVar6;
            aVar2 = aVar;
            z11 = z10;
            arrayList6 = arrayList3;
            zVar2 = zVar;
        }
        View view8 = view6;
        androidx.collection.a aVar5 = aVar2;
        ArrayList arrayList9 = arrayList6;
        c0.e eVar9 = eVar7;
        ArrayList arrayList10 = arrayList5;
        Rect rect3 = rect2;
        View view9 = view5;
        z zVar3 = zVar2;
        c0.e eVar10 = eVar8;
        ArrayList arrayList11 = new ArrayList();
        Iterator it4 = list.iterator();
        Object obj4 = null;
        Object obj5 = null;
        while (it4.hasNext()) {
            m mVar4 = (m) it4.next();
            if (mVar4.d()) {
                hashMap.put(mVar4.b(), Boolean.FALSE);
                mVar4.a();
            } else {
                Object g10 = zVar3.g(mVar4.h());
                c0.e b10 = mVar4.b();
                boolean z13 = obj3 != null && (b10 == eVar9 || b10 == eVar10);
                if (g10 == null) {
                    if (!z13) {
                        hashMap.put(b10, Boolean.FALSE);
                        mVar4.a();
                    }
                    arrayList2 = arrayList9;
                    arrayList = arrayList10;
                    view = view9;
                    n10 = obj4;
                    eVar3 = eVar10;
                    view2 = view8;
                } else {
                    ArrayList arrayList12 = new ArrayList();
                    Object obj6 = obj4;
                    t(arrayList12, b10.f().mView);
                    if (z13) {
                        if (b10 == eVar9) {
                            arrayList12.removeAll(arrayList10);
                        } else {
                            arrayList12.removeAll(arrayList9);
                        }
                    }
                    if (arrayList12.isEmpty()) {
                        zVar3.a(g10, view9);
                        arrayList2 = arrayList9;
                        arrayList = arrayList10;
                        view = view9;
                        eVar4 = b10;
                        obj2 = obj5;
                        eVar3 = eVar10;
                        obj = obj6;
                    } else {
                        zVar3.b(g10, arrayList12);
                        view = view9;
                        obj = obj6;
                        arrayList = arrayList10;
                        obj2 = obj5;
                        arrayList2 = arrayList9;
                        eVar3 = eVar10;
                        zVar3.t(g10, g10, arrayList12, null, null, null, null);
                        if (b10.e() == c0.e.c.GONE) {
                            eVar4 = b10;
                            list2.remove(eVar4);
                            ArrayList arrayList13 = new ArrayList(arrayList12);
                            arrayList13.remove(eVar4.f().mView);
                            zVar3.r(g10, eVar4.f().mView, arrayList13);
                            g0.a(m(), new i(arrayList12));
                        } else {
                            eVar4 = b10;
                        }
                    }
                    if (eVar4.e() == c0.e.c.VISIBLE) {
                        arrayList11.addAll(arrayList12);
                        if (z12) {
                            zVar3.u(g10, rect3);
                        }
                        view2 = view8;
                    } else {
                        view2 = view8;
                        zVar3.v(g10, view2);
                    }
                    hashMap.put(eVar4, Boolean.TRUE);
                    if (mVar4.j()) {
                        obj5 = zVar3.n(obj2, g10, null);
                        n10 = obj;
                    } else {
                        n10 = zVar3.n(obj, g10, null);
                        obj5 = obj2;
                    }
                }
                eVar10 = eVar3;
                obj4 = n10;
                view8 = view2;
                view9 = view;
                arrayList10 = arrayList;
                arrayList9 = arrayList2;
            }
        }
        ArrayList arrayList14 = arrayList9;
        ArrayList arrayList15 = arrayList10;
        c0.e eVar11 = eVar10;
        Object m10 = zVar3.m(obj5, obj4, obj3);
        Iterator it5 = list.iterator();
        while (it5.hasNext()) {
            m mVar5 = (m) it5.next();
            if (!mVar5.d()) {
                Object h10 = mVar5.h();
                c0.e b11 = mVar5.b();
                boolean z14 = obj3 != null && (b11 == eVar9 || b11 == eVar11);
                if (h10 != null || z14) {
                    if (k0.W(m())) {
                        zVar3.w(mVar5.b().f(), m10, mVar5.c(), new j(mVar5));
                    } else {
                        if (n.F0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Container " + m() + " has not been laid out. Completing operation " + b11);
                        }
                        mVar5.a();
                    }
                }
            }
        }
        if (!k0.W(m())) {
            return hashMap;
        }
        x.A(arrayList11, 4);
        ArrayList o10 = zVar3.o(arrayList14);
        zVar3.c(m(), m10);
        zVar3.y(m(), arrayList15, arrayList14, o10, aVar5);
        x.A(arrayList11, 0);
        zVar3.A(obj3, arrayList15, arrayList14);
        return hashMap;
    }

    @Override // androidx.fragment.app.c0
    void f(List list, boolean z10) {
        Iterator it = list.iterator();
        c0.e eVar = null;
        c0.e eVar2 = null;
        while (it.hasNext()) {
            c0.e eVar3 = (c0.e) it.next();
            c0.e.c c10 = c0.e.c.c(eVar3.f().mView);
            int i10 = a.f3509a[eVar3.e().ordinal()];
            if (i10 == 1 || i10 == 2 || i10 == 3) {
                if (c10 == c0.e.c.VISIBLE && eVar == null) {
                    eVar = eVar3;
                }
            } else if (i10 == 4 && c10 != c0.e.c.VISIBLE) {
                eVar2 = eVar3;
            }
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList(list);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            c0.e eVar4 = (c0.e) it2.next();
            androidx.core.os.e eVar5 = new androidx.core.os.e();
            eVar4.j(eVar5);
            arrayList.add(new k(eVar4, eVar5, z10));
            androidx.core.os.e eVar6 = new androidx.core.os.e();
            eVar4.j(eVar6);
            boolean z11 = false;
            if (z10) {
                if (eVar4 != eVar) {
                    arrayList2.add(new m(eVar4, eVar6, z10, z11));
                    eVar4.a(new b(arrayList3, eVar4));
                }
                z11 = true;
                arrayList2.add(new m(eVar4, eVar6, z10, z11));
                eVar4.a(new b(arrayList3, eVar4));
            } else {
                if (eVar4 != eVar2) {
                    arrayList2.add(new m(eVar4, eVar6, z10, z11));
                    eVar4.a(new b(arrayList3, eVar4));
                }
                z11 = true;
                arrayList2.add(new m(eVar4, eVar6, z10, z11));
                eVar4.a(new b(arrayList3, eVar4));
            }
        }
        Map x10 = x(arrayList2, arrayList3, z10, eVar, eVar2);
        w(arrayList, arrayList3, x10.containsValue(Boolean.TRUE), x10);
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            s((c0.e) it3.next());
        }
        arrayList3.clear();
    }

    void s(c0.e eVar) {
        eVar.e().a(eVar.f().mView);
    }

    void t(ArrayList arrayList, View view) {
        if (!(view instanceof ViewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (n0.a(viewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(viewGroup);
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if (childAt.getVisibility() == 0) {
                t(arrayList, childAt);
            }
        }
    }

    void u(Map map, View view) {
        String N = k0.N(view);
        if (N != null) {
            map.put(N, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = viewGroup.getChildAt(i10);
                if (childAt.getVisibility() == 0) {
                    u(map, childAt);
                }
            }
        }
    }

    void v(androidx.collection.a aVar, Collection collection) {
        Iterator it = aVar.entrySet().iterator();
        while (it.hasNext()) {
            if (!collection.contains(k0.N((View) ((Map.Entry) it.next()).getValue()))) {
                it.remove();
            }
        }
    }
}
