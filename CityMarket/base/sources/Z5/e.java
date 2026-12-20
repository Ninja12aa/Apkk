package Z5;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.2.1 */
/* JADX INFO: loaded from: classes.dex */
public final class e extends p291s5.a {

    @NonNull
    public static final Parcelable.Creator<e> CREATOR = new p();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f10229b;

    public e() {
    }

    public e(@NonNull String str, @NonNull String str2) {
        this.f10228a = str;
        this.f10229b = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.j(parcel, 2, this.f10228a);
        p291s5.c.j(parcel, 3, this.f10229b);
        p291s5.c.q(iP, parcel);
    }
}
