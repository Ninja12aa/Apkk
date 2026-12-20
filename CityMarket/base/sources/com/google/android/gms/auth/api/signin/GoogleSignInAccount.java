package com.google.android.gms.auth.api.signin;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p275r5.C3247p;
import p291s5.a;
import p291s5.c;
import p370x5.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class GoogleSignInAccount extends a implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<GoogleSignInAccount> CREATOR = new p181l5.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f17103b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f17104c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f17105d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Uri f17106e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f17107f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f17108g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f17109h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f17110i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f17111j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f17112k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final HashSet f17113l = new HashSet();

    static {
        b bVar = b.f37341a;
    }

    public GoogleSignInAccount(String str, String str2, String str3, String str4, Uri uri, String str5, long j10, String str6, List list, String str7, String str8) {
        this.f17102a = str;
        this.f17103b = str2;
        this.f17104c = str3;
        this.f17105d = str4;
        this.f17106e = uri;
        this.f17107f = str5;
        this.f17108g = j10;
        this.f17109h = str6;
        this.f17110i = list;
        this.f17111j = str7;
        this.f17112k = str8;
    }

    public static GoogleSignInAccount v(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        String strOptString = jSONObject.optString("photoUrl");
        Uri uri = !TextUtils.isEmpty(strOptString) ? Uri.parse(strOptString) : null;
        long j10 = Long.parseLong(jSONObject.getString("expirationTime"));
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("grantedScopes");
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            hashSet.add(new Scope(jSONArray.getString(i10)));
        }
        String strOptString2 = jSONObject.optString("id");
        String strOptString3 = jSONObject.has("tokenId") ? jSONObject.optString("tokenId") : null;
        String strOptString4 = jSONObject.has("email") ? jSONObject.optString("email") : null;
        String strOptString5 = jSONObject.has("displayName") ? jSONObject.optString("displayName") : null;
        String strOptString6 = jSONObject.has("givenName") ? jSONObject.optString("givenName") : null;
        String strOptString7 = jSONObject.has("familyName") ? jSONObject.optString("familyName") : null;
        String string = jSONObject.getString("obfuscatedIdentifier");
        C3247p.e(string);
        GoogleSignInAccount googleSignInAccount = new GoogleSignInAccount(strOptString2, strOptString3, strOptString4, strOptString5, uri, null, j10, string, new ArrayList(hashSet), strOptString6, strOptString7);
        googleSignInAccount.f17107f = jSONObject.has("serverAuthCode") ? jSONObject.optString("serverAuthCode") : null;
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
        return googleSignInAccount.f17109h.equals(this.f17109h) && googleSignInAccount.t().equals(t());
    }

    public final int hashCode() {
        return ((this.f17109h.hashCode() + 527) * 31) + t().hashCode();
    }

    @NonNull
    public final HashSet t() {
        HashSet hashSet = new HashSet(this.f17110i);
        hashSet.addAll(this.f17113l);
        return hashSet;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = c.p(20293, parcel);
        c.j(parcel, 2, this.f17102a);
        c.j(parcel, 3, this.f17103b);
        c.j(parcel, 4, this.f17104c);
        c.j(parcel, 5, this.f17105d);
        c.i(parcel, 6, this.f17106e, i10);
        c.j(parcel, 7, this.f17107f);
        c.o(parcel, 8, 8);
        parcel.writeLong(this.f17108g);
        c.j(parcel, 9, this.f17109h);
        c.n(parcel, 10, this.f17110i);
        c.j(parcel, 11, this.f17111j);
        c.j(parcel, 12, this.f17112k);
        c.q(iP, parcel);
    }
}
