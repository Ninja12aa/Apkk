package I8;

import android.content.Context;
import android.text.TextUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: I8.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C0634b implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f3024a = AbstractC0635c.s();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3025b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final JSONObject f3026c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3027d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f3028e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f3029f;

    public C0634b(String str, JSONObject jSONObject, String str2, String str3, long j10) {
        this.f3025b = str;
        this.f3026c = jSONObject;
        this.f3027d = str2;
        this.f3028e = str3;
        this.f3029f = String.valueOf(j10);
        Q.a().getClass();
        C c10 = (C) Q.f3000b.get(str2);
        if (c10 != null) {
            c10.a("oper");
        }
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        JSONArray jSONArray;
        W.a("Begin to run EventRecordTask...");
        Q.a().f3002a.getClass();
        String str = this.f3027d;
        String str2 = this.f3028e;
        P pR = AbstractC0635c.r(str, str2);
        int i10 = pR != null ? pR.f2995g : 10;
        Context context = this.f3024a;
        if (C0639g.a(context, 5242880, "stat_v2_1")) {
            W.c("hmsSdk", "stat sp file reach max limited size, delete it");
            C0642j.c(context, "stat_v2_1", new String[0]);
            return;
        }
        C0637e c0637e = new C0637e();
        c0637e.f3041b = this.f3025b;
        c0637e.f3042c = this.f3026c.toString();
        c0637e.f3040a = str2;
        c0637e.f3043d = this.f3029f;
        c0637e.f3044e = null;
        c0637e.f3045f = null;
        try {
            JSONObject jSONObjectC = c0637e.c();
            String strE = AbstractC0635c.e(str, str2);
            String strB = C0642j.b(context, "stat_v2_1", strE);
            try {
                jSONArray = !TextUtils.isEmpty(strB) ? new JSONArray(strB) : new JSONArray();
            } catch (JSONException unused) {
                W.d("Cached data corrupted: stat_v2_1");
                jSONArray = new JSONArray();
            }
            jSONArray.put(jSONObjectC);
            C0642j.e(context, "stat_v2_1", strE, jSONArray.toString());
            if (jSONArray.toString().length() > i10 * 1024) {
                C0645m c0645mA = C0645m.a();
                c0645mA.getClass();
                P pR2 = AbstractC0635c.r(str, str2);
                if (!(pR2 != null ? pR2.f2998j : true)) {
                    W.c("hmsSdk", "auto report is closed tag:" + str);
                    return;
                }
                P pR3 = AbstractC0635c.r(str, str2);
                long j10 = pR3 != null ? pR3.f2999k : 0L;
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - j10 <= 30000) {
                    W.f("hmsSdk", "autoReport timeout. interval < 30s ");
                    return;
                }
                W.a("begin to call onReport!");
                P pR4 = AbstractC0635c.r(str, str2);
                if (pR4 != null) {
                    pR4.f2999k = jCurrentTimeMillis;
                }
                c0645mA.d(str, str2, Q.a().f3002a.f3069d);
            }
        } catch (JSONException unused2) {
            W.e("hmsSdk", "eventRecord toJson error! The record failed.");
        }
    }
}
