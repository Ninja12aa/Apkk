package Y4;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import v3.InterfaceC1391b;

/* loaded from: classes.dex */
public final class W implements InterfaceC1391b {
    public static final Parcelable.Creator<W> CREATOR = new C0325c(7);

    /* renamed from: a, reason: collision with root package name */
    public final C0329g f7940a;

    /* renamed from: b, reason: collision with root package name */
    public final V f7941b;

    /* renamed from: c, reason: collision with root package name */
    public final X4.K f7942c;

    public W(C0329g c0329g) {
        com.google.android.gms.common.internal.D.g(c0329g);
        this.f7940a = c0329g;
        ArrayList arrayList = c0329g.f7969e;
        this.f7941b = null;
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            if (!TextUtils.isEmpty(((C0326d) arrayList.get(i9)).f7960v)) {
                this.f7941b = new V(((C0326d) arrayList.get(i9)).f7953b, ((C0326d) arrayList.get(i9)).f7960v, c0329g.f7974w);
            }
        }
        if (this.f7941b == null) {
            this.f7941b = new V(c0329g.f7974w);
        }
        this.f7942c = c0329g.f7975x;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.K(parcel, 1, this.f7940a, i9, false);
        p8.a.K(parcel, 2, this.f7941b, i9, false);
        p8.a.K(parcel, 3, this.f7942c, i9, false);
        p8.a.S(R8, parcel);
    }

    public W(C0329g c0329g, V v9, X4.K k2) {
        this.f7940a = c0329g;
        this.f7941b = v9;
        this.f7942c = k2;
    }
}
