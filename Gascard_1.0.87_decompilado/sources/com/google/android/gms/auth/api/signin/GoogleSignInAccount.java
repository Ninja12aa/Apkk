package com.google.android.gms.auth.api.signin;

import O2.AbstractC0332r8;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import io.sentry.protocol.User;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import p2.C1543e;
import v2.v;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
@Deprecated
/* loaded from: classes.dex */
public class GoogleSignInAccount extends AbstractC1868a implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInAccount> CREATOR = new C1543e(0);

    /* renamed from: H, reason: collision with root package name */
    public final int f6488H;

    /* renamed from: L, reason: collision with root package name */
    public final String f6489L;

    /* renamed from: M, reason: collision with root package name */
    public final String f6490M;

    /* renamed from: Q, reason: collision with root package name */
    public final String f6491Q;

    /* renamed from: X, reason: collision with root package name */
    public final String f6492X;

    /* renamed from: Y, reason: collision with root package name */
    public final Uri f6493Y;

    /* renamed from: Z, reason: collision with root package name */
    public String f6494Z;

    /* renamed from: a0, reason: collision with root package name */
    public final long f6495a0;

    /* renamed from: b0, reason: collision with root package name */
    public final String f6496b0;

    /* renamed from: c0, reason: collision with root package name */
    public final List f6497c0;

    /* renamed from: d0, reason: collision with root package name */
    public final String f6498d0;

    /* renamed from: e0, reason: collision with root package name */
    public final String f6499e0;

    /* renamed from: f0, reason: collision with root package name */
    public final HashSet f6500f0 = new HashSet();

    public GoogleSignInAccount(int i6, String str, String str2, String str3, String str4, Uri uri, String str5, long j, String str6, ArrayList arrayList, String str7, String str8) {
        this.f6488H = i6;
        this.f6489L = str;
        this.f6490M = str2;
        this.f6491Q = str3;
        this.f6492X = str4;
        this.f6493Y = uri;
        this.f6494Z = str5;
        this.f6495a0 = j;
        this.f6496b0 = str6;
        this.f6497c0 = arrayList;
        this.f6498d0 = str7;
        this.f6499e0 = str8;
    }

    public static GoogleSignInAccount b(String str) {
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
            hashSet.add(new Scope(1, jSONArray.getString(i6)));
        }
        String optString2 = jSONObject.optString(User.JsonKeys.ID);
        if (jSONObject.has("tokenId")) {
            str2 = jSONObject.optString("tokenId");
        } else {
            str2 = null;
        }
        if (jSONObject.has(User.JsonKeys.EMAIL)) {
            str3 = jSONObject.optString(User.JsonKeys.EMAIL);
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
        String string = jSONObject.getString("obfuscatedIdentifier");
        v.d(string);
        GoogleSignInAccount googleSignInAccount = new GoogleSignInAccount(3, optString2, str2, str3, str4, uri, null, parseLong, string, new ArrayList(hashSet), str5, str6);
        if (jSONObject.has("serverAuthCode")) {
            str7 = jSONObject.optString("serverAuthCode");
        }
        googleSignInAccount.f6494Z = str7;
        return googleSignInAccount;
    }

    public final boolean equals(Object obj) {
        if (obj != null) {
            if (obj != this) {
                if (obj instanceof GoogleSignInAccount) {
                    GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) obj;
                    if (googleSignInAccount.f6496b0.equals(this.f6496b0)) {
                        HashSet hashSet = new HashSet(googleSignInAccount.f6497c0);
                        hashSet.addAll(googleSignInAccount.f6500f0);
                        HashSet hashSet2 = new HashSet(this.f6497c0);
                        hashSet2.addAll(this.f6500f0);
                        if (hashSet.equals(hashSet2)) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.f6496b0.hashCode() + 527;
        HashSet hashSet = new HashSet(this.f6497c0);
        hashSet.addAll(this.f6500f0);
        return (hashCode * 31) + hashSet.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.k(parcel, 1, 4);
        parcel.writeInt(this.f6488H);
        AbstractC0332r8.g(parcel, 2, this.f6489L);
        AbstractC0332r8.g(parcel, 3, this.f6490M);
        AbstractC0332r8.g(parcel, 4, this.f6491Q);
        AbstractC0332r8.g(parcel, 5, this.f6492X);
        AbstractC0332r8.f(parcel, 6, this.f6493Y, i6);
        AbstractC0332r8.g(parcel, 7, this.f6494Z);
        AbstractC0332r8.k(parcel, 8, 8);
        parcel.writeLong(this.f6495a0);
        AbstractC0332r8.g(parcel, 9, this.f6496b0);
        AbstractC0332r8.j(parcel, 10, this.f6497c0);
        AbstractC0332r8.g(parcel, 11, this.f6498d0);
        AbstractC0332r8.g(parcel, 12, this.f6499e0);
        AbstractC0332r8.m(parcel, l4);
    }
}
