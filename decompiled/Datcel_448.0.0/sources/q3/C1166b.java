package q3;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import o3.s;
import org.apache.tika.pipes.pipesiterator.PipesIterator;
import v3.AbstractC1390a;

/* renamed from: q3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1166b extends AbstractC1390a {
    public static final Parcelable.Creator<C1166b> CREATOR = new s(13);

    /* renamed from: a, reason: collision with root package name */
    public final int f15604a;

    /* renamed from: b, reason: collision with root package name */
    public final PendingIntent f15605b;

    /* renamed from: c, reason: collision with root package name */
    public final int f15606c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f15607d;

    /* renamed from: e, reason: collision with root package name */
    public final int f15608e;

    /* renamed from: f, reason: collision with root package name */
    public final Bundle f15609f;

    public C1166b(int i9, int i10, PendingIntent pendingIntent, int i11, Bundle bundle, byte[] bArr) {
        this.f15608e = i9;
        this.f15604a = i10;
        this.f15606c = i11;
        this.f15609f = bundle;
        this.f15607d = bArr;
        this.f15605b = pendingIntent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.Q(parcel, 1, 4);
        parcel.writeInt(this.f15604a);
        p8.a.K(parcel, 2, this.f15605b, i9, false);
        p8.a.Q(parcel, 3, 4);
        parcel.writeInt(this.f15606c);
        p8.a.E(parcel, 4, this.f15609f, false);
        p8.a.F(parcel, 5, this.f15607d, false);
        p8.a.Q(parcel, PipesIterator.DEFAULT_QUEUE_SIZE, 4);
        parcel.writeInt(this.f15608e);
        p8.a.S(R8, parcel);
    }
}
