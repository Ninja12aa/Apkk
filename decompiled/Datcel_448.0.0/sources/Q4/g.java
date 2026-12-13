package Q4;

import com.google.android.gms.common.api.internal.InterfaceC0543b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class g implements InterfaceC0543b {

    /* renamed from: a, reason: collision with root package name */
    public static final AtomicReference f5444a = new AtomicReference();

    @Override // com.google.android.gms.common.api.internal.InterfaceC0543b
    public final void a(boolean z8) {
        synchronized (i.f5447k) {
            try {
                Iterator it = new ArrayList(i.l.values()).iterator();
                while (it.hasNext()) {
                    i iVar = (i) it.next();
                    if (iVar.f5452e.get()) {
                        iVar.l(z8);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
