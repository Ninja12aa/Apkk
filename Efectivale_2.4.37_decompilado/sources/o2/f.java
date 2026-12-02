package o2;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.maps.internal.IUiSettingsDelegate;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class f extends j2.a implements IUiSettingsDelegate {
    /* JADX INFO: Access modifiers changed from: package-private */
    public f(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.internal.IUiSettingsDelegate");
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final void f0(boolean z6) {
        Parcel D0 = D0();
        j2.e.c(D0, z6);
        E0(8, D0);
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final void i(boolean z6) {
        Parcel D0 = D0();
        j2.e.c(D0, z6);
        E0(3, D0);
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final void j(boolean z6) {
        Parcel D0 = D0();
        j2.e.c(D0, z6);
        E0(2, D0);
    }
}
