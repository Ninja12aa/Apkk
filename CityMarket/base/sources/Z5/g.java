package Z5;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.2.1 */
/* JADX INFO: loaded from: classes.dex */
public final class g extends p291s5.a {

    @NonNull
    public static final Parcelable.Creator<g> CREATOR = new r();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f10233b;

    public g() {
    }

    public g(@NonNull String str, @NonNull String str2) {
        this.f10232a = str;
        this.f10233b = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.j(parcel, 2, this.f10232a);
        p291s5.c.j(parcel, 3, this.f10233b);
        p291s5.c.q(iP, parcel);
    }
}
