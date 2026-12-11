package i3;

import D2.h;
import D2.i;
import F2.AbstractC0133i;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import u.o0;

/* renamed from: i3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1452a extends AbstractC0133i implements D2.c {

    /* renamed from: A, reason: collision with root package name */
    public final boolean f9996A;

    /* renamed from: B, reason: collision with root package name */
    public final o0 f9997B;

    /* renamed from: C, reason: collision with root package name */
    public final Bundle f9998C;

    /* renamed from: D, reason: collision with root package name */
    public final Integer f9999D;

    public C1452a(Context context, Looper looper, o0 o0Var, Bundle bundle, h hVar, i iVar) {
        super(context, looper, 44, o0Var, hVar, iVar);
        this.f9996A = true;
        this.f9997B = o0Var;
        this.f9998C = bundle;
        this.f9999D = (Integer) o0Var.f12066f;
    }

    @Override // F2.AbstractC0129e, D2.c
    public final int a() {
        return 12451000;
    }

    @Override // F2.AbstractC0129e, D2.c
    public final boolean b() {
        return this.f9996A;
    }

    @Override // F2.AbstractC0129e
    public final IInterface d(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return queryLocalInterface instanceof d ? (d) queryLocalInterface : new d(iBinder, "com.google.android.gms.signin.internal.ISignInService", 0);
    }

    @Override // F2.AbstractC0129e
    public final Bundle k() {
        o0 o0Var = this.f9997B;
        boolean equals = this.f1535c.getPackageName().equals((String) o0Var.f12063c);
        Bundle bundle = this.f9998C;
        if (!equals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", (String) o0Var.f12063c);
        }
        return bundle;
    }

    @Override // F2.AbstractC0129e
    public final String o() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // F2.AbstractC0129e
    public final String p() {
        return "com.google.android.gms.signin.service.START";
    }
}
