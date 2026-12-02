package W2;

import android.os.Parcel;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class D extends H2.c implements M2.n {

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f4825g = 0;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ B f4826f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(A a6, B b6) {
        super("com.google.android.gms.maps.model.internal.ITileProviderDelegate", 4);
        this.f4826f = b6;
    }

    @Override // H2.c
    public final boolean p(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 != 1) {
            return false;
        }
        int readInt = parcel.readInt();
        int readInt2 = parcel.readInt();
        int readInt3 = parcel.readInt();
        M2.o.b(parcel);
        y g6 = this.f4826f.g(readInt, readInt2, readInt3);
        parcel2.writeNoException();
        if (g6 == null) {
            parcel2.writeInt(0);
            return true;
        }
        parcel2.writeInt(1);
        g6.writeToParcel(parcel2, 1);
        return true;
    }
}
