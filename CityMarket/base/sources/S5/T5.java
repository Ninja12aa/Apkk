package S5;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class T5 extends p291s5.a {
    public static final Parcelable.Creator<T5> CREATOR = new U5();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f7095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f7096b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f7097c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bundle f7098d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f7099e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f7100f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f7101g;

    public T5(long j10, byte[] bArr, String str, Bundle bundle, int i10, long j11, String str2) {
        this.f7095a = j10;
        this.f7096b = bArr;
        this.f7097c = str;
        this.f7098d = bundle;
        this.f7099e = i10;
        this.f7100f = j11;
        this.f7101g = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.o(parcel, 1, 8);
        parcel.writeLong(this.f7095a);
        p291s5.c.b(parcel, 2, this.f7096b);
        p291s5.c.j(parcel, 3, this.f7097c);
        p291s5.c.a(parcel, 4, this.f7098d);
        p291s5.c.o(parcel, 5, 4);
        parcel.writeInt(this.f7099e);
        p291s5.c.o(parcel, 6, 8);
        parcel.writeLong(this.f7100f);
        p291s5.c.j(parcel, 7, this.f7101g);
        p291s5.c.q(iP, parcel);
    }
}
