package androidx.preference;

import I0.b;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.github.dart_lang.jni.R;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class SeekBarPreference extends Preference {

    /* renamed from: a0, reason: collision with root package name */
    public final int f6085a0;

    /* renamed from: b0, reason: collision with root package name */
    public final int f6086b0;

    public SeekBarPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.seekBarPreferenceStyle);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.f1457i, R.attr.seekBarPreferenceStyle, 0);
        int i6 = obtainStyledAttributes.getInt(3, 0);
        int i7 = obtainStyledAttributes.getInt(1, 100);
        i7 = i7 < i6 ? i6 : i7;
        if (i7 != this.f6085a0) {
            this.f6085a0 = i7;
        }
        int i8 = obtainStyledAttributes.getInt(4, 0);
        if (i8 != this.f6086b0) {
            this.f6086b0 = Math.min(this.f6085a0 - i6, Math.abs(i8));
        }
        obtainStyledAttributes.getBoolean(2, true);
        obtainStyledAttributes.getBoolean(5, false);
        obtainStyledAttributes.getBoolean(6, false);
        obtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public final Object c(TypedArray typedArray, int i6) {
        return Integer.valueOf(typedArray.getInt(i6, 0));
    }
}
