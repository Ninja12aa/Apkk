package M5;

import android.os.Parcel;
import android.os.Parcelable;
import android.widget.RemoteViews;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.2.1 */
/* JADX INFO: loaded from: classes.dex */
public final class n extends p291s5.a {
    public static final Parcelable.Creator<n> CREATOR = new o();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String[] f4662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f4663b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RemoteViews f4664c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f4665d;

    private n() {
    }

    public n(String[] strArr, int[] iArr, RemoteViews remoteViews, byte[] bArr) {
        this.f4662a = strArr;
        this.f4663b = iArr;
        this.f4664c = remoteViews;
        this.f4665d = bArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.k(parcel, 1, this.f4662a);
        p291s5.c.f(parcel, 2, this.f4663b);
        p291s5.c.i(parcel, 3, this.f4664c, i10);
        p291s5.c.b(parcel, 4, this.f4665d);
        p291s5.c.q(iP, parcel);
    }
}
