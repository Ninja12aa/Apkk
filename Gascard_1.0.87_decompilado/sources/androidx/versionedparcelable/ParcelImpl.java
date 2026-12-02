package androidx.versionedparcelable;

import R0.b;
import R0.c;
import W2.F;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = new F(15);

    /* renamed from: H, reason: collision with root package name */
    public final c f6165H;

    public ParcelImpl(Parcel parcel) {
        this.f6165H = new b(parcel).h();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        new b(parcel).l(this.f6165H);
    }
}
