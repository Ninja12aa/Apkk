package X5;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: X5.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.2.1 */
/* JADX INFO: loaded from: classes.dex */
public class C1268h extends p291s5.a {

    @NonNull
    public static final Parcelable.Creator<C1268h> CREATOR = new P();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PendingIntent f9483a;

    public C1268h() {
    }

    public C1268h(PendingIntent pendingIntent) {
        this.f9483a = pendingIntent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.i(parcel, 1, this.f9483a, i10);
        p291s5.c.q(iP, parcel);
    }
}
