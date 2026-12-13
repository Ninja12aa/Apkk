package q2;

import J2.AbstractC0082i;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class F implements Parcelable {
    public static final Parcelable.Creator<F> CREATOR = new o3.s(11);

    /* renamed from: a, reason: collision with root package name */
    public final String f15455a;

    /* renamed from: b, reason: collision with root package name */
    public final String f15456b;

    /* renamed from: c, reason: collision with root package name */
    public final String f15457c;

    /* renamed from: d, reason: collision with root package name */
    public final String f15458d;

    /* renamed from: e, reason: collision with root package name */
    public final String f15459e;

    /* renamed from: f, reason: collision with root package name */
    public final Uri f15460f;

    /* renamed from: t, reason: collision with root package name */
    public final Uri f15461t;

    public F(String str, String str2, String str3, String str4, String str5, Uri uri, Uri uri2) {
        AbstractC0082i.j(str, "id");
        this.f15455a = str;
        this.f15456b = str2;
        this.f15457c = str3;
        this.f15458d = str4;
        this.f15459e = str5;
        this.f15460f = uri;
        this.f15461t = uri2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        Uri uri;
        Uri uri2;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof F)) {
            return false;
        }
        String str5 = this.f15455a;
        return ((str5 == null && ((F) obj).f15455a == null) || kotlin.jvm.internal.k.a(str5, ((F) obj).f15455a)) && (((str = this.f15456b) == null && ((F) obj).f15456b == null) || kotlin.jvm.internal.k.a(str, ((F) obj).f15456b)) && ((((str2 = this.f15457c) == null && ((F) obj).f15457c == null) || kotlin.jvm.internal.k.a(str2, ((F) obj).f15457c)) && ((((str3 = this.f15458d) == null && ((F) obj).f15458d == null) || kotlin.jvm.internal.k.a(str3, ((F) obj).f15458d)) && ((((str4 = this.f15459e) == null && ((F) obj).f15459e == null) || kotlin.jvm.internal.k.a(str4, ((F) obj).f15459e)) && ((((uri = this.f15460f) == null && ((F) obj).f15460f == null) || kotlin.jvm.internal.k.a(uri, ((F) obj).f15460f)) && (((uri2 = this.f15461t) == null && ((F) obj).f15461t == null) || kotlin.jvm.internal.k.a(uri2, ((F) obj).f15461t))))));
    }

    public final int hashCode() {
        String str = this.f15455a;
        int hashCode = 527 + (str != null ? str.hashCode() : 0);
        String str2 = this.f15456b;
        if (str2 != null) {
            hashCode = (hashCode * 31) + str2.hashCode();
        }
        String str3 = this.f15457c;
        if (str3 != null) {
            hashCode = (hashCode * 31) + str3.hashCode();
        }
        String str4 = this.f15458d;
        if (str4 != null) {
            hashCode = (hashCode * 31) + str4.hashCode();
        }
        String str5 = this.f15459e;
        if (str5 != null) {
            hashCode = (hashCode * 31) + str5.hashCode();
        }
        Uri uri = this.f15460f;
        if (uri != null) {
            hashCode = (hashCode * 31) + uri.hashCode();
        }
        Uri uri2 = this.f15461t;
        if (uri2 != null) {
            return uri2.hashCode() + (hashCode * 31);
        }
        return hashCode;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i9) {
        kotlin.jvm.internal.k.f(dest, "dest");
        dest.writeString(this.f15455a);
        dest.writeString(this.f15456b);
        dest.writeString(this.f15457c);
        dest.writeString(this.f15458d);
        dest.writeString(this.f15459e);
        Uri uri = this.f15460f;
        dest.writeString(uri != null ? uri.toString() : null);
        Uri uri2 = this.f15461t;
        dest.writeString(uri2 != null ? uri2.toString() : null);
    }

    public F(JSONObject jSONObject) {
        this.f15455a = jSONObject.optString("id", null);
        this.f15456b = jSONObject.optString("first_name", null);
        this.f15457c = jSONObject.optString("middle_name", null);
        this.f15458d = jSONObject.optString("last_name", null);
        this.f15459e = jSONObject.optString("name", null);
        String optString = jSONObject.optString("link_uri", null);
        this.f15460f = optString == null ? null : Uri.parse(optString);
        String optString2 = jSONObject.optString("picture_uri", null);
        this.f15461t = optString2 != null ? Uri.parse(optString2) : null;
    }

    public F(Parcel parcel) {
        this.f15455a = parcel.readString();
        this.f15456b = parcel.readString();
        this.f15457c = parcel.readString();
        this.f15458d = parcel.readString();
        this.f15459e = parcel.readString();
        String readString = parcel.readString();
        this.f15460f = readString == null ? null : Uri.parse(readString);
        String readString2 = parcel.readString();
        this.f15461t = readString2 != null ? Uri.parse(readString2) : null;
    }
}
