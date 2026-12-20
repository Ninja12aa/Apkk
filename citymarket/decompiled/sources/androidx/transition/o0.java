package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.m;

/* loaded from: classes.dex */
public abstract class o0 extends m {
    public static final int MODE_IN = 1;
    public static final int MODE_OUT = 2;
    private static final String PROPNAME_SCREEN_LOCATION = "android:visibility:screenLocation";
    private int mMode = 3;
    static final String PROPNAME_VISIBILITY = "android:visibility:visibility";
    private static final String PROPNAME_PARENT = "android:visibility:parent";
    private static final String[] sTransitionProperties = {PROPNAME_VISIBILITY, PROPNAME_PARENT};

    class a extends n {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewGroup f4755a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f4756b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f4757c;

        a(ViewGroup viewGroup, View view, View view2) {
            this.f4755a = viewGroup;
            this.f4756b = view;
            this.f4757c = view2;
        }

        @Override // androidx.transition.m.g
        public void onTransitionEnd(m mVar) {
            this.f4757c.setTag(j.f4731a, null);
            y.a(this.f4755a).remove(this.f4756b);
            mVar.removeListener(this);
        }

        @Override // androidx.transition.n, androidx.transition.m.g
        public void onTransitionPause(m mVar) {
            y.a(this.f4755a).remove(this.f4756b);
        }

        @Override // androidx.transition.n, androidx.transition.m.g
        public void onTransitionResume(m mVar) {
            if (this.f4756b.getParent() == null) {
                y.a(this.f4755a).add(this.f4756b);
            } else {
                o0.this.cancel();
            }
        }
    }

    private static class b extends AnimatorListenerAdapter implements m.g {

        /* renamed from: a, reason: collision with root package name */
        private final View f4759a;

        /* renamed from: b, reason: collision with root package name */
        private final int f4760b;

        /* renamed from: c, reason: collision with root package name */
        private final ViewGroup f4761c;

        /* renamed from: d, reason: collision with root package name */
        private final boolean f4762d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f4763e;

        /* renamed from: f, reason: collision with root package name */
        boolean f4764f = false;

        b(View view, int i10, boolean z10) {
            this.f4759a = view;
            this.f4760b = i10;
            this.f4761c = (ViewGroup) view.getParent();
            this.f4762d = z10;
            b(true);
        }

        private void a() {
            if (!this.f4764f) {
                b0.h(this.f4759a, this.f4760b);
                ViewGroup viewGroup = this.f4761c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            b(false);
        }

        private void b(boolean z10) {
            ViewGroup viewGroup;
            if (!this.f4762d || this.f4763e == z10 || (viewGroup = this.f4761c) == null) {
                return;
            }
            this.f4763e = z10;
            y.c(viewGroup, z10);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f4764f = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            a();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            if (this.f4764f) {
                return;
            }
            b0.h(this.f4759a, this.f4760b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            if (this.f4764f) {
                return;
            }
            b0.h(this.f4759a, 0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }

        @Override // androidx.transition.m.g
        public void onTransitionCancel(m mVar) {
        }

        @Override // androidx.transition.m.g
        public void onTransitionEnd(m mVar) {
            a();
            mVar.removeListener(this);
        }

        @Override // androidx.transition.m.g
        public void onTransitionPause(m mVar) {
            b(false);
        }

        @Override // androidx.transition.m.g
        public void onTransitionResume(m mVar) {
            b(true);
        }

        @Override // androidx.transition.m.g
        public void onTransitionStart(m mVar) {
        }
    }

    private static class c {

        /* renamed from: a, reason: collision with root package name */
        boolean f4765a;

        /* renamed from: b, reason: collision with root package name */
        boolean f4766b;

        /* renamed from: c, reason: collision with root package name */
        int f4767c;

        /* renamed from: d, reason: collision with root package name */
        int f4768d;

        /* renamed from: e, reason: collision with root package name */
        ViewGroup f4769e;

        /* renamed from: f, reason: collision with root package name */
        ViewGroup f4770f;

        c() {
        }
    }

    private void captureValues(t tVar) {
        tVar.f4783a.put(PROPNAME_VISIBILITY, Integer.valueOf(tVar.f4784b.getVisibility()));
        tVar.f4783a.put(PROPNAME_PARENT, tVar.f4784b.getParent());
        int[] iArr = new int[2];
        tVar.f4784b.getLocationOnScreen(iArr);
        tVar.f4783a.put(PROPNAME_SCREEN_LOCATION, iArr);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0078, code lost:
    
        if (r9 == 0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0084, code lost:
    
        if (r0.f4769e == null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0092, code lost:
    
        if (r0.f4767c == 0) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private c r(t tVar, t tVar2) {
        c cVar = new c();
        cVar.f4765a = false;
        cVar.f4766b = false;
        ViewGroup viewGroup = null;
        if (tVar == null || !tVar.f4783a.containsKey(PROPNAME_VISIBILITY)) {
            cVar.f4767c = -1;
            cVar.f4769e = null;
        } else {
            cVar.f4767c = ((Integer) tVar.f4783a.get(PROPNAME_VISIBILITY)).intValue();
            cVar.f4769e = (ViewGroup) tVar.f4783a.get(PROPNAME_PARENT);
        }
        if (tVar2 == null || !tVar2.f4783a.containsKey(PROPNAME_VISIBILITY)) {
            cVar.f4768d = -1;
        } else {
            cVar.f4768d = ((Integer) tVar2.f4783a.get(PROPNAME_VISIBILITY)).intValue();
            viewGroup = (ViewGroup) tVar2.f4783a.get(PROPNAME_PARENT);
        }
        cVar.f4770f = viewGroup;
        if (tVar == null || tVar2 == null) {
            if (tVar != null || cVar.f4768d != 0) {
                if (tVar2 == null) {
                }
                return cVar;
            }
            cVar.f4766b = true;
        } else {
            int i10 = cVar.f4767c;
            int i11 = cVar.f4768d;
            if (i10 == i11 && cVar.f4769e == cVar.f4770f) {
                return cVar;
            }
            if (i10 != i11) {
                if (i10 != 0) {
                }
                cVar.f4766b = false;
            } else {
                if (cVar.f4770f != null) {
                }
                cVar.f4766b = false;
            }
        }
        cVar.f4765a = true;
        return cVar;
    }

    @Override // androidx.transition.m
    public void captureEndValues(t tVar) {
        captureValues(tVar);
    }

    @Override // androidx.transition.m
    public void captureStartValues(t tVar) {
        captureValues(tVar);
    }

    @Override // androidx.transition.m
    public Animator createAnimator(ViewGroup viewGroup, t tVar, t tVar2) {
        c r10 = r(tVar, tVar2);
        if (!r10.f4765a) {
            return null;
        }
        if (r10.f4769e == null && r10.f4770f == null) {
            return null;
        }
        return r10.f4766b ? onAppear(viewGroup, tVar, r10.f4767c, tVar2, r10.f4768d) : onDisappear(viewGroup, tVar, r10.f4767c, tVar2, r10.f4768d);
    }

    public int getMode() {
        return this.mMode;
    }

    @Override // androidx.transition.m
    public String[] getTransitionProperties() {
        return sTransitionProperties;
    }

    @Override // androidx.transition.m
    public boolean isTransitionRequired(t tVar, t tVar2) {
        if (tVar == null && tVar2 == null) {
            return false;
        }
        if (tVar != null && tVar2 != null && tVar2.f4783a.containsKey(PROPNAME_VISIBILITY) != tVar.f4783a.containsKey(PROPNAME_VISIBILITY)) {
            return false;
        }
        c r10 = r(tVar, tVar2);
        if (r10.f4765a) {
            return r10.f4767c == 0 || r10.f4768d == 0;
        }
        return false;
    }

    public boolean isVisible(t tVar) {
        if (tVar == null) {
            return false;
        }
        return ((Integer) tVar.f4783a.get(PROPNAME_VISIBILITY)).intValue() == 0 && ((View) tVar.f4783a.get(PROPNAME_PARENT)) != null;
    }

    public abstract Animator onAppear(ViewGroup viewGroup, View view, t tVar, t tVar2);

    public Animator onAppear(ViewGroup viewGroup, t tVar, int i10, t tVar2, int i11) {
        if ((this.mMode & 1) != 1 || tVar2 == null) {
            return null;
        }
        if (tVar == null) {
            View view = (View) tVar2.f4784b.getParent();
            if (r(getMatchedTransitionValues(view, false), getTransitionValues(view, false)).f4765a) {
                return null;
            }
        }
        return onAppear(viewGroup, tVar2.f4784b, tVar, tVar2);
    }

    public abstract Animator onDisappear(ViewGroup viewGroup, View view, t tVar, t tVar2);

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0083, code lost:
    
        if (r10.mCanRemoveViews != false) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Animator onDisappear(ViewGroup viewGroup, t tVar, int i10, t tVar2, int i11) {
        View view;
        boolean z10;
        boolean z11;
        View view2;
        if ((this.mMode & 2) != 2 || tVar == null) {
            return null;
        }
        View view3 = tVar.f4784b;
        View view4 = tVar2 != null ? tVar2.f4784b : null;
        View view5 = (View) view3.getTag(j.f4731a);
        if (view5 != null) {
            view2 = null;
            z11 = true;
        } else if (view4 == null || view4.getParent() == null) {
            if (view4 != null) {
                view = null;
                z10 = false;
                if (z10) {
                    if (view3.getParent() != null) {
                        if (view3.getParent() instanceof View) {
                            View view6 = (View) view3.getParent();
                            if (r(getTransitionValues(view6, true), getMatchedTransitionValues(view6, true)).f4765a) {
                                int id2 = view6.getId();
                                if (view6.getParent() == null) {
                                    if (id2 != -1) {
                                        if (viewGroup.findViewById(id2) != null) {
                                        }
                                    }
                                }
                            } else {
                                view4 = s.a(viewGroup, view3, view6);
                            }
                        }
                    }
                    view2 = view;
                    z11 = false;
                    view5 = view3;
                }
                z11 = false;
                View view7 = view;
                view5 = view4;
                view2 = view7;
            }
            view4 = null;
            view = null;
            z10 = true;
            if (z10) {
            }
            z11 = false;
            View view72 = view;
            view5 = view4;
            view2 = view72;
        } else {
            if (i11 == 4 || view3 == view4) {
                view = view4;
                z10 = false;
                view4 = null;
                if (z10) {
                }
                z11 = false;
                View view722 = view;
                view5 = view4;
                view2 = view722;
            }
            view4 = null;
            view = null;
            z10 = true;
            if (z10) {
            }
            z11 = false;
            View view7222 = view;
            view5 = view4;
            view2 = view7222;
        }
        if (view5 == null) {
            if (view2 == null) {
                return null;
            }
            int visibility = view2.getVisibility();
            b0.h(view2, 0);
            Animator onDisappear = onDisappear(viewGroup, view2, tVar, tVar2);
            if (onDisappear != null) {
                b bVar = new b(view2, i11, true);
                onDisappear.addListener(bVar);
                androidx.transition.a.a(onDisappear, bVar);
                addListener(bVar);
            } else {
                b0.h(view2, visibility);
            }
            return onDisappear;
        }
        if (!z11) {
            int[] iArr = (int[]) tVar.f4783a.get(PROPNAME_SCREEN_LOCATION);
            int i12 = iArr[0];
            int i13 = iArr[1];
            int[] iArr2 = new int[2];
            viewGroup.getLocationOnScreen(iArr2);
            view5.offsetLeftAndRight((i12 - iArr2[0]) - view5.getLeft());
            view5.offsetTopAndBottom((i13 - iArr2[1]) - view5.getTop());
            y.a(viewGroup).add(view5);
        }
        Animator onDisappear2 = onDisappear(viewGroup, view5, tVar, tVar2);
        if (!z11) {
            if (onDisappear2 == null) {
                y.a(viewGroup).remove(view5);
            } else {
                view3.setTag(j.f4731a, view5);
                addListener(new a(viewGroup, view5, view3));
            }
        }
        return onDisappear2;
    }

    public void setMode(int i10) {
        if ((i10 & (-4)) != 0) {
            throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
        }
        this.mMode = i10;
    }
}
