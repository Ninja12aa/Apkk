package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;

/* loaded from: classes.dex */
public abstract class TwoStatePreference extends Preference {
    protected boolean D;
    private CharSequence E;
    private CharSequence F;
    private boolean G;
    private boolean H;

    public TwoStatePreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // androidx.preference.Preference
    public boolean D() {
        if (!this.H ? this.D : !this.D) {
            if (!super.D()) {
                return false;
            }
        }
        return true;
    }

    public boolean F() {
        return this.D;
    }

    public void G(boolean z10) {
        boolean z11 = this.D != z10;
        if (z11 || !this.G) {
            this.D = z10;
            this.G = true;
            z(z10);
            if (z11) {
                s(D());
                r();
            }
        }
    }

    public void H(boolean z10) {
        this.H = z10;
    }

    public void I(CharSequence charSequence) {
        this.F = charSequence;
        if (F()) {
            return;
        }
        r();
    }

    public void J(CharSequence charSequence) {
        this.E = charSequence;
        if (F()) {
            r();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void K(View view) {
        boolean z10;
        CharSequence charSequence;
        int i10;
        if (!(view instanceof TextView)) {
            return;
        }
        TextView textView = (TextView) view;
        if (this.D && !TextUtils.isEmpty(this.E)) {
            charSequence = this.E;
        } else {
            if (this.D || TextUtils.isEmpty(this.F)) {
                z10 = true;
                if (z10) {
                    CharSequence l10 = l();
                    if (!TextUtils.isEmpty(l10)) {
                        textView.setText(l10);
                        z10 = false;
                    }
                }
                i10 = z10 ? 8 : 0;
                if (i10 == textView.getVisibility()) {
                    textView.setVisibility(i10);
                    return;
                }
                return;
            }
            charSequence = this.F;
        }
        textView.setText(charSequence);
        z10 = false;
        if (z10) {
        }
        if (z10) {
        }
        if (i10 == textView.getVisibility()) {
        }
    }

    @Override // androidx.preference.Preference
    protected void t() {
        super.t();
        boolean z10 = !F();
        if (a(Boolean.valueOf(z10))) {
            G(z10);
        }
    }

    @Override // androidx.preference.Preference
    protected Object v(TypedArray typedArray, int i10) {
        return Boolean.valueOf(typedArray.getBoolean(i10, false));
    }

    public TwoStatePreference(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public TwoStatePreference(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
    }
}
