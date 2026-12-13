package N1;

import a0.AbstractC0347b;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class Q extends AbstractC0347b {
    public static final Parcelable.Creator<Q> CREATOR = new G.f(1);

    /* renamed from: c, reason: collision with root package name */
    public Parcelable f4464c;

    public Q(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f4464c = parcel.readParcelable(classLoader == null ? I.class.getClassLoader() : classLoader);
    }

    @Override // a0.AbstractC0347b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        super.writeToParcel(parcel, i9);
        parcel.writeParcelable(this.f4464c, 0);
    }
}
