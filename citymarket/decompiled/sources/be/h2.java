package be;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes3.dex */
class h2 extends LinkedHashMap implements Iterable {
    @Override // java.lang.Iterable
    public Iterator iterator() {
        return values().iterator();
    }

    public List l() {
        Collection<V> values = values();
        return !values.isEmpty() ? new ArrayList(values) : Collections.emptyList();
    }
}
