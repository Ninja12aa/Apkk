package p275r5;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import p291s5.a;
import p291s5.c;

/* JADX INFO: renamed from: r5.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public class C3237f extends a {

    @NonNull
    public static final Parcelable.Creator<C3237f> CREATOR = new h0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f35567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f35568b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f35569c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f35570d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f35571e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f35572f;

    public C3237f(@NonNull r rVar, boolean z10, boolean z11, int[] iArr, int i10, int[] iArr2) {
        this.f35567a = rVar;
        this.f35568b = z10;
        this.f35569c = z11;
        this.f35570d = iArr;
        this.f35571e = i10;
        this.f35572f = iArr2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = c.p(20293, parcel);
        c.i(parcel, 1, this.f35567a, i10);
        c.o(parcel, 2, 4);
        parcel.writeInt(this.f35568b ? 1 : 0);
        c.o(parcel, 3, 4);
        parcel.writeInt(this.f35569c ? 1 : 0);
        c.f(parcel, 4, this.f35570d);
        c.o(parcel, 5, 4);
        parcel.writeInt(this.f35571e);
        c.f(parcel, 6, this.f35572f);
        c.q(iP, parcel);
    }
}
