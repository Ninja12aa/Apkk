package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import java.util.Map;

/* loaded from: classes.dex */
public class c extends m {

    /* renamed from: d, reason: collision with root package name */
    private static final String[] f4670d = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};

    /* renamed from: e, reason: collision with root package name */
    private static final Property f4671e = new b(PointF.class, "boundsOrigin");

    /* renamed from: f, reason: collision with root package name */
    private static final Property f4672f = new C0079c(PointF.class, "topLeft");

    /* renamed from: g, reason: collision with root package name */
    private static final Property f4673g = new d(PointF.class, "bottomRight");

    /* renamed from: h, reason: collision with root package name */
    private static final Property f4674h = new e(PointF.class, "bottomRight");

    /* renamed from: i, reason: collision with root package name */
    private static final Property f4675i = new f(PointF.class, "topLeft");

    /* renamed from: j, reason: collision with root package name */
    private static final Property f4676j = new g(PointF.class, "position");

    /* renamed from: k, reason: collision with root package name */
    private static androidx.transition.k f4677k = new androidx.transition.k();

    /* renamed from: a, reason: collision with root package name */
    private int[] f4678a = new int[2];

    /* renamed from: b, reason: collision with root package name */
    private boolean f4679b = false;

    /* renamed from: c, reason: collision with root package name */
    private boolean f4680c = false;

    class a extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewGroup f4681a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ BitmapDrawable f4682b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f4683c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f4684d;

        a(ViewGroup viewGroup, BitmapDrawable bitmapDrawable, View view, float f10) {
            this.f4681a = viewGroup;
            this.f4682b = bitmapDrawable;
            this.f4683c = view;
            this.f4684d = f10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            b0.b(this.f4681a).remove(this.f4682b);
            b0.g(this.f4683c, this.f4684d);
        }
    }

    static class b extends Property {

        /* renamed from: a, reason: collision with root package name */
        private Rect f4686a;

        b(Class cls, String str) {
            super(cls, str);
            this.f4686a = new Rect();
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(Drawable drawable) {
            drawable.copyBounds(this.f4686a);
            Rect rect = this.f4686a;
            return new PointF(rect.left, rect.top);
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(Drawable drawable, PointF pointF) {
            drawable.copyBounds(this.f4686a);
            this.f4686a.offsetTo(Math.round(pointF.x), Math.round(pointF.y));
            drawable.setBounds(this.f4686a);
        }
    }

    /* renamed from: androidx.transition.c$c, reason: collision with other inner class name */
    static class C0079c extends Property {
        C0079c(Class cls, String str) {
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
            b0.f(view, view.getLeft(), view.getTop(), Math.round(pointF.x), Math.round(pointF.y));
        }
    }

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
            b0.f(view, Math.round(pointF.x), Math.round(pointF.y), view.getRight(), view.getBottom());
        }
    }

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
            b0.f(view, round, round2, view.getWidth() + round, view.getHeight() + round2);
        }
    }

    class h extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ k f4687a;
        private k mViewBounds;

        h(k kVar) {
            this.f4687a = kVar;
            this.mViewBounds = kVar;
        }
    }

    class i extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        private boolean f4689a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f4690b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Rect f4691c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f4692d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f4693e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f4694f;

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f4695g;

        i(View view, Rect rect, int i10, int i11, int i12, int i13) {
            this.f4690b = view;
            this.f4691c = rect;
            this.f4692d = i10;
            this.f4693e = i11;
            this.f4694f = i12;
            this.f4695g = i13;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f4689a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f4689a) {
                return;
            }
            androidx.core.view.k0.z0(this.f4690b, this.f4691c);
            b0.f(this.f4690b, this.f4692d, this.f4693e, this.f4694f, this.f4695g);
        }
    }

    class j extends n {

        /* renamed from: a, reason: collision with root package name */
        boolean f4697a = false;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewGroup f4698b;

        j(ViewGroup viewGroup) {
            this.f4698b = viewGroup;
        }

        @Override // androidx.transition.n, androidx.transition.m.g
        public void onTransitionCancel(m mVar) {
            y.c(this.f4698b, false);
            this.f4697a = true;
        }

        @Override // androidx.transition.m.g
        public void onTransitionEnd(m mVar) {
            if (!this.f4697a) {
                y.c(this.f4698b, false);
            }
            mVar.removeListener(this);
        }

        @Override // androidx.transition.n, androidx.transition.m.g
        public void onTransitionPause(m mVar) {
            y.c(this.f4698b, false);
        }

        @Override // androidx.transition.n, androidx.transition.m.g
        public void onTransitionResume(m mVar) {
            y.c(this.f4698b, true);
        }
    }

    private static class k {

        /* renamed from: a, reason: collision with root package name */
        private int f4700a;

        /* renamed from: b, reason: collision with root package name */
        private int f4701b;

        /* renamed from: c, reason: collision with root package name */
        private int f4702c;

        /* renamed from: d, reason: collision with root package name */
        private int f4703d;

        /* renamed from: e, reason: collision with root package name */
        private View f4704e;

        /* renamed from: f, reason: collision with root package name */
        private int f4705f;

        /* renamed from: g, reason: collision with root package name */
        private int f4706g;

        k(View view) {
            this.f4704e = view;
        }

        private void b() {
            b0.f(this.f4704e, this.f4700a, this.f4701b, this.f4702c, this.f4703d);
            this.f4705f = 0;
            this.f4706g = 0;
        }

        void a(PointF pointF) {
            this.f4702c = Math.round(pointF.x);
            this.f4703d = Math.round(pointF.y);
            int i10 = this.f4706g + 1;
            this.f4706g = i10;
            if (this.f4705f == i10) {
                b();
            }
        }

        void c(PointF pointF) {
            this.f4700a = Math.round(pointF.x);
            this.f4701b = Math.round(pointF.y);
            int i10 = this.f4705f + 1;
            this.f4705f = i10;
            if (i10 == this.f4706g) {
                b();
            }
        }
    }

    private void captureValues(t tVar) {
        View view = tVar.f4784b;
        if (!androidx.core.view.k0.W(view) && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        tVar.f4783a.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        tVar.f4783a.put("android:changeBounds:parent", tVar.f4784b.getParent());
        if (this.f4680c) {
            tVar.f4784b.getLocationInWindow(this.f4678a);
            tVar.f4783a.put("android:changeBounds:windowX", Integer.valueOf(this.f4678a[0]));
            tVar.f4783a.put("android:changeBounds:windowY", Integer.valueOf(this.f4678a[1]));
        }
        if (this.f4679b) {
            tVar.f4783a.put("android:changeBounds:clip", androidx.core.view.k0.w(view));
        }
    }

    private boolean r(View view, View view2) {
        if (!this.f4680c) {
            return true;
        }
        t matchedTransitionValues = getMatchedTransitionValues(view, true);
        if (matchedTransitionValues == null) {
            if (view == view2) {
                return true;
            }
        } else if (view2 == matchedTransitionValues.f4784b) {
            return true;
        }
        return false;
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
        int i10;
        View view;
        int i11;
        Rect rect;
        ObjectAnimator objectAnimator;
        Animator c10;
        Path path;
        Property property;
        if (tVar == null || tVar2 == null) {
            return null;
        }
        Map map = tVar.f4783a;
        Map map2 = tVar2.f4783a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view2 = tVar2.f4784b;
        if (!r(viewGroup2, viewGroup3)) {
            int intValue = ((Integer) tVar.f4783a.get("android:changeBounds:windowX")).intValue();
            int intValue2 = ((Integer) tVar.f4783a.get("android:changeBounds:windowY")).intValue();
            int intValue3 = ((Integer) tVar2.f4783a.get("android:changeBounds:windowX")).intValue();
            int intValue4 = ((Integer) tVar2.f4783a.get("android:changeBounds:windowY")).intValue();
            if (intValue == intValue3 && intValue2 == intValue4) {
                return null;
            }
            viewGroup.getLocationInWindow(this.f4678a);
            Bitmap createBitmap = Bitmap.createBitmap(view2.getWidth(), view2.getHeight(), Bitmap.Config.ARGB_8888);
            view2.draw(new Canvas(createBitmap));
            BitmapDrawable bitmapDrawable = new BitmapDrawable(createBitmap);
            float c11 = b0.c(view2);
            b0.g(view2, 0.0f);
            b0.b(viewGroup).add(bitmapDrawable);
            androidx.transition.g pathMotion = getPathMotion();
            int[] iArr = this.f4678a;
            int i12 = iArr[0];
            int i13 = iArr[1];
            ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(bitmapDrawable, androidx.transition.i.a(f4671e, pathMotion.getPath(intValue - i12, intValue2 - i13, intValue3 - i12, intValue4 - i13)));
            ofPropertyValuesHolder.addListener(new a(viewGroup, bitmapDrawable, view2, c11));
            return ofPropertyValuesHolder;
        }
        Rect rect2 = (Rect) tVar.f4783a.get("android:changeBounds:bounds");
        Rect rect3 = (Rect) tVar2.f4783a.get("android:changeBounds:bounds");
        int i14 = rect2.left;
        int i15 = rect3.left;
        int i16 = rect2.top;
        int i17 = rect3.top;
        int i18 = rect2.right;
        int i19 = rect3.right;
        int i20 = rect2.bottom;
        int i21 = rect3.bottom;
        int i22 = i18 - i14;
        int i23 = i20 - i16;
        int i24 = i19 - i15;
        int i25 = i21 - i17;
        Rect rect4 = (Rect) tVar.f4783a.get("android:changeBounds:clip");
        Rect rect5 = (Rect) tVar2.f4783a.get("android:changeBounds:clip");
        if ((i22 == 0 || i23 == 0) && (i24 == 0 || i25 == 0)) {
            i10 = 0;
        } else {
            i10 = (i14 == i15 && i16 == i17) ? 0 : 1;
            if (i18 != i19 || i20 != i21) {
                i10++;
            }
        }
        if ((rect4 != null && !rect4.equals(rect5)) || (rect4 == null && rect5 != null)) {
            i10++;
        }
        if (i10 <= 0) {
            return null;
        }
        if (this.f4679b) {
            view = view2;
            b0.f(view, i14, i16, Math.max(i22, i24) + i14, Math.max(i23, i25) + i16);
            ObjectAnimator a10 = (i14 == i15 && i16 == i17) ? null : androidx.transition.f.a(view, f4676j, getPathMotion().getPath(i14, i16, i15, i17));
            if (rect4 == null) {
                i11 = 0;
                rect = new Rect(0, 0, i22, i23);
            } else {
                i11 = 0;
                rect = rect4;
            }
            Rect rect6 = rect5 == null ? new Rect(i11, i11, i24, i25) : rect5;
            if (rect.equals(rect6)) {
                objectAnimator = null;
            } else {
                androidx.core.view.k0.z0(view, rect);
                androidx.transition.k kVar = f4677k;
                Object[] objArr = new Object[2];
                objArr[i11] = rect;
                objArr[1] = rect6;
                ObjectAnimator ofObject = ObjectAnimator.ofObject(view, "clipBounds", kVar, objArr);
                ofObject.addListener(new i(view, rect5, i15, i17, i19, i21));
                objectAnimator = ofObject;
            }
            c10 = s.c(a10, objectAnimator);
        } else {
            view = view2;
            b0.f(view, i14, i16, i18, i20);
            if (i10 == 2) {
                if (i22 == i24 && i23 == i25) {
                    path = getPathMotion().getPath(i14, i16, i15, i17);
                    property = f4676j;
                } else {
                    k kVar2 = new k(view);
                    ObjectAnimator a11 = androidx.transition.f.a(kVar2, f4672f, getPathMotion().getPath(i14, i16, i15, i17));
                    ObjectAnimator a12 = androidx.transition.f.a(kVar2, f4673g, getPathMotion().getPath(i18, i20, i19, i21));
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.playTogether(a11, a12);
                    animatorSet.addListener(new h(kVar2));
                    c10 = animatorSet;
                }
            } else if (i14 == i15 && i16 == i17) {
                path = getPathMotion().getPath(i18, i20, i19, i21);
                property = f4674h;
            } else {
                path = getPathMotion().getPath(i14, i16, i15, i17);
                property = f4675i;
            }
            c10 = androidx.transition.f.a(view, property, path);
        }
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup4 = (ViewGroup) view.getParent();
            y.c(viewGroup4, true);
            addListener(new j(viewGroup4));
        }
        return c10;
    }

    @Override // androidx.transition.m
    public String[] getTransitionProperties() {
        return f4670d;
    }
}
