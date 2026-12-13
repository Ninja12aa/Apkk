package o3;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.D;
import java.util.Arrays;
import v3.AbstractC1390a;

/* loaded from: classes.dex */
public final class m extends AbstractC1390a {
    public static final Parcelable.Creator<m> CREATOR = new s(1);

    /* renamed from: a, reason: collision with root package name */
    public final PendingIntent f14599a;

    public m(PendingIntent pendingIntent) {
        D.g(pendingIntent);
        this.f14599a = pendingIntent;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof m) {
            return D.j(this.f14599a, ((m) obj).f14599a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f14599a});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.K(parcel, 1, this.f14599a, i9, false);
        p8.a.S(R8, parcel);
    }
}
