package q2;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.util.Base64;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Scope;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import p2.C1540b;
import u.f0;
import u2.t;
import v2.AbstractC1844f;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: q2.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1561e extends AbstractC1844f {

    /* renamed from: y, reason: collision with root package name */
    public final GoogleSignInOptions f12428y;

    public C1561e(Context context, Looper looper, f0 f0Var, GoogleSignInOptions googleSignInOptions, t tVar, t tVar2) {
        super(context, looper, 91, f0Var, tVar, tVar2, 0);
        C1540b c1540b;
        Set<Scope> set = (Set) f0Var.f13240L;
        if (googleSignInOptions != null) {
            c1540b = new C1540b(googleSignInOptions);
        } else {
            c1540b = new C1540b();
        }
        byte[] bArr = new byte[16];
        H2.b.f1417a.nextBytes(bArr);
        c1540b.f12356g = Base64.encodeToString(bArr, 11);
        if (!set.isEmpty()) {
            for (Scope scope : set) {
                HashSet hashSet = (HashSet) c1540b.f12353d;
                hashSet.add(scope);
                hashSet.addAll(Arrays.asList(new Scope[0]));
            }
        }
        this.f12428y = c1540b.a();
    }

    @Override // v2.AbstractC1844f, t2.InterfaceC1708d
    public final int f() {
        return 12451000;
    }

    @Override // v2.AbstractC1844f
    public final IInterface n(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.signin.internal.ISignInService");
        if (queryLocalInterface instanceof m) {
            return (m) queryLocalInterface;
        }
        return new H2.a(iBinder, "com.google.android.gms.auth.api.signin.internal.ISignInService", 0);
    }

    @Override // v2.AbstractC1844f
    public final String r() {
        return "com.google.android.gms.auth.api.signin.internal.ISignInService";
    }

    @Override // v2.AbstractC1844f
    public final String s() {
        return "com.google.android.gms.auth.api.signin.service.START";
    }
}
