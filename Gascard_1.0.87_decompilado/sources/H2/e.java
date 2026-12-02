package H2;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.util.Base64;
import io.sentry.util.q;
import o2.C1497b;
import u.f0;
import u2.t;
import v2.AbstractC1844f;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class e extends AbstractC1844f {

    /* renamed from: y, reason: collision with root package name */
    public final C1497b f1420y;

    public e(Context context, Looper looper, f0 f0Var, C1497b c1497b, t tVar, t tVar2) {
        super(context, looper, 68, f0Var, tVar, tVar2, 0);
        c1497b = c1497b == null ? C1497b.f12185M : c1497b;
        q qVar = new q(4, false);
        qVar.f10417L = Boolean.FALSE;
        C1497b c1497b2 = C1497b.f12185M;
        c1497b.getClass();
        qVar.f10417L = Boolean.valueOf(c1497b.f12186H);
        qVar.f10418M = c1497b.f12187L;
        byte[] bArr = new byte[16];
        b.f1417a.nextBytes(bArr);
        qVar.f10418M = Base64.encodeToString(bArr, 11);
        this.f1420y = new C1497b(qVar);
    }

    @Override // v2.AbstractC1844f, t2.InterfaceC1708d
    public final int f() {
        return 12800000;
    }

    @Override // v2.AbstractC1844f
    public final IInterface n(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        if (queryLocalInterface instanceof f) {
            return (f) queryLocalInterface;
        }
        return new a(iBinder, "com.google.android.gms.auth.api.credentials.internal.ICredentialsService", 0);
    }

    @Override // v2.AbstractC1844f
    public final Bundle p() {
        C1497b c1497b = this.f1420y;
        c1497b.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("consumer_package", null);
        bundle.putBoolean("force_save_dialog", c1497b.f12186H);
        bundle.putString("log_session_id", c1497b.f12187L);
        return bundle;
    }

    @Override // v2.AbstractC1844f
    public final String r() {
        return "com.google.android.gms.auth.api.credentials.internal.ICredentialsService";
    }

    @Override // v2.AbstractC1844f
    public final String s() {
        return "com.google.android.gms.auth.api.credentials.service.START";
    }
}
