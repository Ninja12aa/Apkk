package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.RestrictTo;
import androidx.transition.AnimatorUtils;
import androidx.transition.Transition;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class Visibility extends Transition {
    private static final String[] N = {"android:visibility:visibility", "android:visibility:parent"};
    private int M = 3;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @SuppressLint({"UniqueConstants"})
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes.dex */
    public @interface Mode {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class a extends k {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewGroup f4570a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f4571b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f4572c;

        a(ViewGroup viewGroup, View view, View view2) {
            this.f4570a = viewGroup;
            this.f4571b = view;
            this.f4572c = view2;
        }

        @Override // androidx.transition.k, androidx.transition.Transition.TransitionListener
        public void b(Transition transition) {
            s.a(this.f4570a).d(this.f4571b);
        }

        @Override // androidx.transition.Transition.TransitionListener
        public void c(Transition transition) {
            this.f4572c.setTag(h.f4633a, null);
            s.a(this.f4570a).d(this.f4571b);
            transition.O(this);
        }

        @Override // androidx.transition.k, androidx.transition.Transition.TransitionListener
        public void e(Transition transition) {
            if (this.f4571b.getParent() == null) {
                s.a(this.f4570a).c(this.f4571b);
            } else {
                Visibility.this.cancel();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a, reason: collision with root package name */
        boolean f4580a;

        /* renamed from: b, reason: collision with root package name */
        boolean f4581b;

        /* renamed from: c, reason: collision with root package name */
        int f4582c;

        /* renamed from: d, reason: collision with root package name */
        int f4583d;

        /* renamed from: e, reason: collision with root package name */
        ViewGroup f4584e;

        /* renamed from: f, reason: collision with root package name */
        ViewGroup f4585f;

        c() {
        }
    }

    private void b0(p pVar) {
        pVar.f4649a.put("android:visibility:visibility", Integer.valueOf(pVar.f4650b.getVisibility()));
        pVar.f4649a.put("android:visibility:parent", pVar.f4650b.getParent());
        int[] iArr = new int[2];
        pVar.f4650b.getLocationOnScreen(iArr);
        pVar.f4649a.put("android:visibility:screenLocation", iArr);
    }

    private c c0(p pVar, p pVar2) {
        c cVar = new c();
        cVar.f4580a = false;
        cVar.f4581b = false;
        if (pVar != null && pVar.f4649a.containsKey("android:visibility:visibility")) {
            cVar.f4582c = ((Integer) pVar.f4649a.get("android:visibility:visibility")).intValue();
            cVar.f4584e = (ViewGroup) pVar.f4649a.get("android:visibility:parent");
        } else {
            cVar.f4582c = -1;
            cVar.f4584e = null;
        }
        if (pVar2 != null && pVar2.f4649a.containsKey("android:visibility:visibility")) {
            cVar.f4583d = ((Integer) pVar2.f4649a.get("android:visibility:visibility")).intValue();
            cVar.f4585f = (ViewGroup) pVar2.f4649a.get("android:visibility:parent");
        } else {
            cVar.f4583d = -1;
            cVar.f4585f = null;
        }
        if (pVar != null && pVar2 != null) {
            int i6 = cVar.f4582c;
            int i7 = cVar.f4583d;
            if (i6 != i7 || cVar.f4584e != cVar.f4585f) {
                if (i6 != i7) {
                    if (i6 == 0) {
                        cVar.f4581b = false;
                        cVar.f4580a = true;
                        return cVar;
                    }
                    if (i7 == 0) {
                        cVar.f4581b = true;
                        cVar.f4580a = true;
                        return cVar;
                    }
                } else {
                    if (cVar.f4585f == null) {
                        cVar.f4581b = false;
                        cVar.f4580a = true;
                        return cVar;
                    }
                    if (cVar.f4584e == null) {
                        cVar.f4581b = true;
                        cVar.f4580a = true;
                        return cVar;
                    }
                }
            }
        } else {
            if (pVar == null && cVar.f4583d == 0) {
                cVar.f4581b = true;
                cVar.f4580a = true;
                return cVar;
            }
            if (pVar2 == null && cVar.f4582c == 0) {
                cVar.f4581b = false;
                cVar.f4580a = true;
            }
        }
        return cVar;
    }

    @Override // androidx.transition.Transition
    public String[] C() {
        return N;
    }

    @Override // androidx.transition.Transition
    public boolean E(p pVar, p pVar2) {
        if (pVar == null && pVar2 == null) {
            return false;
        }
        if (pVar != null && pVar2 != null && pVar2.f4649a.containsKey("android:visibility:visibility") != pVar.f4649a.containsKey("android:visibility:visibility")) {
            return false;
        }
        c c02 = c0(pVar, pVar2);
        if (!c02.f4580a || (c02.f4582c != 0 && c02.f4583d != 0)) {
            return false;
        }
        return true;
    }

    public abstract Animator d0(ViewGroup viewGroup, View view, p pVar, p pVar2);

    public Animator e0(ViewGroup viewGroup, p pVar, int i6, p pVar2, int i7) {
        if ((this.M & 1) != 1 || pVar2 == null) {
            return null;
        }
        if (pVar == null) {
            View view = (View) pVar2.f4650b.getParent();
            if (c0(s(view, false), D(view, false)).f4580a) {
                return null;
            }
        }
        return d0(viewGroup, pVar2.f4650b, pVar, pVar2);
    }

    @Override // androidx.transition.Transition
    public void f(p pVar) {
        b0(pVar);
    }

    public abstract Animator f0(ViewGroup viewGroup, View view, p pVar, p pVar2);

    /* JADX WARN: Code restructure failed: missing block: B:53:0x0083, code lost:
    
        if (r10.f4561z != false) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Animator g0(ViewGroup viewGroup, p pVar, int i6, p pVar2, int i7) {
        View view;
        View view2;
        boolean z6;
        View view3;
        boolean z7;
        if ((this.M & 2) != 2 || pVar == null) {
            return null;
        }
        View view4 = pVar.f4650b;
        if (pVar2 != null) {
            view = pVar2.f4650b;
        } else {
            view = null;
        }
        int i8 = h.f4633a;
        View view5 = (View) view4.getTag(i8);
        if (view5 != null) {
            view3 = null;
            z7 = true;
        } else if (view != null && view.getParent() != null) {
            if (i7 == 4 || view4 == view) {
                view2 = view;
                z6 = false;
                view = null;
                if (z6) {
                }
                View view6 = view2;
                view5 = view;
                view3 = view6;
                z7 = false;
            }
            view = null;
            view2 = null;
            z6 = true;
            if (z6) {
            }
            View view62 = view2;
            view5 = view;
            view3 = view62;
            z7 = false;
        } else {
            if (view != null) {
                view2 = null;
                z6 = false;
                if (z6) {
                    if (view4.getParent() != null) {
                        if (view4.getParent() instanceof View) {
                            View view7 = (View) view4.getParent();
                            if (!c0(D(view7, true), s(view7, true)).f4580a) {
                                view = o.a(viewGroup, view4, view7);
                            } else {
                                int id = view7.getId();
                                if (view7.getParent() == null) {
                                    if (id != -1) {
                                        if (viewGroup.findViewById(id) != null) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                    view3 = view2;
                    z7 = false;
                    view5 = view4;
                }
                View view622 = view2;
                view5 = view;
                view3 = view622;
                z7 = false;
            }
            view = null;
            view2 = null;
            z6 = true;
            if (z6) {
            }
            View view6222 = view2;
            view5 = view;
            view3 = view6222;
            z7 = false;
        }
        if (view5 != null) {
            if (!z7) {
                int[] iArr = (int[]) pVar.f4649a.get("android:visibility:screenLocation");
                int i9 = iArr[0];
                int i10 = iArr[1];
                int[] iArr2 = new int[2];
                viewGroup.getLocationOnScreen(iArr2);
                view5.offsetLeftAndRight((i9 - iArr2[0]) - view5.getLeft());
                view5.offsetTopAndBottom((i10 - iArr2[1]) - view5.getTop());
                s.a(viewGroup).c(view5);
            }
            Animator f02 = f0(viewGroup, view5, pVar, pVar2);
            if (!z7) {
                if (f02 == null) {
                    s.a(viewGroup).d(view5);
                    return f02;
                }
                view4.setTag(i8, view5);
                a(new a(viewGroup, view5, view4));
            }
            return f02;
        }
        if (view3 == null) {
            return null;
        }
        int visibility = view3.getVisibility();
        u.h(view3, 0);
        Animator f03 = f0(viewGroup, view3, pVar, pVar2);
        if (f03 != null) {
            b bVar = new b(view3, i7, true);
            f03.addListener(bVar);
            AnimatorUtils.a(f03, bVar);
            a(bVar);
            return f03;
        }
        u.h(view3, visibility);
        return f03;
    }

    public void h0(int i6) {
        if ((i6 & (-4)) == 0) {
            this.M = i6;
            return;
        }
        throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
    }

    @Override // androidx.transition.Transition
    public void i(p pVar) {
        b0(pVar);
    }

    @Override // androidx.transition.Transition
    public Animator m(ViewGroup viewGroup, p pVar, p pVar2) {
        c c02 = c0(pVar, pVar2);
        if (c02.f4580a) {
            if (c02.f4584e != null || c02.f4585f != null) {
                if (c02.f4581b) {
                    return e0(viewGroup, pVar, c02.f4582c, pVar2, c02.f4583d);
                }
                return g0(viewGroup, pVar, c02.f4582c, pVar2, c02.f4583d);
            }
            return null;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class b extends AnimatorListenerAdapter implements Transition.TransitionListener, AnimatorUtils.AnimatorPauseListenerCompat {

        /* renamed from: a, reason: collision with root package name */
        private final View f4574a;

        /* renamed from: b, reason: collision with root package name */
        private final int f4575b;

        /* renamed from: c, reason: collision with root package name */
        private final ViewGroup f4576c;

        /* renamed from: d, reason: collision with root package name */
        private final boolean f4577d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f4578e;

        /* renamed from: f, reason: collision with root package name */
        boolean f4579f = false;

        b(View view, int i6, boolean z6) {
            this.f4574a = view;
            this.f4575b = i6;
            this.f4576c = (ViewGroup) view.getParent();
            this.f4577d = z6;
            g(true);
        }

        private void f() {
            if (!this.f4579f) {
                u.h(this.f4574a, this.f4575b);
                ViewGroup viewGroup = this.f4576c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            g(false);
        }

        private void g(boolean z6) {
            ViewGroup viewGroup;
            if (this.f4577d && this.f4578e != z6 && (viewGroup = this.f4576c) != null) {
                this.f4578e = z6;
                s.c(viewGroup, z6);
            }
        }

        @Override // androidx.transition.Transition.TransitionListener
        public void b(Transition transition) {
            g(false);
        }

        @Override // androidx.transition.Transition.TransitionListener
        public void c(Transition transition) {
            f();
            transition.O(this);
        }

        @Override // androidx.transition.Transition.TransitionListener
        public void e(Transition transition) {
            g(true);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f4579f = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            f();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            if (!this.f4579f) {
                u.h(this.f4574a, this.f4575b);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            if (!this.f4579f) {
                u.h(this.f4574a, 0);
            }
        }

        @Override // androidx.transition.Transition.TransitionListener
        public void a(Transition transition) {
        }

        @Override // androidx.transition.Transition.TransitionListener
        public void d(Transition transition) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }
}
