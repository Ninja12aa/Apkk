package U1;

import M1.O;
import M1.T;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.util.Log;
import android.view.View;
import com.github.dart_lang.jni.R;
import io.sentry.protocol.User;
import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import q2.C1567k;
import t1.C1693A;
import u1.AbstractC1773h;
import u1.C1767b;
import u1.C1788w;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: U1.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0617g implements t1.w {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4339a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4340b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f4341c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f4342d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f4343e;

    public /* synthetic */ C0617g(Object obj, Object obj2, Object obj3, Object obj4, int i6) {
        this.f4339a = i6;
        this.f4340b = obj;
        this.f4341c = obj2;
        this.f4342d = obj3;
        this.f4343e = obj4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [t1.n, java.lang.RuntimeException] */
    @Override // t1.w
    public final void a(t1.D d6) {
        C0622l c0622l;
        JSONException jSONException;
        Boolean bool;
        JSONArray optJSONArray;
        switch (this.f4339a) {
            case 0:
                final C0622l c0622l2 = (C0622l) this.f4340b;
                final String str = (String) this.f4341c;
                final Date date = (Date) this.f4342d;
                final Date date2 = (Date) this.f4343e;
                if (!c0622l2.h1.get()) {
                    t1.r rVar = d6.f12895c;
                    if (rVar != null) {
                        t1.n nVar = rVar.f12995b0;
                        if (nVar == null) {
                            nVar = new t1.n();
                        }
                        c0622l2.W(nVar);
                        return;
                    }
                    try {
                        JSONObject jSONObject = d6.f12894b;
                        if (jSONObject == null) {
                            try {
                                jSONObject = new JSONObject();
                            } catch (JSONException e5) {
                                jSONException = e5;
                                c0622l = c0622l2;
                                c0622l.W(new RuntimeException(jSONException));
                                return;
                            }
                        }
                        final String string = jSONObject.getString(User.JsonKeys.ID);
                        G5.i.e("jsonObject.getString(\"id\")", string);
                        final C1567k a6 = D.a(jSONObject);
                        String string2 = jSONObject.getString("name");
                        G5.i.e("jsonObject.getString(\"name\")", string2);
                        C0620j c0620j = c0622l2.k1;
                        if (c0620j != null) {
                            L1.b.a(c0620j.f4352L);
                        }
                        M1.A b6 = M1.D.b(t1.s.b());
                        if (b6 != null) {
                            bool = Boolean.valueOf(b6.f1967c.contains(O.RequireConfirm));
                        } else {
                            bool = null;
                        }
                        if (G5.i.a(bool, Boolean.TRUE) && !c0622l2.f4363m1) {
                            c0622l2.f4363m1 = true;
                            String string3 = c0622l2.q().getString(R.string.com_facebook_smart_login_confirmation_title);
                            G5.i.e("resources.getString(R.st…login_confirmation_title)", string3);
                            String string4 = c0622l2.q().getString(R.string.com_facebook_smart_login_confirmation_continue_as);
                            G5.i.e("resources.getString(R.st…confirmation_continue_as)", string4);
                            String string5 = c0622l2.q().getString(R.string.com_facebook_smart_login_confirmation_cancel);
                            G5.i.e("resources.getString(R.st…ogin_confirmation_cancel)", string5);
                            String format = String.format(string4, Arrays.copyOf(new Object[]{string2}, 1));
                            AlertDialog.Builder builder = new AlertDialog.Builder(c0622l2.n());
                            builder.setMessage(string3).setCancelable(true).setNegativeButton(format, new DialogInterface.OnClickListener() { // from class: U1.h
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i6) {
                                    C0622l c0622l3 = C0622l.this;
                                    G5.i.f("this$0", c0622l3);
                                    String str2 = string;
                                    G5.i.f("$userId", str2);
                                    C1567k c1567k = a6;
                                    G5.i.f("$permissions", c1567k);
                                    String str3 = str;
                                    G5.i.f("$accessToken", str3);
                                    c0622l3.T(str2, c1567k, str3, date, date2);
                                }
                            }).setPositiveButton(string5, new DialogInterface.OnClickListener() { // from class: U1.i
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i6) {
                                    C0622l c0622l3 = C0622l.this;
                                    G5.i.f("this$0", c0622l3);
                                    View U6 = c0622l3.U(false);
                                    Dialog dialog = c0622l3.f626Y0;
                                    if (dialog != null) {
                                        dialog.setContentView(U6);
                                    }
                                    s sVar = c0622l3.f4364n1;
                                    if (sVar != null) {
                                        c0622l3.b0(sVar);
                                    }
                                }
                            });
                            builder.create().show();
                            return;
                        }
                        c0622l2.T(string, a6, str, date, date2);
                        return;
                    } catch (JSONException e6) {
                        c0622l = c0622l2;
                        jSONException = e6;
                    }
                } else {
                    return;
                }
                break;
            case 1:
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.f4340b;
                HashSet hashSet = (HashSet) this.f4341c;
                HashSet hashSet2 = (HashSet) this.f4342d;
                HashSet hashSet3 = (HashSet) this.f4343e;
                JSONObject jSONObject2 = d6.f12896d;
                if (jSONObject2 != null && (optJSONArray = jSONObject2.optJSONArray("data")) != null) {
                    atomicBoolean.set(true);
                    int length = optJSONArray.length();
                    for (int i6 = 0; i6 < length; i6++) {
                        JSONObject optJSONObject = optJSONArray.optJSONObject(i6);
                        if (optJSONObject != null) {
                            String optString = optJSONObject.optString("permission");
                            String optString2 = optJSONObject.optString("status");
                            if (!T.y(optString) && !T.y(optString2)) {
                                G5.i.e("status", optString2);
                                Locale locale = Locale.US;
                                G5.i.e("US", locale);
                                String lowerCase = optString2.toLowerCase(locale);
                                G5.i.e("this as java.lang.String).toLowerCase(locale)", lowerCase);
                                int hashCode = lowerCase.hashCode();
                                if (hashCode != -1309235419) {
                                    if (hashCode != 280295099) {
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
                                } else {
                                    if (lowerCase.equals("expired")) {
                                        hashSet3.add(optString);
                                    }
                                    Log.w("AccessTokenManager", "Unexpected status: ".concat(lowerCase));
                                }
                            }
                        }
                    }
                    return;
                }
                return;
            default:
                C1767b c1767b = (C1767b) this.f4340b;
                C1693A c1693a = (C1693A) this.f4341c;
                C1788w c1788w = (C1788w) this.f4342d;
                D3.b bVar = (D3.b) this.f4343e;
                if (!R1.a.b(AbstractC1773h.class)) {
                    try {
                        AbstractC1773h.e(c1767b, c1693a, d6, c1788w, bVar);
                        return;
                    } catch (Throwable th) {
                        R1.a.a(th, AbstractC1773h.class);
                        return;
                    }
                }
                return;
        }
    }
}
