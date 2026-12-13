package z3;

import android.os.Parcel;
import android.os.Parcelable;
import o3.s;
import v3.AbstractC1390a;

/* loaded from: classes.dex */
public final class g extends AbstractC1390a {
    public static final Parcelable.Creator<g> CREATOR = new s(26);

    /* renamed from: a, reason: collision with root package name */
    public final int f18039a;

    /* renamed from: b, reason: collision with root package name */
    public final String f18040b;

    /* renamed from: c, reason: collision with root package name */
    public final C1554a f18041c;

    public g(C1554a c1554a, String str) {
        this.f18039a = 1;
        this.f18040b = str;
        this.f18041c = c1554a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.Q(parcel, 1, 4);
        parcel.writeInt(this.f18039a);
        p8.a.L(parcel, 2, this.f18040b, false);
        p8.a.K(parcel, 3, this.f18041c, i9, false);
        p8.a.S(R8, parcel);
    }

    public g(C1554a c1554a, String str, int i9) {
        this.f18039a = i9;
        this.f18040b = str;
        this.f18041c = c1554a;
    }
}
