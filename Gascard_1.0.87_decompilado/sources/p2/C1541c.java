package p2;

import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
import t2.InterfaceC1718n;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: p2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1541c implements InterfaceC1718n {

    /* renamed from: H, reason: collision with root package name */
    public final Status f12359H;

    /* renamed from: L, reason: collision with root package name */
    public final GoogleSignInAccount f12360L;

    public C1541c(GoogleSignInAccount googleSignInAccount, Status status) {
        this.f12360L = googleSignInAccount;
        this.f12359H = status;
    }

    @Override // t2.InterfaceC1718n
    public final Status a() {
        return this.f12359H;
    }
}
