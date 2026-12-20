package o9;

import java.util.AbstractList;
import java.util.List;

/* loaded from: classes3.dex */
public abstract class d extends AbstractList implements List, ba.c {
    protected d() {
    }

    public abstract int l();

    public abstract Object m(int i10);

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ Object remove(int i10) {
        return m(i10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return l();
    }
}
