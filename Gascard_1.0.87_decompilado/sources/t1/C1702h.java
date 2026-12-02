package t1;

import M1.AbstractC0138j;
import M1.T;
import O2.M7;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import io.sentry.protocol.User;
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
import n2.C1483f;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: t1.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1702h implements Parcelable {
    public static final Parcelable.Creator<C1702h> CREATOR = new C1483f(8);

    /* renamed from: H, reason: collision with root package name */
    public final String f12952H;

    /* renamed from: L, reason: collision with root package name */
    public final String f12953L;

    /* renamed from: M, reason: collision with root package name */
    public final String f12954M;

    /* renamed from: Q, reason: collision with root package name */
    public final String f12955Q;

    /* renamed from: X, reason: collision with root package name */
    public final long f12956X;

    /* renamed from: Y, reason: collision with root package name */
    public final long f12957Y;

    /* renamed from: Z, reason: collision with root package name */
    public final String f12958Z;

    /* renamed from: a0, reason: collision with root package name */
    public final String f12959a0;

    /* renamed from: b0, reason: collision with root package name */
    public final String f12960b0;

    /* renamed from: c0, reason: collision with root package name */
    public final String f12961c0;

    /* renamed from: d0, reason: collision with root package name */
    public final String f12962d0;

    /* renamed from: e0, reason: collision with root package name */
    public final String f12963e0;

    /* renamed from: f0, reason: collision with root package name */
    public final String f12964f0;

    /* renamed from: g0, reason: collision with root package name */
    public final Set f12965g0;
    public final String h0;

    /* renamed from: i0, reason: collision with root package name */
    public final Map f12966i0;

    /* renamed from: j0, reason: collision with root package name */
    public final Map f12967j0;

    /* renamed from: k0, reason: collision with root package name */
    public final Map f12968k0;

    /* renamed from: l0, reason: collision with root package name */
    public final String f12969l0;

    /* renamed from: m0, reason: collision with root package name */
    public final String f12970m0;

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0065, code lost:
    
        if (G5.i.a(new java.net.URL(r2).getHost(), "www.facebook.com") != false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1702h(String str, String str2) {
        Set unmodifiableSet;
        G5.i.f("encodedClaims", str);
        G5.i.f("expectedNonce", str2);
        AbstractC0138j.j(str, "encodedClaims");
        byte[] decode = Base64.decode(str, 8);
        G5.i.e("decodedBytes", decode);
        JSONObject jSONObject = new JSONObject(new String(decode, O5.a.f3301a));
        String optString = jSONObject.optString("jti");
        G5.i.e("jti", optString);
        if (optString.length() != 0) {
            try {
                String optString2 = jSONObject.optString("iss");
                G5.i.e("iss", optString2);
                if (optString2.length() != 0) {
                    if (!G5.i.a(new URL(optString2).getHost(), "facebook.com")) {
                    }
                    String optString3 = jSONObject.optString("aud");
                    G5.i.e("aud", optString3);
                    if (optString3.length() != 0 && optString3.equals(s.b())) {
                        long j = 1000;
                        if (!new Date().after(new Date(jSONObject.optLong("exp") * j))) {
                            if (!new Date().after(new Date((jSONObject.optLong("iat") * j) + 600000))) {
                                String optString4 = jSONObject.optString("sub");
                                G5.i.e("sub", optString4);
                                if (optString4.length() != 0) {
                                    String optString5 = jSONObject.optString("nonce");
                                    G5.i.e("nonce", optString5);
                                    if (optString5.length() != 0 && optString5.equals(str2)) {
                                        String string = jSONObject.getString("jti");
                                        G5.i.e("jsonObj.getString(JSON_KEY_JIT)", string);
                                        this.f12952H = string;
                                        String string2 = jSONObject.getString("iss");
                                        G5.i.e("jsonObj.getString(JSON_KEY_ISS)", string2);
                                        this.f12953L = string2;
                                        String string3 = jSONObject.getString("aud");
                                        G5.i.e("jsonObj.getString(JSON_KEY_AUD)", string3);
                                        this.f12954M = string3;
                                        String string4 = jSONObject.getString("nonce");
                                        G5.i.e("jsonObj.getString(JSON_KEY_NONCE)", string4);
                                        this.f12955Q = string4;
                                        this.f12956X = jSONObject.getLong("exp");
                                        this.f12957Y = jSONObject.getLong("iat");
                                        String string5 = jSONObject.getString("sub");
                                        G5.i.e("jsonObj.getString(JSON_KEY_SUB)", string5);
                                        this.f12958Z = string5;
                                        this.f12959a0 = M7.a("name", jSONObject);
                                        this.f12960b0 = M7.a("given_name", jSONObject);
                                        this.f12961c0 = M7.a("middle_name", jSONObject);
                                        this.f12962d0 = M7.a("family_name", jSONObject);
                                        this.f12963e0 = M7.a(User.JsonKeys.EMAIL, jSONObject);
                                        this.f12964f0 = M7.a("picture", jSONObject);
                                        JSONArray optJSONArray = jSONObject.optJSONArray("user_friends");
                                        if (optJSONArray == null) {
                                            unmodifiableSet = null;
                                        } else {
                                            HashSet hashSet = new HashSet();
                                            int length = optJSONArray.length();
                                            for (int i6 = 0; i6 < length; i6++) {
                                                String string6 = optJSONArray.getString(i6);
                                                G5.i.e("jsonArray.getString(i)", string6);
                                                hashSet.add(string6);
                                            }
                                            unmodifiableSet = Collections.unmodifiableSet(hashSet);
                                        }
                                        this.f12965g0 = unmodifiableSet;
                                        this.h0 = M7.a("user_birthday", jSONObject);
                                        JSONObject optJSONObject = jSONObject.optJSONObject("user_age_range");
                                        this.f12966i0 = optJSONObject == null ? null : Collections.unmodifiableMap(T.h(optJSONObject));
                                        JSONObject optJSONObject2 = jSONObject.optJSONObject("user_hometown");
                                        this.f12967j0 = optJSONObject2 == null ? null : Collections.unmodifiableMap(T.i(optJSONObject2));
                                        JSONObject optJSONObject3 = jSONObject.optJSONObject("user_location");
                                        this.f12968k0 = optJSONObject3 != null ? Collections.unmodifiableMap(T.i(optJSONObject3)) : null;
                                        this.f12969l0 = M7.a("user_gender", jSONObject);
                                        this.f12970m0 = M7.a("user_link", jSONObject);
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
        jSONObject.put("jti", this.f12952H);
        jSONObject.put("iss", this.f12953L);
        jSONObject.put("aud", this.f12954M);
        jSONObject.put("nonce", this.f12955Q);
        jSONObject.put("exp", this.f12956X);
        jSONObject.put("iat", this.f12957Y);
        String str = this.f12958Z;
        if (str != null) {
            jSONObject.put("sub", str);
        }
        String str2 = this.f12959a0;
        if (str2 != null) {
            jSONObject.put("name", str2);
        }
        String str3 = this.f12960b0;
        if (str3 != null) {
            jSONObject.put("given_name", str3);
        }
        String str4 = this.f12961c0;
        if (str4 != null) {
            jSONObject.put("middle_name", str4);
        }
        String str5 = this.f12962d0;
        if (str5 != null) {
            jSONObject.put("family_name", str5);
        }
        String str6 = this.f12963e0;
        if (str6 != null) {
            jSONObject.put(User.JsonKeys.EMAIL, str6);
        }
        String str7 = this.f12964f0;
        if (str7 != null) {
            jSONObject.put("picture", str7);
        }
        Set set = this.f12965g0;
        if (set != null) {
            jSONObject.put("user_friends", new JSONArray((Collection) set));
        }
        String str8 = this.h0;
        if (str8 != null) {
            jSONObject.put("user_birthday", str8);
        }
        Map map = this.f12966i0;
        if (map != null) {
            jSONObject.put("user_age_range", new JSONObject(map));
        }
        Map map2 = this.f12967j0;
        if (map2 != null) {
            jSONObject.put("user_hometown", new JSONObject(map2));
        }
        Map map3 = this.f12968k0;
        if (map3 != null) {
            jSONObject.put("user_location", new JSONObject(map3));
        }
        String str9 = this.f12969l0;
        if (str9 != null) {
            jSONObject.put("user_gender", str9);
        }
        String str10 = this.f12970m0;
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
        if (!(obj instanceof C1702h)) {
            return false;
        }
        C1702h c1702h = (C1702h) obj;
        if (G5.i.a(this.f12952H, c1702h.f12952H) && G5.i.a(this.f12953L, c1702h.f12953L) && G5.i.a(this.f12954M, c1702h.f12954M) && G5.i.a(this.f12955Q, c1702h.f12955Q) && this.f12956X == c1702h.f12956X && this.f12957Y == c1702h.f12957Y && G5.i.a(this.f12958Z, c1702h.f12958Z) && G5.i.a(this.f12959a0, c1702h.f12959a0) && G5.i.a(this.f12960b0, c1702h.f12960b0) && G5.i.a(this.f12961c0, c1702h.f12961c0) && G5.i.a(this.f12962d0, c1702h.f12962d0) && G5.i.a(this.f12963e0, c1702h.f12963e0) && G5.i.a(this.f12964f0, c1702h.f12964f0) && G5.i.a(this.f12965g0, c1702h.f12965g0) && G5.i.a(this.h0, c1702h.h0) && G5.i.a(this.f12966i0, c1702h.f12966i0) && G5.i.a(this.f12967j0, c1702h.f12967j0) && G5.i.a(this.f12968k0, c1702h.f12968k0) && G5.i.a(this.f12969l0, c1702h.f12969l0) && G5.i.a(this.f12970m0, c1702h.f12970m0)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int hashCode = (this.f12958Z.hashCode() + ((Long.hashCode(this.f12957Y) + ((Long.hashCode(this.f12956X) + ((this.f12955Q.hashCode() + ((this.f12954M.hashCode() + ((this.f12953L.hashCode() + ((this.f12952H.hashCode() + 527) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        int i18 = 0;
        String str = this.f12959a0;
        if (str != null) {
            i6 = str.hashCode();
        } else {
            i6 = 0;
        }
        int i19 = (hashCode + i6) * 31;
        String str2 = this.f12960b0;
        if (str2 != null) {
            i7 = str2.hashCode();
        } else {
            i7 = 0;
        }
        int i20 = (i19 + i7) * 31;
        String str3 = this.f12961c0;
        if (str3 != null) {
            i8 = str3.hashCode();
        } else {
            i8 = 0;
        }
        int i21 = (i20 + i8) * 31;
        String str4 = this.f12962d0;
        if (str4 != null) {
            i9 = str4.hashCode();
        } else {
            i9 = 0;
        }
        int i22 = (i21 + i9) * 31;
        String str5 = this.f12963e0;
        if (str5 != null) {
            i10 = str5.hashCode();
        } else {
            i10 = 0;
        }
        int i23 = (i22 + i10) * 31;
        String str6 = this.f12964f0;
        if (str6 != null) {
            i11 = str6.hashCode();
        } else {
            i11 = 0;
        }
        int i24 = (i23 + i11) * 31;
        Set set = this.f12965g0;
        if (set != null) {
            i12 = set.hashCode();
        } else {
            i12 = 0;
        }
        int i25 = (i24 + i12) * 31;
        String str7 = this.h0;
        if (str7 != null) {
            i13 = str7.hashCode();
        } else {
            i13 = 0;
        }
        int i26 = (i25 + i13) * 31;
        Map map = this.f12966i0;
        if (map != null) {
            i14 = map.hashCode();
        } else {
            i14 = 0;
        }
        int i27 = (i26 + i14) * 31;
        Map map2 = this.f12967j0;
        if (map2 != null) {
            i15 = map2.hashCode();
        } else {
            i15 = 0;
        }
        int i28 = (i27 + i15) * 31;
        Map map3 = this.f12968k0;
        if (map3 != null) {
            i16 = map3.hashCode();
        } else {
            i16 = 0;
        }
        int i29 = (i28 + i16) * 31;
        String str8 = this.f12969l0;
        if (str8 != null) {
            i17 = str8.hashCode();
        } else {
            i17 = 0;
        }
        int i30 = (i29 + i17) * 31;
        String str9 = this.f12970m0;
        if (str9 != null) {
            i18 = str9.hashCode();
        }
        return i30 + i18;
    }

    public final String toString() {
        String jSONObject = a().toString();
        G5.i.e("claimsJsonObject.toString()", jSONObject);
        return jSONObject;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        G5.i.f("dest", parcel);
        parcel.writeString(this.f12952H);
        parcel.writeString(this.f12953L);
        parcel.writeString(this.f12954M);
        parcel.writeString(this.f12955Q);
        parcel.writeLong(this.f12956X);
        parcel.writeLong(this.f12957Y);
        parcel.writeString(this.f12958Z);
        parcel.writeString(this.f12959a0);
        parcel.writeString(this.f12960b0);
        parcel.writeString(this.f12961c0);
        parcel.writeString(this.f12962d0);
        parcel.writeString(this.f12963e0);
        parcel.writeString(this.f12964f0);
        Set set = this.f12965g0;
        if (set == null) {
            parcel.writeStringList(null);
        } else {
            parcel.writeStringList(new ArrayList(set));
        }
        parcel.writeString(this.h0);
        parcel.writeMap(this.f12966i0);
        parcel.writeMap(this.f12967j0);
        parcel.writeMap(this.f12968k0);
        parcel.writeString(this.f12969l0);
        parcel.writeString(this.f12970m0);
    }

    public C1702h(Parcel parcel) {
        String readString = parcel.readString();
        AbstractC0138j.l(readString, "jti");
        this.f12952H = readString;
        String readString2 = parcel.readString();
        AbstractC0138j.l(readString2, "iss");
        this.f12953L = readString2;
        String readString3 = parcel.readString();
        AbstractC0138j.l(readString3, "aud");
        this.f12954M = readString3;
        String readString4 = parcel.readString();
        AbstractC0138j.l(readString4, "nonce");
        this.f12955Q = readString4;
        this.f12956X = parcel.readLong();
        this.f12957Y = parcel.readLong();
        String readString5 = parcel.readString();
        AbstractC0138j.l(readString5, "sub");
        this.f12958Z = readString5;
        this.f12959a0 = parcel.readString();
        this.f12960b0 = parcel.readString();
        this.f12961c0 = parcel.readString();
        this.f12962d0 = parcel.readString();
        this.f12963e0 = parcel.readString();
        this.f12964f0 = parcel.readString();
        ArrayList<String> createStringArrayList = parcel.createStringArrayList();
        this.f12965g0 = createStringArrayList != null ? Collections.unmodifiableSet(new HashSet(createStringArrayList)) : null;
        this.h0 = parcel.readString();
        HashMap readHashMap = parcel.readHashMap(G5.h.class.getClassLoader());
        readHashMap = readHashMap == null ? null : readHashMap;
        this.f12966i0 = readHashMap != null ? Collections.unmodifiableMap(readHashMap) : null;
        HashMap readHashMap2 = parcel.readHashMap(G5.s.class.getClassLoader());
        readHashMap2 = readHashMap2 == null ? null : readHashMap2;
        this.f12967j0 = readHashMap2 != null ? Collections.unmodifiableMap(readHashMap2) : null;
        HashMap readHashMap3 = parcel.readHashMap(G5.s.class.getClassLoader());
        readHashMap3 = readHashMap3 == null ? null : readHashMap3;
        this.f12968k0 = readHashMap3 != null ? Collections.unmodifiableMap(readHashMap3) : null;
        this.f12969l0 = parcel.readString();
        this.f12970m0 = parcel.readString();
    }
}
