package s3;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.AbstractC0576k;
import com.google.android.gms.common.internal.C0573h;
import com.google.android.gms.internal.p000authapi.zbat;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import r3.C1208b;

/* loaded from: classes.dex */
public final class e extends AbstractC0576k {

    /* renamed from: a, reason: collision with root package name */
    public final GoogleSignInOptions f16011a;

    public e(Context context, Looper looper, C0573h c0573h, GoogleSignInOptions googleSignInOptions, com.google.android.gms.common.api.m mVar, com.google.android.gms.common.api.n nVar) {
        super(context, looper, 91, c0573h, mVar, nVar);
        C1208b c1208b = googleSignInOptions != null ? new C1208b(googleSignInOptions) : new C1208b();
        c1208b.f15730i = zbat.zba();
        Set<Scope> set = c0573h.f10149b;
        if (!set.isEmpty()) {
            for (Scope scope : set) {
                HashSet hashSet = c1208b.f15722a;
                hashSet.add(scope);
                hashSet.addAll(Arrays.asList(new Scope[0]));
            }
        }
        this.f16011a = c1208b.a();
    }

    @Override // com.google.android.gms.common.internal.AbstractC0571f
    public final IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.signin.internal.ISignInService");
        return queryLocalInterface instanceof m ? (m) queryLocalInterface : new m(iBinder, "com.google.android.gms.auth.api.signin.internal.ISignInService");
    }

    @Override // com.google.android.gms.common.internal.AbstractC0571f, com.google.android.gms.common.api.g
    public final int getMinApkVersion() {
        return 12451000;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0571f
    public final String getServiceDescriptor() {
        return "com.google.android.gms.auth.api.signin.internal.ISignInService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0571f
    public final Intent getSignInIntent() {
        return j.a(getContext(), this.f16011a);
    }

    @Override // com.google.android.gms.common.internal.AbstractC0571f
    public final String getStartServiceAction() {
        return "com.google.android.gms.auth.api.signin.service.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0571f
    public final boolean providesSignIn() {
        return true;
    }
}
