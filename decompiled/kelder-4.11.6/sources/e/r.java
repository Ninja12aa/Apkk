package e;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public abstract class r {
    private boolean isEnabled;
    private final List<q> eventHandlers = new ArrayList();
    private final CopyOnWriteArrayList<AutoCloseable> closeables = new CopyOnWriteArrayList<>();

    public r(boolean z2) {
        this.isEnabled = z2;
    }

    public final void addCloseable$activity(AutoCloseable closeable) {
        kotlin.jvm.internal.l.f(closeable, "closeable");
        this.closeables.add(closeable);
    }

    public final q createNavigationEventHandler$activity(S0.e info) {
        kotlin.jvm.internal.l.f(info, "info");
        q qVar = new q(this, info);
        this.eventHandlers.add(qVar);
        return qVar;
    }

    public abstract void handleOnBackPressed();

    public void handleOnBackProgressed(C1276a backEvent) {
        kotlin.jvm.internal.l.f(backEvent, "backEvent");
    }

    public void handleOnBackStarted(C1276a backEvent) {
        kotlin.jvm.internal.l.f(backEvent, "backEvent");
    }

    public final boolean isEnabled() {
        return this.isEnabled;
    }

    public final void remove() {
        Iterator<AutoCloseable> it = this.closeables.iterator();
        kotlin.jvm.internal.l.e(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().close();
        }
        this.closeables.clear();
        Iterator<q> it2 = this.eventHandlers.iterator();
        while (it2.hasNext()) {
            it2.next().a();
        }
        this.eventHandlers.clear();
    }

    public final void removeCloseable$activity(AutoCloseable closeable) {
        kotlin.jvm.internal.l.f(closeable, "closeable");
        this.closeables.remove(closeable);
    }

    public final void setEnabled(boolean z2) {
        S0.g gVar;
        this.isEnabled = z2;
        for (q qVar : this.eventHandlers) {
            boolean z6 = qVar.f8499g && z2;
            if (qVar.f8496d != z6) {
                qVar.f8496d = z6;
                S0.c cVar = qVar.f8497e;
                if (cVar != null && (gVar = cVar.f3009b) != null) {
                    gVar.b();
                }
            }
        }
    }

    public void handleOnBackCancelled() {
    }
}
