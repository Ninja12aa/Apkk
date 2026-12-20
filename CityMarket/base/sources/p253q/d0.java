package p253q;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import p270r0.a;
import p302t0.g;

/* JADX INFO: compiled from: TintTypedArray.java */
/* JADX INFO: loaded from: classes.dex */
public class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f34759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TypedArray f34760b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TypedValue f34761c;

    private d0(Context context, TypedArray typedArray) {
        this.f34759a = context;
        this.f34760b = typedArray;
    }

    public static d0 e(Context context, int i10, int[] iArr) {
        return new d0(context, context.obtainStyledAttributes(i10, iArr));
    }

    public static d0 f(Context context, AttributeSet attributeSet, int[] iArr) {
        return new d0(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    public static d0 g(Context context, AttributeSet attributeSet, int[] iArr, int i10, int i11) {
        return new d0(context, context.obtainStyledAttributes(attributeSet, iArr, i10, i11));
    }

    public final ColorStateList a(int i10) {
        int resourceId;
        ColorStateList colorStateListB;
        TypedArray typedArray = this.f34760b;
        return (!typedArray.hasValue(i10) || (resourceId = typedArray.getResourceId(i10, 0)) == 0 || (colorStateListB = a.b(this.f34759a, resourceId)) == null) ? typedArray.getColorStateList(i10) : colorStateListB;
    }

    public final Drawable b(int i10) {
        int resourceId;
        TypedArray typedArray = this.f34760b;
        return (!typedArray.hasValue(i10) || (resourceId = typedArray.getResourceId(i10, 0)) == 0) ? typedArray.getDrawable(i10) : p175l.a.a(this.f34759a, resourceId);
    }

    public final Drawable c(int i10) {
        int resourceId;
        Drawable drawableD;
        if (!this.f34760b.hasValue(i10) || (resourceId = this.f34760b.getResourceId(i10, 0)) == 0) {
            return null;
        }
        C3165j c3165jA = C3165j.a();
        Context context = this.f34759a;
        synchronized (c3165jA) {
            drawableD = c3165jA.f34790a.d(context, resourceId, true);
        }
        return drawableD;
    }

    public final Typeface d(int i10, int i11, B.a aVar) {
        int resourceId = this.f34760b.getResourceId(i10, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f34761c == null) {
            this.f34761c = new TypedValue();
        }
        TypedValue typedValue = this.f34761c;
        ThreadLocal<TypedValue> threadLocal = g.f36002a;
        Context context = this.f34759a;
        if (context.isRestricted()) {
            return null;
        }
        return g.b(context, resourceId, typedValue, i11, aVar, true, false);
    }

    public final void h() {
        this.f34760b.recycle();
    }
}
