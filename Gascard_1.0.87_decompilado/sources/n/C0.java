package n;

import android.os.Parcel;
import android.os.Parcelable;
import r0.AbstractC1632b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class C0 extends AbstractC1632b {
    public static final Parcelable.Creator<C0> CREATOR = new L0.A(1);

    /* renamed from: M, reason: collision with root package name */
    public int f11807M;

    /* renamed from: Q, reason: collision with root package name */
    public boolean f11808Q;

    public C0(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        boolean z3;
        this.f11807M = parcel.readInt();
        if (parcel.readInt() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.f11808Q = z3;
    }

    @Override // r0.AbstractC1632b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        super.writeToParcel(parcel, i6);
        parcel.writeInt(this.f11807M);
        parcel.writeInt(this.f11808Q ? 1 : 0);
    }
}
