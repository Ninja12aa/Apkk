package androidx.versionedparcelable;

import J3.Y;
import U1.b;
import U1.c;
import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = new Y(27);

    /* renamed from: a, reason: collision with root package name */
    public final c f9290a;

    public ParcelImpl(Parcel parcel) {
        this.f9290a = new b(parcel).h();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        new b(parcel).l(this.f9290a);
    }
}
