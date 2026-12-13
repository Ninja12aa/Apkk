package Y4;

import X4.C0308h;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.p002firebaseauthapi.zzaei;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.auth.FirebaseAuth;

/* renamed from: Y4.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0331i {

    /* renamed from: a, reason: collision with root package name */
    public final C0329g f7980a;

    public C0331i(C0329g c0329g) {
        this.f7980a = c0329g;
    }

    public final Task a(X4.s sVar, String str) {
        com.google.android.gms.common.internal.D.g(sVar);
        C0329g c0329g = this.f7980a;
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(Q4.i.g(c0329g.f7967c));
        firebaseAuth.getClass();
        if (sVar instanceof X4.y) {
            C0308h c0308h = new C0308h(firebaseAuth);
            return firebaseAuth.f10926e.zza(firebaseAuth.f10922a, (X4.y) sVar, c0329g, str, c0308h);
        }
        if (!(sVar instanceof X4.B)) {
            return Tasks.forException(zzaei.zza(new Status(17499, null, null, null)));
        }
        String str2 = firebaseAuth.f10932k;
        C0308h c0308h2 = new C0308h(firebaseAuth);
        return firebaseAuth.f10926e.zza(firebaseAuth.f10922a, (X4.B) sVar, c0329g, str, str2, c0308h2);
    }
}
