package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.core.content.res.k;
import m0.c;
import m0.g;

/* loaded from: classes.dex */
public abstract class DialogPreference extends Preference {
    private CharSequence D;
    private CharSequence E;
    private Drawable F;
    private CharSequence G;
    private CharSequence H;
    private int I;

    public DialogPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, k.a(context, c.f30731b, R.attr.dialogPreferenceStyle));
    }

    @Override // androidx.preference.Preference
    protected void t() {
        k();
        throw null;
    }

    public DialogPreference(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public DialogPreference(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g.C, i10, i11);
        String o10 = k.o(obtainStyledAttributes, g.M, g.D);
        this.D = o10;
        if (o10 == null) {
            this.D = n();
        }
        this.E = k.o(obtainStyledAttributes, g.L, g.E);
        this.F = k.c(obtainStyledAttributes, g.J, g.F);
        this.G = k.o(obtainStyledAttributes, g.O, g.G);
        this.H = k.o(obtainStyledAttributes, g.N, g.H);
        this.I = k.n(obtainStyledAttributes, g.K, g.I, 0);
        obtainStyledAttributes.recycle();
    }
}
