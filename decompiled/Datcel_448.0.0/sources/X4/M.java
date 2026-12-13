package X4;

import com.google.firebase.auth.FirebaseAuth;
import e7.U;

/* loaded from: classes.dex */
public final class M extends x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ U f7517a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FirebaseAuth f7518b;

    public M(FirebaseAuth firebaseAuth, U u6) {
        this.f7517a = u6;
        this.f7518b = firebaseAuth;
    }

    @Override // X4.x
    public final void onCodeSent(String str, w wVar) {
        String str2 = (String) this.f7518b.f10928g.f7964d;
        com.google.android.gms.common.internal.D.g(str2);
        this.f7517a.onVerificationCompleted(u.k(str, str2));
    }

    @Override // X4.x
    public final void onVerificationCompleted(u uVar) {
        this.f7517a.onVerificationCompleted(uVar);
    }

    @Override // X4.x
    public final void onVerificationFailed(Q4.j jVar) {
        this.f7517a.onVerificationFailed(jVar);
    }

    @Override // X4.x
    public final void onCodeAutoRetrievalTimeOut(String str) {
    }
}
