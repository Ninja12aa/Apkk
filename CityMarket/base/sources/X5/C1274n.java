package X5;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.ArrayList;

/* JADX INFO: renamed from: X5.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.2.1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1274n extends p291s5.a {

    @NonNull
    public static final Parcelable.Creator<C1274n> CREATOR = new y();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f9508a;

    private C1274n() {
    }

    public C1274n(ArrayList arrayList) {
        this.f9508a = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.l(parcel, 1, this.f9508a);
        p291s5.c.q(iP, parcel);
    }
}
