package org.apache.commons.collections4.list;

import java.util.List;
import org.apache.commons.collections4.Factory;

/* loaded from: classes3.dex */
public class LazyList<E> extends AbstractSerializableListDecorator<E> {
    private static final long serialVersionUID = -1708388017160694542L;
    private final Factory<? extends E> factory;

    protected LazyList(List<E> list, Factory<? extends E> factory) {
        super(list);
        if (factory == null) {
            throw new IllegalArgumentException("Factory must not be null");
        }
        this.factory = factory;
    }

    public static <E> LazyList<E> lazyList(List<E> list, Factory<? extends E> factory) {
        return new LazyList<>(list, factory);
    }

    @Override // org.apache.commons.collections4.list.AbstractListDecorator, java.util.List
    public E get(int i10) {
        int size = decorated().size();
        if (i10 < size) {
            E e10 = decorated().get(i10);
            if (e10 != null) {
                return e10;
            }
            E create = this.factory.create();
            decorated().set(i10, create);
            return create;
        }
        while (size < i10) {
            decorated().add(null);
            size++;
        }
        E create2 = this.factory.create();
        decorated().add(create2);
        return create2;
    }

    @Override // org.apache.commons.collections4.list.AbstractListDecorator, java.util.List
    public List<E> subList(int i10, int i11) {
        return new LazyList(decorated().subList(i10, i11), this.factory);
    }
}
