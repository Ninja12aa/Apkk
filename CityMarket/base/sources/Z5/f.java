package Z5;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.2.1 */
/* JADX INFO: loaded from: classes.dex */
public final class f extends p291s5.a {

    @NonNull
    public static final Parcelable.Creator<f> CREATOR = new q();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f10230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f10231b;

    public f() {
    }

    public f(long j10, long j11) {
        this.f10230a = j10;
        this.f10231b = j11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.o(parcel, 2, 8);
        parcel.writeLong(this.f10230a);
        p291s5.c.o(parcel, 3, 8);
        parcel.writeLong(this.f10231b);
        p291s5.c.q(iP, parcel);
    }
}
