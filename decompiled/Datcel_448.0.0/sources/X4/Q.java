package X4;

import Y4.C0334l;
import Y4.InterfaceC0338p;
import com.google.android.gms.common.api.Status;
import com.google.firebase.auth.FirebaseAuth;

/* loaded from: classes.dex */
public final class Q implements InterfaceC0338p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC0315o f7531a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FirebaseAuth f7532b;

    public Q(FirebaseAuth firebaseAuth, AbstractC0315o abstractC0315o) {
        this.f7531a = abstractC0315o;
        this.f7532b = firebaseAuth;
    }

    @Override // Y4.InterfaceC0337o
    public final void zza(Status status) {
        int i9 = status.f9979a;
        if (i9 == 17011 || i9 == 17021 || i9 == 17005) {
            FirebaseAuth firebaseAuth = this.f7532b;
            firebaseAuth.q();
            Y4.D d4 = firebaseAuth.f10943x;
            if (d4 != null) {
                C0334l c0334l = d4.f7898b;
                c0334l.f7996d.removeCallbacks(c0334l.f7997e);
            }
        }
    }
}
