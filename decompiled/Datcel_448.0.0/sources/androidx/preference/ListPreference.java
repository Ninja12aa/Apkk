package androidx.preference;

import K1.a;
import K1.b;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import com.linn.datcel.R;
import i4.e;
import org.apache.tika.utils.StringUtils;

/* loaded from: classes.dex */
public class ListPreference extends DialogPreference {

    /* renamed from: u, reason: collision with root package name */
    public final CharSequence[] f9164u;

    /* renamed from: v, reason: collision with root package name */
    public final String f9165v;

    public ListPreference(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.f4060d, i9, 0);
        CharSequence[] textArray = obtainStyledAttributes.getTextArray(2);
        this.f9164u = textArray == null ? obtainStyledAttributes.getTextArray(0) : textArray;
        if (obtainStyledAttributes.getTextArray(3) == null) {
            obtainStyledAttributes.getTextArray(1);
        }
        if (obtainStyledAttributes.getBoolean(4, obtainStyledAttributes.getBoolean(4, false))) {
            if (e.f12467c == null) {
                e.f12467c = new e(8);
            }
            this.f9172t = e.f12467c;
            b();
        }
        obtainStyledAttributes.recycle();
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, b.f4062f, i9, 0);
        String string = obtainStyledAttributes2.getString(33);
        this.f9165v = string == null ? obtainStyledAttributes2.getString(7) : string;
        obtainStyledAttributes2.recycle();
    }

    @Override // androidx.preference.Preference
    public final CharSequence a() {
        a aVar = this.f9172t;
        if (aVar != null) {
            return aVar.i(this);
        }
        CharSequence a2 = super.a();
        String str = this.f9165v;
        if (str != null) {
            String format = String.format(str, StringUtils.EMPTY);
            if (!TextUtils.equals(format, a2)) {
                Log.w("ListPreference", "Setting a summary with a String formatting marker is no longer supported. You should use a SummaryProvider instead.");
                return format;
            }
        }
        return a2;
    }

    @Override // androidx.preference.Preference
    public final Object c(TypedArray typedArray, int i9) {
        return typedArray.getString(i9);
    }

    public ListPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, K.b.b(R.attr.dialogPreferenceStyle, android.R.attr.dialogPreferenceStyle, context));
    }
}
