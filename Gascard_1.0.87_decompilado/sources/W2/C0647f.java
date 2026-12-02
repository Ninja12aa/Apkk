package W2;

import O2.AbstractC0332r8;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: W2.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0647f extends AbstractC1868a {
    public static final Parcelable.Creator<C0647f> CREATOR = new E(2);

    /* renamed from: H, reason: collision with root package name */
    public LatLng f4835H;

    /* renamed from: L, reason: collision with root package name */
    public double f4836L;

    /* renamed from: M, reason: collision with root package name */
    public float f4837M;

    /* renamed from: Q, reason: collision with root package name */
    public int f4838Q;

    /* renamed from: X, reason: collision with root package name */
    public int f4839X;

    /* renamed from: Y, reason: collision with root package name */
    public float f4840Y;

    /* renamed from: Z, reason: collision with root package name */
    public boolean f4841Z;

    /* renamed from: a0, reason: collision with root package name */
    public boolean f4842a0;

    /* renamed from: b0, reason: collision with root package name */
    public ArrayList f4843b0;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.f(parcel, 2, this.f4835H, i6);
        double d6 = this.f4836L;
        AbstractC0332r8.k(parcel, 3, 8);
        parcel.writeDouble(d6);
        float f2 = this.f4837M;
        AbstractC0332r8.k(parcel, 4, 4);
        parcel.writeFloat(f2);
        int i7 = this.f4838Q;
        AbstractC0332r8.k(parcel, 5, 4);
        parcel.writeInt(i7);
        int i8 = this.f4839X;
        AbstractC0332r8.k(parcel, 6, 4);
        parcel.writeInt(i8);
        float f6 = this.f4840Y;
        AbstractC0332r8.k(parcel, 7, 4);
        parcel.writeFloat(f6);
        boolean z3 = this.f4841Z;
        AbstractC0332r8.k(parcel, 8, 4);
        parcel.writeInt(z3 ? 1 : 0);
        boolean z4 = this.f4842a0;
        AbstractC0332r8.k(parcel, 9, 4);
        parcel.writeInt(z4 ? 1 : 0);
        AbstractC0332r8.j(parcel, 10, this.f4843b0);
        AbstractC0332r8.m(parcel, l4);
    }
}
