package Z2;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import t2.InterfaceC1708d;
import t2.InterfaceC1712h;
import t2.InterfaceC1713i;
import u.f0;
import v2.AbstractC1844f;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a extends AbstractC1844f implements InterfaceC1708d {

    /* renamed from: A, reason: collision with root package name */
    public final Bundle f5333A;

    /* renamed from: B, reason: collision with root package name */
    public final Integer f5334B;

    /* renamed from: y, reason: collision with root package name */
    public final boolean f5335y;

    /* renamed from: z, reason: collision with root package name */
    public final f0 f5336z;

    public a(Context context, Looper looper, f0 f0Var, Bundle bundle, InterfaceC1712h interfaceC1712h, InterfaceC1713i interfaceC1713i) {
        super(context, looper, 44, f0Var, interfaceC1712h, interfaceC1713i, 0);
        this.f5335y = true;
        this.f5336z = f0Var;
        this.f5333A = bundle;
        this.f5334B = (Integer) f0Var.f13244Y;
    }

    @Override // v2.AbstractC1844f, t2.InterfaceC1708d
    public final int f() {
        return 12451000;
    }

    @Override // v2.AbstractC1844f, t2.InterfaceC1708d
    public final boolean m() {
        return this.f5335y;
    }

    @Override // v2.AbstractC1844f
    public final IInterface n(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        if (queryLocalInterface instanceof d) {
            return (d) queryLocalInterface;
        }
        return new H2.a(iBinder, "com.google.android.gms.signin.internal.ISignInService", 1);
    }

    @Override // v2.AbstractC1844f
    public final Bundle p() {
        f0 f0Var = this.f5336z;
        boolean equals = this.f13761c.getPackageName().equals((String) f0Var.f13241M);
        Bundle bundle = this.f5333A;
        if (!equals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", (String) f0Var.f13241M);
        }
        return bundle;
    }

    @Override // v2.AbstractC1844f
    public final String r() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // v2.AbstractC1844f
    public final String s() {
        return "com.google.android.gms.signin.service.START";
    }
}
