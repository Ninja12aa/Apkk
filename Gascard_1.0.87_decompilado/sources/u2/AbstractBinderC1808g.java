package u2;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: u2.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractBinderC1808g extends H2.c implements InterfaceC1809h {
    public AbstractBinderC1808g() {
        super("com.google.android.gms.common.api.internal.IStatusCallback", 1);
    }

    @Override // H2.c
    public final boolean n(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 == 1) {
            Status status = (Status) I2.a.a(parcel, Status.CREATOR);
            I2.a.b(parcel);
            g(status);
            return true;
        }
        return false;
    }
}
