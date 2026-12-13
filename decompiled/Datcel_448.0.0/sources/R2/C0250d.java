package R2;

import java.util.Arrays;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: R2.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0250d implements q2.w {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5733a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f5734b;

    public /* synthetic */ C0250d(i iVar, int i9) {
        this.f5733a = i9;
        this.f5734b = iVar;
    }

    @Override // q2.w
    public final void a(q2.C c3) {
        switch (this.f5733a) {
            case 0:
                i this$0 = this.f5734b;
                kotlin.jvm.internal.k.f(this$0, "this$0");
                if (!this$0.f5760I0) {
                    q2.p pVar = c3.f15445c;
                    if (pVar != null) {
                        q2.m mVar = pVar.f15562v;
                        if (mVar == null) {
                            mVar = new q2.m();
                        }
                        this$0.g0(mVar);
                        break;
                    } else {
                        JSONObject jSONObject = c3.f15444b;
                        if (jSONObject == null) {
                            jSONObject = new JSONObject();
                        }
                        g gVar = new g();
                        try {
                            String string = jSONObject.getString("user_code");
                            gVar.f5747b = string;
                            gVar.f5746a = String.format(Locale.ENGLISH, "https://facebook.com/device?user_code=%1$s&qr=1", Arrays.copyOf(new Object[]{string}, 1));
                            gVar.f5748c = jSONObject.getString("code");
                            gVar.f5749d = jSONObject.getLong("interval");
                            this$0.k0(gVar);
                            break;
                        } catch (JSONException e9) {
                            this$0.g0(new q2.m(e9));
                            return;
                        }
                    }
                }
                break;
            default:
                i this$02 = this.f5734b;
                kotlin.jvm.internal.k.f(this$02, "this$0");
                if (!this$02.f5756E0.get()) {
                    q2.p pVar2 = c3.f15445c;
                    if (pVar2 != null) {
                        int i9 = pVar2.f15556c;
                        if (i9 != 1349174 && i9 != 1349172) {
                            if (i9 != 1349152) {
                                if (i9 != 1349173) {
                                    q2.m mVar2 = pVar2.f15562v;
                                    if (mVar2 == null) {
                                        mVar2 = new q2.m();
                                    }
                                    this$02.g0(mVar2);
                                    break;
                                } else {
                                    this$02.f0();
                                    break;
                                }
                            } else {
                                g gVar2 = this$02.f5759H0;
                                if (gVar2 != null) {
                                    I2.b.a(gVar2.f5747b);
                                }
                                o oVar = this$02.f5762K0;
                                if (oVar == null) {
                                    this$02.f0();
                                    break;
                                } else {
                                    this$02.l0(oVar);
                                    break;
                                }
                            }
                        } else {
                            this$02.j0();
                            break;
                        }
                    } else {
                        try {
                            JSONObject jSONObject2 = c3.f15444b;
                            if (jSONObject2 == null) {
                                jSONObject2 = new JSONObject();
                            }
                            String string2 = jSONObject2.getString("access_token");
                            kotlin.jvm.internal.k.e(string2, "resultObject.getString(\"access_token\")");
                            this$02.h0(string2, jSONObject2.getLong("expires_in"), Long.valueOf(jSONObject2.optLong("data_access_expiration_time")));
                            break;
                        } catch (JSONException e10) {
                            this$02.g0(new q2.m(e10));
                        }
                    }
                }
                break;
        }
    }
}
