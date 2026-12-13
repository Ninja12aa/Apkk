package M3;

import J3.Y;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.z;
import v3.AbstractC1390a;

/* loaded from: classes.dex */
public final class f extends AbstractC1390a {
    public static final Parcelable.Creator<f> CREATOR = new Y(22);

    /* renamed from: a, reason: collision with root package name */
    public final int f4376a;

    /* renamed from: b, reason: collision with root package name */
    public final z f4377b;

    public f(int i9, z zVar) {
        this.f4376a = i9;
        this.f4377b = zVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.Q(parcel, 1, 4);
        parcel.writeInt(this.f4376a);
        p8.a.K(parcel, 2, this.f4377b, i9, false);
        p8.a.S(R8, parcel);
    }
}
