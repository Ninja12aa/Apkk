package X5;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: X5.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.2.1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1275o extends p291s5.a {

    @NonNull
    public static final Parcelable.Creator<C1275o> CREATOR = new z();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9510b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f9511c;

    private C1275o() {
    }

    public C1275o(int i10, @NonNull String str, @NonNull String str2) {
        this.f9509a = i10;
        this.f9510b = str;
        this.f9511c = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.o(parcel, 1, 4);
        parcel.writeInt(this.f9509a);
        p291s5.c.j(parcel, 2, this.f9510b);
        p291s5.c.j(parcel, 3, this.f9511c);
        p291s5.c.q(iP, parcel);
    }
}
