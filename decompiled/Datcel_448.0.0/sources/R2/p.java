package R2;

import J2.N;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.HashMap;
import java.util.Map;
import q2.C1156a;
import q2.C1161f;

/* loaded from: classes.dex */
public final class p implements Parcelable {
    public static final Parcelable.Creator<p> CREATOR = new C0247a(8);

    /* renamed from: a, reason: collision with root package name */
    public final int f5789a;

    /* renamed from: b, reason: collision with root package name */
    public final C1156a f5790b;

    /* renamed from: c, reason: collision with root package name */
    public final C1161f f5791c;

    /* renamed from: d, reason: collision with root package name */
    public final String f5792d;

    /* renamed from: e, reason: collision with root package name */
    public final String f5793e;

    /* renamed from: f, reason: collision with root package name */
    public final o f5794f;

    /* renamed from: t, reason: collision with root package name */
    public Map f5795t;

    /* renamed from: u, reason: collision with root package name */
    public HashMap f5796u;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public p(o oVar, int i9, C1156a c1156a, String str, String str2) {
        this(oVar, i9, c1156a, null, str, str2);
        h.e.m(i9, "code");
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i9) {
        String str;
        kotlin.jvm.internal.k.f(dest, "dest");
        int i10 = this.f5789a;
        if (i10 == 1) {
            str = "SUCCESS";
        } else if (i10 == 2) {
            str = "CANCEL";
        } else {
            if (i10 != 3) {
                throw null;
            }
            str = "ERROR";
        }
        dest.writeString(str);
        dest.writeParcelable(this.f5790b, i9);
        dest.writeParcelable(this.f5791c, i9);
        dest.writeString(this.f5792d);
        dest.writeString(this.f5793e);
        dest.writeParcelable(this.f5794f, i9);
        N.O(dest, this.f5795t);
        N.O(dest, this.f5796u);
    }

    public p(o oVar, int i9, C1156a c1156a, C1161f c1161f, String str, String str2) {
        h.e.m(i9, "code");
        this.f5794f = oVar;
        this.f5790b = c1156a;
        this.f5791c = c1161f;
        this.f5792d = str;
        this.f5789a = i9;
        this.f5793e = str2;
    }

    public p(Parcel parcel) {
        int i9;
        String readString = parcel.readString();
        readString = readString == null ? "error" : readString;
        if (readString == null) {
            throw new NullPointerException("Name is null");
        }
        if (readString.equals("SUCCESS")) {
            i9 = 1;
        } else if (readString.equals("CANCEL")) {
            i9 = 2;
        } else {
            if (!readString.equals("ERROR")) {
                throw new IllegalArgumentException("No enum constant com.facebook.login.LoginClient.Result.Code.".concat(readString));
            }
            i9 = 3;
        }
        this.f5789a = i9;
        this.f5790b = (C1156a) parcel.readParcelable(C1156a.class.getClassLoader());
        this.f5791c = (C1161f) parcel.readParcelable(C1161f.class.getClassLoader());
        this.f5792d = parcel.readString();
        this.f5793e = parcel.readString();
        this.f5794f = (o) parcel.readParcelable(o.class.getClassLoader());
        this.f5795t = N.J(parcel);
        this.f5796u = N.J(parcel);
    }
}
