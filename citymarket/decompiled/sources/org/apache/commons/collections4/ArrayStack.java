package org.apache.commons.collections4;

import java.util.ArrayList;
import java.util.EmptyStackException;

@Deprecated
/* loaded from: classes3.dex */
public class ArrayStack<E> extends ArrayList<E> {
    private static final long serialVersionUID = 2130079159931574599L;

    public ArrayStack() {
    }

    public ArrayStack(int i10) {
        super(i10);
    }

    public boolean empty() {
        return isEmpty();
    }

    public E peek() {
        int size = size();
        if (size > 0) {
            return get(size - 1);
        }
        throw new EmptyStackException();
    }

    public E pop() {
        int size = size();
        if (size > 0) {
            return remove(size - 1);
        }
        throw new EmptyStackException();
    }

    public E push(E e10) {
        add(e10);
        return e10;
    }

    public int search(Object obj) {
        int i10 = 1;
        int size = size() - 1;
        while (size >= 0) {
            E e10 = get(size);
            if ((obj == null && e10 == null) || (obj != null && obj.equals(e10))) {
                return i10;
            }
            size--;
            i10++;
        }
        return -1;
    }

    public E peek(int i10) {
        int size = (size() - i10) - 1;
        if (size >= 0) {
            return get(size);
        }
        throw new EmptyStackException();
    }
}
