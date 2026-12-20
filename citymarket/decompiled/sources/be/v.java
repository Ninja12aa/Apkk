package be;

import java.util.Iterator;
import java.util.LinkedHashMap;

/* loaded from: classes3.dex */
class v extends LinkedHashMap implements Iterable {
    v() {
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return values().iterator();
    }
}
