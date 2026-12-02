package q2;

import B.AbstractC0025m0;
import android.accounts.Account;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Scope;
import io.sentry.protocol.User;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p2.C1542d;
import v2.v;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: q2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1558b {

    /* renamed from: c, reason: collision with root package name */
    public static final ReentrantLock f12412c = new ReentrantLock();

    /* renamed from: d, reason: collision with root package name */
    public static C1558b f12413d;

    /* renamed from: a, reason: collision with root package name */
    public final ReentrantLock f12414a = new ReentrantLock();

    /* renamed from: b, reason: collision with root package name */
    public final SharedPreferences f12415b;

    public C1558b(Context context) {
        this.f12415b = context.getSharedPreferences("com.google.android.gms.signin", 0);
    }

    public static C1558b a(Context context) {
        v.g(context);
        ReentrantLock reentrantLock = f12412c;
        reentrantLock.lock();
        try {
            if (f12413d == null) {
                f12413d = new C1558b(context.getApplicationContext());
            }
            C1558b c1558b = f12413d;
            reentrantLock.unlock();
            return c1558b;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public static final String f(String str, String str2) {
        return AbstractC0025m0.m(str, ":", str2);
    }

    public final GoogleSignInAccount b() {
        String d6;
        String d7 = d("defaultGoogleSignInAccount");
        if (!TextUtils.isEmpty(d7) && (d6 = d(f("googleSignInAccount", d7))) != null) {
            try {
                return GoogleSignInAccount.b(d6);
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    public final void c(GoogleSignInAccount googleSignInAccount, GoogleSignInOptions googleSignInOptions) {
        v.g(googleSignInAccount);
        v.g(googleSignInOptions);
        String str = googleSignInAccount.f6496b0;
        e("defaultGoogleSignInAccount", str);
        String f2 = f("googleSignInAccount", str);
        JSONObject jSONObject = new JSONObject();
        try {
            String str2 = googleSignInAccount.f6489L;
            if (str2 != null) {
                jSONObject.put(User.JsonKeys.ID, str2);
            }
            String str3 = googleSignInAccount.f6490M;
            if (str3 != null) {
                jSONObject.put("tokenId", str3);
            }
            String str4 = googleSignInAccount.f6491Q;
            if (str4 != null) {
                jSONObject.put(User.JsonKeys.EMAIL, str4);
            }
            String str5 = googleSignInAccount.f6492X;
            if (str5 != null) {
                jSONObject.put("displayName", str5);
            }
            String str6 = googleSignInAccount.f6498d0;
            if (str6 != null) {
                jSONObject.put("givenName", str6);
            }
            String str7 = googleSignInAccount.f6499e0;
            if (str7 != null) {
                jSONObject.put("familyName", str7);
            }
            Uri uri = googleSignInAccount.f6493Y;
            if (uri != null) {
                jSONObject.put("photoUrl", uri.toString());
            }
            String str8 = googleSignInAccount.f6494Z;
            if (str8 != null) {
                jSONObject.put("serverAuthCode", str8);
            }
            jSONObject.put("expirationTime", googleSignInAccount.f6495a0);
            jSONObject.put("obfuscatedIdentifier", str);
            JSONArray jSONArray = new JSONArray();
            List list = googleSignInAccount.f6497c0;
            Scope[] scopeArr = (Scope[]) list.toArray(new Scope[list.size()]);
            Arrays.sort(scopeArr, C1542d.f12361b);
            for (Scope scope : scopeArr) {
                jSONArray.put(scope.f6530L);
            }
            jSONObject.put("grantedScopes", jSONArray);
            jSONObject.remove("serverAuthCode");
            e(f2, jSONObject.toString());
            String f6 = f("googleSignInOptions", str);
            String str9 = googleSignInOptions.f6514a0;
            String str10 = googleSignInOptions.f6513Z;
            ArrayList arrayList = googleSignInOptions.f6508L;
            JSONObject jSONObject2 = new JSONObject();
            try {
                JSONArray jSONArray2 = new JSONArray();
                Collections.sort(arrayList, GoogleSignInOptions.f6506j0);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    jSONArray2.put(((Scope) it.next()).f6530L);
                }
                jSONObject2.put("scopes", jSONArray2);
                Account account = googleSignInOptions.f6509M;
                if (account != null) {
                    jSONObject2.put("accountName", account.name);
                }
                jSONObject2.put("idTokenRequested", googleSignInOptions.f6510Q);
                jSONObject2.put("forceCodeForRefreshToken", googleSignInOptions.f6512Y);
                jSONObject2.put("serverAuthRequested", googleSignInOptions.f6511X);
                if (!TextUtils.isEmpty(str10)) {
                    jSONObject2.put("serverClientId", str10);
                }
                if (!TextUtils.isEmpty(str9)) {
                    jSONObject2.put("hostedDomain", str9);
                }
                e(f6, jSONObject2.toString());
            } catch (JSONException e5) {
                throw new RuntimeException(e5);
            }
        } catch (JSONException e6) {
            throw new RuntimeException(e6);
        }
    }

    public final String d(String str) {
        ReentrantLock reentrantLock = this.f12414a;
        reentrantLock.lock();
        try {
            return this.f12415b.getString(str, null);
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void e(String str, String str2) {
        ReentrantLock reentrantLock = this.f12414a;
        reentrantLock.lock();
        try {
            this.f12415b.edit().putString(str, str2).apply();
        } finally {
            reentrantLock.unlock();
        }
    }
}
