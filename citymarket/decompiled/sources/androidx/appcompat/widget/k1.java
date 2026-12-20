package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.core.content.res.h;

/* loaded from: classes.dex */
public class k1 {

    /* renamed from: a, reason: collision with root package name */
    private final Context f1874a;

    /* renamed from: b, reason: collision with root package name */
    private final TypedArray f1875b;

    /* renamed from: c, reason: collision with root package name */
    private TypedValue f1876c;

    private k1(Context context, TypedArray typedArray) {
        this.f1874a = context;
        this.f1875b = typedArray;
    }

    public static k1 t(Context context, int i10, int[] iArr) {
        return new k1(context, context.obtainStyledAttributes(i10, iArr));
    }

    public static k1 u(Context context, AttributeSet attributeSet, int[] iArr) {
        return new k1(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    public static k1 v(Context context, AttributeSet attributeSet, int[] iArr, int i10, int i11) {
        return new k1(context, context.obtainStyledAttributes(attributeSet, iArr, i10, i11));
    }

    public boolean a(int i10, boolean z10) {
        return this.f1875b.getBoolean(i10, z10);
    }

    public int b(int i10, int i11) {
        return this.f1875b.getColor(i10, i11);
    }

    public ColorStateList c(int i10) {
        int resourceId;
        ColorStateList a10;
        return (!this.f1875b.hasValue(i10) || (resourceId = this.f1875b.getResourceId(i10, 0)) == 0 || (a10 = g.a.a(this.f1874a, resourceId)) == null) ? this.f1875b.getColorStateList(i10) : a10;
    }

    public float d(int i10, float f10) {
        return this.f1875b.getDimension(i10, f10);
    }

    public int e(int i10, int i11) {
        return this.f1875b.getDimensionPixelOffset(i10, i11);
    }

    public int f(int i10, int i11) {
        return this.f1875b.getDimensionPixelSize(i10, i11);
    }

    public Drawable g(int i10) {
        int resourceId;
        return (!this.f1875b.hasValue(i10) || (resourceId = this.f1875b.getResourceId(i10, 0)) == 0) ? this.f1875b.getDrawable(i10) : g.a.b(this.f1874a, resourceId);
    }

    public Drawable h(int i10) {
        int resourceId;
        if (!this.f1875b.hasValue(i10) || (resourceId = this.f1875b.getResourceId(i10, 0)) == 0) {
            return null;
        }
        return l.b().d(this.f1874a, resourceId, true);
    }

    public float i(int i10, float f10) {
        return this.f1875b.getFloat(i10, f10);
    }

    public Typeface j(int i10, int i11, h.e eVar) {
        int resourceId = this.f1875b.getResourceId(i10, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f1876c == null) {
            this.f1876c = new TypedValue();
        }
        return androidx.core.content.res.h.h(this.f1874a, resourceId, this.f1876c, i11, eVar);
    }

    public int k(int i10, int i11) {
        return this.f1875b.getInt(i10, i11);
    }

    public int l(int i10, int i11) {
        return this.f1875b.getInteger(i10, i11);
    }

    public int m(int i10, int i11) {
        return this.f1875b.getLayoutDimension(i10, i11);
    }

    public int n(int i10, int i11) {
        return this.f1875b.getResourceId(i10, i11);
    }

    public String o(int i10) {
        return this.f1875b.getString(i10);
    }

    public CharSequence p(int i10) {
        return this.f1875b.getText(i10);
    }

    public CharSequence[] q(int i10) {
        return this.f1875b.getTextArray(i10);
    }

    public TypedArray r() {
        return this.f1875b;
    }

    public boolean s(int i10) {
        return this.f1875b.hasValue(i10);
    }

    public void w() {
        this.f1875b.recycle();
    }
}
