package Q5;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public class B extends p291s5.a {

    @NonNull
    public static final Parcelable.Creator<B> CREATOR = new f0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final C1015c f6197a;

    public B(@NonNull C1015c c1015c) {
        this.f6197a = c1015c;
    }

    public B(IBinder iBinder) {
        this.f6197a = new C1015c(A5.b.a.M3(iBinder));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.e(parcel, 2, this.f6197a.f6227a.asBinder());
        p291s5.c.q(iP, parcel);
    }
}
