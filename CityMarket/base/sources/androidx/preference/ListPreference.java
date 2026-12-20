package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import androidx.annotation.NonNull;
import com.citymarket.nuevaapp.R;
import p302t0.j;

/* JADX INFO: loaded from: classes.dex */
public class ListPreference extends DialogPreference {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final CharSequence[] f15369m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final CharSequence[] f15370n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f15371o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final String f15372p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f15373q;

    public static final class a implements Preference.b<ListPreference> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static a f15374a;

        private a() {
        }

        @NonNull
        public static a b() {
            if (f15374a == null) {
                f15374a = new a();
            }
            return f15374a;
        }

        @Override // androidx.preference.Preference.b
        public final CharSequence a(@NonNull Preference preference) {
            ListPreference listPreference = (ListPreference) preference;
            return TextUtils.isEmpty(listPreference.l()) ? listPreference.f15375a.getString(R.string.not_set) : listPreference.l();
        }
    }

    public ListPreference(@NonNull Context context) {
        this(context, null);
    }

    public ListPreference(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, j.a(context, R.attr.dialogPreferenceStyle, android.R.attr.dialogPreferenceStyle));
    }

    public ListPreference(@NonNull Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public ListPreference(@NonNull Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p160k1.a.f31006d, i10, i11);
        CharSequence[] textArray = typedArrayObtainStyledAttributes.getTextArray(2);
        this.f15369m = textArray == null ? typedArrayObtainStyledAttributes.getTextArray(0) : textArray;
        CharSequence[] textArray2 = typedArrayObtainStyledAttributes.getTextArray(3);
        this.f15370n = textArray2 == null ? typedArrayObtainStyledAttributes.getTextArray(1) : textArray2;
        if (typedArrayObtainStyledAttributes.getBoolean(4, typedArrayObtainStyledAttributes.getBoolean(4, false))) {
            this.f15386l = a.b();
            d();
        }
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, p160k1.a.f31008f, i10, i11);
        this.f15372p = j.d(typedArrayObtainStyledAttributes2, 33, 7);
        typedArrayObtainStyledAttributes2.recycle();
    }

    @Override // androidx.preference.Preference
    public final CharSequence a() {
        Preference.b bVar = this.f15386l;
        if (bVar != null) {
            return bVar.a(this);
        }
        CharSequence charSequenceL = l();
        CharSequence charSequenceA = super.a();
        String str = this.f15372p;
        if (str == null) {
            return charSequenceA;
        }
        if (charSequenceL == null) {
            charSequenceL = "";
        }
        String str2 = String.format(str, charSequenceL);
        if (TextUtils.equals(str2, charSequenceA)) {
            return charSequenceA;
        }
        Log.w("ListPreference", "Setting a summary with a String formatting marker is no longer supported. You should use a SummaryProvider instead.");
        return str2;
    }

    @Override // androidx.preference.Preference
    public final Object j(@NonNull TypedArray typedArray, int i10) {
        return typedArray.getString(i10);
    }

    public final CharSequence l() {
        int length;
        CharSequence[] charSequenceArr;
        CharSequence[] charSequenceArr2;
        String str = this.f15371o;
        if (str != null && (charSequenceArr2 = this.f15370n) != null) {
            length = charSequenceArr2.length - 1;
            while (true) {
                if (length < 0) {
                    length = -1;
                    break;
                }
                if (TextUtils.equals(charSequenceArr2[length].toString(), str)) {
                    break;
                }
                length--;
            }
        } else {
            length = -1;
            break;
        }
        if (length < 0 || (charSequenceArr = this.f15369m) == null) {
            return null;
        }
        return charSequenceArr[length];
    }
}
