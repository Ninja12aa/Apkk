package com.google.android.material.datepicker;

import androidx.fragment.app.Fragment;
import java.util.LinkedHashSet;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class n extends Fragment {

    /* renamed from: b, reason: collision with root package name */
    protected final LinkedHashSet f9499b = new LinkedHashSet();

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean m(m mVar) {
        return this.f9499b.add(mVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void n() {
        this.f9499b.clear();
    }
}
