package H3;

import E2.y;
import H.k;
import J3.b;
import J3.c;
import K3.d;
import K3.h;
import K3.i;
import K3.m;
import W2.o;
import W2.s;
import android.content.Context;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements ComponentFactory {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2013a;

    public /* synthetic */ a(int i5) {
        this.f2013a = i5;
    }

    @Override // com.google.firebase.components.ComponentFactory
    public final Object create(ComponentContainer componentContainer) {
        switch (this.f2013a) {
            case 0:
                return new L3.a(0);
            case 1:
                return new i();
            case 2:
                return new c(componentContainer.setOf(b.class));
            case 3:
                return new d(componentContainer.getProvider(i.class));
            case 4:
                K3.a aVar = new K3.a();
                y yVar = new y(2);
                ReferenceQueue referenceQueue = aVar.f2260a;
                Set set = aVar.f2261b;
                set.add(new m(aVar, referenceQueue, set, yVar));
                Thread thread = new Thread(new k(5, referenceQueue, set), "MlKitCleaner");
                thread.setDaemon(true);
                thread.start();
                return aVar;
            case 5:
                return new K3.b(0);
            case 6:
                synchronized (H2.d.class) {
                    byte b2 = (byte) (((byte) 1) | 2);
                    if (b2 != 3) {
                        StringBuilder sb = new StringBuilder();
                        if ((b2 & 1) == 0) {
                            sb.append(" enableFirelog");
                        }
                        if ((b2 & 2) == 0) {
                            sb.append(" firelogEventType");
                        }
                        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
                    }
                    o oVar = new o();
                    synchronized (H2.d.class) {
                        try {
                            if (H2.d.f2008b == null) {
                                H2.d.f2008b = new s(0);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return new I3.a(0);
                }
                return new I3.a(0);
            case 7:
                return new b(componentContainer.getProvider(I3.a.class));
            case 8:
                return new K3.k((Context) componentContainer.get(Context.class));
            case 9:
                return new Q3.i((h) componentContainer.get(h.class));
            default:
                return new Q3.h((Q3.i) componentContainer.get(Q3.i.class), (d) componentContainer.get(d.class));
        }
    }
}
