package com.google.android.material.datepicker;

import androidx.fragment.app.Fragment;
import java.util.LinkedHashSet;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
