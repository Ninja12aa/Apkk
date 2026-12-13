package androidx.preference;

import K.b;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.linn.datcel.R;
import z5.C1563d;

/* loaded from: classes.dex */
public class EditTextPreference extends DialogPreference {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public EditTextPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, r0);
        int b9 = b.b(R.attr.editTextPreferenceStyle, android.R.attr.editTextPreferenceStyle, context);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, K1.b.f4059c, b9, 0);
        if (obtainStyledAttributes.getBoolean(0, obtainStyledAttributes.getBoolean(0, false))) {
            if (C1563d.f18059b == null) {
                C1563d.f18059b = new C1563d(7);
            }
            this.f9172t = C1563d.f18059b;
        }
        obtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public final Object c(TypedArray typedArray, int i9) {
        return typedArray.getString(i9);
    }
}
