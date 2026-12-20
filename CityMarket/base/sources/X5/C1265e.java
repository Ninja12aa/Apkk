package X5;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: X5.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.2.1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1265e extends p291s5.a {

    @NonNull
    public static final Parcelable.Creator<C1265e> CREATOR = new L();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9456b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9457c;

    private C1265e() {
    }

    public C1265e(@NonNull String str, @NonNull String str2, int i10) {
        this.f9455a = str;
        this.f9456b = str2;
        this.f9457c = i10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.j(parcel, 2, this.f9455a);
        p291s5.c.j(parcel, 3, this.f9456b);
        int i11 = this.f9457c;
        if (i11 != 1 && i11 != 2 && i11 != 3) {
            i11 = 0;
        }
        p291s5.c.o(parcel, 4, 4);
        parcel.writeInt(i11);
        p291s5.c.q(iP, parcel);
    }
}
