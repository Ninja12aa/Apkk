package R2;

import J2.AbstractC0082i;
import J2.E;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class n extends B {
    public static final Parcelable.Creator<n> CREATOR = new C0247a(5);

    /* renamed from: e, reason: collision with root package name */
    public final String f5770e;

    public n(q qVar) {
        super(qVar);
        this.f5770e = "katana_proxy_auth";
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // R2.y
    public final String e() {
        return this.f5770e;
    }

    @Override // R2.y
    public final int k(o request) {
        kotlin.jvm.internal.k.f(request, "request");
        boolean z8 = q2.s.m && AbstractC0082i.c() != null && B2.v.f(request.f5776a);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("init", System.currentTimeMillis());
        } catch (JSONException unused) {
        }
        String jSONObject2 = jSONObject.toString();
        kotlin.jvm.internal.k.e(jSONObject2, "e2e.toString()");
        d();
        String applicationId = request.f5779d;
        Set permissions = request.f5777b;
        boolean a2 = request.a();
        int i9 = request.f5778c;
        int i10 = i9 == 0 ? 1 : i9;
        String c3 = c(request.f5780e);
        String authType = request.f5783u;
        String str = request.f5785w;
        boolean z9 = request.f5786x;
        boolean z10 = request.f5788z;
        boolean z11 = request.f5771A;
        String str2 = request.f5772B;
        int i11 = request.f5775E;
        if (i11 != 0) {
            B2.v.t(i11);
        }
        E e9 = E.f3479a;
        ArrayList<Intent> arrayList = null;
        if (!O2.a.b(E.class)) {
            try {
                kotlin.jvm.internal.k.f(applicationId, "applicationId");
                kotlin.jvm.internal.k.f(permissions, "permissions");
                kotlin.jvm.internal.k.f(authType, "authType");
                ArrayList arrayList2 = E.f3480b;
                ArrayList arrayList3 = new ArrayList();
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    boolean z12 = z10;
                    String str3 = str2;
                    boolean z13 = z11;
                    boolean z14 = z9;
                    Intent c9 = E.f3479a.c((J2.C) it.next(), applicationId, permissions, jSONObject2, a2, i10, c3, authType, z8, str, z14, 1, z12, z13, str3);
                    if (c9 != null) {
                        arrayList3.add(c9);
                    }
                    z9 = z14;
                    z10 = z12;
                    z11 = z13;
                    str2 = str3;
                }
                arrayList = arrayList3;
            } catch (Throwable th) {
                O2.a.a(th, E.class);
            }
        }
        a("e2e", jSONObject2);
        int i12 = 0;
        for (Intent intent : arrayList) {
            i12++;
            B2.v.d(1);
            if (r(intent)) {
                return i12;
            }
        }
        return 0;
    }

    public n(Parcel parcel) {
        super(0, parcel);
        this.f5770e = "katana_proxy_auth";
    }
}
