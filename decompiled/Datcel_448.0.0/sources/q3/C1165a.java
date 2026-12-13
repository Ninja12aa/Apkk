package q3;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import o3.s;
import org.apache.tika.pipes.pipesiterator.PipesIterator;
import v3.AbstractC1390a;

/* renamed from: q3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1165a extends AbstractC1390a {
    public static final Parcelable.Creator<C1165a> CREATOR = new s(12);

    /* renamed from: a, reason: collision with root package name */
    public final String f15598a;

    /* renamed from: b, reason: collision with root package name */
    public final int f15599b;

    /* renamed from: c, reason: collision with root package name */
    public final long f15600c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f15601d;

    /* renamed from: e, reason: collision with root package name */
    public final int f15602e;

    /* renamed from: f, reason: collision with root package name */
    public final Bundle f15603f;

    public C1165a(int i9, String str, int i10, long j9, byte[] bArr, Bundle bundle) {
        this.f15602e = i9;
        this.f15598a = str;
        this.f15599b = i10;
        this.f15600c = j9;
        this.f15601d = bArr;
        this.f15603f = bundle;
    }

    public final String toString() {
        return "ProxyRequest[ url: " + this.f15598a + ", method: " + this.f15599b + " ]";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.L(parcel, 1, this.f15598a, false);
        p8.a.Q(parcel, 2, 4);
        parcel.writeInt(this.f15599b);
        p8.a.Q(parcel, 3, 8);
        parcel.writeLong(this.f15600c);
        p8.a.F(parcel, 4, this.f15601d, false);
        p8.a.E(parcel, 5, this.f15603f, false);
        p8.a.Q(parcel, PipesIterator.DEFAULT_QUEUE_SIZE, 4);
        parcel.writeInt(this.f15602e);
        p8.a.S(R8, parcel);
    }
}
