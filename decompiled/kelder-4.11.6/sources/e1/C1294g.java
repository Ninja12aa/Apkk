package e1;

import X2.AbstractC0251g4;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TypeConverter;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import java.lang.reflect.Field;
import java.util.HashMap;
import w0.I;

/* renamed from: e1.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1294g extends s {

    /* renamed from: n0, reason: collision with root package name */
    public static final String[] f8557n0 = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};

    /* renamed from: o0, reason: collision with root package name */
    public static final C1290c f8558o0;
    public static final C1290c p0;
    public static final C1290c q0;

    /* renamed from: r0, reason: collision with root package name */
    public static final C1290c f8559r0;

    /* renamed from: s0, reason: collision with root package name */
    public static final C1290c f8560s0;

    static {
        new C1289b(PointF.class, "boundsOrigin").f8546a = new Rect();
        f8558o0 = new C1290c(PointF.class, "topLeft", 0);
        p0 = new C1290c(PointF.class, "bottomRight", 1);
        q0 = new C1290c(PointF.class, "bottomRight", 2);
        f8559r0 = new C1290c(PointF.class, "topLeft", 3);
        f8560s0 = new C1290c(PointF.class, "position", 4);
    }

    public static void K(z zVar) {
        View view = zVar.f8616b;
        Field field = I.f12291a;
        if (!view.isLaidOut() && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        HashMap hashMap = zVar.f8615a;
        hashMap.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        hashMap.put("android:changeBounds:parent", zVar.f8616b.getParent());
    }

    @Override // e1.s
    public final void h(z zVar) {
        K(zVar);
    }

    @Override // e1.s
    public final void k(z zVar) {
        K(zVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // e1.s
    public final Animator o(ViewGroup viewGroup, z zVar, z zVar2) {
        int i5;
        C1294g c1294g;
        ObjectAnimator ofObject;
        if (zVar != null && zVar2 != null) {
            HashMap hashMap = zVar.f8615a;
            HashMap hashMap2 = zVar2.f8615a;
            ViewGroup viewGroup2 = (ViewGroup) hashMap.get("android:changeBounds:parent");
            ViewGroup viewGroup3 = (ViewGroup) hashMap2.get("android:changeBounds:parent");
            if (viewGroup2 != null && viewGroup3 != null) {
                Rect rect = (Rect) hashMap.get("android:changeBounds:bounds");
                Rect rect2 = (Rect) hashMap2.get("android:changeBounds:bounds");
                int i6 = rect.left;
                int i7 = rect2.left;
                int i8 = rect.top;
                int i9 = rect2.top;
                int i10 = rect.right;
                int i11 = rect2.right;
                int i12 = rect.bottom;
                int i13 = rect2.bottom;
                int i14 = i10 - i6;
                int i15 = i12 - i8;
                int i16 = i11 - i7;
                int i17 = i13 - i9;
                Rect rect3 = (Rect) hashMap.get("android:changeBounds:clip");
                Rect rect4 = (Rect) hashMap2.get("android:changeBounds:clip");
                if ((i14 == 0 || i15 == 0) && (i16 == 0 || i17 == 0)) {
                    i5 = 0;
                } else {
                    i5 = (i6 == i7 && i8 == i9) ? 0 : 1;
                    if (i10 != i11 || i12 != i13) {
                        i5++;
                    }
                }
                if ((rect3 != null && !rect3.equals(rect4)) || (rect3 == null && rect4 != null)) {
                    i5++;
                }
                if (i5 > 0) {
                    View view = zVar2.f8616b;
                    AbstractC1281A.a(view, i6, i8, i10, i12);
                    if (i5 != 2) {
                        c1294g = this;
                        if (i6 == i7 && i8 == i9) {
                            c1294g.f8601j0.getClass();
                            ofObject = ObjectAnimator.ofObject(view, q0, (TypeConverter) null, W2.u.k(i10, i12, i11, i13));
                        } else {
                            c1294g.f8601j0.getClass();
                            ofObject = ObjectAnimator.ofObject(view, f8559r0, (TypeConverter) null, W2.u.k(i6, i8, i7, i9));
                        }
                    } else if (i14 == i16 && i15 == i17) {
                        c1294g = this;
                        c1294g.f8601j0.getClass();
                        ofObject = ObjectAnimator.ofObject(view, f8560s0, (TypeConverter) null, W2.u.k(i6, i8, i7, i9));
                    } else {
                        c1294g = this;
                        C1293f c1293f = new C1293f();
                        c1293f.f8554e = view;
                        c1294g.f8601j0.getClass();
                        ObjectAnimator ofObject2 = ObjectAnimator.ofObject(c1293f, f8558o0, (TypeConverter) null, W2.u.k(i6, i8, i7, i9));
                        c1294g.f8601j0.getClass();
                        ObjectAnimator ofObject3 = ObjectAnimator.ofObject(c1293f, p0, (TypeConverter) null, W2.u.k(i10, i12, i11, i13));
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(ofObject2, ofObject3);
                        animatorSet.addListener(new C1291d(c1293f));
                        ofObject = animatorSet;
                    }
                    if (view.getParent() instanceof ViewGroup) {
                        ViewGroup viewGroup4 = (ViewGroup) view.getParent();
                        AbstractC0251g4.a(viewGroup4, true);
                        c1294g.b(new C1292e(viewGroup4));
                    }
                    return ofObject;
                }
            }
        }
        return null;
    }

    @Override // e1.s
    public final String[] t() {
        return f8557n0;
    }
}
