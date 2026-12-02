package W2;

import O2.AbstractC0332r8;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import com.google.android.gms.maps.model.LatLng;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class o extends AbstractC1868a {
    public static final Parcelable.Creator<o> CREATOR = new E(7);

    /* renamed from: H, reason: collision with root package name */
    public LatLng f4867H;

    /* renamed from: L, reason: collision with root package name */
    public String f4868L;

    /* renamed from: M, reason: collision with root package name */
    public String f4869M;

    /* renamed from: Q, reason: collision with root package name */
    public C0643b f4870Q;

    /* renamed from: Z, reason: collision with root package name */
    public boolean f4873Z;

    /* renamed from: g0, reason: collision with root package name */
    public float f4880g0;

    /* renamed from: i0, reason: collision with root package name */
    public View f4881i0;

    /* renamed from: j0, reason: collision with root package name */
    public int f4882j0;

    /* renamed from: k0, reason: collision with root package name */
    public String f4883k0;

    /* renamed from: X, reason: collision with root package name */
    public float f4871X = 0.5f;

    /* renamed from: Y, reason: collision with root package name */
    public float f4872Y = 1.0f;

    /* renamed from: a0, reason: collision with root package name */
    public boolean f4874a0 = true;

    /* renamed from: b0, reason: collision with root package name */
    public boolean f4875b0 = false;

    /* renamed from: c0, reason: collision with root package name */
    public float f4876c0 = 0.0f;

    /* renamed from: d0, reason: collision with root package name */
    public float f4877d0 = 0.5f;

    /* renamed from: e0, reason: collision with root package name */
    public float f4878e0 = 0.0f;

    /* renamed from: f0, reason: collision with root package name */
    public float f4879f0 = 1.0f;
    public int h0 = 0;

    public final void b(LatLng latLng) {
        if (latLng != null) {
            this.f4867H = latLng;
            return;
        }
        throw new IllegalArgumentException("latlng cannot be null - a position is required.");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        IBinder asBinder;
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.f(parcel, 2, this.f4867H, i6);
        AbstractC0332r8.g(parcel, 3, this.f4868L);
        AbstractC0332r8.g(parcel, 4, this.f4869M);
        C0643b c0643b = this.f4870Q;
        if (c0643b == null) {
            asBinder = null;
        } else {
            asBinder = c0643b.f4829a.asBinder();
        }
        AbstractC0332r8.d(parcel, 5, asBinder);
        float f2 = this.f4871X;
        AbstractC0332r8.k(parcel, 6, 4);
        parcel.writeFloat(f2);
        float f6 = this.f4872Y;
        AbstractC0332r8.k(parcel, 7, 4);
        parcel.writeFloat(f6);
        boolean z3 = this.f4873Z;
        AbstractC0332r8.k(parcel, 8, 4);
        parcel.writeInt(z3 ? 1 : 0);
        boolean z4 = this.f4874a0;
        AbstractC0332r8.k(parcel, 9, 4);
        parcel.writeInt(z4 ? 1 : 0);
        boolean z6 = this.f4875b0;
        AbstractC0332r8.k(parcel, 10, 4);
        parcel.writeInt(z6 ? 1 : 0);
        float f7 = this.f4876c0;
        AbstractC0332r8.k(parcel, 11, 4);
        parcel.writeFloat(f7);
        float f8 = this.f4877d0;
        AbstractC0332r8.k(parcel, 12, 4);
        parcel.writeFloat(f8);
        float f9 = this.f4878e0;
        AbstractC0332r8.k(parcel, 13, 4);
        parcel.writeFloat(f9);
        float f10 = this.f4879f0;
        AbstractC0332r8.k(parcel, 14, 4);
        parcel.writeFloat(f10);
        float f11 = this.f4880g0;
        AbstractC0332r8.k(parcel, 15, 4);
        parcel.writeFloat(f11);
        int i7 = this.h0;
        AbstractC0332r8.k(parcel, 17, 4);
        parcel.writeInt(i7);
        AbstractC0332r8.d(parcel, 18, new F2.b(this.f4881i0));
        int i8 = this.f4882j0;
        AbstractC0332r8.k(parcel, 19, 4);
        parcel.writeInt(i8);
        AbstractC0332r8.g(parcel, 20, this.f4883k0);
        AbstractC0332r8.m(parcel, l4);
    }
}
