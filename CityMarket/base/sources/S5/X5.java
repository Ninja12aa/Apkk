package S5;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class X5 extends p291s5.a {
    public static final Parcelable.Creator<X5> CREATOR = new Y5();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f7149a;

    public X5(List list) {
        this.f7149a = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.n(parcel, 1, this.f7149a);
        p291s5.c.q(iP, parcel);
    }
}
