package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.core.content.res.g;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class p0 {

    /* renamed from: a, reason: collision with root package name */
    private final Context f1593a;

    /* renamed from: b, reason: collision with root package name */
    private final TypedArray f1594b;

    /* renamed from: c, reason: collision with root package name */
    private TypedValue f1595c;

    private p0(Context context, TypedArray typedArray) {
        this.f1593a = context;
        this.f1594b = typedArray;
    }

    public static p0 t(Context context, int i6, int[] iArr) {
        return new p0(context, context.obtainStyledAttributes(i6, iArr));
    }

    public static p0 u(Context context, AttributeSet attributeSet, int[] iArr) {
        return new p0(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    public static p0 v(Context context, AttributeSet attributeSet, int[] iArr, int i6, int i7) {
        return new p0(context, context.obtainStyledAttributes(attributeSet, iArr, i6, i7));
    }

    public boolean a(int i6, boolean z6) {
        return this.f1594b.getBoolean(i6, z6);
    }

    public int b(int i6, int i7) {
        return this.f1594b.getColor(i6, i7);
    }

    public ColorStateList c(int i6) {
        int resourceId;
        ColorStateList a7;
        if (this.f1594b.hasValue(i6) && (resourceId = this.f1594b.getResourceId(i6, 0)) != 0 && (a7 = d.a.a(this.f1593a, resourceId)) != null) {
            return a7;
        }
        return this.f1594b.getColorStateList(i6);
    }

    public float d(int i6, float f6) {
        return this.f1594b.getDimension(i6, f6);
    }

    public int e(int i6, int i7) {
        return this.f1594b.getDimensionPixelOffset(i6, i7);
    }

    public int f(int i6, int i7) {
        return this.f1594b.getDimensionPixelSize(i6, i7);
    }

    public Drawable g(int i6) {
        int resourceId;
        if (this.f1594b.hasValue(i6) && (resourceId = this.f1594b.getResourceId(i6, 0)) != 0) {
            return d.a.b(this.f1593a, resourceId);
        }
        return this.f1594b.getDrawable(i6);
    }

    public Drawable h(int i6) {
        int resourceId;
        if (this.f1594b.hasValue(i6) && (resourceId = this.f1594b.getResourceId(i6, 0)) != 0) {
            return j.b().d(this.f1593a, resourceId, true);
        }
        return null;
    }

    public float i(int i6, float f6) {
        return this.f1594b.getFloat(i6, f6);
    }

    public Typeface j(int i6, int i7, g.e eVar) {
        int resourceId = this.f1594b.getResourceId(i6, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f1595c == null) {
            this.f1595c = new TypedValue();
        }
        return androidx.core.content.res.g.h(this.f1593a, resourceId, this.f1595c, i7, eVar);
    }

    public int k(int i6, int i7) {
        return this.f1594b.getInt(i6, i7);
    }

    public int l(int i6, int i7) {
        return this.f1594b.getInteger(i6, i7);
    }

    public int m(int i6, int i7) {
        return this.f1594b.getLayoutDimension(i6, i7);
    }

    public int n(int i6, int i7) {
        return this.f1594b.getResourceId(i6, i7);
    }

    public String o(int i6) {
        return this.f1594b.getString(i6);
    }

    public CharSequence p(int i6) {
        return this.f1594b.getText(i6);
    }

    public CharSequence[] q(int i6) {
        return this.f1594b.getTextArray(i6);
    }

    public TypedArray r() {
        return this.f1594b;
    }

    public boolean s(int i6) {
        return this.f1594b.hasValue(i6);
    }

    public void w() {
        this.f1594b.recycle();
    }
}
