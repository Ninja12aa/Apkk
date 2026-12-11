package e3;

import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;

/* renamed from: e3.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1312g extends G2.a {
    public static final Parcelable.Creator<C1312g> CREATOR = new b3.j(12);

    /* renamed from: S, reason: collision with root package name */
    public LatLng f8646S;

    /* renamed from: T, reason: collision with root package name */
    public double f8647T;

    /* renamed from: U, reason: collision with root package name */
    public float f8648U;

    /* renamed from: V, reason: collision with root package name */
    public int f8649V;

    /* renamed from: W, reason: collision with root package name */
    public int f8650W;

    /* renamed from: X, reason: collision with root package name */
    public float f8651X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f8652Y;

    /* renamed from: Z, reason: collision with root package name */
    public boolean f8653Z;

    /* renamed from: a0, reason: collision with root package name */
    public ArrayList f8654a0;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.g(parcel, 2, this.f8646S, i5);
        double d4 = this.f8647T;
        AbstractC0359z.k(parcel, 3, 8);
        parcel.writeDouble(d4);
        float f6 = this.f8648U;
        AbstractC0359z.k(parcel, 4, 4);
        parcel.writeFloat(f6);
        int i6 = this.f8649V;
        AbstractC0359z.k(parcel, 5, 4);
        parcel.writeInt(i6);
        int i7 = this.f8650W;
        AbstractC0359z.k(parcel, 6, 4);
        parcel.writeInt(i7);
        float f7 = this.f8651X;
        AbstractC0359z.k(parcel, 7, 4);
        parcel.writeFloat(f7);
        boolean z2 = this.f8652Y;
        AbstractC0359z.k(parcel, 8, 4);
        parcel.writeInt(z2 ? 1 : 0);
        boolean z6 = this.f8653Z;
        AbstractC0359z.k(parcel, 9, 4);
        parcel.writeInt(z6 ? 1 : 0);
        AbstractC0359z.j(parcel, 10, this.f8654a0);
        AbstractC0359z.m(parcel, l6);
    }
}
