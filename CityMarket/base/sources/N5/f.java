package N5;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.identity.ClientIdentity;
import com.google.android.gms.internal.identity.d0;
import java.util.Arrays;
import p275r5.C3246o;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class f extends p291s5.a {

    @NonNull
    public static final Parcelable.Creator<f> CREATOR = new n();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5027b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f5028c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ClientIdentity f5029d;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f5030a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f5031b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f5032c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final ClientIdentity f5033d;

        public a() {
            this.f5030a = Long.MAX_VALUE;
            this.f5031b = 0;
            this.f5032c = false;
            this.f5033d = null;
        }

        public a(@NonNull f fVar) {
            this.f5030a = fVar.f5026a;
            this.f5031b = fVar.f5027b;
            this.f5032c = fVar.f5028c;
            this.f5033d = fVar.f5029d;
        }
    }

    public f(long j10, int i10, boolean z10, ClientIdentity clientIdentity) {
        this.f5026a = j10;
        this.f5027b = i10;
        this.f5028c = z10;
        this.f5029d = clientIdentity;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f5026a == fVar.f5026a && this.f5027b == fVar.f5027b && this.f5028c == fVar.f5028c && C3246o.a(this.f5029d, fVar.f5029d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f5026a), Integer.valueOf(this.f5027b), Boolean.valueOf(this.f5028c)});
    }

    @NonNull
    public final String toString() {
        String str;
        StringBuilder sbN = android.support.v4.media.session.c.n("LastLocationRequest[");
        long j10 = this.f5026a;
        if (j10 != Long.MAX_VALUE) {
            sbN.append("maxAge=");
            d0.a(j10, sbN);
        }
        int i10 = this.f5027b;
        if (i10 != 0) {
            sbN.append(", ");
            if (i10 == 0) {
                str = "GRANULARITY_PERMISSION_LEVEL";
            } else if (i10 == 1) {
                str = "GRANULARITY_COARSE";
            } else {
                if (i10 != 2) {
                    throw new IllegalArgumentException();
                }
                str = "GRANULARITY_FINE";
            }
            sbN.append(str);
        }
        if (this.f5028c) {
            sbN.append(", bypass");
        }
        ClientIdentity clientIdentity = this.f5029d;
        if (clientIdentity != null) {
            sbN.append(", impersonation=");
            sbN.append(clientIdentity);
        }
        sbN.append(']');
        return sbN.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.o(parcel, 1, 8);
        parcel.writeLong(this.f5026a);
        p291s5.c.o(parcel, 2, 4);
        parcel.writeInt(this.f5027b);
        p291s5.c.o(parcel, 3, 4);
        parcel.writeInt(this.f5028c ? 1 : 0);
        p291s5.c.i(parcel, 5, this.f5029d, i10);
        p291s5.c.q(iP, parcel);
    }
}
