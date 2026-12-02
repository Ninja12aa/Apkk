package com.google.firebase.installations;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
