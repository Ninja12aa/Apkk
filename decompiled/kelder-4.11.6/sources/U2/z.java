package U2;

import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* loaded from: classes.dex */
public final class z extends G2.a {
    public static final Parcelable.Creator<z> CREATOR = new x(1);

    /* renamed from: S, reason: collision with root package name */
    public final Status f3194S;

    public z(Status status) {
        this.f3194S = status;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.g(parcel, 1, this.f3194S, i5);
        AbstractC0359z.m(parcel, l6);
    }
}
