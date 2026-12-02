package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import java.util.Map;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class b extends Transition {
    private static final String[] P = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};
    private static final Property Q = new C0058b(PointF.class, "boundsOrigin");
    private static final Property R = new c(PointF.class, "topLeft");
    private static final Property S = new d(PointF.class, "bottomRight");
    private static final Property T = new e(PointF.class, "bottomRight");
    private static final Property U = new f(PointF.class, "topLeft");
    private static final Property V = new g(PointF.class, "position");
    private static androidx.transition.i W = new androidx.transition.i();
    private int[] M = new int[2];
    private boolean N = false;
    private boolean O = false;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewGroup f4588a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ BitmapDrawable f4589b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f4590c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f4591d;

        a(ViewGroup viewGroup, BitmapDrawable bitmapDrawable, View view, float f6) {
            this.f4588a = viewGroup;
            this.f4589b = bitmapDrawable;
            this.f4590c = view;
            this.f4591d = f6;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            u.b(this.f4588a).b(this.f4589b);
            u.g(this.f4590c, this.f4591d);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: androidx.transition.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static class C0058b extends Property {

        /* renamed from: a, reason: collision with root package name */
        private Rect f4593a;

        C0058b(Class cls, String str) {
            super(cls, str);
            this.f4593a = new Rect();
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(Drawable drawable) {
            drawable.copyBounds(this.f4593a);
            Rect rect = this.f4593a;
            return new PointF(rect.left, rect.top);
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(Drawable drawable, PointF pointF) {
            drawable.copyBounds(this.f4593a);
            this.f4593a.offsetTo(Math.round(pointF.x), Math.round(pointF.y));
            drawable.setBounds(this.f4593a);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static class c extends Property {
        c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(k kVar) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(k kVar, PointF pointF) {
            kVar.c(pointF);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static class d extends Property {
        d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(k kVar) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(k kVar, PointF pointF) {
            kVar.a(pointF);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static class e extends Property {
        e(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            u.f(view, view.getLeft(), view.getTop(), Math.round(pointF.x), Math.round(pointF.y));
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static class f extends Property {
        f(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            u.f(view, Math.round(pointF.x), Math.round(pointF.y), view.getRight(), view.getBottom());
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static class g extends Property {
        g(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            int round = Math.round(pointF.x);
            int round2 = Math.round(pointF.y);
            u.f(view, round, round2, view.getWidth() + round, view.getHeight() + round2);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class h extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ k f4594a;
        private k mViewBounds;

        h(k kVar) {
            this.f4594a = kVar;
            this.mViewBounds = kVar;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class i extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        private boolean f4596a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f4597b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Rect f4598c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f4599d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f4600e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f4601f;

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f4602g;

        i(View view, Rect rect, int i6, int i7, int i8, int i9) {
            this.f4597b = view;
            this.f4598c = rect;
            this.f4599d = i6;
            this.f4600e = i7;
            this.f4601f = i8;
            this.f4602g = i9;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f4596a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.f4596a) {
                ViewCompat.w0(this.f4597b, this.f4598c);
                u.f(this.f4597b, this.f4599d, this.f4600e, this.f4601f, this.f4602g);
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class j extends androidx.transition.k {

        /* renamed from: a, reason: collision with root package name */
        boolean f4604a = false;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewGroup f4605b;

        j(ViewGroup viewGroup) {
            this.f4605b = viewGroup;
        }

        @Override // androidx.transition.k, androidx.transition.Transition.TransitionListener
        public void b(Transition transition) {
            s.c(this.f4605b, false);
        }

        @Override // androidx.transition.Transition.TransitionListener
        public void c(Transition transition) {
            if (!this.f4604a) {
                s.c(this.f4605b, false);
            }
            transition.O(this);
        }

        @Override // androidx.transition.k, androidx.transition.Transition.TransitionListener
        public void d(Transition transition) {
            s.c(this.f4605b, false);
            this.f4604a = true;
        }

        @Override // androidx.transition.k, androidx.transition.Transition.TransitionListener
        public void e(Transition transition) {
            s.c(this.f4605b, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class k {

        /* renamed from: a, reason: collision with root package name */
        private int f4607a;

        /* renamed from: b, reason: collision with root package name */
        private int f4608b;

        /* renamed from: c, reason: collision with root package name */
        private int f4609c;

        /* renamed from: d, reason: collision with root package name */
        private int f4610d;

        /* renamed from: e, reason: collision with root package name */
        private View f4611e;

        /* renamed from: f, reason: collision with root package name */
        private int f4612f;

        /* renamed from: g, reason: collision with root package name */
        private int f4613g;

        k(View view) {
            this.f4611e = view;
        }

        private void b() {
            u.f(this.f4611e, this.f4607a, this.f4608b, this.f4609c, this.f4610d);
            this.f4612f = 0;
            this.f4613g = 0;
        }

        void a(PointF pointF) {
            this.f4609c = Math.round(pointF.x);
            this.f4610d = Math.round(pointF.y);
            int i6 = this.f4613g + 1;
            this.f4613g = i6;
            if (this.f4612f == i6) {
                b();
            }
        }

        void c(PointF pointF) {
            this.f4607a = Math.round(pointF.x);
            this.f4608b = Math.round(pointF.y);
            int i6 = this.f4612f + 1;
            this.f4612f = i6;
            if (i6 == this.f4613g) {
                b();
            }
        }
    }

    private void b0(p pVar) {
        View view = pVar.f4650b;
        if (ViewCompat.U(view) || view.getWidth() != 0 || view.getHeight() != 0) {
            pVar.f4649a.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
            pVar.f4649a.put("android:changeBounds:parent", pVar.f4650b.getParent());
            if (this.O) {
                pVar.f4650b.getLocationInWindow(this.M);
                pVar.f4649a.put("android:changeBounds:windowX", Integer.valueOf(this.M[0]));
                pVar.f4649a.put("android:changeBounds:windowY", Integer.valueOf(this.M[1]));
            }
            if (this.N) {
                pVar.f4649a.put("android:changeBounds:clip", ViewCompat.u(view));
            }
        }
    }

    private boolean c0(View view, View view2) {
        if (!this.O) {
            return true;
        }
        p s6 = s(view, true);
        if (s6 == null) {
            if (view == view2) {
                return true;
            }
            return false;
        }
        if (view2 == s6.f4650b) {
            return true;
        }
        return false;
    }

    @Override // androidx.transition.Transition
    public String[] C() {
        return P;
    }

    @Override // androidx.transition.Transition
    public void f(p pVar) {
        b0(pVar);
    }

    @Override // androidx.transition.Transition
    public void i(p pVar) {
        b0(pVar);
    }

    @Override // androidx.transition.Transition
    public Animator m(ViewGroup viewGroup, p pVar, p pVar2) {
        Animator animator;
        int i6;
        ObjectAnimator a7;
        int i7;
        Rect rect;
        Rect rect2;
        View view;
        ObjectAnimator objectAnimator;
        Animator c7;
        if (pVar == null || pVar2 == null) {
            return null;
        }
        Map map = pVar.f4649a;
        Map map2 = pVar2.f4649a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view2 = pVar2.f4650b;
        if (c0(viewGroup2, viewGroup3)) {
            Rect rect3 = (Rect) pVar.f4649a.get("android:changeBounds:bounds");
            Rect rect4 = (Rect) pVar2.f4649a.get("android:changeBounds:bounds");
            int i8 = rect3.left;
            int i9 = rect4.left;
            int i10 = rect3.top;
            int i11 = rect4.top;
            int i12 = rect3.right;
            int i13 = rect4.right;
            int i14 = rect3.bottom;
            int i15 = rect4.bottom;
            int i16 = i12 - i8;
            animator = null;
            int i17 = i14 - i10;
            int i18 = i13 - i9;
            int i19 = i15 - i11;
            Rect rect5 = (Rect) pVar.f4649a.get("android:changeBounds:clip");
            Rect rect6 = (Rect) pVar2.f4649a.get("android:changeBounds:clip");
            if ((i16 != 0 && i17 != 0) || (i18 != 0 && i19 != 0)) {
                if (i8 == i9 && i10 == i11) {
                    i6 = 0;
                } else {
                    i6 = 1;
                }
                if (i12 != i13 || i14 != i15) {
                    i6++;
                }
            } else {
                i6 = 0;
            }
            if ((rect5 != null && !rect5.equals(rect6)) || (rect5 == null && rect6 != null)) {
                i6++;
            }
            if (i6 > 0) {
                if (!this.N) {
                    u.f(view2, i8, i10, i12, i14);
                    if (i6 == 2) {
                        if (i16 == i18 && i17 == i19) {
                            c7 = androidx.transition.e.a(view2, V, u().a(i8, i10, i9, i11));
                        } else {
                            k kVar = new k(view2);
                            ObjectAnimator a8 = androidx.transition.e.a(kVar, R, u().a(i8, i10, i9, i11));
                            ObjectAnimator a9 = androidx.transition.e.a(kVar, S, u().a(i12, i14, i13, i15));
                            AnimatorSet animatorSet = new AnimatorSet();
                            animatorSet.playTogether(a8, a9);
                            animatorSet.addListener(new h(kVar));
                            c7 = animatorSet;
                        }
                    } else if (i8 == i9 && i10 == i11) {
                        c7 = androidx.transition.e.a(view2, T, u().a(i12, i14, i13, i15));
                    } else {
                        c7 = androidx.transition.e.a(view2, U, u().a(i8, i10, i9, i11));
                    }
                    view = view2;
                } else {
                    u.f(view2, i8, i10, Math.max(i16, i18) + i8, Math.max(i17, i19) + i10);
                    if (i8 == i9 && i10 == i11) {
                        a7 = null;
                    } else {
                        a7 = androidx.transition.e.a(view2, V, u().a(i8, i10, i9, i11));
                    }
                    if (rect5 == null) {
                        i7 = 0;
                        rect = new Rect(0, 0, i16, i17);
                    } else {
                        i7 = 0;
                        rect = rect5;
                    }
                    if (rect6 == null) {
                        rect2 = new Rect(i7, i7, i18, i19);
                    } else {
                        rect2 = rect6;
                    }
                    if (!rect.equals(rect2)) {
                        ViewCompat.w0(view2, rect);
                        androidx.transition.i iVar = W;
                        Object[] objArr = new Object[2];
                        objArr[i7] = rect;
                        objArr[1] = rect2;
                        ObjectAnimator ofObject = ObjectAnimator.ofObject(view2, "clipBounds", iVar, objArr);
                        view = view2;
                        ofObject.addListener(new i(view2, rect6, i9, i11, i13, i15));
                        objectAnimator = ofObject;
                    } else {
                        view = view2;
                        objectAnimator = null;
                    }
                    c7 = o.c(a7, objectAnimator);
                }
                if (view.getParent() instanceof ViewGroup) {
                    ViewGroup viewGroup4 = (ViewGroup) view.getParent();
                    s.c(viewGroup4, true);
                    a(new j(viewGroup4));
                }
                return c7;
            }
        } else {
            animator = null;
            int intValue = ((Integer) pVar.f4649a.get("android:changeBounds:windowX")).intValue();
            int intValue2 = ((Integer) pVar.f4649a.get("android:changeBounds:windowY")).intValue();
            int intValue3 = ((Integer) pVar2.f4649a.get("android:changeBounds:windowX")).intValue();
            int intValue4 = ((Integer) pVar2.f4649a.get("android:changeBounds:windowY")).intValue();
            if (intValue != intValue3 || intValue2 != intValue4) {
                viewGroup.getLocationInWindow(this.M);
                Bitmap createBitmap = Bitmap.createBitmap(view2.getWidth(), view2.getHeight(), Bitmap.Config.ARGB_8888);
                view2.draw(new Canvas(createBitmap));
                BitmapDrawable bitmapDrawable = new BitmapDrawable(createBitmap);
                float c8 = u.c(view2);
                u.g(view2, 0.0f);
                u.b(viewGroup).a(bitmapDrawable);
                androidx.transition.f u6 = u();
                int[] iArr = this.M;
                int i20 = iArr[0];
                int i21 = iArr[1];
                ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(bitmapDrawable, androidx.transition.g.a(Q, u6.a(intValue - i20, intValue2 - i21, intValue3 - i20, intValue4 - i21)));
                ofPropertyValuesHolder.addListener(new a(viewGroup, bitmapDrawable, view2, c8));
                return ofPropertyValuesHolder;
            }
        }
        return animator;
    }
}
