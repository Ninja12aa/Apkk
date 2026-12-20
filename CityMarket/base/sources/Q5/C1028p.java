package Q5;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import p275r5.C3247p;

/* JADX INFO: renamed from: Q5.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1028p extends p291s5.a {

    @NonNull
    public static final Parcelable.Creator<C1028p> CREATOR = new Z();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6260a;

    public C1028p(@NonNull String str) {
        C3247p.i(str, "json must not be null");
        this.f6260a = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.j(parcel, 2, this.f6260a);
        p291s5.c.q(iP, parcel);
    }
}
