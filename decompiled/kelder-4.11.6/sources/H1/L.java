package H1;

import N1.AbstractC0166g;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import io.flutter.plugins.firebase.analytics.Constants;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class L implements Parcelable {
    public static final Parcelable.Creator<L> CREATOR = new e3.H(22);

    /* renamed from: S, reason: collision with root package name */
    public final String f1866S;

    /* renamed from: T, reason: collision with root package name */
    public final String f1867T;

    /* renamed from: U, reason: collision with root package name */
    public final String f1868U;

    /* renamed from: V, reason: collision with root package name */
    public final String f1869V;

    /* renamed from: W, reason: collision with root package name */
    public final String f1870W;

    /* renamed from: X, reason: collision with root package name */
    public final Uri f1871X;

    /* renamed from: Y, reason: collision with root package name */
    public final Uri f1872Y;

    public L(String str, String str2, String str3, String str4, String str5, Uri uri, Uri uri2) {
        AbstractC0166g.n(str, ViewHierarchyConstants.ID_KEY);
        this.f1866S = str;
        this.f1867T = str2;
        this.f1868U = str3;
        this.f1869V = str4;
        this.f1870W = str5;
        this.f1871X = uri;
        this.f1872Y = uri2;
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
        if (!(obj instanceof L)) {
            return false;
        }
        String str5 = this.f1866S;
        return ((str5 == null && ((L) obj).f1866S == null) || kotlin.jvm.internal.l.a(str5, ((L) obj).f1866S)) && (((str = this.f1867T) == null && ((L) obj).f1867T == null) || kotlin.jvm.internal.l.a(str, ((L) obj).f1867T)) && ((((str2 = this.f1868U) == null && ((L) obj).f1868U == null) || kotlin.jvm.internal.l.a(str2, ((L) obj).f1868U)) && ((((str3 = this.f1869V) == null && ((L) obj).f1869V == null) || kotlin.jvm.internal.l.a(str3, ((L) obj).f1869V)) && ((((str4 = this.f1870W) == null && ((L) obj).f1870W == null) || kotlin.jvm.internal.l.a(str4, ((L) obj).f1870W)) && ((((uri = this.f1871X) == null && ((L) obj).f1871X == null) || kotlin.jvm.internal.l.a(uri, ((L) obj).f1871X)) && (((uri2 = this.f1872Y) == null && ((L) obj).f1872Y == null) || kotlin.jvm.internal.l.a(uri2, ((L) obj).f1872Y))))));
    }

    public final int hashCode() {
        String str = this.f1866S;
        int hashCode = 527 + (str != null ? str.hashCode() : 0);
        String str2 = this.f1867T;
        if (str2 != null) {
            hashCode = (hashCode * 31) + str2.hashCode();
        }
        String str3 = this.f1868U;
        if (str3 != null) {
            hashCode = (hashCode * 31) + str3.hashCode();
        }
        String str4 = this.f1869V;
        if (str4 != null) {
            hashCode = (hashCode * 31) + str4.hashCode();
        }
        String str5 = this.f1870W;
        if (str5 != null) {
            hashCode = (hashCode * 31) + str5.hashCode();
        }
        Uri uri = this.f1871X;
        if (uri != null) {
            hashCode = (hashCode * 31) + uri.hashCode();
        }
        Uri uri2 = this.f1872Y;
        if (uri2 != null) {
            return uri2.hashCode() + (hashCode * 31);
        }
        return hashCode;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i5) {
        kotlin.jvm.internal.l.f(dest, "dest");
        dest.writeString(this.f1866S);
        dest.writeString(this.f1867T);
        dest.writeString(this.f1868U);
        dest.writeString(this.f1869V);
        dest.writeString(this.f1870W);
        Uri uri = this.f1871X;
        dest.writeString(uri != null ? uri.toString() : null);
        Uri uri2 = this.f1872Y;
        dest.writeString(uri2 != null ? uri2.toString() : null);
    }

    public L(JSONObject jSONObject) {
        this.f1866S = jSONObject.optString(ViewHierarchyConstants.ID_KEY, null);
        this.f1867T = jSONObject.optString("first_name", null);
        this.f1868U = jSONObject.optString("middle_name", null);
        this.f1869V = jSONObject.optString("last_name", null);
        this.f1870W = jSONObject.optString(Constants.NAME, null);
        String optString = jSONObject.optString("link_uri", null);
        this.f1871X = optString == null ? null : Uri.parse(optString);
        String optString2 = jSONObject.optString("picture_uri", null);
        this.f1872Y = optString2 != null ? Uri.parse(optString2) : null;
    }

    public L(Parcel parcel) {
        this.f1866S = parcel.readString();
        this.f1867T = parcel.readString();
        this.f1868U = parcel.readString();
        this.f1869V = parcel.readString();
        this.f1870W = parcel.readString();
        String readString = parcel.readString();
        this.f1871X = readString == null ? null : Uri.parse(readString);
        String readString2 = parcel.readString();
        this.f1872Y = readString2 != null ? Uri.parse(readString2) : null;
    }
}
