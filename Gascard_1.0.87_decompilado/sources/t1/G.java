package t1;

import M1.AbstractC0138j;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import io.sentry.protocol.User;
import n2.C1483f;
import org.json.JSONObject;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class G implements Parcelable {
    public static final Parcelable.Creator<G> CREATOR = new C1483f(12);

    /* renamed from: H, reason: collision with root package name */
    public final String f12897H;

    /* renamed from: L, reason: collision with root package name */
    public final String f12898L;

    /* renamed from: M, reason: collision with root package name */
    public final String f12899M;

    /* renamed from: Q, reason: collision with root package name */
    public final String f12900Q;

    /* renamed from: X, reason: collision with root package name */
    public final String f12901X;

    /* renamed from: Y, reason: collision with root package name */
    public final Uri f12902Y;

    /* renamed from: Z, reason: collision with root package name */
    public final Uri f12903Z;

    public G(String str, String str2, String str3, String str4, String str5, Uri uri, Uri uri2) {
        AbstractC0138j.l(str, User.JsonKeys.ID);
        this.f12897H = str;
        this.f12898L = str2;
        this.f12899M = str3;
        this.f12900Q = str4;
        this.f12901X = str5;
        this.f12902Y = uri;
        this.f12903Z = uri2;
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
        if (!(obj instanceof G)) {
            return false;
        }
        String str5 = this.f12897H;
        if (((str5 == null && ((G) obj).f12897H == null) || G5.i.a(str5, ((G) obj).f12897H)) && ((((str = this.f12898L) == null && ((G) obj).f12898L == null) || G5.i.a(str, ((G) obj).f12898L)) && ((((str2 = this.f12899M) == null && ((G) obj).f12899M == null) || G5.i.a(str2, ((G) obj).f12899M)) && ((((str3 = this.f12900Q) == null && ((G) obj).f12900Q == null) || G5.i.a(str3, ((G) obj).f12900Q)) && ((((str4 = this.f12901X) == null && ((G) obj).f12901X == null) || G5.i.a(str4, ((G) obj).f12901X)) && ((((uri = this.f12902Y) == null && ((G) obj).f12902Y == null) || G5.i.a(uri, ((G) obj).f12902Y)) && (((uri2 = this.f12903Z) == null && ((G) obj).f12903Z == null) || G5.i.a(uri2, ((G) obj).f12903Z)))))))) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        String str = this.f12897H;
        if (str != null) {
            i6 = str.hashCode();
        } else {
            i6 = 0;
        }
        int i7 = 527 + i6;
        String str2 = this.f12898L;
        if (str2 != null) {
            i7 = (i7 * 31) + str2.hashCode();
        }
        String str3 = this.f12899M;
        if (str3 != null) {
            i7 = (i7 * 31) + str3.hashCode();
        }
        String str4 = this.f12900Q;
        if (str4 != null) {
            i7 = (i7 * 31) + str4.hashCode();
        }
        String str5 = this.f12901X;
        if (str5 != null) {
            i7 = (i7 * 31) + str5.hashCode();
        }
        Uri uri = this.f12902Y;
        if (uri != null) {
            i7 = (i7 * 31) + uri.hashCode();
        }
        Uri uri2 = this.f12903Z;
        if (uri2 != null) {
            return uri2.hashCode() + (i7 * 31);
        }
        return i7;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        String str;
        G5.i.f("dest", parcel);
        parcel.writeString(this.f12897H);
        parcel.writeString(this.f12898L);
        parcel.writeString(this.f12899M);
        parcel.writeString(this.f12900Q);
        parcel.writeString(this.f12901X);
        String str2 = null;
        Uri uri = this.f12902Y;
        if (uri != null) {
            str = uri.toString();
        } else {
            str = null;
        }
        parcel.writeString(str);
        Uri uri2 = this.f12903Z;
        if (uri2 != null) {
            str2 = uri2.toString();
        }
        parcel.writeString(str2);
    }

    public G(JSONObject jSONObject) {
        this.f12897H = jSONObject.optString(User.JsonKeys.ID, null);
        this.f12898L = jSONObject.optString("first_name", null);
        this.f12899M = jSONObject.optString("middle_name", null);
        this.f12900Q = jSONObject.optString("last_name", null);
        this.f12901X = jSONObject.optString("name", null);
        String optString = jSONObject.optString("link_uri", null);
        this.f12902Y = optString == null ? null : Uri.parse(optString);
        String optString2 = jSONObject.optString("picture_uri", null);
        this.f12903Z = optString2 != null ? Uri.parse(optString2) : null;
    }

    public G(Parcel parcel) {
        this.f12897H = parcel.readString();
        this.f12898L = parcel.readString();
        this.f12899M = parcel.readString();
        this.f12900Q = parcel.readString();
        this.f12901X = parcel.readString();
        String readString = parcel.readString();
        this.f12902Y = readString == null ? null : Uri.parse(readString);
        String readString2 = parcel.readString();
        this.f12903Z = readString2 != null ? Uri.parse(readString2) : null;
    }
}
