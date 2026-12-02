package r0;

import L0.A;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: r0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1632b implements Parcelable {

    /* renamed from: H, reason: collision with root package name */
    public final Parcelable f12485H;

    /* renamed from: L, reason: collision with root package name */
    public static final C1631a f12484L = new AbstractC1632b();
    public static final Parcelable.Creator<AbstractC1632b> CREATOR = new A(2);

    public AbstractC1632b() {
        this.f12485H = null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeParcelable(this.f12485H, i6);
    }

    public AbstractC1632b(Parcelable parcelable) {
        if (parcelable != null) {
            this.f12485H = parcelable == f12484L ? null : parcelable;
            return;
        }
        throw new IllegalArgumentException("superState must not be null");
    }

    public AbstractC1632b(Parcel parcel, ClassLoader classLoader) {
        Parcelable readParcelable = parcel.readParcelable(classLoader);
        this.f12485H = readParcelable == null ? f12484L : readParcelable;
    }
}
