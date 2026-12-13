package S1;

import U.L;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TypeConverter;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.HashMap;
import java.util.WeakHashMap;
import r2.AbstractC1198l;
import z5.C1563d;

/* loaded from: classes.dex */
public final class g extends m {

    /* renamed from: J, reason: collision with root package name */
    public static final String[] f6217J = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};

    /* renamed from: K, reason: collision with root package name */
    public static final c f6218K;

    /* renamed from: L, reason: collision with root package name */
    public static final c f6219L;

    /* renamed from: M, reason: collision with root package name */
    public static final c f6220M;

    /* renamed from: N, reason: collision with root package name */
    public static final c f6221N;

    /* renamed from: O, reason: collision with root package name */
    public static final c f6222O;

    static {
        new b(PointF.class, "boundsOrigin").f6206a = new Rect();
        f6218K = new c(PointF.class, "topLeft", 0);
        f6219L = new c(PointF.class, "bottomRight", 1);
        f6220M = new c(PointF.class, "bottomRight", 2);
        f6221N = new c(PointF.class, "topLeft", 3);
        f6222O = new c(PointF.class, "position", 4);
    }

    public static void G(s sVar) {
        View view = sVar.f6268b;
        WeakHashMap weakHashMap = L.f6624a;
        if (!view.isLaidOut() && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        HashMap hashMap = sVar.f6267a;
        hashMap.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        hashMap.put("android:changeBounds:parent", sVar.f6268b.getParent());
    }

    @Override // S1.m
    public final void d(s sVar) {
        G(sVar);
    }

    @Override // S1.m
    public final void g(s sVar) {
        G(sVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // S1.m
    public final Animator k(FrameLayout frameLayout, s sVar, s sVar2) {
        int i9;
        g gVar;
        ObjectAnimator ofObject;
        if (sVar != null && sVar2 != null) {
            HashMap hashMap = sVar.f6267a;
            HashMap hashMap2 = sVar2.f6267a;
            ViewGroup viewGroup = (ViewGroup) hashMap.get("android:changeBounds:parent");
            ViewGroup viewGroup2 = (ViewGroup) hashMap2.get("android:changeBounds:parent");
            if (viewGroup != null && viewGroup2 != null) {
                Rect rect = (Rect) hashMap.get("android:changeBounds:bounds");
                Rect rect2 = (Rect) hashMap2.get("android:changeBounds:bounds");
                int i10 = rect.left;
                int i11 = rect2.left;
                int i12 = rect.top;
                int i13 = rect2.top;
                int i14 = rect.right;
                int i15 = rect2.right;
                int i16 = rect.bottom;
                int i17 = rect2.bottom;
                int i18 = i14 - i10;
                int i19 = i16 - i12;
                int i20 = i15 - i11;
                int i21 = i17 - i13;
                Rect rect3 = (Rect) hashMap.get("android:changeBounds:clip");
                Rect rect4 = (Rect) hashMap2.get("android:changeBounds:clip");
                if ((i18 == 0 || i19 == 0) && (i20 == 0 || i21 == 0)) {
                    i9 = 0;
                } else {
                    i9 = (i10 == i11 && i12 == i13) ? 0 : 1;
                    if (i14 != i15 || i16 != i17) {
                        i9++;
                    }
                }
                if ((rect3 != null && !rect3.equals(rect4)) || (rect3 == null && rect4 != null)) {
                    i9++;
                }
                if (i9 > 0) {
                    View view = sVar2.f6268b;
                    t.a(view, i10, i12, i14, i16);
                    if (i9 != 2) {
                        gVar = this;
                        if (i10 == i11 && i12 == i13) {
                            gVar.f6243F.getClass();
                            ofObject = ObjectAnimator.ofObject(view, f6220M, (TypeConverter) null, C1563d.l(i14, i16, i15, i17));
                        } else {
                            gVar.f6243F.getClass();
                            ofObject = ObjectAnimator.ofObject(view, f6221N, (TypeConverter) null, C1563d.l(i10, i12, i11, i13));
                        }
                    } else if (i18 == i20 && i19 == i21) {
                        gVar = this;
                        gVar.f6243F.getClass();
                        ofObject = ObjectAnimator.ofObject(view, f6222O, (TypeConverter) null, C1563d.l(i10, i12, i11, i13));
                    } else {
                        gVar = this;
                        f fVar = new f();
                        fVar.f6214e = view;
                        gVar.f6243F.getClass();
                        ObjectAnimator ofObject2 = ObjectAnimator.ofObject(fVar, f6218K, (TypeConverter) null, C1563d.l(i10, i12, i11, i13));
                        gVar.f6243F.getClass();
                        ObjectAnimator ofObject3 = ObjectAnimator.ofObject(fVar, f6219L, (TypeConverter) null, C1563d.l(i14, i16, i15, i17));
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(ofObject2, ofObject3);
                        animatorSet.addListener(new d(fVar));
                        ofObject = animatorSet;
                    }
                    if (view.getParent() instanceof ViewGroup) {
                        ViewGroup viewGroup3 = (ViewGroup) view.getParent();
                        AbstractC1198l.A(viewGroup3, true);
                        gVar.a(new e(viewGroup3));
                    }
                    return ofObject;
                }
            }
        }
        return null;
    }

    @Override // S1.m
    public final String[] p() {
        return f6217J;
    }
}
