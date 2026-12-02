package O2;

import com.google.android.gms.internal.auth.C0815w;
import com.google.android.gms.internal.auth.C0817y;
import com.google.android.gms.internal.auth.InterfaceC0814v;
import java.io.Serializable;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.o6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0301o6 {
    /* JADX WARN: Type inference failed for: r0v3, types: [com.google.android.gms.internal.auth.y, com.google.android.gms.internal.auth.v, java.lang.Object] */
    public static InterfaceC0814v a(InterfaceC0814v interfaceC0814v) {
        if (!(interfaceC0814v instanceof C0817y)) {
            if (interfaceC0814v instanceof C0815w) {
                return interfaceC0814v;
            }
            if (interfaceC0814v instanceof Serializable) {
                return new C0815w(interfaceC0814v);
            }
            ?? obj = new Object();
            obj.f6681H = interfaceC0814v;
            return obj;
        }
        return interfaceC0814v;
    }
}
