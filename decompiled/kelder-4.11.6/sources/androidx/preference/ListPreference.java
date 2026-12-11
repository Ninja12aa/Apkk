package androidx.preference;

import I3.a;
import T0.b;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import mx.kelder.R;
import n0.AbstractC1623b;

/* loaded from: classes.dex */
public class ListPreference extends DialogPreference {

    /* renamed from: Z, reason: collision with root package name */
    public final CharSequence[] f6214Z;

    /* renamed from: a0, reason: collision with root package name */
    public final String f6215a0;

    public ListPreference(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet, i5);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.f3068d, i5, 0);
        CharSequence[] textArray = obtainStyledAttributes.getTextArray(2);
        this.f6214Z = textArray == null ? obtainStyledAttributes.getTextArray(0) : textArray;
        if (obtainStyledAttributes.getTextArray(3) == null) {
            obtainStyledAttributes.getTextArray(1);
        }
        if (obtainStyledAttributes.getBoolean(4, obtainStyledAttributes.getBoolean(4, false))) {
            if (a.f2109T == null) {
                a.f2109T = new a(11);
            }
            this.f6222Y = a.f2109T;
            b();
        }
        obtainStyledAttributes.recycle();
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, b.f3070f, i5, 0);
        String string = obtainStyledAttributes2.getString(33);
        this.f6215a0 = string == null ? obtainStyledAttributes2.getString(7) : string;
        obtainStyledAttributes2.recycle();
    }

    @Override // androidx.preference.Preference
    public final CharSequence a() {
        T0.a aVar = this.f6222Y;
        if (aVar != null) {
            return aVar.i(this);
        }
        CharSequence a3 = super.a();
        String str = this.f6215a0;
        if (str != null) {
            String format = String.format(str, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
            if (!TextUtils.equals(format, a3)) {
                Log.w("ListPreference", "Setting a summary with a String formatting marker is no longer supported. You should use a SummaryProvider instead.");
                return format;
            }
        }
        return a3;
    }

    @Override // androidx.preference.Preference
    public final Object c(TypedArray typedArray, int i5) {
        return typedArray.getString(i5);
    }

    public ListPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC1623b.a(context, R.attr.dialogPreferenceStyle, android.R.attr.dialogPreferenceStyle));
    }
}
