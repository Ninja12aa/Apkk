package com.google.firebase.installations;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class i implements StateListener {

    /* renamed from: a, reason: collision with root package name */
    private final m f10942a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.tasks.d f10943b;

    public i(m mVar, com.google.android.gms.tasks.d dVar) {
        this.f10942a = mVar;
        this.f10943b = dVar;
    }

    @Override // com.google.firebase.installations.StateListener
    public boolean a(c4.d dVar) {
        if (dVar.k() && !this.f10942a.f(dVar)) {
            this.f10943b.c(k.a().b(dVar.b()).d(dVar.c()).c(dVar.h()).a());
            return true;
        }
        return false;
    }

    @Override // com.google.firebase.installations.StateListener
    public boolean b(Exception exc) {
        this.f10943b.d(exc);
        return true;
    }
}
