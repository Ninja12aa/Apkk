package com.google.firebase.installations;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class j implements StateListener {

    /* renamed from: a, reason: collision with root package name */
    final com.google.android.gms.tasks.d f10944a;

    public j(com.google.android.gms.tasks.d dVar) {
        this.f10944a = dVar;
    }

    @Override // com.google.firebase.installations.StateListener
    public boolean a(c4.d dVar) {
        if (!dVar.l() && !dVar.k() && !dVar.i()) {
            return false;
        }
        this.f10944a.e(dVar.d());
        return true;
    }

    @Override // com.google.firebase.installations.StateListener
    public boolean b(Exception exc) {
        return false;
    }
}
