package X5;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.ArrayList;

/* JADX INFO: renamed from: X5.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.2.1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1264d extends p291s5.a {

    @NonNull
    public static final Parcelable.Creator<C1264d> CREATOR = new I();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f9451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f9452b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f9453c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f9454d;

    private C1264d() {
        this.f9452b = true;
    }

    public C1264d(ArrayList arrayList, boolean z10, boolean z11, int i10) {
        this.f9451a = arrayList;
        this.f9452b = z10;
        this.f9453c = z11;
        this.f9454d = i10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.g(parcel, 1, this.f9451a);
        p291s5.c.o(parcel, 2, 4);
        parcel.writeInt(this.f9452b ? 1 : 0);
        p291s5.c.o(parcel, 3, 4);
        parcel.writeInt(this.f9453c ? 1 : 0);
        p291s5.c.o(parcel, 4, 4);
        parcel.writeInt(this.f9454d);
        p291s5.c.q(iP, parcel);
    }
}
