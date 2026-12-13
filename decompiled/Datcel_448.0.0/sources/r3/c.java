package r3;

import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.s;

/* loaded from: classes.dex */
public final class c implements s {

    /* renamed from: a, reason: collision with root package name */
    public final Status f15731a;

    /* renamed from: b, reason: collision with root package name */
    public final GoogleSignInAccount f15732b;

    public c(GoogleSignInAccount googleSignInAccount, Status status) {
        this.f15732b = googleSignInAccount;
        this.f15731a = status;
    }

    @Override // com.google.android.gms.common.api.s
    public final Status getStatus() {
        return this.f15731a;
    }
}
