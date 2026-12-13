package d5;

import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import r2.AbstractC1192f;

/* renamed from: d5.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0656c implements Iterable {
    public abstract AbstractC0656c A(Iterable iterable, Object obj);

    public abstract AbstractC0656c B(Object obj);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC0656c)) {
            return false;
        }
        AbstractC0656c abstractC0656c = (AbstractC0656c) obj;
        if (!v().equals(abstractC0656c.v()) || size() != abstractC0656c.size()) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = abstractC0656c.iterator();
        while (it.hasNext()) {
            if (!((Map.Entry) it.next()).equals(it2.next())) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        int hashCode = v().hashCode();
        Iterator it = iterator();
        while (it.hasNext()) {
            hashCode = (hashCode * 31) + ((Map.Entry) it.next()).hashCode();
        }
        return hashCode;
    }

    public abstract boolean i(Object obj);

    public abstract boolean isEmpty();

    public abstract Object k(o5.c cVar);

    public abstract int size();

    public abstract Iterator t();

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("{");
        Iterator it = iterator();
        boolean z8 = true;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (z8) {
                z8 = false;
            } else {
                sb.append(", ");
            }
            sb.append("(");
            sb.append(entry.getKey());
            sb.append("=>");
            sb.append(entry.getValue());
            sb.append(")");
        }
        sb.append("};");
        return sb.toString();
    }

    public abstract Comparator v();

    public abstract Object w();

    public abstract Object x();

    public abstract Object y(Object obj);

    public abstract void z(AbstractC1192f abstractC1192f);
}
