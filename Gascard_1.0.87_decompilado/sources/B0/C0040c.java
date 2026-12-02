package B0;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: B0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0040c implements Parcelable {
    public static final Parcelable.Creator<C0040c> CREATOR = new W2.F(2);

    /* renamed from: H, reason: collision with root package name */
    public final ArrayList f525H;

    /* renamed from: L, reason: collision with root package name */
    public final ArrayList f526L;

    public C0040c(Parcel parcel) {
        this.f525H = parcel.createStringArrayList();
        this.f526L = parcel.createTypedArrayList(C0039b.CREATOR);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeStringList(this.f525H);
        parcel.writeTypedList(this.f526L);
    }
}
