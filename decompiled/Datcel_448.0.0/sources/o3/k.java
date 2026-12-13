package o3;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.D;
import java.util.Arrays;
import v3.AbstractC1390a;

/* loaded from: classes.dex */
public final class k extends AbstractC1390a {
    public static final Parcelable.Creator<k> CREATOR = new com.google.android.material.datepicker.n(29);

    /* renamed from: a, reason: collision with root package name */
    public final PendingIntent f14595a;

    public k(PendingIntent pendingIntent) {
        this.f14595a = pendingIntent;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k) {
            return D.j(this.f14595a, ((k) obj).f14595a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f14595a});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.K(parcel, 1, this.f14595a, i9, false);
        p8.a.S(R8, parcel);
    }
}
