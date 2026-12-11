package V1;

import H1.A;
import H1.I;
import java.util.Arrays;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final /* synthetic */ class c implements A {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3424a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f3425b;

    public /* synthetic */ c(h hVar, int i5) {
        this.f3424a = i5;
        this.f3425b = hVar;
    }

    @Override // H1.A
    public final void a(I i5) {
        switch (this.f3424a) {
            case 0:
                h this$0 = this.f3425b;
                kotlin.jvm.internal.l.f(this$0, "this$0");
                if (!this$0.f3446o0) {
                    H1.t tVar = i5.f1856c;
                    if (tVar != null) {
                        H1.q qVar = tVar.f1984a0;
                        if (qVar == null) {
                            qVar = new H1.q();
                        }
                        this$0.n(qVar);
                        break;
                    } else {
                        JSONObject jSONObject = i5.f1855b;
                        if (jSONObject == null) {
                            jSONObject = new JSONObject();
                        }
                        f fVar = new f();
                        try {
                            String string = jSONObject.getString("user_code");
                            fVar.f3434T = string;
                            fVar.f3433S = String.format(Locale.ENGLISH, "https://facebook.com/device?user_code=%1$s&qr=1", Arrays.copyOf(new Object[]{string}, 1));
                            fVar.f3435U = jSONObject.getString("code");
                            fVar.f3436V = jSONObject.getLong("interval");
                            this$0.r(fVar);
                            break;
                        } catch (JSONException e6) {
                            this$0.n(new H1.q(e6));
                            return;
                        }
                    }
                }
                break;
            default:
                h this$02 = this.f3425b;
                kotlin.jvm.internal.l.f(this$02, "this$0");
                if (!this$02.f3443k0.get()) {
                    H1.t tVar2 = i5.f1856c;
                    if (tVar2 != null) {
                        int i6 = tVar2.f1978U;
                        if (i6 != 1349174 && i6 != 1349172) {
                            if (i6 != 1349152) {
                                if (i6 != 1349173) {
                                    H1.q qVar2 = tVar2.f1984a0;
                                    if (qVar2 == null) {
                                        qVar2 = new H1.q();
                                    }
                                    this$02.n(qVar2);
                                    break;
                                } else {
                                    this$02.m();
                                    break;
                                }
                            } else {
                                f fVar2 = this$02.f3445n0;
                                if (fVar2 != null) {
                                    M1.b.a(fVar2.f3434T);
                                }
                                n nVar = this$02.q0;
                                if (nVar == null) {
                                    this$02.m();
                                    break;
                                } else {
                                    this$02.s(nVar);
                                    break;
                                }
                            }
                        } else {
                            this$02.q();
                            break;
                        }
                    } else {
                        try {
                            JSONObject jSONObject2 = i5.f1855b;
                            if (jSONObject2 == null) {
                                jSONObject2 = new JSONObject();
                            }
                            String string2 = jSONObject2.getString("access_token");
                            kotlin.jvm.internal.l.e(string2, "resultObject.getString(\"access_token\")");
                            this$02.o(string2, jSONObject2.getLong("expires_in"), Long.valueOf(jSONObject2.optLong("data_access_expiration_time")));
                            break;
                        } catch (JSONException e7) {
                            this$02.n(new H1.q(e7));
                        }
                    }
                }
                break;
        }
    }
}
