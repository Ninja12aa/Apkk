package M5;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.2.1 */
/* JADX INFO: loaded from: classes.dex */
public final class f extends p291s5.a {
    public static final Parcelable.Creator<f> CREATOR = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f4658a;

    public f() {
        this.f4658a = new byte[0];
    }

    public f(byte[] bArr) {
        this.f4658a = bArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.b(parcel, 2, this.f4658a);
        p291s5.c.q(iP, parcel);
    }
}
