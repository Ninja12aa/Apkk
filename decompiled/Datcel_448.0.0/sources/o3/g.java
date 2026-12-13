package o3;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.D;
import v3.AbstractC1390a;

/* loaded from: classes.dex */
public final class g extends AbstractC1390a {
    public static final Parcelable.Creator<g> CREATOR = new com.google.android.material.datepicker.n(21);

    /* renamed from: a, reason: collision with root package name */
    public final PendingIntent f14587a;

    public g(PendingIntent pendingIntent) {
        D.g(pendingIntent);
        this.f14587a = pendingIntent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.K(parcel, 1, this.f14587a, i9, false);
        p8.a.S(R8, parcel);
    }
}
