package I3;

import android.text.TextUtils;
import java.io.IOException;
import java.util.Iterator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f1480H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ e f1481L;

    public /* synthetic */ c(e eVar, int i6) {
        this.f1480H = i6;
        this.f1481L = eVar;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        J3.a O6;
        boolean z3;
        J3.a g6;
        switch (this.f1480H) {
            case 0:
                this.f1481L.a();
                return;
            case 1:
                this.f1481L.a();
                return;
            default:
                e eVar = this.f1481L;
                Object obj = e.f1484m;
                synchronized (obj) {
                    try {
                        t3.f fVar = eVar.f1485a;
                        fVar.a();
                        io.sentry.internal.debugmeta.b b6 = io.sentry.internal.debugmeta.b.b(fVar.f13051a);
                        try {
                            O6 = eVar.f1487c.O();
                            if (b6 != null) {
                                b6.P();
                            }
                        } catch (Throwable th) {
                            if (b6 != null) {
                                b6.P();
                            }
                            throw th;
                        }
                    } finally {
                    }
                }
                try {
                    J3.c cVar = O6.f1570b;
                    J3.c cVar2 = J3.c.REGISTER_ERROR;
                    boolean z4 = false;
                    if (cVar == cVar2) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (!z3) {
                        if (cVar == J3.c.UNREGISTERED) {
                            z4 = true;
                        }
                        if (!z4) {
                            if (eVar.f1488d.a(O6)) {
                                g6 = eVar.b(O6);
                                synchronized (obj) {
                                    try {
                                        t3.f fVar2 = eVar.f1485a;
                                        fVar2.a();
                                        io.sentry.internal.debugmeta.b b7 = io.sentry.internal.debugmeta.b.b(fVar2.f13051a);
                                        try {
                                            eVar.f1487c.K(g6);
                                            if (b7 != null) {
                                                b7.P();
                                            }
                                        } catch (Throwable th2) {
                                            if (b7 != null) {
                                                b7.P();
                                            }
                                            throw th2;
                                        }
                                    } finally {
                                    }
                                }
                                synchronized (eVar) {
                                    try {
                                        if (eVar.f1494k.size() != 0 && !TextUtils.equals(O6.f1569a, g6.f1569a)) {
                                            Iterator it = eVar.f1494k.iterator();
                                            if (it.hasNext()) {
                                                if (it.next() == null) {
                                                    throw null;
                                                }
                                                throw new ClassCastException();
                                            }
                                        }
                                    } finally {
                                    }
                                }
                                if (g6.f1570b == J3.c.REGISTERED) {
                                    String str = g6.f1569a;
                                    synchronized (eVar) {
                                        eVar.j = str;
                                    }
                                }
                                J3.c cVar3 = g6.f1570b;
                                if (cVar3 == cVar2) {
                                    eVar.h(new t3.g());
                                    return;
                                } else if (cVar3 != J3.c.NOT_GENERATED && cVar3 != J3.c.ATTEMPT_MIGRATION) {
                                    eVar.i(g6);
                                    return;
                                } else {
                                    eVar.h(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
                                    return;
                                }
                            }
                            return;
                        }
                    }
                    g6 = eVar.g(O6);
                    synchronized (obj) {
                    }
                } catch (g e5) {
                    eVar.h(e5);
                    return;
                }
                break;
        }
    }
}
