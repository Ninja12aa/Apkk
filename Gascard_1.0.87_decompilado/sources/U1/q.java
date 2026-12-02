package U1;

import M1.AbstractC0138j;
import M1.EnumC0136h;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import io.sentry.SentryBaseEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class q extends K {
    public static final Parcelable.Creator<q> CREATOR = new C0612b(5);

    /* renamed from: X, reason: collision with root package name */
    public final String f4372X;

    public q(v vVar) {
        super(vVar);
        this.f4372X = "katana_proxy_auth";
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // U1.F
    public final String e() {
        return this.f4372X;
    }

    @Override // U1.F
    public final int k(s sVar) {
        boolean z3;
        G5.i.f(SentryBaseEvent.JsonKeys.REQUEST, sVar);
        r rVar = sVar.f4373H;
        if (t1.s.f13007m && AbstractC0138j.b() != null && rVar.a()) {
            z3 = true;
        } else {
            z3 = false;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("init", System.currentTimeMillis());
        } catch (JSONException unused) {
        }
        String jSONObject2 = jSONObject.toString();
        G5.i.e("e2e.toString()", jSONObject2);
        d();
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
        boolean z4 = sVar.f4383d0;
        boolean z6 = sVar.f4385f0;
        boolean z7 = sVar.f4386g0;
        String str4 = sVar.h0;
        EnumC0611a enumC0611a = sVar.f4389k0;
        if (enumC0611a != null) {
            enumC0611a.name();
        }
        M1.J j = M1.J.f2006a;
        ArrayList<Intent> arrayList = null;
        if (!R1.a.b(M1.J.class)) {
            try {
                G5.i.f("applicationId", str);
                G5.i.f("permissions", set);
                G5.i.f("defaultAudience", enumC0615e2);
                G5.i.f("authType", str2);
                ArrayList arrayList2 = M1.J.f2007b;
                ArrayList arrayList3 = new ArrayList();
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    boolean z8 = z6;
                    boolean z9 = z4;
                    String str5 = str4;
                    boolean z10 = z7;
                    String str6 = str3;
                    Intent c7 = M1.J.f2006a.c((M1.I) it.next(), str, set, jSONObject2, a6, enumC0615e2, c6, str2, z3, str6, z9, J.FACEBOOK, z8, z10, str5);
                    if (c7 != null) {
                        arrayList3.add(c7);
                    }
                    str3 = str6;
                    z4 = z9;
                    z6 = z8;
                    z7 = z10;
                    str4 = str5;
                }
                arrayList = arrayList3;
            } catch (Throwable th) {
                R1.a.a(th, M1.J.class);
            }
        }
        a("e2e", jSONObject2);
        int i6 = 0;
        for (Intent intent : arrayList) {
            i6++;
            EnumC0136h.Login.a();
            if (r(intent)) {
                return i6;
            }
        }
        return 0;
    }

    public q(Parcel parcel) {
        super(parcel, 0);
        this.f4372X = "katana_proxy_auth";
    }
}
