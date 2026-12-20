package X5;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: X5.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.2.1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1272l extends p291s5.a {

    @NonNull
    public static final Parcelable.Creator<C1272l> CREATOR = new u();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bundle f9507b;

    private C1272l() {
        this.f9507b = new Bundle();
    }

    public C1272l(int i10, Bundle bundle) {
        new Bundle();
        this.f9506a = i10;
        this.f9507b = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.o(parcel, 2, 4);
        parcel.writeInt(this.f9506a);
        p291s5.c.a(parcel, 3, this.f9507b);
        p291s5.c.q(iP, parcel);
    }
}
