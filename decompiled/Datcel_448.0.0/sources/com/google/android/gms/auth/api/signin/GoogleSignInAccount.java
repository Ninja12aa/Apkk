package com.google.android.gms.auth.api.signin;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.ArrayList;
import java.util.HashSet;
import o3.s;
import org.json.JSONArray;
import org.json.JSONObject;
import p8.a;
import v3.AbstractC1390a;

@Deprecated
/* loaded from: classes.dex */
public class GoogleSignInAccount extends AbstractC1390a implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInAccount> CREATOR = new s(14);

    /* renamed from: a, reason: collision with root package name */
    public final String f9931a;

    /* renamed from: b, reason: collision with root package name */
    public final String f9932b;

    /* renamed from: c, reason: collision with root package name */
    public final String f9933c;

    /* renamed from: d, reason: collision with root package name */
    public final String f9934d;

    /* renamed from: e, reason: collision with root package name */
    public final Uri f9935e;

    /* renamed from: f, reason: collision with root package name */
    public String f9936f;

    /* renamed from: t, reason: collision with root package name */
    public final long f9937t;

    /* renamed from: u, reason: collision with root package name */
    public final String f9938u;

    /* renamed from: v, reason: collision with root package name */
    public final ArrayList f9939v;

    /* renamed from: w, reason: collision with root package name */
    public final String f9940w;

    /* renamed from: x, reason: collision with root package name */
    public final String f9941x;

    /* renamed from: y, reason: collision with root package name */
    public final HashSet f9942y = new HashSet();

    public GoogleSignInAccount(String str, String str2, String str3, String str4, Uri uri, String str5, long j9, String str6, ArrayList arrayList, String str7, String str8) {
        this.f9931a = str;
        this.f9932b = str2;
        this.f9933c = str3;
        this.f9934d = str4;
        this.f9935e = uri;
        this.f9936f = str5;
        this.f9937t = j9;
        this.f9938u = str6;
        this.f9939v = arrayList;
        this.f9940w = str7;
        this.f9941x = str8;
    }

    public static GoogleSignInAccount h(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        String optString = jSONObject.optString("photoUrl");
        Uri parse = !TextUtils.isEmpty(optString) ? Uri.parse(optString) : null;
        long parseLong = Long.parseLong(jSONObject.getString("expirationTime"));
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("grantedScopes");
        int length = jSONArray.length();
        for (int i9 = 0; i9 < length; i9++) {
            hashSet.add(new Scope(1, jSONArray.getString(i9)));
        }
        String optString2 = jSONObject.optString("id");
        String optString3 = jSONObject.has("tokenId") ? jSONObject.optString("tokenId") : null;
        String optString4 = jSONObject.has("email") ? jSONObject.optString("email") : null;
        String optString5 = jSONObject.has("displayName") ? jSONObject.optString("displayName") : null;
        String optString6 = jSONObject.has("givenName") ? jSONObject.optString("givenName") : null;
        String optString7 = jSONObject.has("familyName") ? jSONObject.optString("familyName") : null;
        String string = jSONObject.getString("obfuscatedIdentifier");
        D.d(string);
        GoogleSignInAccount googleSignInAccount = new GoogleSignInAccount(optString2, optString3, optString4, optString5, parse, null, parseLong, string, new ArrayList(hashSet), optString6, optString7);
        googleSignInAccount.f9936f = jSONObject.has("serverAuthCode") ? jSONObject.optString("serverAuthCode") : null;
        return googleSignInAccount;
    }

    public final boolean equals(Object obj) {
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
        if (!googleSignInAccount.f9938u.equals(this.f9938u)) {
            return false;
        }
        HashSet hashSet = new HashSet(googleSignInAccount.f9939v);
        hashSet.addAll(googleSignInAccount.f9942y);
        HashSet hashSet2 = new HashSet(this.f9939v);
        hashSet2.addAll(this.f9942y);
        return hashSet.equals(hashSet2);
    }

    public final int hashCode() {
        int hashCode = this.f9938u.hashCode() + 527;
        HashSet hashSet = new HashSet(this.f9939v);
        hashSet.addAll(this.f9942y);
        return (hashCode * 31) + hashSet.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = a.R(20293, parcel);
        a.L(parcel, 2, this.f9931a, false);
        a.L(parcel, 3, this.f9932b, false);
        a.L(parcel, 4, this.f9933c, false);
        a.L(parcel, 5, this.f9934d, false);
        a.K(parcel, 6, this.f9935e, i9, false);
        a.L(parcel, 7, this.f9936f, false);
        a.Q(parcel, 8, 8);
        parcel.writeLong(this.f9937t);
        a.L(parcel, 9, this.f9938u, false);
        a.O(parcel, 10, this.f9939v, false);
        a.L(parcel, 11, this.f9940w, false);
        a.L(parcel, 12, this.f9941x, false);
        a.S(R8, parcel);
    }
}
