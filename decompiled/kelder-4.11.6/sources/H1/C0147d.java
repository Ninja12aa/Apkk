package H1;

import B.B0;
import N1.C0178t;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.util.Log;
import android.view.View;
import com.facebook.appevents.AccessTokenAppIdPair;
import com.facebook.appevents.AppEventQueue;
import com.facebook.appevents.FlushStatistics;
import com.facebook.appevents.SessionEventsState;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.firebase.messaging.Constants;
import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import mx.kelder.R;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: H1.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0147d implements A {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1908a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1909b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1910c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f1911d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f1912e;

    public /* synthetic */ C0147d(Object obj, Object obj2, Object obj3, Object obj4, int i5) {
        this.f1908a = i5;
        this.f1909b = obj;
        this.f1910c = obj2;
        this.f1911d = obj3;
        this.f1912e = obj4;
    }

    @Override // H1.A
    public final void a(I i5) {
        JSONArray optJSONArray;
        V1.h hVar;
        JSONException jSONException;
        switch (this.f1908a) {
            case 0:
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.f1909b;
                HashSet hashSet = (HashSet) this.f1910c;
                HashSet hashSet2 = (HashSet) this.f1911d;
                HashSet hashSet3 = (HashSet) this.f1912e;
                JSONObject jSONObject = i5.f1857d;
                if (jSONObject != null && (optJSONArray = jSONObject.optJSONArray(Constants.ScionAnalytics.MessageType.DATA_MESSAGE)) != null) {
                    atomicBoolean.set(true);
                    int length = optJSONArray.length();
                    for (int i6 = 0; i6 < length; i6++) {
                        JSONObject optJSONObject = optJSONArray.optJSONObject(i6);
                        if (optJSONObject != null) {
                            String optString = optJSONObject.optString("permission");
                            String status = optJSONObject.optString("status");
                            if (!N1.K.y(optString) && !N1.K.y(status)) {
                                kotlin.jvm.internal.l.e(status, "status");
                                Locale US = Locale.US;
                                kotlin.jvm.internal.l.e(US, "US");
                                String lowerCase = status.toLowerCase(US);
                                kotlin.jvm.internal.l.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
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
            case 1:
                final V1.h this$0 = (V1.h) this.f1909b;
                final String str = (String) this.f1910c;
                final Date date = (Date) this.f1911d;
                final Date date2 = (Date) this.f1912e;
                kotlin.jvm.internal.l.f(this$0, "this$0");
                if (!this$0.f3443k0.get()) {
                    t tVar = i5.f1856c;
                    if (tVar != null) {
                        q qVar = tVar.f1984a0;
                        if (qVar == null) {
                            qVar = new q();
                        }
                        this$0.n(qVar);
                        break;
                    } else {
                        try {
                            JSONObject jSONObject2 = i5.f1855b;
                            if (jSONObject2 == null) {
                                try {
                                    jSONObject2 = new JSONObject();
                                } catch (JSONException e6) {
                                    jSONException = e6;
                                    hVar = this$0;
                                    hVar.n(new q(jSONException));
                                    return;
                                }
                            }
                            final String string = jSONObject2.getString(ViewHierarchyConstants.ID_KEY);
                            kotlin.jvm.internal.l.e(string, "jsonObject.getString(\"id\")");
                            final B0 c6 = I3.a.c(jSONObject2);
                            String string2 = jSONObject2.getString(io.flutter.plugins.firebase.analytics.Constants.NAME);
                            kotlin.jvm.internal.l.e(string2, "jsonObject.getString(\"name\")");
                            V1.f fVar = this$0.f3445n0;
                            if (fVar != null) {
                                M1.b.a(fVar.f3434T);
                            }
                            C0178t b2 = N1.w.b(w.b());
                            if (!kotlin.jvm.internal.l.a(b2 != null ? Boolean.valueOf(b2.f2713c.contains(N1.G.RequireConfirm)) : null, Boolean.TRUE) || this$0.p0) {
                                this$0.k(string, c6, str, date, date2);
                                break;
                            } else {
                                this$0.p0 = true;
                                String string3 = this$0.getResources().getString(R.string.com_facebook_smart_login_confirmation_title);
                                kotlin.jvm.internal.l.e(string3, "resources.getString(R.st…login_confirmation_title)");
                                String string4 = this$0.getResources().getString(R.string.com_facebook_smart_login_confirmation_continue_as);
                                kotlin.jvm.internal.l.e(string4, "resources.getString(R.st…confirmation_continue_as)");
                                String string5 = this$0.getResources().getString(R.string.com_facebook_smart_login_confirmation_cancel);
                                kotlin.jvm.internal.l.e(string5, "resources.getString(R.st…ogin_confirmation_cancel)");
                                String format = String.format(string4, Arrays.copyOf(new Object[]{string2}, 1));
                                AlertDialog.Builder builder = new AlertDialog.Builder(this$0.getContext());
                                builder.setMessage(string3).setCancelable(true).setNegativeButton(format, new DialogInterface.OnClickListener() { // from class: V1.d
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i7) {
                                        h this$02 = h.this;
                                        kotlin.jvm.internal.l.f(this$02, "this$0");
                                        String userId = string;
                                        kotlin.jvm.internal.l.f(userId, "$userId");
                                        B0 permissions = c6;
                                        kotlin.jvm.internal.l.f(permissions, "$permissions");
                                        String accessToken = str;
                                        kotlin.jvm.internal.l.f(accessToken, "$accessToken");
                                        this$02.k(userId, permissions, accessToken, date, date2);
                                    }
                                }).setPositiveButton(string5, new DialogInterface.OnClickListener() { // from class: V1.e
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i7) {
                                        h this$02 = h.this;
                                        kotlin.jvm.internal.l.f(this$02, "this$0");
                                        View l6 = this$02.l(false);
                                        Dialog dialog = this$02.f6090b0;
                                        if (dialog != null) {
                                            dialog.setContentView(l6);
                                        }
                                        n nVar = this$02.q0;
                                        if (nVar != null) {
                                            this$02.s(nVar);
                                        }
                                    }
                                });
                                builder.create().show();
                                break;
                            }
                        } catch (JSONException e7) {
                            hVar = this$0;
                            jSONException = e7;
                        }
                    }
                }
                break;
            default:
                AppEventQueue.buildRequestForSession$lambda$4((AccessTokenAppIdPair) this.f1909b, (F) this.f1910c, (SessionEventsState) this.f1911d, (FlushStatistics) this.f1912e, i5);
                break;
        }
    }
}
