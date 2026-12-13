package U3;

import a0.AbstractC0347b;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class b extends AbstractC0347b {
    public static final Parcelable.Creator<b> CREATOR = new G.f(3);

    /* renamed from: c, reason: collision with root package name */
    public boolean f6760c;

    public b(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        if (classLoader == null) {
            b.class.getClassLoader();
        }
        this.f6760c = parcel.readInt() == 1;
    }

    @Override // a0.AbstractC0347b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        super.writeToParcel(parcel, i9);
        parcel.writeInt(this.f6760c ? 1 : 0);
    }
}
