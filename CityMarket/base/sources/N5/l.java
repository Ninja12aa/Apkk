package N5;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class l extends p291s5.a implements p243p5.o {

    @NonNull
    public static final Parcelable.Creator<l> CREATOR = new s();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Status f5040a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f5041b;

    public l(@NonNull Status status, m mVar) {
        this.f5040a = status;
        this.f5041b = mVar;
    }

    @Override // p243p5.o
    @NonNull
    public final Status q() {
        return this.f5040a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.i(parcel, 1, this.f5040a, i10);
        p291s5.c.i(parcel, 2, this.f5041b, i10);
        p291s5.c.q(iP, parcel);
    }
}
