package q2;

import J2.AbstractC0082i;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;
import org.apache.tika.metadata.ClimateForcast;
import org.json.JSONArray;
import org.json.JSONObject;
import u7.AbstractC1330t;

/* renamed from: q2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1156a implements Parcelable {

    /* renamed from: a, reason: collision with root package name */
    public final Date f15479a;

    /* renamed from: b, reason: collision with root package name */
    public final Set f15480b;

    /* renamed from: c, reason: collision with root package name */
    public final Set f15481c;

    /* renamed from: d, reason: collision with root package name */
    public final Set f15482d;

    /* renamed from: e, reason: collision with root package name */
    public final String f15483e;

    /* renamed from: f, reason: collision with root package name */
    public final EnumC1160e f15484f;

    /* renamed from: t, reason: collision with root package name */
    public final Date f15485t;

    /* renamed from: u, reason: collision with root package name */
    public final String f15486u;

    /* renamed from: v, reason: collision with root package name */
    public final String f15487v;

    /* renamed from: w, reason: collision with root package name */
    public final Date f15488w;

    /* renamed from: x, reason: collision with root package name */
    public final String f15489x;

    /* renamed from: y, reason: collision with root package name */
    public static final Date f15477y = new Date(Long.MAX_VALUE);

    /* renamed from: z, reason: collision with root package name */
    public static final Date f15478z = new Date();

    /* renamed from: A, reason: collision with root package name */
    public static final EnumC1160e f15476A = EnumC1160e.FACEBOOK_APPLICATION_WEB;
    public static final Parcelable.Creator<C1156a> CREATOR = new o3.s(5);

    public C1156a(String accessToken, String applicationId, String userId, Collection collection, Collection collection2, Collection collection3, EnumC1160e enumC1160e, Date date, Date date2, Date date3, String str) {
        kotlin.jvm.internal.k.f(accessToken, "accessToken");
        kotlin.jvm.internal.k.f(applicationId, "applicationId");
        kotlin.jvm.internal.k.f(userId, "userId");
        AbstractC0082i.h(accessToken, "accessToken");
        AbstractC0082i.h(applicationId, "applicationId");
        AbstractC0082i.h(userId, "userId");
        Date date4 = f15477y;
        this.f15479a = date == null ? date4 : date;
        Set unmodifiableSet = Collections.unmodifiableSet(collection != null ? new HashSet(collection) : new HashSet());
        kotlin.jvm.internal.k.e(unmodifiableSet, "unmodifiableSet(if (perm…missions) else HashSet())");
        this.f15480b = unmodifiableSet;
        Set unmodifiableSet2 = Collections.unmodifiableSet(collection2 != null ? new HashSet(collection2) : new HashSet());
        kotlin.jvm.internal.k.e(unmodifiableSet2, "unmodifiableSet(\n       …missions) else HashSet())");
        this.f15481c = unmodifiableSet2;
        Set unmodifiableSet3 = Collections.unmodifiableSet(collection3 != null ? new HashSet(collection3) : new HashSet());
        kotlin.jvm.internal.k.e(unmodifiableSet3, "unmodifiableSet(\n       …missions) else HashSet())");
        this.f15482d = unmodifiableSet3;
        this.f15483e = accessToken;
        enumC1160e = enumC1160e == null ? f15476A : enumC1160e;
        if (str != null && str.equals("instagram")) {
            int ordinal = enumC1160e.ordinal();
            if (ordinal == 1) {
                enumC1160e = EnumC1160e.INSTAGRAM_APPLICATION_WEB;
            } else if (ordinal == 4) {
                enumC1160e = EnumC1160e.INSTAGRAM_WEB_VIEW;
            } else if (ordinal == 5) {
                enumC1160e = EnumC1160e.INSTAGRAM_CUSTOM_CHROME_TAB;
            }
        }
        this.f15484f = enumC1160e;
        this.f15485t = date2 == null ? f15478z : date2;
        this.f15486u = applicationId;
        this.f15487v = userId;
        this.f15488w = (date3 == null || date3.getTime() == 0) ? date4 : date3;
        this.f15489x = str == null ? "facebook" : str;
    }

    public final boolean a() {
        return new Date().after(this.f15479a);
    }

    public final JSONObject b() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("version", 1);
        jSONObject.put("token", this.f15483e);
        jSONObject.put("expires_at", this.f15479a.getTime());
        jSONObject.put("permissions", new JSONArray((Collection) this.f15480b));
        jSONObject.put("declined_permissions", new JSONArray((Collection) this.f15481c));
        jSONObject.put("expired_permissions", new JSONArray((Collection) this.f15482d));
        jSONObject.put("last_refresh", this.f15485t.getTime());
        jSONObject.put(ClimateForcast.SOURCE, this.f15484f.name());
        jSONObject.put("application_id", this.f15486u);
        jSONObject.put("user_id", this.f15487v);
        jSONObject.put("data_access_expiration_time", this.f15488w.getTime());
        String str = this.f15489x;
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
        if (!(obj instanceof C1156a)) {
            return false;
        }
        C1156a c1156a = (C1156a) obj;
        if (kotlin.jvm.internal.k.a(this.f15479a, c1156a.f15479a) && kotlin.jvm.internal.k.a(this.f15480b, c1156a.f15480b) && kotlin.jvm.internal.k.a(this.f15481c, c1156a.f15481c) && kotlin.jvm.internal.k.a(this.f15482d, c1156a.f15482d) && kotlin.jvm.internal.k.a(this.f15483e, c1156a.f15483e) && this.f15484f == c1156a.f15484f && kotlin.jvm.internal.k.a(this.f15485t, c1156a.f15485t) && kotlin.jvm.internal.k.a(this.f15486u, c1156a.f15486u) && kotlin.jvm.internal.k.a(this.f15487v, c1156a.f15487v) && kotlin.jvm.internal.k.a(this.f15488w, c1156a.f15488w)) {
            String str = this.f15489x;
            String str2 = c1156a.f15489x;
            if (str == null ? str2 == null : kotlin.jvm.internal.k.a(str, str2)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (this.f15488w.hashCode() + AbstractC1330t.a(AbstractC1330t.a((this.f15485t.hashCode() + ((this.f15484f.hashCode() + AbstractC1330t.a((this.f15482d.hashCode() + ((this.f15481c.hashCode() + ((this.f15480b.hashCode() + ((this.f15479a.hashCode() + 527) * 31)) * 31)) * 31)) * 31, 31, this.f15483e)) * 31)) * 31, 31, this.f15486u), 31, this.f15487v)) * 31;
        String str = this.f15489x;
        return hashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{AccessToken token:ACCESS_TOKEN_REMOVED permissions:[");
        synchronized (s.f15566b) {
        }
        sb.append(TextUtils.join(", ", this.f15480b));
        sb.append("]}");
        String sb2 = sb.toString();
        kotlin.jvm.internal.k.e(sb2, "builder.toString()");
        return sb2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i9) {
        kotlin.jvm.internal.k.f(dest, "dest");
        dest.writeLong(this.f15479a.getTime());
        dest.writeStringList(new ArrayList(this.f15480b));
        dest.writeStringList(new ArrayList(this.f15481c));
        dest.writeStringList(new ArrayList(this.f15482d));
        dest.writeString(this.f15483e);
        dest.writeString(this.f15484f.name());
        dest.writeLong(this.f15485t.getTime());
        dest.writeString(this.f15486u);
        dest.writeString(this.f15487v);
        dest.writeLong(this.f15488w.getTime());
        dest.writeString(this.f15489x);
    }

    public C1156a(Parcel parcel) {
        EnumC1160e enumC1160e;
        this.f15479a = new Date(parcel.readLong());
        ArrayList arrayList = new ArrayList();
        parcel.readStringList(arrayList);
        Set unmodifiableSet = Collections.unmodifiableSet(new HashSet(arrayList));
        kotlin.jvm.internal.k.e(unmodifiableSet, "unmodifiableSet(HashSet(permissionsList))");
        this.f15480b = unmodifiableSet;
        arrayList.clear();
        parcel.readStringList(arrayList);
        Set unmodifiableSet2 = Collections.unmodifiableSet(new HashSet(arrayList));
        kotlin.jvm.internal.k.e(unmodifiableSet2, "unmodifiableSet(HashSet(permissionsList))");
        this.f15481c = unmodifiableSet2;
        arrayList.clear();
        parcel.readStringList(arrayList);
        Set unmodifiableSet3 = Collections.unmodifiableSet(new HashSet(arrayList));
        kotlin.jvm.internal.k.e(unmodifiableSet3, "unmodifiableSet(HashSet(permissionsList))");
        this.f15482d = unmodifiableSet3;
        String readString = parcel.readString();
        AbstractC0082i.j(readString, "token");
        this.f15483e = readString;
        String readString2 = parcel.readString();
        if (readString2 != null) {
            enumC1160e = EnumC1160e.valueOf(readString2);
        } else {
            enumC1160e = f15476A;
        }
        this.f15484f = enumC1160e;
        this.f15485t = new Date(parcel.readLong());
        String readString3 = parcel.readString();
        AbstractC0082i.j(readString3, "applicationId");
        this.f15486u = readString3;
        String readString4 = parcel.readString();
        AbstractC0082i.j(readString4, "userId");
        this.f15487v = readString4;
        this.f15488w = new Date(parcel.readLong());
        this.f15489x = parcel.readString();
    }
}
