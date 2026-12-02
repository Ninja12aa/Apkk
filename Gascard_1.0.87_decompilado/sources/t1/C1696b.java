package t1;

import M1.AbstractC0138j;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;
import n2.C1483f;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: t1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1696b implements Parcelable {

    /* renamed from: H, reason: collision with root package name */
    public final Date f12922H;

    /* renamed from: L, reason: collision with root package name */
    public final Set f12923L;

    /* renamed from: M, reason: collision with root package name */
    public final Set f12924M;

    /* renamed from: Q, reason: collision with root package name */
    public final Set f12925Q;

    /* renamed from: X, reason: collision with root package name */
    public final String f12926X;

    /* renamed from: Y, reason: collision with root package name */
    public final EnumC1700f f12927Y;

    /* renamed from: Z, reason: collision with root package name */
    public final Date f12928Z;

    /* renamed from: a0, reason: collision with root package name */
    public final String f12929a0;

    /* renamed from: b0, reason: collision with root package name */
    public final String f12930b0;

    /* renamed from: c0, reason: collision with root package name */
    public final Date f12931c0;

    /* renamed from: d0, reason: collision with root package name */
    public final String f12932d0;

    /* renamed from: e0, reason: collision with root package name */
    public static final Date f12919e0 = new Date(Long.MAX_VALUE);

    /* renamed from: f0, reason: collision with root package name */
    public static final Date f12920f0 = new Date();

    /* renamed from: g0, reason: collision with root package name */
    public static final EnumC1700f f12921g0 = EnumC1700f.FACEBOOK_APPLICATION_WEB;
    public static final Parcelable.Creator<C1696b> CREATOR = new C1483f(6);

    public C1696b(String str, String str2, String str3, Collection collection, Collection collection2, Collection collection3, EnumC1700f enumC1700f, Date date, Date date2, Date date3, String str4) {
        G5.i.f("accessToken", str);
        G5.i.f("applicationId", str2);
        G5.i.f("userId", str3);
        AbstractC0138j.j(str, "accessToken");
        AbstractC0138j.j(str2, "applicationId");
        AbstractC0138j.j(str3, "userId");
        Date date4 = f12919e0;
        this.f12922H = date == null ? date4 : date;
        Set unmodifiableSet = Collections.unmodifiableSet(collection != null ? new HashSet(collection) : new HashSet());
        G5.i.e("unmodifiableSet(if (perm…missions) else HashSet())", unmodifiableSet);
        this.f12923L = unmodifiableSet;
        Set unmodifiableSet2 = Collections.unmodifiableSet(collection2 != null ? new HashSet(collection2) : new HashSet());
        G5.i.e("unmodifiableSet(\n       …missions) else HashSet())", unmodifiableSet2);
        this.f12924M = unmodifiableSet2;
        Set unmodifiableSet3 = Collections.unmodifiableSet(collection3 != null ? new HashSet(collection3) : new HashSet());
        G5.i.e("unmodifiableSet(\n       …missions) else HashSet())", unmodifiableSet3);
        this.f12925Q = unmodifiableSet3;
        this.f12926X = str;
        enumC1700f = enumC1700f == null ? f12921g0 : enumC1700f;
        if (str4 != null && str4.equals("instagram")) {
            int i6 = AbstractC1695a.f12918a[enumC1700f.ordinal()];
            if (i6 == 1) {
                enumC1700f = EnumC1700f.INSTAGRAM_APPLICATION_WEB;
            } else if (i6 == 2) {
                enumC1700f = EnumC1700f.INSTAGRAM_CUSTOM_CHROME_TAB;
            } else if (i6 == 3) {
                enumC1700f = EnumC1700f.INSTAGRAM_WEB_VIEW;
            }
        }
        this.f12927Y = enumC1700f;
        this.f12928Z = date2 == null ? f12920f0 : date2;
        this.f12929a0 = str2;
        this.f12930b0 = str3;
        this.f12931c0 = (date3 == null || date3.getTime() == 0) ? date4 : date3;
        this.f12932d0 = str4 == null ? "facebook" : str4;
    }

    public final boolean a() {
        return new Date().after(this.f12922H);
    }

    public final JSONObject b() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("version", 1);
        jSONObject.put("token", this.f12926X);
        jSONObject.put("expires_at", this.f12922H.getTime());
        jSONObject.put("permissions", new JSONArray((Collection) this.f12923L));
        jSONObject.put("declined_permissions", new JSONArray((Collection) this.f12924M));
        jSONObject.put("expired_permissions", new JSONArray((Collection) this.f12925Q));
        jSONObject.put("last_refresh", this.f12928Z.getTime());
        jSONObject.put("source", this.f12927Y.name());
        jSONObject.put("application_id", this.f12929a0);
        jSONObject.put("user_id", this.f12930b0);
        jSONObject.put("data_access_expiration_time", this.f12931c0.getTime());
        String str = this.f12932d0;
        if (str != null) {
            jSONObject.put("graph_domain", str);
        }
        return jSONObject;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        boolean a6;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1696b)) {
            return false;
        }
        C1696b c1696b = (C1696b) obj;
        String str = c1696b.f12932d0;
        if (G5.i.a(this.f12922H, c1696b.f12922H) && G5.i.a(this.f12923L, c1696b.f12923L) && G5.i.a(this.f12924M, c1696b.f12924M) && G5.i.a(this.f12925Q, c1696b.f12925Q) && G5.i.a(this.f12926X, c1696b.f12926X) && this.f12927Y == c1696b.f12927Y && G5.i.a(this.f12928Z, c1696b.f12928Z) && G5.i.a(this.f12929a0, c1696b.f12929a0) && G5.i.a(this.f12930b0, c1696b.f12930b0) && G5.i.a(this.f12931c0, c1696b.f12931c0)) {
            String str2 = this.f12932d0;
            if (str2 == null) {
                if (str == null) {
                    a6 = true;
                } else {
                    a6 = false;
                }
            } else {
                a6 = G5.i.a(str2, str);
            }
            if (a6) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int hashCode = (this.f12931c0.hashCode() + ((this.f12930b0.hashCode() + ((this.f12929a0.hashCode() + ((this.f12928Z.hashCode() + ((this.f12927Y.hashCode() + ((this.f12926X.hashCode() + ((this.f12925Q.hashCode() + ((this.f12924M.hashCode() + ((this.f12923L.hashCode() + ((this.f12922H.hashCode() + 527) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        String str = this.f12932d0;
        if (str != null) {
            i6 = str.hashCode();
        } else {
            i6 = 0;
        }
        return hashCode + i6;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{AccessToken token:ACCESS_TOKEN_REMOVED permissions:[");
        s.h(F.INCLUDE_ACCESS_TOKENS);
        sb.append(TextUtils.join(", ", this.f12923L));
        sb.append("]}");
        String sb2 = sb.toString();
        G5.i.e("builder.toString()", sb2);
        return sb2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        G5.i.f("dest", parcel);
        parcel.writeLong(this.f12922H.getTime());
        parcel.writeStringList(new ArrayList(this.f12923L));
        parcel.writeStringList(new ArrayList(this.f12924M));
        parcel.writeStringList(new ArrayList(this.f12925Q));
        parcel.writeString(this.f12926X);
        parcel.writeString(this.f12927Y.name());
        parcel.writeLong(this.f12928Z.getTime());
        parcel.writeString(this.f12929a0);
        parcel.writeString(this.f12930b0);
        parcel.writeLong(this.f12931c0.getTime());
        parcel.writeString(this.f12932d0);
    }

    public C1696b(Parcel parcel) {
        EnumC1700f enumC1700f;
        this.f12922H = new Date(parcel.readLong());
        ArrayList arrayList = new ArrayList();
        parcel.readStringList(arrayList);
        Set unmodifiableSet = Collections.unmodifiableSet(new HashSet(arrayList));
        G5.i.e("unmodifiableSet(HashSet(permissionsList))", unmodifiableSet);
        this.f12923L = unmodifiableSet;
        arrayList.clear();
        parcel.readStringList(arrayList);
        Set unmodifiableSet2 = Collections.unmodifiableSet(new HashSet(arrayList));
        G5.i.e("unmodifiableSet(HashSet(permissionsList))", unmodifiableSet2);
        this.f12924M = unmodifiableSet2;
        arrayList.clear();
        parcel.readStringList(arrayList);
        Set unmodifiableSet3 = Collections.unmodifiableSet(new HashSet(arrayList));
        G5.i.e("unmodifiableSet(HashSet(permissionsList))", unmodifiableSet3);
        this.f12925Q = unmodifiableSet3;
        String readString = parcel.readString();
        AbstractC0138j.l(readString, "token");
        this.f12926X = readString;
        String readString2 = parcel.readString();
        if (readString2 != null) {
            enumC1700f = EnumC1700f.valueOf(readString2);
        } else {
            enumC1700f = f12921g0;
        }
        this.f12927Y = enumC1700f;
        this.f12928Z = new Date(parcel.readLong());
        String readString3 = parcel.readString();
        AbstractC0138j.l(readString3, "applicationId");
        this.f12929a0 = readString3;
        String readString4 = parcel.readString();
        AbstractC0138j.l(readString4, "userId");
        this.f12930b0 = readString4;
        this.f12931c0 = new Date(parcel.readLong());
        this.f12932d0 = parcel.readString();
    }
}
