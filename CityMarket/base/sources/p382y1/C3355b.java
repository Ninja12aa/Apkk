package p382y1;

import E0.L;
import E0.V;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TypeConverter;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: y1.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChangeBounds.java */
/* JADX INFO: loaded from: classes.dex */
public class C3355b extends n {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final c f37688A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final d f37689B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final e f37690C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final f f37691D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final k f37692E;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final String[] f37693y = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final C0500b f37694z;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final boolean f37695x;

    /* JADX INFO: renamed from: y1.b$a */
    /* JADX INFO: compiled from: ChangeBounds.java */
    public class a extends Property<Drawable, PointF> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Rect f37696a;

        public a(Class cls, String str) {
            super(cls, str);
            this.f37696a = new Rect();
        }

        @Override // android.util.Property
        public final PointF get(Drawable drawable) {
            Rect rect = this.f37696a;
            drawable.copyBounds(rect);
            return new PointF(rect.left, rect.top);
        }

        @Override // android.util.Property
        public final void set(Drawable drawable, PointF pointF) {
            Drawable drawable2 = drawable;
            PointF pointF2 = pointF;
            Rect rect = this.f37696a;
            drawable2.copyBounds(rect);
            rect.offsetTo(Math.round(pointF2.x), Math.round(pointF2.y));
            drawable2.setBounds(rect);
        }
    }

    /* JADX INFO: renamed from: y1.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ChangeBounds.java */
    public class C0500b extends Property<j, PointF> {
        public C0500b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public final /* bridge */ /* synthetic */ PointF get(j jVar) {
            return null;
        }

        @Override // android.util.Property
        public final void set(j jVar, PointF pointF) {
            j jVar2 = jVar;
            PointF pointF2 = pointF;
            jVar2.getClass();
            jVar2.f37706a = Math.round(pointF2.x);
            int iRound = Math.round(pointF2.y);
            jVar2.f37707b = iRound;
            int i10 = jVar2.f37711f + 1;
            jVar2.f37711f = i10;
            if (i10 == jVar2.f37712g) {
                y.a(jVar2.f37710e, jVar2.f37706a, iRound, jVar2.f37708c, jVar2.f37709d);
                jVar2.f37711f = 0;
                jVar2.f37712g = 0;
            }
        }
    }

    /* JADX INFO: renamed from: y1.b$c */
    /* JADX INFO: compiled from: ChangeBounds.java */
    public class c extends Property<j, PointF> {
        public c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public final /* bridge */ /* synthetic */ PointF get(j jVar) {
            return null;
        }

        @Override // android.util.Property
        public final void set(j jVar, PointF pointF) {
            j jVar2 = jVar;
            PointF pointF2 = pointF;
            jVar2.getClass();
            jVar2.f37708c = Math.round(pointF2.x);
            int iRound = Math.round(pointF2.y);
            jVar2.f37709d = iRound;
            int i10 = jVar2.f37712g + 1;
            jVar2.f37712g = i10;
            if (jVar2.f37711f == i10) {
                y.a(jVar2.f37710e, jVar2.f37706a, jVar2.f37707b, jVar2.f37708c, iRound);
                jVar2.f37711f = 0;
                jVar2.f37712g = 0;
            }
        }
    }

    /* JADX INFO: renamed from: y1.b$d */
    /* JADX INFO: compiled from: ChangeBounds.java */
    public class d extends Property<View, PointF> {
        public d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public final /* bridge */ /* synthetic */ PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        public final void set(View view, PointF pointF) {
            View view2 = view;
            PointF pointF2 = pointF;
            y.a(view2, view2.getLeft(), view2.getTop(), Math.round(pointF2.x), Math.round(pointF2.y));
        }
    }

    /* JADX INFO: renamed from: y1.b$e */
    /* JADX INFO: compiled from: ChangeBounds.java */
    public class e extends Property<View, PointF> {
        public e(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public final /* bridge */ /* synthetic */ PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        public final void set(View view, PointF pointF) {
            View view2 = view;
            PointF pointF2 = pointF;
            y.a(view2, Math.round(pointF2.x), Math.round(pointF2.y), view2.getRight(), view2.getBottom());
        }
    }

    /* JADX INFO: renamed from: y1.b$f */
    /* JADX INFO: compiled from: ChangeBounds.java */
    public class f extends Property<View, PointF> {
        public f(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public final /* bridge */ /* synthetic */ PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        public final void set(View view, PointF pointF) {
            View view2 = view;
            PointF pointF2 = pointF;
            int iRound = Math.round(pointF2.x);
            int iRound2 = Math.round(pointF2.y);
            y.a(view2, iRound, iRound2, view2.getWidth() + iRound, view2.getHeight() + iRound2);
        }
    }

    /* JADX INFO: renamed from: y1.b$g */
    /* JADX INFO: compiled from: ChangeBounds.java */
    public class g extends AnimatorListenerAdapter {
        private j mViewBounds;

        public g(C3355b c3355b, j jVar) {
            this.mViewBounds = jVar;
        }
    }

    /* JADX INFO: renamed from: y1.b$h */
    /* JADX INFO: compiled from: ChangeBounds.java */
    public class h extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f37697a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ View f37698b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Rect f37699c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f37700d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f37701e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ int f37702f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ int f37703g;

        public h(C3355b c3355b, View view, Rect rect, int i10, int i11, int i12, int i13) {
            this.f37698b = view;
            this.f37699c = rect;
            this.f37700d = i10;
            this.f37701e = i11;
            this.f37702f = i12;
            this.f37703g = i13;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            this.f37697a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            if (this.f37697a) {
                return;
            }
            WeakHashMap<View, V> weakHashMap = L.f1469a;
            Rect rect = this.f37699c;
            View view = this.f37698b;
            view.setClipBounds(rect);
            y.a(view, this.f37700d, this.f37701e, this.f37702f, this.f37703g);
        }
    }

    /* JADX INFO: renamed from: y1.b$i */
    /* JADX INFO: compiled from: ChangeBounds.java */
    public class i extends q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f37704a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ViewGroup f37705b;

        public i(C3355b c3355b, ViewGroup viewGroup) {
            this.f37705b = viewGroup;
        }

        @Override // p382y1.q, y1.n.d
        public final void a() {
            x.a(this.f37705b, false);
        }

        @Override // p382y1.q, y1.n.d
        public final void b() {
            x.a(this.f37705b, false);
            this.f37704a = true;
        }

        @Override // p382y1.q, y1.n.d
        public final void c(@NonNull n nVar) {
            if (!this.f37704a) {
                x.a(this.f37705b, false);
            }
            nVar.w(this);
        }

        @Override // p382y1.q, y1.n.d
        public final void d() {
            x.a(this.f37705b, true);
        }
    }

    /* JADX INFO: renamed from: y1.b$j */
    /* JADX INFO: compiled from: ChangeBounds.java */
    public static class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f37706a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f37707b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f37708c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f37709d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final View f37710e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f37711f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f37712g;

        public j(View view) {
            this.f37710e = view;
        }
    }

    static {
        new a(PointF.class, "boundsOrigin");
        f37694z = new C0500b(PointF.class, "topLeft");
        f37688A = new c(PointF.class, "bottomRight");
        f37689B = new d(PointF.class, "bottomRight");
        f37690C = new e(PointF.class, "topLeft");
        f37691D = new f(PointF.class, "position");
        f37692E = new k();
    }

    public C3355b() {
        this.f37695x = false;
    }

    @SuppressLint({"RestrictedApi"})
    public C3355b(@NonNull Context context, @NonNull AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f37695x = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m.f37730b);
        boolean z10 = p302t0.j.e((XmlResourceParser) attributeSet, "resizeClip") ? typedArrayObtainStyledAttributes.getBoolean(0, false) : false;
        typedArrayObtainStyledAttributes.recycle();
        this.f37695x = z10;
    }

    public final void I(u uVar) {
        View view = uVar.f37783b;
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        if (!view.isLaidOut() && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        HashMap map = uVar.f37782a;
        map.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        map.put("android:changeBounds:parent", uVar.f37783b.getParent());
        if (this.f37695x) {
            map.put("android:changeBounds:clip", view.getClipBounds());
        }
    }

    @Override // p382y1.n
    public final void f(@NonNull u uVar) {
        I(uVar);
    }

    @Override // p382y1.n
    public final void i(@NonNull u uVar) {
        I(uVar);
    }

    /* JADX WARN: Code duplicated, block: B:74:0x01b5  */
    @Override // p382y1.n
    public final Animator m(@NonNull ViewGroup viewGroup, u uVar, u uVar2) {
        int i10;
        int i11;
        Rect rect;
        Rect rect2;
        ObjectAnimator objectAnimator;
        boolean z10;
        Animator animator;
        Animator animator2;
        Animator animatorOfObject;
        if (uVar == null || uVar2 == null) {
            return null;
        }
        HashMap map = uVar.f37782a;
        HashMap map2 = uVar2.f37782a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        Rect rect3 = (Rect) map.get("android:changeBounds:bounds");
        Rect rect4 = (Rect) map2.get("android:changeBounds:bounds");
        int i12 = rect3.left;
        int i13 = rect4.left;
        int i14 = rect3.top;
        int i15 = rect4.top;
        int i16 = rect3.right;
        int i17 = rect4.right;
        int i18 = rect3.bottom;
        int i19 = rect4.bottom;
        int i20 = i16 - i12;
        int i21 = i18 - i14;
        int i22 = i17 - i13;
        int i23 = i19 - i15;
        Rect rect5 = (Rect) map.get("android:changeBounds:clip");
        Rect rect6 = (Rect) map2.get("android:changeBounds:clip");
        if ((i20 == 0 || i21 == 0) && (i22 == 0 || i23 == 0)) {
            i10 = 0;
        } else {
            i10 = (i12 == i13 && i14 == i15) ? 0 : 1;
            if (i16 != i17 || i18 != i19) {
                i10++;
            }
        }
        if ((rect5 != null && !rect5.equals(rect6)) || (rect5 == null && rect6 != null)) {
            i10++;
        }
        if (i10 <= 0) {
            return null;
        }
        boolean z11 = this.f37695x;
        f fVar = f37691D;
        View view = uVar2.f37783b;
        if (z11) {
            y.a(view, i12, i14, Math.max(i20, i22) + i12, Math.max(i21, i23) + i14);
            ObjectAnimator objectAnimatorOfObject = (i12 == i13 && i14 == i15) ? null : ObjectAnimator.ofObject(view, fVar, (TypeConverter) null, this.f37756t.a(i12, i14, i13, i15));
            if (rect5 == null) {
                i11 = 0;
                rect = new Rect(0, 0, i20, i21);
            } else {
                i11 = 0;
            }
            if (rect6 == null) {
                rect = rect5;
                rect2 = new Rect(i11, i11, i22, i23);
            } else {
                rect = rect5;
                rect2 = rect6;
            }
            if (rect.equals(rect2)) {
                objectAnimator = null;
            } else {
                WeakHashMap<View, V> weakHashMap = L.f1469a;
                view.setClipBounds(rect);
                ObjectAnimator objectAnimatorOfObject2 = ObjectAnimator.ofObject(view, "clipBounds", f37692E, rect, rect2);
                objectAnimatorOfObject2.addListener(new h(this, view, rect6, i13, i15, i17, i19));
                objectAnimator = objectAnimatorOfObject2;
            }
            boolean z12 = t.f37779a;
            if (objectAnimatorOfObject != null) {
                if (objectAnimator == null) {
                    animator = objectAnimatorOfObject;
                } else {
                    AnimatorSet animatorSet = new AnimatorSet();
                    z10 = true;
                    animatorSet.playTogether(objectAnimatorOfObject, objectAnimator);
                    animator2 = animatorSet;
                }
                if (view.getParent() instanceof ViewGroup) {
                    ViewGroup viewGroup4 = (ViewGroup) view.getParent();
                    x.a(viewGroup4, z10);
                    a(new i(this, viewGroup4));
                }
                return animator2;
            }
            animator = objectAnimator;
        } else {
            y.a(view, i12, i14, i16, i18);
            if (i10 != 2) {
                animatorOfObject = (i12 == i13 && i14 == i15) ? ObjectAnimator.ofObject(view, f37689B, (TypeConverter) null, this.f37756t.a(i16, i18, i17, i19)) : ObjectAnimator.ofObject(view, f37690C, (TypeConverter) null, this.f37756t.a(i12, i14, i13, i15));
            } else if (i20 == i22 && i21 == i23) {
                animatorOfObject = ObjectAnimator.ofObject(view, fVar, (TypeConverter) null, this.f37756t.a(i12, i14, i13, i15));
            } else {
                j jVar = new j(view);
                ObjectAnimator objectAnimatorOfObject3 = ObjectAnimator.ofObject(jVar, f37694z, (TypeConverter) null, this.f37756t.a(i12, i14, i13, i15));
                ObjectAnimator objectAnimatorOfObject4 = ObjectAnimator.ofObject(jVar, f37688A, (TypeConverter) null, this.f37756t.a(i16, i18, i17, i19));
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(objectAnimatorOfObject3, objectAnimatorOfObject4);
                animatorSet2.addListener(new g(this, jVar));
                animatorOfObject = animatorSet2;
            }
            view = view;
            animator = animatorOfObject;
        }
        z10 = true;
        animator2 = animator;
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup5 = (ViewGroup) view.getParent();
            x.a(viewGroup5, z10);
            a(new i(this, viewGroup5));
        }
        return animator2;
    }

    @Override // p382y1.n
    @NonNull
    public final String[] r() {
        return f37693y;
    }
}
