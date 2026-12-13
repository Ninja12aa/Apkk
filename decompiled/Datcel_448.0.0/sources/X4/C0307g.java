package X4;

import Y4.C0329g;
import Y4.C0334l;
import Y4.InterfaceC0337o;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.p002firebaseauthapi.zzahn;
import com.google.firebase.auth.FirebaseAuth;

/* renamed from: X4.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0307g implements InterfaceC0337o, Y4.M {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7555a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FirebaseAuth f7556b;

    public /* synthetic */ C0307g(FirebaseAuth firebaseAuth, int i9) {
        this.f7555a = i9;
        this.f7556b = firebaseAuth;
    }

    @Override // Y4.M
    public final void a(zzahn zzahnVar, AbstractC0315o abstractC0315o) {
        switch (this.f7555a) {
            case 0:
                com.google.android.gms.common.internal.D.g(zzahnVar);
                com.google.android.gms.common.internal.D.g(abstractC0315o);
                ((C0329g) abstractC0315o).f7965a = zzahnVar;
                FirebaseAuth firebaseAuth = this.f7556b;
                firebaseAuth.getClass();
                FirebaseAuth.m(firebaseAuth, abstractC0315o, zzahnVar, true, true);
                break;
            default:
                FirebaseAuth firebaseAuth2 = this.f7556b;
                firebaseAuth2.getClass();
                FirebaseAuth.m(firebaseAuth2, abstractC0315o, zzahnVar, true, true);
                break;
        }
    }

    @Override // Y4.InterfaceC0337o
    public final void zza(Status status) {
        switch (this.f7555a) {
            case 0:
                int i9 = status.f9979a;
                if (i9 == 17011 || i9 == 17021 || i9 == 17005 || i9 == 17091) {
                    FirebaseAuth firebaseAuth = this.f7556b;
                    firebaseAuth.q();
                    Y4.D d4 = firebaseAuth.f10943x;
                    if (d4 != null) {
                        C0334l c0334l = d4.f7898b;
                        c0334l.f7996d.removeCallbacks(c0334l.f7997e);
                        break;
                    }
                }
                break;
            default:
                int i10 = status.f9979a;
                if (i10 == 17011 || i10 == 17021 || i10 == 17005) {
                    FirebaseAuth firebaseAuth2 = this.f7556b;
                    firebaseAuth2.q();
                    Y4.D d7 = firebaseAuth2.f10943x;
                    if (d7 != null) {
                        C0334l c0334l2 = d7.f7898b;
                        c0334l2.f7996d.removeCallbacks(c0334l2.f7997e);
                        break;
                    }
                }
                break;
        }
    }
}
