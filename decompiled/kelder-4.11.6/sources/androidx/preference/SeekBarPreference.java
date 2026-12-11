package androidx.preference;

import T0.b;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import mx.kelder.R;

/* loaded from: classes.dex */
public class SeekBarPreference extends Preference {

    /* renamed from: Z, reason: collision with root package name */
    public final int f6223Z;

    /* renamed from: a0, reason: collision with root package name */
    public final int f6224a0;

    public SeekBarPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.seekBarPreferenceStyle);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.f3073i, R.attr.seekBarPreferenceStyle, 0);
        int i5 = obtainStyledAttributes.getInt(3, 0);
        int i6 = obtainStyledAttributes.getInt(1, 100);
        i6 = i6 < i5 ? i5 : i6;
        if (i6 != this.f6223Z) {
            this.f6223Z = i6;
        }
        int i7 = obtainStyledAttributes.getInt(4, 0);
        if (i7 != this.f6224a0) {
            this.f6224a0 = Math.min(this.f6223Z - i5, Math.abs(i7));
        }
        obtainStyledAttributes.getBoolean(2, true);
        obtainStyledAttributes.getBoolean(5, false);
        obtainStyledAttributes.getBoolean(6, false);
        obtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public final Object c(TypedArray typedArray, int i5) {
        return Integer.valueOf(typedArray.getInt(i5, 0));
    }
}
