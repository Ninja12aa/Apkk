package L0;

import android.os.Parcel;
import android.os.Parcelable;
import r0.AbstractC1632b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class B extends AbstractC1632b {
    public static final Parcelable.Creator<B> CREATOR = new A(0);

    /* renamed from: M, reason: collision with root package name */
    public Parcelable f1745M;

    public B(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f1745M = parcel.readParcelable(classLoader == null ? s.class.getClassLoader() : classLoader);
    }

    @Override // r0.AbstractC1632b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        super.writeToParcel(parcel, i6);
        parcel.writeParcelable(this.f1745M, 0);
    }
}
