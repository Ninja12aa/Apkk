package V1;

import H1.EnumC0154k;
import N1.AbstractC0166g;
import N1.AbstractC0171l;
import N1.B;
import N1.D;
import X2.AbstractC0262i3;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.HashSet;

/* loaded from: classes.dex */
public final class l extends u {
    public static final Parcelable.Creator<l> CREATOR = new U2.x(6);

    /* renamed from: W, reason: collision with root package name */
    public final String f3462W;

    /* renamed from: X, reason: collision with root package name */
    public final EnumC0154k f3463X;

    public l(p pVar) {
        super(pVar);
        this.f3462W = "instagram_login";
        this.f3463X = EnumC0154k.f1937Y;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // V1.t
    public final String e() {
        return this.f3462W;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v7, types: [boolean] */
    @Override // V1.t
    public final int k(n request) {
        ?? r22;
        kotlin.jvm.internal.l.f(request, "request");
        String a3 = AbstractC0262i3.a();
        Context e6 = d().e();
        if (e6 == null) {
            e6 = H1.w.a();
        }
        String applicationId = request.f3468V;
        HashSet permissions = request.f3466T;
        boolean a6 = request.a();
        int i5 = request.f3467U;
        int i6 = i5 == 0 ? 1 : i5;
        String c6 = c(request.f3471Y);
        String authType = request.f3474b0;
        String str = request.f3476d0;
        boolean z2 = request.f3477e0;
        boolean z6 = request.f3479g0;
        boolean z7 = request.f3480h0;
        D d4 = D.f2577a;
        Intent intent = null;
        if (!S1.a.b(D.class)) {
            try {
                kotlin.jvm.internal.l.f(applicationId, "applicationId");
                kotlin.jvm.internal.l.f(permissions, "permissions");
                kotlin.jvm.internal.l.f(authType, "authType");
                r22 = D.class;
                try {
                    Intent d6 = D.d(new B(1), applicationId, permissions, a3, a6, i6, c6, authType, false, str, z2, 2, z6, z7, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING, null, null, false, null, 3670016);
                    boolean b2 = S1.a.b(r22);
                    r22 = r22;
                    r22 = r22;
                    if (!b2 && d6 != null) {
                        try {
                            ResolveInfo resolveActivity = e6.getPackageManager().resolveActivity(d6, 0);
                            if (resolveActivity == null) {
                                r22 = r22;
                            } else {
                                String str2 = resolveActivity.activityInfo.packageName;
                                kotlin.jvm.internal.l.e(str2, "resolveInfo.activityInfo.packageName");
                                r22 = AbstractC0171l.a(e6, str2);
                                r22 = r22;
                                if (r22 != 0) {
                                    intent = d6;
                                    r22 = r22;
                                }
                            }
                        } catch (Throwable th) {
                            S1.a.a(r22, th);
                            r22 = r22;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    S1.a.a(r22, th);
                    Intent intent2 = intent;
                    a("e2e", a3);
                    H1.w wVar = H1.w.f1987a;
                    AbstractC0166g.o();
                    return t(intent2) ? 1 : 0;
                }
            } catch (Throwable th3) {
                th = th3;
                r22 = D.class;
            }
        }
        Intent intent22 = intent;
        a("e2e", a3);
        H1.w wVar2 = H1.w.f1987a;
        AbstractC0166g.o();
        return t(intent22) ? 1 : 0;
    }

    @Override // V1.u
    public final EnumC0154k p() {
        return this.f3463X;
    }

    @Override // V1.t, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i5) {
        kotlin.jvm.internal.l.f(dest, "dest");
        super.writeToParcel(dest, i5);
    }

    public l(Parcel parcel) {
        super(parcel, 0);
        this.f3462W = "instagram_login";
        this.f3463X = EnumC0154k.f1937Y;
    }
}
