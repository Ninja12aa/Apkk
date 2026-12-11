package V1;

import B.AbstractC0020i;
import N1.AbstractC0166g;
import N1.B;
import N1.D;
import X2.AbstractC0262i3;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class m extends u {
    public static final Parcelable.Creator<m> CREATOR = new U2.x(7);

    /* renamed from: W, reason: collision with root package name */
    public final String f3464W;

    public m(p pVar) {
        super(pVar);
        this.f3464W = "katana_proxy_auth";
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // V1.t
    public final String e() {
        return this.f3464W;
    }

    @Override // V1.t
    public final int k(n request) {
        kotlin.jvm.internal.l.f(request, "request");
        boolean z2 = H1.w.f1998m && AbstractC0166g.c() != null && AbstractC0020i.c(request.f3465S);
        String a3 = AbstractC0262i3.a();
        d().e();
        String applicationId = request.f3468V;
        HashSet permissions = request.f3466T;
        boolean a6 = request.a();
        int i5 = request.f3467U;
        int i6 = i5 == 0 ? 1 : i5;
        String c6 = c(request.f3471Y);
        String authType = request.f3474b0;
        String str = request.f3476d0;
        boolean z6 = request.f3477e0;
        boolean z7 = request.f3479g0;
        boolean z8 = request.f3480h0;
        String str2 = request.f3483k0;
        int i7 = request.f3485n0;
        if (i7 != 0) {
            AbstractC0020i.r(i7);
        }
        String str3 = request.f3469W;
        String str4 = request.f3470X;
        boolean z9 = request.f3481i0;
        String str5 = request.f3482j0;
        D d4 = D.f2577a;
        ArrayList<Intent> arrayList = null;
        if (!S1.a.b(D.class)) {
            try {
                kotlin.jvm.internal.l.f(applicationId, "applicationId");
                kotlin.jvm.internal.l.f(permissions, "permissions");
                kotlin.jvm.internal.l.f(authType, "authType");
                ArrayList arrayList2 = D.f2578b;
                ArrayList arrayList3 = new ArrayList();
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    boolean z10 = z8;
                    String str6 = str2;
                    String str7 = str3;
                    Intent d6 = D.d((B) it.next(), applicationId, permissions, a3, a6, i6, c6, authType, z2, str, z6, 1, z7, z10, str6, str7, str4, z9, str5, 1048576);
                    if (d6 != null) {
                        arrayList3.add(d6);
                    }
                    z8 = z10;
                    str2 = str6;
                    str3 = str7;
                }
                arrayList = arrayList3;
            } catch (Throwable th) {
                S1.a.a(D.class, th);
            }
        }
        a("e2e", a3);
        int i8 = 0;
        for (Intent intent : arrayList) {
            i8++;
            H1.w wVar = H1.w.f1987a;
            AbstractC0166g.o();
            if (t(intent)) {
                return i8;
            }
        }
        return 0;
    }

    public m(Parcel parcel) {
        super(parcel, 0);
        this.f3464W = "katana_proxy_auth";
    }
}
