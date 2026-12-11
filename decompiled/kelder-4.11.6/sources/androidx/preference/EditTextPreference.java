package androidx.preference;

import android.content.res.TypedArray;

/* loaded from: classes.dex */
public class EditTextPreference extends DialogPreference {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public EditTextPreference(android.content.Context r4, android.util.AttributeSet r5) {
        /*
            r3 = this;
            r0 = 2130903222(0x7f0300b6, float:1.7413256E38)
            r1 = 16842898(0x1010092, float:2.3693967E-38)
            int r0 = n0.AbstractC1623b.a(r4, r0, r1)
            r3.<init>(r4, r5, r0)
            int[] r1 = T0.b.f3067c
            r2 = 0
            android.content.res.TypedArray r4 = r4.obtainStyledAttributes(r5, r1, r0, r2)
            boolean r5 = r4.getBoolean(r2, r2)
            boolean r5 = r4.getBoolean(r2, r5)
            if (r5 == 0) goto L2f
            E1.g r5 = E1.g.f1270U
            if (r5 != 0) goto L2b
            E1.g r5 = new E1.g
            r0 = 11
            r5.<init>(r0)
            E1.g.f1270U = r5
        L2b:
            E1.g r5 = E1.g.f1270U
            r3.f6222Y = r5
        L2f:
            r4.recycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.preference.EditTextPreference.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    @Override // androidx.preference.Preference
    public final Object c(TypedArray typedArray, int i5) {
        return typedArray.getString(i5);
    }
}
