package Z2;

import O2.AbstractC0332r8;
import X2.u;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
import java.util.List;
import t2.InterfaceC1718n;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class e extends AbstractC1868a implements InterfaceC1718n {
    public static final Parcelable.Creator<e> CREATOR = new u(15);

    /* renamed from: H, reason: collision with root package name */
    public final List f5340H;

    /* renamed from: L, reason: collision with root package name */
    public final String f5341L;

    public e(String str, ArrayList arrayList) {
        this.f5340H = arrayList;
        this.f5341L = str;
    }

    @Override // t2.InterfaceC1718n
    public final Status a() {
        if (this.f5341L != null) {
            return Status.f6531X;
        }
        return Status.f6535b0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        List<String> list = this.f5340H;
        if (list != null) {
            int l6 = AbstractC0332r8.l(parcel, 1);
            parcel.writeStringList(list);
            AbstractC0332r8.m(parcel, l6);
        }
        AbstractC0332r8.g(parcel, 2, this.f5341L);
        AbstractC0332r8.m(parcel, l4);
    }
}
