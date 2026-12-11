package r3;

import Y2.AbstractC0483n0;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.logging.Level;

/* renamed from: r3.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1719x extends AbstractC1707k {

    /* renamed from: b0, reason: collision with root package name */
    public static final AbstractC0483n0 f11695b0;

    /* renamed from: c0, reason: collision with root package name */
    public static final Q f11696c0 = new Q(AbstractC1719x.class);

    /* renamed from: Z, reason: collision with root package name */
    public volatile Set f11697Z;

    /* renamed from: a0, reason: collision with root package name */
    public volatile int f11698a0;

    static {
        Throwable th;
        AbstractC0483n0 c1718w;
        try {
            c1718w = new C1717v(AtomicReferenceFieldUpdater.newUpdater(AbstractC1719x.class, Set.class, "Z"), AtomicIntegerFieldUpdater.newUpdater(AbstractC1719x.class, "a0"));
            th = null;
        } catch (Throwable th2) {
            th = th2;
            c1718w = new C1718w();
        }
        f11695b0 = c1718w;
        if (th != null) {
            f11696c0.a().log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
    }
}
