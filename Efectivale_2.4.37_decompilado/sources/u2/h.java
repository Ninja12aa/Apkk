package u2;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    private final k.g f15250a = new k.g();

    /* renamed from: b, reason: collision with root package name */
    private final k.g f15251b = new k.g();

    private static void a(h hVar, Animator animator) {
        if (animator instanceof ObjectAnimator) {
            ObjectAnimator objectAnimator = (ObjectAnimator) animator;
            hVar.h(objectAnimator.getPropertyName(), objectAnimator.getValues());
            hVar.i(objectAnimator.getPropertyName(), i.b(objectAnimator));
        } else {
            throw new IllegalArgumentException("Animator must be an ObjectAnimator: " + animator);
        }
    }

    public static h b(Context context, TypedArray typedArray, int i6) {
        int resourceId;
        if (typedArray.hasValue(i6) && (resourceId = typedArray.getResourceId(i6, 0)) != 0) {
            return c(context, resourceId);
        }
        return null;
    }

    public static h c(Context context, int i6) {
        try {
            Animator loadAnimator = AnimatorInflater.loadAnimator(context, i6);
            if (loadAnimator instanceof AnimatorSet) {
                return d(((AnimatorSet) loadAnimator).getChildAnimations());
            }
            if (loadAnimator == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(loadAnimator);
            return d(arrayList);
        } catch (Exception e6) {
            Log.w("MotionSpec", "Can't load animation resource ID #0x" + Integer.toHexString(i6), e6);
            return null;
        }
    }

    private static h d(List list) {
        h hVar = new h();
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            a(hVar, (Animator) list.get(i6));
        }
        return hVar;
    }

    public i e(String str) {
        if (g(str)) {
            return (i) this.f15250a.get(str);
        }
        throw new IllegalArgumentException();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        return this.f15250a.equals(((h) obj).f15250a);
    }

    public long f() {
        int size = this.f15250a.size();
        long j6 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            i iVar = (i) this.f15250a.m(i6);
            j6 = Math.max(j6, iVar.c() + iVar.d());
        }
        return j6;
    }

    public boolean g(String str) {
        if (this.f15250a.get(str) != null) {
            return true;
        }
        return false;
    }

    public void h(String str, PropertyValuesHolder[] propertyValuesHolderArr) {
        this.f15251b.put(str, propertyValuesHolderArr);
    }

    public int hashCode() {
        return this.f15250a.hashCode();
    }

    public void i(String str, i iVar) {
        this.f15250a.put(str, iVar);
    }

    public String toString() {
        return '\n' + getClass().getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " timings: " + this.f15250a + "}\n";
    }
}
