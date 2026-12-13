package q;

import a0.AbstractC0347b;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class Z0 extends AbstractC0347b {
    public static final Parcelable.Creator<Z0> CREATOR = new G.f(8);

    /* renamed from: c, reason: collision with root package name */
    public int f15237c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f15238d;

    public Z0(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f15237c = parcel.readInt();
        this.f15238d = parcel.readInt() != 0;
    }

    @Override // a0.AbstractC0347b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        super.writeToParcel(parcel, i9);
        parcel.writeInt(this.f15237c);
        parcel.writeInt(this.f15238d ? 1 : 0);
    }
}
