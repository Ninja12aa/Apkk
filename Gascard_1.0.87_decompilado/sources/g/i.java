package g;

import X2.u;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class i implements Parcelable {
    public static final Parcelable.Creator<i> CREATOR = new u(29);

    /* renamed from: H, reason: collision with root package name */
    public final IntentSender f7593H;

    /* renamed from: L, reason: collision with root package name */
    public final Intent f7594L;

    /* renamed from: M, reason: collision with root package name */
    public final int f7595M;

    /* renamed from: Q, reason: collision with root package name */
    public final int f7596Q;

    public i(IntentSender intentSender, Intent intent, int i6, int i7) {
        this.f7593H = intentSender;
        this.f7594L = intent;
        this.f7595M = i6;
        this.f7596Q = i7;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        G5.i.f("dest", parcel);
        parcel.writeParcelable(this.f7593H, i6);
        parcel.writeParcelable(this.f7594L, i6);
        parcel.writeInt(this.f7595M);
        parcel.writeInt(this.f7596Q);
    }
}
