package B2;

import X2.AbstractC0352x4;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import java.io.IOException;
import k3.AbstractC1497j;
import k3.InterfaceC1489b;
import k3.InterfaceC1496i;

/* loaded from: classes.dex */
public final /* synthetic */ class e implements InterfaceC1489b, InterfaceC1496i {

    /* renamed from: T, reason: collision with root package name */
    public static final /* synthetic */ e f336T = new e(0);

    /* renamed from: U, reason: collision with root package name */
    public static final /* synthetic */ e f337U = new e(1);

    /* renamed from: V, reason: collision with root package name */
    public static final /* synthetic */ e f338V = new e(2);

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f339S;

    public /* synthetic */ e(int i5) {
        this.f339S = i5;
    }

    @Override // k3.InterfaceC1489b
    public Object g(AbstractC1497j abstractC1497j) {
        switch (this.f339S) {
            case 0:
                if (abstractC1497j.k()) {
                    return (Bundle) abstractC1497j.i();
                }
                if (Log.isLoggable("Rpc", 3)) {
                    Log.d("Rpc", "Error making request: ".concat(String.valueOf(abstractC1497j.h())));
                }
                throw new IOException("SERVICE_NOT_AVAILABLE", abstractC1497j.h());
            default:
                Intent intent = (Intent) ((Bundle) abstractC1497j.i()).getParcelable("notification_data");
                if (intent != null) {
                    return new a(intent);
                }
                return null;
        }
    }

    @Override // k3.InterfaceC1496i
    public AbstractC1497j then(Object obj) {
        Bundle bundle = (Bundle) obj;
        int i5 = c.f326h;
        return (bundle == null || !bundle.containsKey("google.messenger")) ? AbstractC0352x4.e(bundle) : AbstractC0352x4.e(null);
    }
}
