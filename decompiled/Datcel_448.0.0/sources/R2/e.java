package R2;

import J2.C0094v;
import J2.C0097y;
import J2.J;
import J2.N;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.util.Log;
import com.linn.datcel.R;
import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import n7.DialogInterfaceOnClickListenerC1010a;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import r2.AbstractC1194h;
import r2.C1188b;
import r2.C1204r;

/* loaded from: classes.dex */
public final /* synthetic */ class e implements q2.w {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5735a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5736b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5737c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f5738d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f5739e;

    public /* synthetic */ e(Object obj, Object obj2, Object obj3, Object obj4, int i9) {
        this.f5735a = i9;
        this.f5736b = obj;
        this.f5737c = obj2;
        this.f5738d = obj3;
        this.f5739e = obj4;
    }

    @Override // q2.w
    public final void a(q2.C c3) {
        i iVar;
        JSONException jSONException;
        JSONArray optJSONArray;
        switch (this.f5735a) {
            case 0:
                final i this$0 = (i) this.f5736b;
                final String str = (String) this.f5737c;
                final Date date = (Date) this.f5738d;
                final Date date2 = (Date) this.f5739e;
                kotlin.jvm.internal.k.f(this$0, "this$0");
                if (!this$0.f5756E0.get()) {
                    q2.p pVar = c3.f15445c;
                    if (pVar != null) {
                        q2.m mVar = pVar.f15562v;
                        if (mVar == null) {
                            mVar = new q2.m();
                        }
                        this$0.g0(mVar);
                        break;
                    } else {
                        try {
                            JSONObject jSONObject = c3.f15444b;
                            if (jSONObject == null) {
                                try {
                                    jSONObject = new JSONObject();
                                } catch (JSONException e9) {
                                    jSONException = e9;
                                    iVar = this$0;
                                    iVar.g0(new q2.m(jSONException));
                                    return;
                                }
                            }
                            final String string = jSONObject.getString("id");
                            kotlin.jvm.internal.k.e(string, "jsonObject.getString(\"id\")");
                            final p2.b a2 = w.a(jSONObject);
                            String string2 = jSONObject.getString("name");
                            kotlin.jvm.internal.k.e(string2, "jsonObject.getString(\"name\")");
                            g gVar = this$0.f5759H0;
                            if (gVar != null) {
                                I2.b.a(gVar.f5747b);
                            }
                            C0094v b9 = C0097y.b(q2.s.b());
                            if (!kotlin.jvm.internal.k.a(b9 != null ? Boolean.valueOf(b9.f3628c.contains(J.f3498d)) : null, Boolean.TRUE) || this$0.f5761J0) {
                                this$0.d0(string, a2, str, date, date2);
                                break;
                            } else {
                                this$0.f5761J0 = true;
                                String string3 = this$0.t().getString(R.string.com_facebook_smart_login_confirmation_title);
                                kotlin.jvm.internal.k.e(string3, "resources.getString(R.st…login_confirmation_title)");
                                String string4 = this$0.t().getString(R.string.com_facebook_smart_login_confirmation_continue_as);
                                kotlin.jvm.internal.k.e(string4, "resources.getString(R.st…confirmation_continue_as)");
                                String string5 = this$0.t().getString(R.string.com_facebook_smart_login_confirmation_cancel);
                                kotlin.jvm.internal.k.e(string5, "resources.getString(R.st…ogin_confirmation_cancel)");
                                String format = String.format(string4, Arrays.copyOf(new Object[]{string2}, 1));
                                AlertDialog.Builder builder = new AlertDialog.Builder(this$0.q());
                                builder.setMessage(string3).setCancelable(true).setNegativeButton(format, new DialogInterface.OnClickListener() { // from class: R2.f
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i9) {
                                        i this$02 = i.this;
                                        kotlin.jvm.internal.k.f(this$02, "this$0");
                                        String userId = string;
                                        kotlin.jvm.internal.k.f(userId, "$userId");
                                        p2.b permissions = a2;
                                        kotlin.jvm.internal.k.f(permissions, "$permissions");
                                        String accessToken = str;
                                        kotlin.jvm.internal.k.f(accessToken, "$accessToken");
                                        this$02.d0(userId, permissions, accessToken, date, date2);
                                    }
                                }).setPositiveButton(string5, new DialogInterfaceOnClickListenerC1010a(this$0, 2));
                                builder.create().show();
                                break;
                            }
                        } catch (JSONException e10) {
                            iVar = this$0;
                            jSONException = e10;
                        }
                    }
                }
                break;
            case 1:
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.f5736b;
                HashSet hashSet = (HashSet) this.f5737c;
                HashSet hashSet2 = (HashSet) this.f5738d;
                HashSet hashSet3 = (HashSet) this.f5739e;
                JSONObject jSONObject2 = c3.f15446d;
                if (jSONObject2 != null && (optJSONArray = jSONObject2.optJSONArray("data")) != null) {
                    atomicBoolean.set(true);
                    int length = optJSONArray.length();
                    for (int i9 = 0; i9 < length; i9++) {
                        JSONObject optJSONObject = optJSONArray.optJSONObject(i9);
                        if (optJSONObject != null) {
                            String optString = optJSONObject.optString("permission");
                            String status = optJSONObject.optString("status");
                            if (!N.C(optString) && !N.C(status)) {
                                kotlin.jvm.internal.k.e(status, "status");
                                Locale US = Locale.US;
                                kotlin.jvm.internal.k.e(US, "US");
                                String lowerCase = status.toLowerCase(US);
                                kotlin.jvm.internal.k.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                                int hashCode = lowerCase.hashCode();
                                if (hashCode == -1309235419) {
                                    if (lowerCase.equals("expired")) {
                                        hashSet3.add(optString);
                                    }
                                    Log.w("AccessTokenManager", "Unexpected status: ".concat(lowerCase));
                                } else if (hashCode != 280295099) {
                                    if (hashCode == 568196142 && lowerCase.equals("declined")) {
                                        hashSet2.add(optString);
                                    }
                                    Log.w("AccessTokenManager", "Unexpected status: ".concat(lowerCase));
                                } else {
                                    if (lowerCase.equals("granted")) {
                                        hashSet.add(optString);
                                    }
                                    Log.w("AccessTokenManager", "Unexpected status: ".concat(lowerCase));
                                }
                            }
                        }
                    }
                    break;
                }
                break;
            default:
                C1188b c1188b = (C1188b) this.f5736b;
                q2.z zVar = (q2.z) this.f5737c;
                C1204r c1204r = (C1204r) this.f5738d;
                L0.w wVar = (L0.w) this.f5739e;
                if (!O2.a.b(AbstractC1194h.class)) {
                    try {
                        AbstractC1194h.e(c1188b, zVar, c3, c1204r, wVar);
                        break;
                    } catch (Throwable th) {
                        O2.a.a(th, AbstractC1194h.class);
                    }
                }
                break;
        }
    }
}
