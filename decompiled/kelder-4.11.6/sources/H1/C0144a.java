package H1;

import N1.AbstractC0166g;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;
import x1.W;

/* renamed from: H1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0144a implements Parcelable {

    /* renamed from: S, reason: collision with root package name */
    public final Date f1895S;

    /* renamed from: T, reason: collision with root package name */
    public final Set f1896T;

    /* renamed from: U, reason: collision with root package name */
    public final Set f1897U;

    /* renamed from: V, reason: collision with root package name */
    public final Set f1898V;

    /* renamed from: W, reason: collision with root package name */
    public final String f1899W;

    /* renamed from: X, reason: collision with root package name */
    public final EnumC0154k f1900X;

    /* renamed from: Y, reason: collision with root package name */
    public final Date f1901Y;

    /* renamed from: Z, reason: collision with root package name */
    public final String f1902Z;

    /* renamed from: a0, reason: collision with root package name */
    public final String f1903a0;

    /* renamed from: b0, reason: collision with root package name */
    public final Date f1904b0;

    /* renamed from: c0, reason: collision with root package name */
    public final String f1905c0;

    /* renamed from: d0, reason: collision with root package name */
    public static final Date f1892d0 = new Date(Long.MAX_VALUE);

    /* renamed from: e0, reason: collision with root package name */
    public static final Date f1893e0 = new Date();

    /* renamed from: f0, reason: collision with root package name */
    public static final EnumC0154k f1894f0 = EnumC0154k.f1932T;
    public static final Parcelable.Creator<C0144a> CREATOR = new e3.H(16);

    public C0144a(String accessToken, String applicationId, String userId, Collection collection, Collection collection2, Collection collection3, EnumC0154k enumC0154k, Date date, Date date2, Date date3, String str) {
        kotlin.jvm.internal.l.f(accessToken, "accessToken");
        kotlin.jvm.internal.l.f(applicationId, "applicationId");
        kotlin.jvm.internal.l.f(userId, "userId");
        AbstractC0166g.l(accessToken, "accessToken");
        AbstractC0166g.l(applicationId, "applicationId");
        AbstractC0166g.l(userId, Constants.USER_ID);
        Date date4 = f1892d0;
        this.f1895S = date == null ? date4 : date;
        Set unmodifiableSet = Collections.unmodifiableSet(collection != null ? new HashSet(collection) : new HashSet());
        kotlin.jvm.internal.l.e(unmodifiableSet, "unmodifiableSet(if (perm…missions) else HashSet())");
        this.f1896T = unmodifiableSet;
        Set unmodifiableSet2 = Collections.unmodifiableSet(collection2 != null ? new HashSet(collection2) : new HashSet());
        kotlin.jvm.internal.l.e(unmodifiableSet2, "unmodifiableSet(\n       …missions) else HashSet())");
        this.f1897U = unmodifiableSet2;
        Set unmodifiableSet3 = Collections.unmodifiableSet(collection3 != null ? new HashSet(collection3) : new HashSet());
        kotlin.jvm.internal.l.e(unmodifiableSet3, "unmodifiableSet(\n       …missions) else HashSet())");
        this.f1898V = unmodifiableSet3;
        this.f1899W = accessToken;
        enumC0154k = enumC0154k == null ? f1894f0 : enumC0154k;
        if (str != null && str.equals("instagram")) {
            int ordinal = enumC0154k.ordinal();
            if (ordinal == 1) {
                enumC0154k = EnumC0154k.f1937Y;
            } else if (ordinal == 4) {
                enumC0154k = EnumC0154k.f1939a0;
            } else if (ordinal == 5) {
                enumC0154k = EnumC0154k.f1938Z;
            }
        }
        this.f1900X = enumC0154k;
        this.f1901Y = date2 == null ? f1893e0 : date2;
        this.f1902Z = applicationId;
        this.f1903a0 = userId;
        this.f1904b0 = (date3 == null || date3.getTime() == 0) ? date4 : date3;
        this.f1905c0 = str == null ? "facebook" : str;
    }

    public final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("version", 1);
        jSONObject.put("token", this.f1899W);
        jSONObject.put("expires_at", this.f1895S.getTime());
        jSONObject.put("permissions", new JSONArray((Collection) this.f1896T));
        jSONObject.put("declined_permissions", new JSONArray((Collection) this.f1897U));
        jSONObject.put("expired_permissions", new JSONArray((Collection) this.f1898V));
        jSONObject.put("last_refresh", this.f1901Y.getTime());
        jSONObject.put("source", this.f1900X.name());
        jSONObject.put("application_id", this.f1902Z);
        jSONObject.put("user_id", this.f1903a0);
        jSONObject.put("data_access_expiration_time", this.f1904b0.getTime());
        String str = this.f1905c0;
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
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0144a)) {
            return false;
        }
        C0144a c0144a = (C0144a) obj;
        if (kotlin.jvm.internal.l.a(this.f1895S, c0144a.f1895S) && kotlin.jvm.internal.l.a(this.f1896T, c0144a.f1896T) && kotlin.jvm.internal.l.a(this.f1897U, c0144a.f1897U) && kotlin.jvm.internal.l.a(this.f1898V, c0144a.f1898V) && kotlin.jvm.internal.l.a(this.f1899W, c0144a.f1899W) && this.f1900X == c0144a.f1900X && kotlin.jvm.internal.l.a(this.f1901Y, c0144a.f1901Y) && kotlin.jvm.internal.l.a(this.f1902Z, c0144a.f1902Z) && kotlin.jvm.internal.l.a(this.f1903a0, c0144a.f1903a0) && kotlin.jvm.internal.l.a(this.f1904b0, c0144a.f1904b0)) {
            String str = this.f1905c0;
            String str2 = c0144a.f1905c0;
            if (str == null ? str2 == null : kotlin.jvm.internal.l.a(str, str2)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (this.f1904b0.hashCode() + W.a(W.a((this.f1901Y.hashCode() + ((this.f1900X.hashCode() + W.a((this.f1898V.hashCode() + ((this.f1897U.hashCode() + ((this.f1896T.hashCode() + ((this.f1895S.hashCode() + 527) * 31)) * 31)) * 31)) * 31, this.f1899W, 31)) * 31)) * 31, this.f1902Z, 31), this.f1903a0, 31)) * 31;
        String str = this.f1905c0;
        return hashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{AccessToken token:ACCESS_TOKEN_REMOVED permissions:[");
        synchronized (w.f1988b) {
        }
        sb.append(TextUtils.join(", ", this.f1896T));
        sb.append("]}");
        String sb2 = sb.toString();
        kotlin.jvm.internal.l.e(sb2, "builder.toString()");
        return sb2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i5) {
        kotlin.jvm.internal.l.f(dest, "dest");
        dest.writeLong(this.f1895S.getTime());
        dest.writeStringList(new ArrayList(this.f1896T));
        dest.writeStringList(new ArrayList(this.f1897U));
        dest.writeStringList(new ArrayList(this.f1898V));
        dest.writeString(this.f1899W);
        dest.writeString(this.f1900X.name());
        dest.writeLong(this.f1901Y.getTime());
        dest.writeString(this.f1902Z);
        dest.writeString(this.f1903a0);
        dest.writeLong(this.f1904b0.getTime());
        dest.writeString(this.f1905c0);
    }

    public C0144a(Parcel parcel) {
        EnumC0154k enumC0154k;
        this.f1895S = new Date(parcel.readLong());
        ArrayList arrayList = new ArrayList();
        parcel.readStringList(arrayList);
        Set unmodifiableSet = Collections.unmodifiableSet(new HashSet(arrayList));
        kotlin.jvm.internal.l.e(unmodifiableSet, "unmodifiableSet(HashSet(permissionsList))");
        this.f1896T = unmodifiableSet;
        arrayList.clear();
        parcel.readStringList(arrayList);
        Set unmodifiableSet2 = Collections.unmodifiableSet(new HashSet(arrayList));
        kotlin.jvm.internal.l.e(unmodifiableSet2, "unmodifiableSet(HashSet(permissionsList))");
        this.f1897U = unmodifiableSet2;
        arrayList.clear();
        parcel.readStringList(arrayList);
        Set unmodifiableSet3 = Collections.unmodifiableSet(new HashSet(arrayList));
        kotlin.jvm.internal.l.e(unmodifiableSet3, "unmodifiableSet(HashSet(permissionsList))");
        this.f1898V = unmodifiableSet3;
        String readString = parcel.readString();
        AbstractC0166g.n(readString, "token");
        this.f1899W = readString;
        String readString2 = parcel.readString();
        if (readString2 != null) {
            enumC0154k = EnumC0154k.valueOf(readString2);
        } else {
            enumC0154k = f1894f0;
        }
        this.f1900X = enumC0154k;
        this.f1901Y = new Date(parcel.readLong());
        String readString3 = parcel.readString();
        AbstractC0166g.n(readString3, "applicationId");
        this.f1902Z = readString3;
        String readString4 = parcel.readString();
        AbstractC0166g.n(readString4, Constants.USER_ID);
        this.f1903a0 = readString4;
        this.f1904b0 = new Date(parcel.readLong());
        this.f1905c0 = parcel.readString();
    }
}
