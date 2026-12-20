package org.apache.commons.collections4.iterators;

import he.n;
import he.o;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes3.dex */
public class NodeListIterator implements Iterator<n> {
    private int index = 0;
    private final o nodeList;

    public NodeListIterator(n nVar) {
        if (nVar == null) {
            throw new NullPointerException("Node must not be null.");
        }
        this.nodeList = nVar.o0();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        o oVar = this.nodeList;
        return oVar != null && this.index < oVar.getLength();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Iterator
    public n next() {
        o oVar = this.nodeList;
        if (oVar == null || this.index >= oVar.getLength()) {
            throw new NoSuchElementException("underlying nodeList has no more elements");
        }
        o oVar2 = this.nodeList;
        int i10 = this.index;
        this.index = i10 + 1;
        return oVar2.d(i10);
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("remove() method not supported for a NodeListIterator.");
    }

    public NodeListIterator(o oVar) {
        if (oVar == null) {
            throw new NullPointerException("NodeList must not be null.");
        }
        this.nodeList = oVar;
    }
}
