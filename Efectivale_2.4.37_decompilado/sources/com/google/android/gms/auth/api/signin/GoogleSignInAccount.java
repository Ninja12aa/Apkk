package com.google.android.gms.auth.api.signin;

import a2.g;
import android.accounts.Account;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.util.Clock;
import com.onesignal.outcomes.OSOutcomeConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;
import t1.e;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
/* loaded from: classes.dex */
public class GoogleSignInAccount extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<GoogleSignInAccount> CREATOR = new a();

    /* renamed from: q, reason: collision with root package name */
    public static final Clock f6918q = g.c();

    /* renamed from: b, reason: collision with root package name */
    final int f6919b;

    /* renamed from: e, reason: collision with root package name */
    private final String f6920e;

    /* renamed from: f, reason: collision with root package name */
    private final String f6921f;

    /* renamed from: g, reason: collision with root package name */
    private final String f6922g;

    /* renamed from: h, reason: collision with root package name */
    private final String f6923h;

    /* renamed from: i, reason: collision with root package name */
    private final Uri f6924i;

    /* renamed from: j, reason: collision with root package name */
    private String f6925j;

    /* renamed from: k, reason: collision with root package name */
    private final long f6926k;

    /* renamed from: l, reason: collision with root package name */
    private final String f6927l;

    /* renamed from: m, reason: collision with root package name */
    final List f6928m;

    /* renamed from: n, reason: collision with root package name */
    private final String f6929n;

    /* renamed from: o, reason: collision with root package name */
    private final String f6930o;

    /* renamed from: p, reason: collision with root package name */
    private final Set f6931p = new HashSet();

    /* JADX INFO: Access modifiers changed from: package-private */
    public GoogleSignInAccount(int i6, String str, String str2, String str3, String str4, Uri uri, String str5, long j6, String str6, List list, String str7, String str8) {
        this.f6919b = i6;
        this.f6920e = str;
        this.f6921f = str2;
        this.f6922g = str3;
        this.f6923h = str4;
        this.f6924i = uri;
        this.f6925j = str5;
        this.f6926k = j6;
        this.f6927l = str6;
        this.f6928m = list;
        this.f6929n = str7;
        this.f6930o = str8;
    }

    public static GoogleSignInAccount C0(String str, String str2, String str3, String str4, String str5, String str6, Uri uri, Long l6, String str7, Set set) {
        return new GoogleSignInAccount(3, str, str2, str3, str4, uri, null, l6.longValue(), e.g(str7), new ArrayList((Collection) e.m(set)), str5, str6);
    }

    public static GoogleSignInAccount D0(String str) {
        Uri uri;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        String optString = jSONObject.optString("photoUrl");
        if (!TextUtils.isEmpty(optString)) {
            uri = Uri.parse(optString);
        } else {
            uri = null;
        }
        long parseLong = Long.parseLong(jSONObject.getString("expirationTime"));
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("grantedScopes");
        int length = jSONArray.length();
        for (int i6 = 0; i6 < length; i6++) {
            hashSet.add(new Scope(jSONArray.getString(i6)));
        }
        String optString2 = jSONObject.optString(OSOutcomeConstants.OUTCOME_ID);
        if (jSONObject.has("tokenId")) {
            str2 = jSONObject.optString("tokenId");
        } else {
            str2 = null;
        }
        if (jSONObject.has("email")) {
            str3 = jSONObject.optString("email");
        } else {
            str3 = null;
        }
        if (jSONObject.has("displayName")) {
            str4 = jSONObject.optString("displayName");
        } else {
            str4 = null;
        }
        if (jSONObject.has("givenName")) {
            str5 = jSONObject.optString("givenName");
        } else {
            str5 = null;
        }
        if (jSONObject.has("familyName")) {
            str6 = jSONObject.optString("familyName");
        } else {
            str6 = null;
        }
        GoogleSignInAccount C0 = C0(optString2, str2, str3, str4, str5, str6, uri, Long.valueOf(parseLong), jSONObject.getString("obfuscatedIdentifier"), hashSet);
        if (jSONObject.has("serverAuthCode")) {
            str7 = jSONObject.optString("serverAuthCode");
        }
        C0.f6925j = str7;
        return C0;
    }

    public Set A0() {
        HashSet hashSet = new HashSet(this.f6928m);
        hashSet.addAll(this.f6931p);
        return hashSet;
    }

    public String B0() {
        return this.f6925j;
    }

    public Account R() {
        String str = this.f6922g;
        if (str == null) {
            return null;
        }
        return new Account(str, "com.google");
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GoogleSignInAccount)) {
            return false;
        }
        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) obj;
        if (!googleSignInAccount.f6927l.equals(this.f6927l) || !googleSignInAccount.A0().equals(A0())) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((this.f6927l.hashCode() + 527) * 31) + A0().hashCode();
    }

    public String t0() {
        return this.f6923h;
    }

    public String u0() {
        return this.f6922g;
    }

    public String v0() {
        return this.f6930o;
    }

    public String w0() {
        return this.f6929n;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.m(parcel, 1, this.f6919b);
        u1.b.v(parcel, 2, x0(), false);
        u1.b.v(parcel, 3, y0(), false);
        u1.b.v(parcel, 4, u0(), false);
        u1.b.v(parcel, 5, t0(), false);
        u1.b.t(parcel, 6, z0(), i6, false);
        u1.b.v(parcel, 7, B0(), false);
        u1.b.q(parcel, 8, this.f6926k);
        u1.b.v(parcel, 9, this.f6927l, false);
        u1.b.z(parcel, 10, this.f6928m, false);
        u1.b.v(parcel, 11, w0(), false);
        u1.b.v(parcel, 12, v0(), false);
        u1.b.b(parcel, a7);
    }

    public String x0() {
        return this.f6920e;
    }

    public String y0() {
        return this.f6921f;
    }

    public Uri z0() {
        return this.f6924i;
    }
}
