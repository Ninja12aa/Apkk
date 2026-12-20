package androidx.preference;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import androidx.core.content.res.k;
import m0.c;

/* loaded from: classes.dex */
public final class PreferenceScreen extends PreferenceGroup {
    private boolean L;

    public PreferenceScreen(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, k.a(context, c.f30735f, R.attr.preferenceScreenStyle));
        this.L = true;
    }

    @Override // androidx.preference.Preference
    protected void t() {
        if (f() == null && e() == null && G() != 0) {
            k();
            throw null;
        }
    }
}
