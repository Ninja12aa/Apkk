package p275r5;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import p227o5.C3127d;
import p291s5.a;
import p291s5.c;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class f0 extends a {
    public static final Parcelable.Creator<f0> CREATOR = new g0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bundle f35573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3127d[] f35574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f35575c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C3237f f35576d;

    public f0() {
    }

    public f0(Bundle bundle, C3127d[] c3127dArr, int i10, C3237f c3237f) {
        this.f35573a = bundle;
        this.f35574b = c3127dArr;
        this.f35575c = i10;
        this.f35576d = c3237f;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iP = c.p(20293, parcel);
        c.a(parcel, 1, this.f35573a);
        c.m(parcel, 2, this.f35574b, i10);
        c.o(parcel, 3, 4);
        parcel.writeInt(this.f35575c);
        c.i(parcel, 4, this.f35576d, i10);
        c.q(iP, parcel);
    }
}
