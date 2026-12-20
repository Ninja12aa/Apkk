package X5;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.ArrayList;

/* JADX INFO: renamed from: X5.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.2.1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1270j extends p291s5.a {

    @NonNull
    public static final Parcelable.Creator<C1270j> CREATOR = new s();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f9492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f9493b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C1264d f9494c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f9495d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C1274n f9496e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f9497f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C1272l f9498g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C1275o f9499h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f9500i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f9501j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final byte[] f9502k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Bundle f9503l;

    private C1270j() {
        this.f9500i = true;
    }

    public C1270j(boolean z10, boolean z11, C1264d c1264d, boolean z12, C1274n c1274n, ArrayList arrayList, C1272l c1272l, C1275o c1275o, boolean z13, String str, byte[] bArr, Bundle bundle) {
        this.f9492a = z10;
        this.f9493b = z11;
        this.f9494c = c1264d;
        this.f9495d = z12;
        this.f9496e = c1274n;
        this.f9497f = arrayList;
        this.f9498g = c1272l;
        this.f9499h = c1275o;
        this.f9500i = z13;
        this.f9501j = str;
        this.f9502k = bArr;
        this.f9503l = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.o(parcel, 1, 4);
        parcel.writeInt(this.f9492a ? 1 : 0);
        p291s5.c.o(parcel, 2, 4);
        parcel.writeInt(this.f9493b ? 1 : 0);
        p291s5.c.i(parcel, 3, this.f9494c, i10);
        p291s5.c.o(parcel, 4, 4);
        parcel.writeInt(this.f9495d ? 1 : 0);
        p291s5.c.i(parcel, 5, this.f9496e, i10);
        p291s5.c.g(parcel, 6, this.f9497f);
        p291s5.c.i(parcel, 7, this.f9498g, i10);
        p291s5.c.i(parcel, 8, this.f9499h, i10);
        p291s5.c.o(parcel, 9, 4);
        parcel.writeInt(this.f9500i ? 1 : 0);
        p291s5.c.j(parcel, 10, this.f9501j);
        p291s5.c.a(parcel, 11, this.f9503l);
        p291s5.c.b(parcel, 12, this.f9502k);
        p291s5.c.q(iP, parcel);
    }
}
