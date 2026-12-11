package androidx.versionedparcelable;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import b3.j;
import g1.C1344b;
import g1.InterfaceC1345c;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = new j(25);

    /* renamed from: S, reason: collision with root package name */
    public final InterfaceC1345c f6302S;

    public ParcelImpl(Parcel parcel) {
        this.f6302S = new C1344b(parcel).h();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        new C1344b(parcel).l(this.f6302S);
    }
}
