package X4;

import Y4.C0329g;
import com.google.android.gms.internal.p002firebaseauthapi.zzahn;
import com.google.firebase.auth.FirebaseAuth;

/* renamed from: X4.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0308h implements Y4.M {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FirebaseAuth f7557a;

    public C0308h(FirebaseAuth firebaseAuth) {
        this.f7557a = firebaseAuth;
    }

    @Override // Y4.M
    public final void a(zzahn zzahnVar, AbstractC0315o abstractC0315o) {
        com.google.android.gms.common.internal.D.g(zzahnVar);
        com.google.android.gms.common.internal.D.g(abstractC0315o);
        ((C0329g) abstractC0315o).f7965a = zzahnVar;
        FirebaseAuth firebaseAuth = this.f7557a;
        firebaseAuth.getClass();
        FirebaseAuth.m(firebaseAuth, abstractC0315o, zzahnVar, true, false);
    }
}
