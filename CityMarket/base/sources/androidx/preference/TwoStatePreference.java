package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class TwoStatePreference extends Preference {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f15408m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f15409n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f15410o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f15411p;

    public TwoStatePreference(@NonNull Context context) {
        this(context, null);
    }

    public TwoStatePreference(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TwoStatePreference(@NonNull Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public TwoStatePreference(@NonNull Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
    }

    @Override // androidx.preference.Preference
    public final void f() {
        l(!this.f15408m);
    }

    @Override // androidx.preference.Preference
    public final Object j(@NonNull TypedArray typedArray, int i10) {
        return Boolean.valueOf(typedArray.getBoolean(i10, false));
    }

    public final void l(boolean z10) {
        if (this.f15408m == z10 && this.f15411p) {
            return;
        }
        this.f15408m = z10;
        this.f15411p = true;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0030  */
    /* JADX WARN: Code duplicated, block: B:20:0x003a  */
    /* JADX WARN: Code duplicated, block: B:23:0x0041  */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:28:? A[RETURN, SYNTHETIC] */
    public final void m(View view) {
        boolean z10;
        int i10;
        CharSequence charSequenceA;
        if (view instanceof TextView) {
            TextView textView = (TextView) view;
            if (!this.f15408m || TextUtils.isEmpty(this.f15409n)) {
                if (this.f15408m || TextUtils.isEmpty(this.f15410o)) {
                    z10 = true;
                } else {
                    textView.setText(this.f15410o);
                }
                if (z10) {
                    charSequenceA = a();
                    if (!TextUtils.isEmpty(charSequenceA)) {
                        textView.setText(charSequenceA);
                        z10 = false;
                    }
                }
                i10 = z10 ? 8 : 0;
                if (i10 != textView.getVisibility()) {
                    textView.setVisibility(i10);
                }
            }
            textView.setText(this.f15409n);
            z10 = false;
            if (z10) {
                charSequenceA = a();
                if (!TextUtils.isEmpty(charSequenceA)) {
                    textView.setText(charSequenceA);
                    z10 = false;
                }
            }
            if (z10) {
            }
            if (i10 != textView.getVisibility()) {
                textView.setVisibility(i10);
            }
        }
    }
}
