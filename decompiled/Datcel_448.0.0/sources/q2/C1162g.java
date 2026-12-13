package q2;

import J2.AbstractC0082i;
import J2.N;
import a.AbstractC0345a;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.apache.tika.pipes.pipesiterator.PipesIterator;
import org.json.JSONArray;
import org.json.JSONObject;
import u7.AbstractC1330t;

/* renamed from: q2.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1162g implements Parcelable {
    public static final Parcelable.Creator<C1162g> CREATOR = new o3.s(7);

    /* renamed from: A, reason: collision with root package name */
    public final Set f15519A;

    /* renamed from: B, reason: collision with root package name */
    public final String f15520B;

    /* renamed from: C, reason: collision with root package name */
    public final Map f15521C;

    /* renamed from: D, reason: collision with root package name */
    public final Map f15522D;

    /* renamed from: E, reason: collision with root package name */
    public final Map f15523E;

    /* renamed from: F, reason: collision with root package name */
    public final String f15524F;

    /* renamed from: G, reason: collision with root package name */
    public final String f15525G;

    /* renamed from: a, reason: collision with root package name */
    public final String f15526a;

    /* renamed from: b, reason: collision with root package name */
    public final String f15527b;

    /* renamed from: c, reason: collision with root package name */
    public final String f15528c;

    /* renamed from: d, reason: collision with root package name */
    public final String f15529d;

    /* renamed from: e, reason: collision with root package name */
    public final long f15530e;

    /* renamed from: f, reason: collision with root package name */
    public final long f15531f;

    /* renamed from: t, reason: collision with root package name */
    public final String f15532t;

    /* renamed from: u, reason: collision with root package name */
    public final String f15533u;

    /* renamed from: v, reason: collision with root package name */
    public final String f15534v;

    /* renamed from: w, reason: collision with root package name */
    public final String f15535w;

    /* renamed from: x, reason: collision with root package name */
    public final String f15536x;

    /* renamed from: y, reason: collision with root package name */
    public final String f15537y;

    /* renamed from: z, reason: collision with root package name */
    public final String f15538z;

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0065, code lost:
    
        if (kotlin.jvm.internal.k.a(new java.net.URL(r2).getHost(), "www.facebook.com") != false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1162g(String encodedClaims, String expectedNonce) {
        Set unmodifiableSet;
        kotlin.jvm.internal.k.f(encodedClaims, "encodedClaims");
        kotlin.jvm.internal.k.f(expectedNonce, "expectedNonce");
        AbstractC0082i.h(encodedClaims, "encodedClaims");
        byte[] decodedBytes = Base64.decode(encodedClaims, 8);
        kotlin.jvm.internal.k.e(decodedBytes, "decodedBytes");
        JSONObject jSONObject = new JSONObject(new String(decodedBytes, P7.a.f5348a));
        String jti = jSONObject.optString("jti");
        kotlin.jvm.internal.k.e(jti, "jti");
        if (jti.length() != 0) {
            try {
                String iss = jSONObject.optString("iss");
                kotlin.jvm.internal.k.e(iss, "iss");
                if (iss.length() != 0) {
                    if (!kotlin.jvm.internal.k.a(new URL(iss).getHost(), "facebook.com")) {
                    }
                    String aud = jSONObject.optString("aud");
                    kotlin.jvm.internal.k.e(aud, "aud");
                    if (aud.length() != 0 && aud.equals(s.b())) {
                        long optLong = jSONObject.optLong("exp");
                        long j9 = PipesIterator.DEFAULT_QUEUE_SIZE;
                        if (!new Date().after(new Date(optLong * j9))) {
                            if (!new Date().after(new Date((jSONObject.optLong("iat") * j9) + 600000))) {
                                String sub = jSONObject.optString("sub");
                                kotlin.jvm.internal.k.e(sub, "sub");
                                if (sub.length() != 0) {
                                    String nonce = jSONObject.optString("nonce");
                                    kotlin.jvm.internal.k.e(nonce, "nonce");
                                    if (nonce.length() != 0 && nonce.equals(expectedNonce)) {
                                        String string = jSONObject.getString("jti");
                                        kotlin.jvm.internal.k.e(string, "jsonObj.getString(JSON_KEY_JIT)");
                                        this.f15526a = string;
                                        String string2 = jSONObject.getString("iss");
                                        kotlin.jvm.internal.k.e(string2, "jsonObj.getString(JSON_KEY_ISS)");
                                        this.f15527b = string2;
                                        String string3 = jSONObject.getString("aud");
                                        kotlin.jvm.internal.k.e(string3, "jsonObj.getString(JSON_KEY_AUD)");
                                        this.f15528c = string3;
                                        String string4 = jSONObject.getString("nonce");
                                        kotlin.jvm.internal.k.e(string4, "jsonObj.getString(JSON_KEY_NONCE)");
                                        this.f15529d = string4;
                                        this.f15530e = jSONObject.getLong("exp");
                                        this.f15531f = jSONObject.getLong("iat");
                                        String string5 = jSONObject.getString("sub");
                                        kotlin.jvm.internal.k.e(string5, "jsonObj.getString(JSON_KEY_SUB)");
                                        this.f15532t = string5;
                                        this.f15533u = AbstractC0345a.j("name", jSONObject);
                                        this.f15534v = AbstractC0345a.j("given_name", jSONObject);
                                        this.f15535w = AbstractC0345a.j("middle_name", jSONObject);
                                        this.f15536x = AbstractC0345a.j("family_name", jSONObject);
                                        this.f15537y = AbstractC0345a.j("email", jSONObject);
                                        this.f15538z = AbstractC0345a.j("picture", jSONObject);
                                        JSONArray optJSONArray = jSONObject.optJSONArray("user_friends");
                                        if (optJSONArray == null) {
                                            unmodifiableSet = null;
                                        } else {
                                            HashSet hashSet = new HashSet();
                                            int length = optJSONArray.length();
                                            for (int i9 = 0; i9 < length; i9++) {
                                                String string6 = optJSONArray.getString(i9);
                                                kotlin.jvm.internal.k.e(string6, "jsonArray.getString(i)");
                                                hashSet.add(string6);
                                            }
                                            unmodifiableSet = Collections.unmodifiableSet(hashSet);
                                        }
                                        this.f15519A = unmodifiableSet;
                                        this.f15520B = AbstractC0345a.j("user_birthday", jSONObject);
                                        JSONObject optJSONObject = jSONObject.optJSONObject("user_age_range");
                                        this.f15521C = optJSONObject == null ? null : Collections.unmodifiableMap(N.h(optJSONObject));
                                        JSONObject optJSONObject2 = jSONObject.optJSONObject("user_hometown");
                                        this.f15522D = optJSONObject2 == null ? null : Collections.unmodifiableMap(N.i(optJSONObject2));
                                        JSONObject optJSONObject3 = jSONObject.optJSONObject("user_location");
                                        this.f15523E = optJSONObject3 != null ? Collections.unmodifiableMap(N.i(optJSONObject3)) : null;
                                        this.f15524F = AbstractC0345a.j("user_gender", jSONObject);
                                        this.f15525G = AbstractC0345a.j("user_link", jSONObject);
                                        return;
                                    }
                                }
                            }
                        }
                    }
                }
            } catch (MalformedURLException unused) {
            }
        }
        throw new IllegalArgumentException("Invalid claims");
    }

    public final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("jti", this.f15526a);
        jSONObject.put("iss", this.f15527b);
        jSONObject.put("aud", this.f15528c);
        jSONObject.put("nonce", this.f15529d);
        jSONObject.put("exp", this.f15530e);
        jSONObject.put("iat", this.f15531f);
        String str = this.f15532t;
        if (str != null) {
            jSONObject.put("sub", str);
        }
        String str2 = this.f15533u;
        if (str2 != null) {
            jSONObject.put("name", str2);
        }
        String str3 = this.f15534v;
        if (str3 != null) {
            jSONObject.put("given_name", str3);
        }
        String str4 = this.f15535w;
        if (str4 != null) {
            jSONObject.put("middle_name", str4);
        }
        String str5 = this.f15536x;
        if (str5 != null) {
            jSONObject.put("family_name", str5);
        }
        String str6 = this.f15537y;
        if (str6 != null) {
            jSONObject.put("email", str6);
        }
        String str7 = this.f15538z;
        if (str7 != null) {
            jSONObject.put("picture", str7);
        }
        Set set = this.f15519A;
        if (set != null) {
            jSONObject.put("user_friends", new JSONArray((Collection) set));
        }
        String str8 = this.f15520B;
        if (str8 != null) {
            jSONObject.put("user_birthday", str8);
        }
        Map map = this.f15521C;
        if (map != null) {
            jSONObject.put("user_age_range", new JSONObject(map));
        }
        Map map2 = this.f15522D;
        if (map2 != null) {
            jSONObject.put("user_hometown", new JSONObject(map2));
        }
        Map map3 = this.f15523E;
        if (map3 != null) {
            jSONObject.put("user_location", new JSONObject(map3));
        }
        String str9 = this.f15524F;
        if (str9 != null) {
            jSONObject.put("user_gender", str9);
        }
        String str10 = this.f15525G;
        if (str10 != null) {
            jSONObject.put("user_link", str10);
        }
        return jSONObject;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1162g)) {
            return false;
        }
        C1162g c1162g = (C1162g) obj;
        return kotlin.jvm.internal.k.a(this.f15526a, c1162g.f15526a) && kotlin.jvm.internal.k.a(this.f15527b, c1162g.f15527b) && kotlin.jvm.internal.k.a(this.f15528c, c1162g.f15528c) && kotlin.jvm.internal.k.a(this.f15529d, c1162g.f15529d) && this.f15530e == c1162g.f15530e && this.f15531f == c1162g.f15531f && kotlin.jvm.internal.k.a(this.f15532t, c1162g.f15532t) && kotlin.jvm.internal.k.a(this.f15533u, c1162g.f15533u) && kotlin.jvm.internal.k.a(this.f15534v, c1162g.f15534v) && kotlin.jvm.internal.k.a(this.f15535w, c1162g.f15535w) && kotlin.jvm.internal.k.a(this.f15536x, c1162g.f15536x) && kotlin.jvm.internal.k.a(this.f15537y, c1162g.f15537y) && kotlin.jvm.internal.k.a(this.f15538z, c1162g.f15538z) && kotlin.jvm.internal.k.a(this.f15519A, c1162g.f15519A) && kotlin.jvm.internal.k.a(this.f15520B, c1162g.f15520B) && kotlin.jvm.internal.k.a(this.f15521C, c1162g.f15521C) && kotlin.jvm.internal.k.a(this.f15522D, c1162g.f15522D) && kotlin.jvm.internal.k.a(this.f15523E, c1162g.f15523E) && kotlin.jvm.internal.k.a(this.f15524F, c1162g.f15524F) && kotlin.jvm.internal.k.a(this.f15525G, c1162g.f15525G);
    }

    public final int hashCode() {
        int a2 = AbstractC1330t.a((Long.hashCode(this.f15531f) + ((Long.hashCode(this.f15530e) + AbstractC1330t.a(AbstractC1330t.a(AbstractC1330t.a(AbstractC1330t.a(527, 31, this.f15526a), 31, this.f15527b), 31, this.f15528c), 31, this.f15529d)) * 31)) * 31, 31, this.f15532t);
        String str = this.f15533u;
        int hashCode = (a2 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f15534v;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f15535w;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f15536x;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f15537y;
        int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.f15538z;
        int hashCode6 = (hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        Set set = this.f15519A;
        int hashCode7 = (hashCode6 + (set != null ? set.hashCode() : 0)) * 31;
        String str7 = this.f15520B;
        int hashCode8 = (hashCode7 + (str7 != null ? str7.hashCode() : 0)) * 31;
        Map map = this.f15521C;
        int hashCode9 = (hashCode8 + (map != null ? map.hashCode() : 0)) * 31;
        Map map2 = this.f15522D;
        int hashCode10 = (hashCode9 + (map2 != null ? map2.hashCode() : 0)) * 31;
        Map map3 = this.f15523E;
        int hashCode11 = (hashCode10 + (map3 != null ? map3.hashCode() : 0)) * 31;
        String str8 = this.f15524F;
        int hashCode12 = (hashCode11 + (str8 != null ? str8.hashCode() : 0)) * 31;
        String str9 = this.f15525G;
        return hashCode12 + (str9 != null ? str9.hashCode() : 0);
    }

    public final String toString() {
        String jSONObject = a().toString();
        kotlin.jvm.internal.k.e(jSONObject, "claimsJsonObject.toString()");
        return jSONObject;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i9) {
        kotlin.jvm.internal.k.f(dest, "dest");
        dest.writeString(this.f15526a);
        dest.writeString(this.f15527b);
        dest.writeString(this.f15528c);
        dest.writeString(this.f15529d);
        dest.writeLong(this.f15530e);
        dest.writeLong(this.f15531f);
        dest.writeString(this.f15532t);
        dest.writeString(this.f15533u);
        dest.writeString(this.f15534v);
        dest.writeString(this.f15535w);
        dest.writeString(this.f15536x);
        dest.writeString(this.f15537y);
        dest.writeString(this.f15538z);
        Set set = this.f15519A;
        if (set == null) {
            dest.writeStringList(null);
        } else {
            dest.writeStringList(new ArrayList(set));
        }
        dest.writeString(this.f15520B);
        dest.writeMap(this.f15521C);
        dest.writeMap(this.f15522D);
        dest.writeMap(this.f15523E);
        dest.writeString(this.f15524F);
        dest.writeString(this.f15525G);
    }

    public C1162g(Parcel parcel) {
        String readString = parcel.readString();
        AbstractC0082i.j(readString, "jti");
        this.f15526a = readString;
        String readString2 = parcel.readString();
        AbstractC0082i.j(readString2, "iss");
        this.f15527b = readString2;
        String readString3 = parcel.readString();
        AbstractC0082i.j(readString3, "aud");
        this.f15528c = readString3;
        String readString4 = parcel.readString();
        AbstractC0082i.j(readString4, "nonce");
        this.f15529d = readString4;
        this.f15530e = parcel.readLong();
        this.f15531f = parcel.readLong();
        String readString5 = parcel.readString();
        AbstractC0082i.j(readString5, "sub");
        this.f15532t = readString5;
        this.f15533u = parcel.readString();
        this.f15534v = parcel.readString();
        this.f15535w = parcel.readString();
        this.f15536x = parcel.readString();
        this.f15537y = parcel.readString();
        this.f15538z = parcel.readString();
        ArrayList<String> createStringArrayList = parcel.createStringArrayList();
        this.f15519A = createStringArrayList != null ? Collections.unmodifiableSet(new HashSet(createStringArrayList)) : null;
        this.f15520B = parcel.readString();
        HashMap readHashMap = parcel.readHashMap(kotlin.jvm.internal.j.class.getClassLoader());
        readHashMap = readHashMap == null ? null : readHashMap;
        this.f15521C = readHashMap != null ? Collections.unmodifiableMap(readHashMap) : null;
        HashMap readHashMap2 = parcel.readHashMap(kotlin.jvm.internal.u.class.getClassLoader());
        readHashMap2 = readHashMap2 == null ? null : readHashMap2;
        this.f15522D = readHashMap2 != null ? Collections.unmodifiableMap(readHashMap2) : null;
        HashMap readHashMap3 = parcel.readHashMap(kotlin.jvm.internal.u.class.getClassLoader());
        readHashMap3 = readHashMap3 == null ? null : readHashMap3;
        this.f15523E = readHashMap3 != null ? Collections.unmodifiableMap(readHashMap3) : null;
        this.f15524F = parcel.readString();
        this.f15525G = parcel.readString();
    }
}
