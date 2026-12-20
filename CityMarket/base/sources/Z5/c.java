package Z5;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.2.1 */
/* JADX INFO: loaded from: classes.dex */
public final class c extends p291s5.a {

    @NonNull
    public static final Parcelable.Creator<c> CREATOR = new o();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f10220b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    public final f f10221c;

    public c() {
    }

    public c(String str, d dVar, f fVar) {
        this.f10219a = str;
        this.f10220b = dVar;
        this.f10221c = fVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.j(parcel, 2, this.f10219a);
        p291s5.c.i(parcel, 3, this.f10220b, i10);
        p291s5.c.i(parcel, 5, this.f10221c, i10);
        p291s5.c.q(iP, parcel);
    }
}
