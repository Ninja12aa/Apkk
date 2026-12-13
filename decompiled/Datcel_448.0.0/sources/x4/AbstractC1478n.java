package x4;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: x4.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1478n extends AbstractC1481q implements Serializable {
    private static final long serialVersionUID = 2447537837011683357L;

    /* renamed from: d, reason: collision with root package name */
    public transient Map f17574d;

    /* renamed from: e, reason: collision with root package name */
    public transient int f17575e;

    public final void c() {
        Iterator it = this.f17574d.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        this.f17574d.clear();
        this.f17575e = 0;
    }

    public abstract Map d();

    public abstract Collection e();

    public abstract Set f();
}
