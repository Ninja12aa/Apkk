package d3;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.t;
import androidx.core.widget.c;
import com.google.android.material.internal.m;
import t2.b;
import t2.j;
import t2.k;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class a extends t {

    /* renamed from: j, reason: collision with root package name */
    private static final int f11592j = j.f14875o;

    /* renamed from: k, reason: collision with root package name */
    private static final int[][] f11593k = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* renamed from: h, reason: collision with root package name */
    private ColorStateList f11594h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f11595i;

    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, b.O);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f11594h == null) {
            int d6 = com.google.android.material.color.a.d(this, b.f14714f);
            int d7 = com.google.android.material.color.a.d(this, b.f14717i);
            int d8 = com.google.android.material.color.a.d(this, b.f14720l);
            int[][] iArr = f11593k;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = com.google.android.material.color.a.i(d8, d6, 1.0f);
            iArr2[1] = com.google.android.material.color.a.i(d8, d7, 0.54f);
            iArr2[2] = com.google.android.material.color.a.i(d8, d7, 0.38f);
            iArr2[3] = com.google.android.material.color.a.i(d8, d7, 0.38f);
            this.f11594h = new ColorStateList(iArr, iArr2);
        }
        return this.f11594h;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f11595i && c.b(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z6) {
        this.f11595i = z6;
        if (z6) {
            c.d(this, getMaterialThemeColorsTintList());
        } else {
            c.d(this, null);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public a(Context context, AttributeSet attributeSet, int i6) {
        super(j3.a.c(context, attributeSet, i6, r4), attributeSet, i6);
        int i7 = f11592j;
        Context context2 = getContext();
        TypedArray i8 = m.i(context2, attributeSet, k.G3, i6, i7, new int[0]);
        int i9 = k.H3;
        if (i8.hasValue(i9)) {
            c.d(this, e3.b.a(context2, i8, i9));
        }
        this.f11595i = i8.getBoolean(k.I3, false);
        i8.recycle();
    }
}
