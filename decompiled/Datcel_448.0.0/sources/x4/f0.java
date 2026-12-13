package x4;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Objects;
import java.util.Set;
import java.util.SortedMap;

/* loaded from: classes.dex */
public final class f0 extends AbstractC1465a {
    private static final long serialVersionUID = 0;

    /* renamed from: f, reason: collision with root package name */
    public transient w4.h f17548f;

    private void readObject(ObjectInputStream objectInputStream) {
        objectInputStream.defaultReadObject();
        Object readObject = objectInputStream.readObject();
        Objects.requireNonNull(readObject);
        this.f17548f = (w4.h) readObject;
        Object readObject2 = objectInputStream.readObject();
        Objects.requireNonNull(readObject2);
        Map map = (Map) readObject2;
        this.f17574d = map;
        this.f17575e = 0;
        for (Collection collection : map.values()) {
            if (collection.isEmpty()) {
                throw new IllegalArgumentException();
            }
            this.f17575e = collection.size() + this.f17575e;
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.f17548f);
        objectOutputStream.writeObject(this.f17574d);
    }

    @Override // x4.AbstractC1478n
    public final Map d() {
        Map map = this.f17574d;
        return map instanceof NavigableMap ? new C1471g(this, (NavigableMap) this.f17574d) : map instanceof SortedMap ? new C1474j(this, (SortedMap) this.f17574d) : new C1469e(this, this.f17574d);
    }

    @Override // x4.AbstractC1478n
    public final Collection e() {
        return (List) this.f17548f.get();
    }

    @Override // x4.AbstractC1478n
    public final Set f() {
        Map map = this.f17574d;
        return map instanceof NavigableMap ? new C1472h(this, (NavigableMap) this.f17574d) : map instanceof SortedMap ? new C1475k(this, (SortedMap) this.f17574d) : new C1470f(this, this.f17574d);
    }
}
