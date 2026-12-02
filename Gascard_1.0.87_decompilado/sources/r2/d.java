package r2;

import O2.AbstractC0291n6;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import b3.InterfaceC0734a;
import java.io.IOException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class d implements InterfaceC0734a, b3.h {

    /* renamed from: L, reason: collision with root package name */
    public static final /* synthetic */ d f12501L = new d(0);

    /* renamed from: M, reason: collision with root package name */
    public static final /* synthetic */ d f12502M = new d(1);

    /* renamed from: Q, reason: collision with root package name */
    public static final /* synthetic */ d f12503Q = new d(2);

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f12504H;

    public /* synthetic */ d(int i6) {
        this.f12504H = i6;
    }

    @Override // b3.h
    public b3.o a(Object obj) {
        Bundle bundle = (Bundle) obj;
        int i6 = C1635b.f12491h;
        if (bundle != null && bundle.containsKey("google.messenger")) {
            return AbstractC0291n6.e(null);
        }
        return AbstractC0291n6.e(bundle);
    }

    @Override // b3.InterfaceC0734a
    public Object i(b3.i iVar) {
        switch (this.f12504H) {
            case 0:
                if (iVar.g()) {
                    return (Bundle) iVar.d();
                }
                if (Log.isLoggable("Rpc", 3)) {
                    Log.d("Rpc", "Error making request: ".concat(String.valueOf(iVar.c())));
                }
                throw new IOException("SERVICE_NOT_AVAILABLE", iVar.c());
            default:
                Intent intent = (Intent) ((Bundle) iVar.d()).getParcelable("notification_data");
                if (intent != null) {
                    return new C1634a(intent);
                }
                return null;
        }
    }
}
