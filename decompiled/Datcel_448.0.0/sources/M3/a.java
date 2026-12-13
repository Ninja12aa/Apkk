package M3;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.api.m;
import com.google.android.gms.common.api.n;
import com.google.android.gms.common.internal.AbstractC0576k;
import com.google.android.gms.common.internal.C0573h;

/* loaded from: classes.dex */
public final class a extends AbstractC0576k implements com.google.android.gms.common.api.g {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f4367a;

    /* renamed from: b, reason: collision with root package name */
    public final C0573h f4368b;

    /* renamed from: c, reason: collision with root package name */
    public final Bundle f4369c;

    /* renamed from: d, reason: collision with root package name */
    public final Integer f4370d;

    public a(Context context, Looper looper, C0573h c0573h, Bundle bundle, m mVar, n nVar) {
        super(context, looper, 44, c0573h, mVar, nVar);
        this.f4367a = true;
        this.f4368b = c0573h;
        this.f4369c = bundle;
        this.f4370d = c0573h.f10154g;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0571f
    public final IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return queryLocalInterface instanceof d ? (d) queryLocalInterface : new d(iBinder, "com.google.android.gms.signin.internal.ISignInService");
    }

    @Override // com.google.android.gms.common.internal.AbstractC0571f
    public final Bundle getGetServiceRequestExtraArgs() {
        C0573h c0573h = this.f4368b;
        boolean equals = getContext().getPackageName().equals(c0573h.f10151d);
        Bundle bundle = this.f4369c;
        if (!equals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", c0573h.f10151d);
        }
        return bundle;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0571f, com.google.android.gms.common.api.g
    public final int getMinApkVersion() {
        return 12451000;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0571f
    public final String getServiceDescriptor() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0571f
    public final String getStartServiceAction() {
        return "com.google.android.gms.signin.service.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0571f, com.google.android.gms.common.api.g
    public final boolean requiresSignIn() {
        return this.f4367a;
    }
}
