package H1;

import N1.AbstractC0166g;
import android.os.Parcel;
import android.os.Parcelable;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;
import x1.W;

/* renamed from: H1.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0156m implements Parcelable {
    public static final Parcelable.Creator<C0156m> CREATOR = new e3.H(18);

    /* renamed from: S, reason: collision with root package name */
    public final String f1947S;

    /* renamed from: T, reason: collision with root package name */
    public final String f1948T;

    /* renamed from: U, reason: collision with root package name */
    public final String f1949U;

    /* renamed from: V, reason: collision with root package name */
    public final String f1950V;

    /* renamed from: W, reason: collision with root package name */
    public final long f1951W;

    /* renamed from: X, reason: collision with root package name */
    public final long f1952X;

    /* renamed from: Y, reason: collision with root package name */
    public final String f1953Y;

    /* renamed from: Z, reason: collision with root package name */
    public final String f1954Z;

    /* renamed from: a0, reason: collision with root package name */
    public final String f1955a0;

    /* renamed from: b0, reason: collision with root package name */
    public final String f1956b0;

    /* renamed from: c0, reason: collision with root package name */
    public final String f1957c0;

    /* renamed from: d0, reason: collision with root package name */
    public final String f1958d0;

    /* renamed from: e0, reason: collision with root package name */
    public final String f1959e0;

    /* renamed from: f0, reason: collision with root package name */
    public final Set f1960f0;

    /* renamed from: g0, reason: collision with root package name */
    public final String f1961g0;

    /* renamed from: h0, reason: collision with root package name */
    public final Map f1962h0;

    /* renamed from: i0, reason: collision with root package name */
    public final Map f1963i0;

    /* renamed from: j0, reason: collision with root package name */
    public final Map f1964j0;

    /* renamed from: k0, reason: collision with root package name */
    public final String f1965k0;

    /* renamed from: l0, reason: collision with root package name */
    public final String f1966l0;

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0065, code lost:
    
        if (kotlin.jvm.internal.l.a(new java.net.URL(r2).getHost(), "www.facebook.com") != false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C0156m(java.lang.String r11, java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 468
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: H1.C0156m.<init>(java.lang.String, java.lang.String):void");
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0156m)) {
            return false;
        }
        C0156m c0156m = (C0156m) obj;
        return kotlin.jvm.internal.l.a(this.f1947S, c0156m.f1947S) && kotlin.jvm.internal.l.a(this.f1948T, c0156m.f1948T) && kotlin.jvm.internal.l.a(this.f1949U, c0156m.f1949U) && kotlin.jvm.internal.l.a(this.f1950V, c0156m.f1950V) && this.f1951W == c0156m.f1951W && this.f1952X == c0156m.f1952X && kotlin.jvm.internal.l.a(this.f1953Y, c0156m.f1953Y) && kotlin.jvm.internal.l.a(this.f1954Z, c0156m.f1954Z) && kotlin.jvm.internal.l.a(this.f1955a0, c0156m.f1955a0) && kotlin.jvm.internal.l.a(this.f1956b0, c0156m.f1956b0) && kotlin.jvm.internal.l.a(this.f1957c0, c0156m.f1957c0) && kotlin.jvm.internal.l.a(this.f1958d0, c0156m.f1958d0) && kotlin.jvm.internal.l.a(this.f1959e0, c0156m.f1959e0) && kotlin.jvm.internal.l.a(this.f1960f0, c0156m.f1960f0) && kotlin.jvm.internal.l.a(this.f1961g0, c0156m.f1961g0) && kotlin.jvm.internal.l.a(this.f1962h0, c0156m.f1962h0) && kotlin.jvm.internal.l.a(this.f1963i0, c0156m.f1963i0) && kotlin.jvm.internal.l.a(this.f1964j0, c0156m.f1964j0) && kotlin.jvm.internal.l.a(this.f1965k0, c0156m.f1965k0) && kotlin.jvm.internal.l.a(this.f1966l0, c0156m.f1966l0);
    }

    public final int hashCode() {
        int a3 = W.a((Long.hashCode(this.f1952X) + ((Long.hashCode(this.f1951W) + W.a(W.a(W.a(W.a(527, this.f1947S, 31), this.f1948T, 31), this.f1949U, 31), this.f1950V, 31)) * 31)) * 31, this.f1953Y, 31);
        String str = this.f1954Z;
        int hashCode = (a3 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f1955a0;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f1956b0;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f1957c0;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f1958d0;
        int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.f1959e0;
        int hashCode6 = (hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        Set set = this.f1960f0;
        int hashCode7 = (hashCode6 + (set != null ? set.hashCode() : 0)) * 31;
        String str7 = this.f1961g0;
        int hashCode8 = (hashCode7 + (str7 != null ? str7.hashCode() : 0)) * 31;
        Map map = this.f1962h0;
        int hashCode9 = (hashCode8 + (map != null ? map.hashCode() : 0)) * 31;
        Map map2 = this.f1963i0;
        int hashCode10 = (hashCode9 + (map2 != null ? map2.hashCode() : 0)) * 31;
        Map map3 = this.f1964j0;
        int hashCode11 = (hashCode10 + (map3 != null ? map3.hashCode() : 0)) * 31;
        String str8 = this.f1965k0;
        int hashCode12 = (hashCode11 + (str8 != null ? str8.hashCode() : 0)) * 31;
        String str9 = this.f1966l0;
        return hashCode12 + (str9 != null ? str9.hashCode() : 0);
    }

    public final String toString() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("jti", this.f1947S);
        jSONObject.put("iss", this.f1948T);
        jSONObject.put("aud", this.f1949U);
        jSONObject.put("nonce", this.f1950V);
        jSONObject.put("exp", this.f1951W);
        jSONObject.put("iat", this.f1952X);
        String str = this.f1953Y;
        if (str != null) {
            jSONObject.put("sub", str);
        }
        String str2 = this.f1954Z;
        if (str2 != null) {
            jSONObject.put(Constants.NAME, str2);
        }
        String str3 = this.f1955a0;
        if (str3 != null) {
            jSONObject.put("given_name", str3);
        }
        String str4 = this.f1956b0;
        if (str4 != null) {
            jSONObject.put("middle_name", str4);
        }
        String str5 = this.f1957c0;
        if (str5 != null) {
            jSONObject.put("family_name", str5);
        }
        String str6 = this.f1958d0;
        if (str6 != null) {
            jSONObject.put("email", str6);
        }
        String str7 = this.f1959e0;
        if (str7 != null) {
            jSONObject.put("picture", str7);
        }
        Set set = this.f1960f0;
        if (set != null) {
            jSONObject.put("user_friends", new JSONArray((Collection) set));
        }
        String str8 = this.f1961g0;
        if (str8 != null) {
            jSONObject.put("user_birthday", str8);
        }
        Map map = this.f1962h0;
        if (map != null) {
            jSONObject.put("user_age_range", new JSONObject(map));
        }
        Map map2 = this.f1963i0;
        if (map2 != null) {
            jSONObject.put("user_hometown", new JSONObject(map2));
        }
        Map map3 = this.f1964j0;
        if (map3 != null) {
            jSONObject.put("user_location", new JSONObject(map3));
        }
        String str9 = this.f1965k0;
        if (str9 != null) {
            jSONObject.put("user_gender", str9);
        }
        String str10 = this.f1966l0;
        if (str10 != null) {
            jSONObject.put("user_link", str10);
        }
        String jSONObject2 = jSONObject.toString();
        kotlin.jvm.internal.l.e(jSONObject2, "claimsJsonObject.toString()");
        return jSONObject2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i5) {
        kotlin.jvm.internal.l.f(dest, "dest");
        dest.writeString(this.f1947S);
        dest.writeString(this.f1948T);
        dest.writeString(this.f1949U);
        dest.writeString(this.f1950V);
        dest.writeLong(this.f1951W);
        dest.writeLong(this.f1952X);
        dest.writeString(this.f1953Y);
        dest.writeString(this.f1954Z);
        dest.writeString(this.f1955a0);
        dest.writeString(this.f1956b0);
        dest.writeString(this.f1957c0);
        dest.writeString(this.f1958d0);
        dest.writeString(this.f1959e0);
        Set set = this.f1960f0;
        if (set == null) {
            dest.writeStringList(null);
        } else {
            dest.writeStringList(new ArrayList(set));
        }
        dest.writeString(this.f1961g0);
        dest.writeMap(this.f1962h0);
        dest.writeMap(this.f1963i0);
        dest.writeMap(this.f1964j0);
        dest.writeString(this.f1965k0);
        dest.writeString(this.f1966l0);
    }

    public C0156m(Parcel parcel) {
        String readString = parcel.readString();
        AbstractC0166g.n(readString, "jti");
        this.f1947S = readString;
        String readString2 = parcel.readString();
        AbstractC0166g.n(readString2, "iss");
        this.f1948T = readString2;
        String readString3 = parcel.readString();
        AbstractC0166g.n(readString3, "aud");
        this.f1949U = readString3;
        String readString4 = parcel.readString();
        AbstractC0166g.n(readString4, "nonce");
        this.f1950V = readString4;
        this.f1951W = parcel.readLong();
        this.f1952X = parcel.readLong();
        String readString5 = parcel.readString();
        AbstractC0166g.n(readString5, "sub");
        this.f1953Y = readString5;
        this.f1954Z = parcel.readString();
        this.f1955a0 = parcel.readString();
        this.f1956b0 = parcel.readString();
        this.f1957c0 = parcel.readString();
        this.f1958d0 = parcel.readString();
        this.f1959e0 = parcel.readString();
        ArrayList<String> createStringArrayList = parcel.createStringArrayList();
        this.f1960f0 = createStringArrayList != null ? Collections.unmodifiableSet(new HashSet(createStringArrayList)) : null;
        this.f1961g0 = parcel.readString();
        HashMap readHashMap = parcel.readHashMap(kotlin.jvm.internal.k.class.getClassLoader());
        readHashMap = readHashMap == null ? null : readHashMap;
        this.f1962h0 = readHashMap != null ? Collections.unmodifiableMap(readHashMap) : null;
        HashMap readHashMap2 = parcel.readHashMap(kotlin.jvm.internal.x.class.getClassLoader());
        readHashMap2 = readHashMap2 == null ? null : readHashMap2;
        this.f1963i0 = readHashMap2 != null ? Collections.unmodifiableMap(readHashMap2) : null;
        HashMap readHashMap3 = parcel.readHashMap(kotlin.jvm.internal.x.class.getClassLoader());
        readHashMap3 = readHashMap3 == null ? null : readHashMap3;
        this.f1964j0 = readHashMap3 != null ? Collections.unmodifiableMap(readHashMap3) : null;
        this.f1965k0 = parcel.readString();
        this.f1966l0 = parcel.readString();
    }
}
