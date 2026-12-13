package R2;

import J2.AbstractC0087n;
import J2.E;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Set;
import org.apache.tika.utils.StringUtils;
import org.json.JSONException;
import org.json.JSONObject;
import q2.EnumC1160e;

/* loaded from: classes.dex */
public final class m extends B {
    public static final Parcelable.Creator<m> CREATOR = new C0247a(4);

    /* renamed from: e, reason: collision with root package name */
    public final String f5768e;

    /* renamed from: f, reason: collision with root package name */
    public final EnumC1160e f5769f;

    public m(q qVar) {
        super(qVar);
        this.f5768e = "instagram_login";
        this.f5769f = EnumC1160e.INSTAGRAM_APPLICATION_WEB;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // R2.y
    public final String e() {
        return this.f5768e;
    }

    @Override // R2.y
    public final int k(o request) {
        Object obj;
        kotlin.jvm.internal.k.f(request, "request");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("init", System.currentTimeMillis());
        } catch (JSONException unused) {
        }
        String jSONObject2 = jSONObject.toString();
        kotlin.jvm.internal.k.e(jSONObject2, "e2e.toString()");
        Context e9 = d().e();
        if (e9 == null) {
            e9 = q2.s.a();
        }
        String applicationId = request.f5779d;
        Set permissions = request.f5777b;
        boolean a2 = request.a();
        int i9 = request.f5778c;
        int i10 = i9 == 0 ? 1 : i9;
        String c3 = c(request.f5780e);
        String authType = request.f5783u;
        String str = request.f5785w;
        boolean z8 = request.f5786x;
        boolean z9 = request.f5788z;
        boolean z10 = request.f5771A;
        E e10 = E.f3479a;
        Intent intent = null;
        if (!O2.a.b(E.class)) {
            try {
                kotlin.jvm.internal.k.f(applicationId, "applicationId");
                kotlin.jvm.internal.k.f(permissions, "permissions");
                kotlin.jvm.internal.k.f(authType, "authType");
                try {
                    obj = E.class;
                    try {
                        Intent c9 = E.f3479a.c(new J2.C(1), applicationId, permissions, jSONObject2, a2, i10, c3, authType, false, str, z8, 2, z9, z10, StringUtils.EMPTY);
                        if (!O2.a.b(obj) && c9 != null) {
                            try {
                                ResolveInfo resolveActivity = e9.getPackageManager().resolveActivity(c9, 0);
                                if (resolveActivity != null) {
                                    String str2 = resolveActivity.activityInfo.packageName;
                                    kotlin.jvm.internal.k.e(str2, "resolveInfo.activityInfo.packageName");
                                    if (AbstractC0087n.a(e9, str2)) {
                                        intent = c9;
                                    }
                                }
                            } catch (Throwable th) {
                                O2.a.a(th, obj);
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        O2.a.a(th, obj);
                        Intent intent2 = intent;
                        a("e2e", jSONObject2);
                        B2.v.d(1);
                        return r(intent2) ? 1 : 0;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    obj = E.class;
                }
            } catch (Throwable th4) {
                th = th4;
                obj = E.class;
            }
        }
        Intent intent22 = intent;
        a("e2e", jSONObject2);
        B2.v.d(1);
        return r(intent22) ? 1 : 0;
    }

    @Override // R2.B
    public final EnumC1160e n() {
        return this.f5769f;
    }

    @Override // R2.y, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i9) {
        kotlin.jvm.internal.k.f(dest, "dest");
        super.writeToParcel(dest, i9);
    }

    public m(Parcel parcel) {
        super(0, parcel);
        this.f5768e = "instagram_login";
        this.f5769f = EnumC1160e.INSTAGRAM_APPLICATION_WEB;
    }
}
