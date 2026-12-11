package com.google.android.gms.auth.api.signin;

import F2.C;
import G2.a;
import X2.AbstractC0359z;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import g3.C1409v;
import java.util.ArrayList;
import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONObject;

@Deprecated
/* loaded from: classes.dex */
public class GoogleSignInAccount extends a implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInAccount> CREATOR = new C1409v(12);

    /* renamed from: S, reason: collision with root package name */
    public final String f6702S;

    /* renamed from: T, reason: collision with root package name */
    public final String f6703T;

    /* renamed from: U, reason: collision with root package name */
    public final String f6704U;

    /* renamed from: V, reason: collision with root package name */
    public final String f6705V;

    /* renamed from: W, reason: collision with root package name */
    public final Uri f6706W;

    /* renamed from: X, reason: collision with root package name */
    public String f6707X;

    /* renamed from: Y, reason: collision with root package name */
    public final long f6708Y;

    /* renamed from: Z, reason: collision with root package name */
    public final String f6709Z;

    /* renamed from: a0, reason: collision with root package name */
    public final ArrayList f6710a0;

    /* renamed from: b0, reason: collision with root package name */
    public final String f6711b0;

    /* renamed from: c0, reason: collision with root package name */
    public final String f6712c0;

    /* renamed from: d0, reason: collision with root package name */
    public final HashSet f6713d0 = new HashSet();

    public GoogleSignInAccount(String str, String str2, String str3, String str4, Uri uri, String str5, long j, String str6, ArrayList arrayList, String str7, String str8) {
        this.f6702S = str;
        this.f6703T = str2;
        this.f6704U = str3;
        this.f6705V = str4;
        this.f6706W = uri;
        this.f6707X = str5;
        this.f6708Y = j;
        this.f6709Z = str6;
        this.f6710a0 = arrayList;
        this.f6711b0 = str7;
        this.f6712c0 = str8;
    }

    public static GoogleSignInAccount a(String str) {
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
        for (int i5 = 0; i5 < length; i5++) {
            hashSet.add(new Scope(1, jSONArray.getString(i5)));
        }
        String optString2 = jSONObject.optString(ViewHierarchyConstants.ID_KEY);
        String optString3 = jSONObject.has("tokenId") ? jSONObject.optString("tokenId") : null;
        String optString4 = jSONObject.has("email") ? jSONObject.optString("email") : null;
        String optString5 = jSONObject.has("displayName") ? jSONObject.optString("displayName") : null;
        String optString6 = jSONObject.has("givenName") ? jSONObject.optString("givenName") : null;
        String optString7 = jSONObject.has("familyName") ? jSONObject.optString("familyName") : null;
        String string = jSONObject.getString("obfuscatedIdentifier");
        C.e(string);
        GoogleSignInAccount googleSignInAccount = new GoogleSignInAccount(optString2, optString3, optString4, optString5, parse, null, parseLong, string, new ArrayList(hashSet), optString6, optString7);
        googleSignInAccount.f6707X = jSONObject.has("serverAuthCode") ? jSONObject.optString("serverAuthCode") : null;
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
        if (!googleSignInAccount.f6709Z.equals(this.f6709Z)) {
            return false;
        }
        HashSet hashSet = new HashSet(googleSignInAccount.f6710a0);
        hashSet.addAll(googleSignInAccount.f6713d0);
        HashSet hashSet2 = new HashSet(this.f6710a0);
        hashSet2.addAll(this.f6713d0);
        return hashSet.equals(hashSet2);
    }

    public final int hashCode() {
        int hashCode = this.f6709Z.hashCode() + 527;
        HashSet hashSet = new HashSet(this.f6710a0);
        hashSet.addAll(this.f6713d0);
        return (hashCode * 31) + hashSet.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.h(parcel, 2, this.f6702S);
        AbstractC0359z.h(parcel, 3, this.f6703T);
        AbstractC0359z.h(parcel, 4, this.f6704U);
        AbstractC0359z.h(parcel, 5, this.f6705V);
        AbstractC0359z.g(parcel, 6, this.f6706W, i5);
        AbstractC0359z.h(parcel, 7, this.f6707X);
        AbstractC0359z.k(parcel, 8, 8);
        parcel.writeLong(this.f6708Y);
        AbstractC0359z.h(parcel, 9, this.f6709Z);
        AbstractC0359z.j(parcel, 10, this.f6710a0);
        AbstractC0359z.h(parcel, 11, this.f6711b0);
        AbstractC0359z.h(parcel, 12, this.f6712c0);
        AbstractC0359z.m(parcel, l6);
    }
}
