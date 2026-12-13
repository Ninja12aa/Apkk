package com.google.android.gms.common.api.internal;

import S0.C0272w;
import android.accounts.Account;
import android.content.Context;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.internal.AbstractC0571f;
import com.google.android.gms.common.internal.C0573h;
import com.google.android.gms.internal.base.zac;
import java.util.Set;
import u3.C1283b;

/* loaded from: classes.dex */
public final class I extends M3.c implements com.google.android.gms.common.api.m, com.google.android.gms.common.api.n {
    public static final L3.b l = L3.c.f4328a;

    /* renamed from: a, reason: collision with root package name */
    public final Context f10012a;

    /* renamed from: b, reason: collision with root package name */
    public final Handler f10013b;

    /* renamed from: c, reason: collision with root package name */
    public final L3.b f10014c;

    /* renamed from: d, reason: collision with root package name */
    public final Set f10015d;

    /* renamed from: e, reason: collision with root package name */
    public final C0573h f10016e;

    /* renamed from: f, reason: collision with root package name */
    public M3.a f10017f;

    /* renamed from: k, reason: collision with root package name */
    public C0272w f10018k;

    public I(Context context, Handler handler, C0573h c0573h) {
        super("com.google.android.gms.signin.internal.ISignInCallbacks");
        this.f10012a = context;
        this.f10013b = handler;
        this.f10016e = c0573h;
        this.f10015d = c0573h.f10148a;
        this.f10014c = l;
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0547f
    public final void d(int i9) {
        C0272w c0272w = this.f10018k;
        A a2 = (A) ((C0548g) c0272w.f6190f).f10067w.get((C0542a) c0272w.f6187c);
        if (a2 != null) {
            if (a2.m) {
                a2.n(new C1283b(17));
            } else {
                a2.d(i9);
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0547f
    public final void e() {
        M3.a aVar = this.f10017f;
        aVar.getClass();
        try {
            aVar.f4368b.getClass();
            Account account = new Account(AbstractC0571f.DEFAULT_ACCOUNT, "com.google");
            GoogleSignInAccount b9 = AbstractC0571f.DEFAULT_ACCOUNT.equals(account.name) ? s3.b.a(aVar.getContext()).b() : null;
            Integer num = aVar.f4370d;
            com.google.android.gms.common.internal.D.g(num);
            com.google.android.gms.common.internal.z zVar = new com.google.android.gms.common.internal.z(2, account, num.intValue(), b9);
            M3.d dVar = (M3.d) aVar.getService();
            M3.f fVar = new M3.f(1, zVar);
            Parcel zaa = dVar.zaa();
            zac.zab(zaa, fVar);
            zac.zac(zaa, this);
            dVar.zac(12, zaa);
        } catch (RemoteException e9) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                this.f10013b.post(new T(this, new M3.g(1, new C1283b(8, null), null)));
            } catch (RemoteException unused) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e9);
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0556o
    public final void g(C1283b c1283b) {
        this.f10018k.c(c1283b);
    }
}
