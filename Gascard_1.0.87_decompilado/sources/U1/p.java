package U1;

import M1.AbstractC0143o;
import M1.EnumC0136h;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Parcel;
import android.os.Parcelable;
import io.sentry.SentryBaseEvent;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;
import t1.EnumC1700f;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class p extends K {
    public static final Parcelable.Creator<p> CREATOR = new C0612b(4);

    /* renamed from: X, reason: collision with root package name */
    public final String f4370X;

    /* renamed from: Y, reason: collision with root package name */
    public final EnumC1700f f4371Y;

    public p(v vVar) {
        super(vVar);
        this.f4370X = "instagram_login";
        this.f4371Y = EnumC1700f.INSTAGRAM_APPLICATION_WEB;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // U1.F
    public final String e() {
        return this.f4370X;
    }

    @Override // U1.F
    public final int k(s sVar) {
        Object obj;
        G5.i.f(SentryBaseEvent.JsonKeys.REQUEST, sVar);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("init", System.currentTimeMillis());
        } catch (JSONException unused) {
        }
        String jSONObject2 = jSONObject.toString();
        G5.i.e("e2e.toString()", jSONObject2);
        Context e5 = d().e();
        if (e5 == null) {
            e5 = t1.s.a();
        }
        String str = sVar.f4376Q;
        Set set = sVar.f4374L;
        boolean a6 = sVar.a();
        EnumC0615e enumC0615e = sVar.f4375M;
        if (enumC0615e == null) {
            enumC0615e = EnumC0615e.NONE;
        }
        EnumC0615e enumC0615e2 = enumC0615e;
        String c6 = c(sVar.f4377X);
        String str2 = sVar.f4380a0;
        String str3 = sVar.f4382c0;
        boolean z3 = sVar.f4383d0;
        boolean z4 = sVar.f4385f0;
        boolean z6 = sVar.f4386g0;
        M1.J j = M1.J.f2006a;
        Intent intent = null;
        if (!R1.a.b(M1.J.class)) {
            try {
                G5.i.f("applicationId", str);
                G5.i.f("permissions", set);
                G5.i.f("defaultAudience", enumC0615e2);
                G5.i.f("authType", str2);
                try {
                    obj = M1.J.class;
                    try {
                        Intent c7 = M1.J.f2006a.c(new M1.I(1), str, set, jSONObject2, a6, enumC0615e2, c6, str2, false, str3, z3, J.INSTAGRAM, z4, z6, "");
                        if (!R1.a.b(obj) && c7 != null) {
                            try {
                                ResolveInfo resolveActivity = e5.getPackageManager().resolveActivity(c7, 0);
                                if (resolveActivity != null) {
                                    String str4 = resolveActivity.activityInfo.packageName;
                                    G5.i.e("resolveInfo.activityInfo.packageName", str4);
                                    if (AbstractC0143o.a(e5, str4)) {
                                        intent = c7;
                                    }
                                }
                            } catch (Throwable th) {
                                R1.a.a(th, obj);
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        R1.a.a(th, obj);
                        Intent intent2 = intent;
                        a("e2e", jSONObject2);
                        EnumC0136h.Login.a();
                        return r(intent2) ? 1 : 0;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    obj = M1.J.class;
                }
            } catch (Throwable th4) {
                th = th4;
                obj = M1.J.class;
            }
        }
        Intent intent22 = intent;
        a("e2e", jSONObject2);
        EnumC0136h.Login.a();
        return r(intent22) ? 1 : 0;
    }

    @Override // U1.K
    public final EnumC1700f n() {
        return this.f4371Y;
    }

    @Override // U1.F, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        G5.i.f("dest", parcel);
        super.writeToParcel(parcel, i6);
    }

    public p(Parcel parcel) {
        super(parcel, 0);
        this.f4370X = "instagram_login";
        this.f4371Y = EnumC1700f.INSTAGRAM_APPLICATION_WEB;
    }
}
