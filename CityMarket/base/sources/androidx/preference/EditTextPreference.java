package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import com.citymarket.nuevaapp.R;
import p302t0.j;

/* JADX INFO: loaded from: classes.dex */
public class EditTextPreference extends DialogPreference {

    public static final class a implements Preference.b<EditTextPreference> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static a f15368a;

        private a() {
        }

        @NonNull
        public static a b() {
            if (f15368a == null) {
                f15368a = new a();
            }
            return f15368a;
        }

        @Override // androidx.preference.Preference.b
        public final CharSequence a(@NonNull Preference preference) {
            EditTextPreference editTextPreference = (EditTextPreference) preference;
            editTextPreference.getClass();
            if (TextUtils.isEmpty(null)) {
                return editTextPreference.f15375a.getString(R.string.not_set);
            }
            return null;
        }
    }

    public EditTextPreference(@NonNull Context context) {
        this(context, null);
    }

    public EditTextPreference(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, j.a(context, R.attr.editTextPreferenceStyle, android.R.attr.editTextPreferenceStyle));
    }

    public EditTextPreference(@NonNull Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public EditTextPreference(@NonNull Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p160k1.a.f31005c, i10, i11);
        if (typedArrayObtainStyledAttributes.getBoolean(0, typedArrayObtainStyledAttributes.getBoolean(0, false))) {
            this.f15386l = a.b();
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public final Object j(@NonNull TypedArray typedArray, int i10) {
        return typedArray.getString(i10);
    }
}
