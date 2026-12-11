package n;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class z0 extends A0.c {
    public static final Parcelable.Creator<z0> CREATOR = new A0.b(3);

    /* renamed from: U, reason: collision with root package name */
    public int f11235U;

    /* renamed from: V, reason: collision with root package name */
    public boolean f11236V;

    public z0(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f11235U = parcel.readInt();
        this.f11236V = parcel.readInt() != 0;
    }

    @Override // A0.c, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        super.writeToParcel(parcel, i5);
        parcel.writeInt(this.f11235U);
        parcel.writeInt(this.f11236V ? 1 : 0);
    }
}
