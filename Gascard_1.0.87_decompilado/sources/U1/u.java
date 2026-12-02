package U1;

import M1.T;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.HashMap;
import java.util.Map;
import t1.C1696b;
import t1.C1701g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class u implements Parcelable {
    public static final Parcelable.Creator<u> CREATOR = new C0612b(8);

    /* renamed from: H, reason: collision with root package name */
    public final t f4390H;

    /* renamed from: L, reason: collision with root package name */
    public final C1696b f4391L;

    /* renamed from: M, reason: collision with root package name */
    public final C1701g f4392M;

    /* renamed from: Q, reason: collision with root package name */
    public final String f4393Q;

    /* renamed from: X, reason: collision with root package name */
    public final String f4394X;

    /* renamed from: Y, reason: collision with root package name */
    public final s f4395Y;

    /* renamed from: Z, reason: collision with root package name */
    public Map f4396Z;

    /* renamed from: a0, reason: collision with root package name */
    public HashMap f4397a0;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public u(s sVar, t tVar, C1696b c1696b, String str, String str2) {
        this(sVar, tVar, c1696b, null, str, str2);
        G5.i.f("code", tVar);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        G5.i.f("dest", parcel);
        parcel.writeString(this.f4390H.name());
        parcel.writeParcelable(this.f4391L, i6);
        parcel.writeParcelable(this.f4392M, i6);
        parcel.writeString(this.f4393Q);
        parcel.writeString(this.f4394X);
        parcel.writeParcelable(this.f4395Y, i6);
        T.K(parcel, this.f4396Z);
        T.K(parcel, this.f4397a0);
    }

    public u(s sVar, t tVar, C1696b c1696b, C1701g c1701g, String str, String str2) {
        G5.i.f("code", tVar);
        this.f4395Y = sVar;
        this.f4391L = c1696b;
        this.f4392M = c1701g;
        this.f4393Q = str;
        this.f4390H = tVar;
        this.f4394X = str2;
    }

    public u(Parcel parcel) {
        String readString = parcel.readString();
        this.f4390H = t.valueOf(readString == null ? "error" : readString);
        this.f4391L = (C1696b) parcel.readParcelable(C1696b.class.getClassLoader());
        this.f4392M = (C1701g) parcel.readParcelable(C1701g.class.getClassLoader());
        this.f4393Q = parcel.readString();
        this.f4394X = parcel.readString();
        this.f4395Y = (s) parcel.readParcelable(s.class.getClassLoader());
        this.f4396Z = T.G(parcel);
        this.f4397a0 = T.G(parcel);
    }
}
