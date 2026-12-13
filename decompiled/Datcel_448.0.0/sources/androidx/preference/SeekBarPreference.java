package androidx.preference;

import K1.b;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.linn.datcel.R;

/* loaded from: classes.dex */
public class SeekBarPreference extends Preference {

    /* renamed from: u, reason: collision with root package name */
    public final int f9173u;

    /* renamed from: v, reason: collision with root package name */
    public final int f9174v;

    public SeekBarPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.seekBarPreferenceStyle);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.f4065i, R.attr.seekBarPreferenceStyle, 0);
        int i9 = obtainStyledAttributes.getInt(3, 0);
        int i10 = obtainStyledAttributes.getInt(1, 100);
        i10 = i10 < i9 ? i9 : i10;
        if (i10 != this.f9173u) {
            this.f9173u = i10;
        }
        int i11 = obtainStyledAttributes.getInt(4, 0);
        if (i11 != this.f9174v) {
            this.f9174v = Math.min(this.f9173u - i9, Math.abs(i11));
        }
        obtainStyledAttributes.getBoolean(2, true);
        obtainStyledAttributes.getBoolean(5, false);
        obtainStyledAttributes.getBoolean(6, false);
        obtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public final Object c(TypedArray typedArray, int i9) {
        return Integer.valueOf(typedArray.getInt(i9, 0));
    }
}
