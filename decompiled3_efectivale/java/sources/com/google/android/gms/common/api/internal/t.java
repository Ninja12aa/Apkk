package com.google.android.gms.common.api.internal;

import com.google.android.gms.signin.internal.zak;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class t extends r2.a {

    /* renamed from: b, reason: collision with root package name */
    private final WeakReference f7278b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public t(w wVar) {
        this.f7278b = new WeakReference(wVar);
    }

    @Override // com.google.android.gms.signin.internal.zae
    public final void w(zak zakVar) {
        e0 e0Var;
        w wVar = (w) this.f7278b.get();
        if (wVar != null) {
            e0Var = wVar.f7286a;
            e0Var.k(new s(this, wVar, wVar, zakVar));
        }
    }
}
