package U1;

import java.util.Arrays;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: U1.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0616f implements t1.w {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4337a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0622l f4338b;

    public /* synthetic */ C0616f(C0622l c0622l, int i6) {
        this.f4337a = i6;
        this.f4338b = c0622l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, U1.j] */
    /* JADX WARN: Type inference failed for: r1v3, types: [t1.n, java.lang.RuntimeException] */
    /* JADX WARN: Type inference failed for: r1v7, types: [t1.n, java.lang.RuntimeException] */
    @Override // t1.w
    public final void a(t1.D d6) {
        switch (this.f4337a) {
            case 0:
                C0622l c0622l = this.f4338b;
                if (!c0622l.f4362l1) {
                    t1.r rVar = d6.f12895c;
                    if (rVar != null) {
                        t1.n nVar = rVar.f12995b0;
                        if (nVar == null) {
                            nVar = new t1.n();
                        }
                        c0622l.W(nVar);
                        return;
                    }
                    JSONObject jSONObject = d6.f12894b;
                    if (jSONObject == null) {
                        jSONObject = new JSONObject();
                    }
                    ?? obj = new Object();
                    try {
                        String string = jSONObject.getString("user_code");
                        obj.f4352L = string;
                        obj.f4351H = String.format(Locale.ENGLISH, "https://facebook.com/device?user_code=%1$s&qr=1", Arrays.copyOf(new Object[]{string}, 1));
                        obj.f4353M = jSONObject.getString("code");
                        obj.f4354Q = jSONObject.getLong("interval");
                        c0622l.a0(obj);
                        return;
                    } catch (JSONException e5) {
                        c0622l.W(new RuntimeException(e5));
                        return;
                    }
                }
                return;
            default:
                C0622l c0622l2 = this.f4338b;
                if (!c0622l2.h1.get()) {
                    t1.r rVar2 = d6.f12895c;
                    if (rVar2 != null) {
                        int i6 = rVar2.f12989M;
                        if (i6 == 1349174 || i6 == 1349172) {
                            c0622l2.Z();
                            return;
                        }
                        if (i6 == 1349152) {
                            C0620j c0620j = c0622l2.k1;
                            if (c0620j != null) {
                                L1.b.a(c0620j.f4352L);
                            }
                            s sVar = c0622l2.f4364n1;
                            if (sVar != null) {
                                c0622l2.b0(sVar);
                                return;
                            } else {
                                c0622l2.V();
                                return;
                            }
                        }
                        if (i6 == 1349173) {
                            c0622l2.V();
                            return;
                        }
                        t1.n nVar2 = rVar2.f12995b0;
                        if (nVar2 == null) {
                            nVar2 = new t1.n();
                        }
                        c0622l2.W(nVar2);
                        return;
                    }
                    try {
                        JSONObject jSONObject2 = d6.f12894b;
                        if (jSONObject2 == null) {
                            jSONObject2 = new JSONObject();
                        }
                        String string2 = jSONObject2.getString("access_token");
                        G5.i.e("resultObject.getString(\"access_token\")", string2);
                        c0622l2.X(string2, jSONObject2.getLong("expires_in"), Long.valueOf(jSONObject2.optLong("data_access_expiration_time")));
                        return;
                    } catch (JSONException e6) {
                        c0622l2.W(new RuntimeException(e6));
                        return;
                    }
                }
                return;
        }
    }
}
