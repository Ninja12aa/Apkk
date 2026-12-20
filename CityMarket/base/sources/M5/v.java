package M5;

import X5.J;
import android.accounts.Account;
import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import p227o5.C3127d;
import p275r5.AbstractC3239h;
import p275r5.C3236e;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.2.1 */
/* JADX INFO: loaded from: classes.dex */
public final class v extends AbstractC3239h {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final Context f4667G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final int f4668H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final String f4669I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final int f4670J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final boolean f4671K;

    public v(Context context, Looper looper, C3236e c3236e, p5.h.b bVar, p5.h.c cVar, int i10, int i11, boolean z10) {
        super(context, looper, 4, c3236e, bVar, cVar);
        this.f4667G = context;
        this.f4668H = i10;
        Account account = c3236e.f35553a;
        this.f4669I = account != null ? account.name : null;
        this.f4670J = i11;
        this.f4671K = z10;
    }

    @Override // p275r5.AbstractC3234c
    public final String A() {
        return "com.google.android.gms.wallet.service.BIND";
    }

    @Override // p275r5.AbstractC3234c
    public final boolean D() {
        return true;
    }

    @Override // p275r5.AbstractC3234c, p5.a.f
    public final int l() {
        return 12600000;
    }

    @Override // p275r5.AbstractC3234c
    public final /* synthetic */ IInterface s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.wallet.internal.IOwService");
        return iInterfaceQueryLocalInterface instanceof p ? (p) iInterfaceQueryLocalInterface : new p(iBinder);
    }

    @Override // p275r5.AbstractC3234c
    public final C3127d[] u() {
        return J.f9442b;
    }

    @Override // p275r5.AbstractC3234c
    public final String z() {
        return "com.google.android.gms.wallet.internal.IOwService";
    }
}
