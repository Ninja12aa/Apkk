package androidx.preference;

import K.b;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.linn.datcel.R;

/* loaded from: classes.dex */
public class CheckBoxPreference extends TwoStatePreference {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public CheckBoxPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, r0);
        int b9 = b.b(R.attr.checkBoxPreferenceStyle, android.R.attr.checkBoxPreferenceStyle, context);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, K1.b.f4057a, b9, 0);
        if (obtainStyledAttributes.getString(5) == null) {
            obtainStyledAttributes.getString(0);
        }
        if (obtainStyledAttributes.getString(4) == null) {
            obtainStyledAttributes.getString(1);
        }
        obtainStyledAttributes.getBoolean(3, obtainStyledAttributes.getBoolean(2, false));
        obtainStyledAttributes.recycle();
    }
}
