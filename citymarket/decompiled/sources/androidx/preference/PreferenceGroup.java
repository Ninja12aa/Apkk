package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import androidx.collection.g;
import androidx.core.content.res.k;
import com.google.android.gms.common.api.Api;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public abstract class PreferenceGroup extends Preference {
    final g D;
    private final Handler E;
    private List F;
    private boolean G;
    private int H;
    private boolean I;
    private int J;
    private final Runnable K;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this) {
                PreferenceGroup.this.D.clear();
            }
        }
    }

    public PreferenceGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public Preference F(int i10) {
        return (Preference) this.F.get(i10);
    }

    public int G() {
        return this.F.size();
    }

    public void H(int i10) {
        if (i10 != Integer.MAX_VALUE && !o()) {
            Log.e("PreferenceGroup", getClass().getSimpleName() + " should have a key defined if it contains an expandable preference");
        }
        this.J = i10;
    }

    @Override // androidx.preference.Preference
    public void s(boolean z10) {
        super.s(z10);
        int G = G();
        for (int i10 = 0; i10 < G; i10++) {
            F(i10).w(this, z10);
        }
    }

    public PreferenceGroup(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public PreferenceGroup(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.D = new g();
        this.E = new Handler();
        this.G = true;
        this.H = 0;
        this.I = false;
        this.J = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        this.K = new a();
        this.F = new ArrayList();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m0.g.f30751c1, i10, i11);
        int i12 = m0.g.f30757e1;
        this.G = k.b(obtainStyledAttributes, i12, i12, true);
        if (obtainStyledAttributes.hasValue(m0.g.f30754d1)) {
            int i13 = m0.g.f30754d1;
            H(k.d(obtainStyledAttributes, i13, i13, Api.BaseClientBuilder.API_PRIORITY_OTHER));
        }
        obtainStyledAttributes.recycle();
    }
}
