package e3;

import android.os.Parcel;
import java.util.Objects;

/* loaded from: classes.dex */
public final class G extends R2.b implements V2.q {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f8637e = 0;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ E f8638d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(D d4, E e6) {
        super("com.google.android.gms.maps.model.internal.ITileProviderDelegate", 3);
        this.f8638d = e6;
        Objects.requireNonNull(d4);
    }

    @Override // R2.b
    public final boolean K(int i5, Parcel parcel, Parcel parcel2) {
        if (i5 != 1) {
            return false;
        }
        int readInt = parcel.readInt();
        int readInt2 = parcel.readInt();
        int readInt3 = parcel.readInt();
        V2.r.b(parcel);
        C1305B tile = this.f8638d.getTile(readInt, readInt2, readInt3);
        parcel2.writeNoException();
        if (tile == null) {
            parcel2.writeInt(0);
            return true;
        }
        parcel2.writeInt(1);
        tile.writeToParcel(parcel2, 1);
        return true;
    }
}
