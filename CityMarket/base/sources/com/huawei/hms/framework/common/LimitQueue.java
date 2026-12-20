package com.huawei.hms.framework.common;

import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes3.dex */
public class LimitQueue<E> extends ConcurrentLinkedQueue<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f22873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f22874b;

    public LimitQueue(int i10) {
        this.f22874b = false;
        this.f22873a = i10;
    }

    public LimitQueue(int i10, boolean z10) {
        this.f22873a = i10;
        this.f22874b = z10;
    }

    public LimitQueue(Collection<? extends E> collection, boolean z10) {
        this(collection.size(), z10);
        addAll(collection);
    }

    @Override // java.util.concurrent.ConcurrentLinkedQueue, java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection, java.util.Queue
    public boolean add(E e10) {
        if (this.f22874b) {
            super.remove(e10);
        }
        if (super.size() >= this.f22873a) {
            super.poll();
        }
        return super.add(e10);
    }

    @Override // java.util.concurrent.ConcurrentLinkedQueue, java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public boolean addAll(Collection<? extends E> collection) {
        int size = collection.size();
        int i10 = this.f22873a;
        if (size > i10) {
            return false;
        }
        if (this.f22874b) {
            super.removeAll(collection);
        }
        for (int size2 = (collection.size() + super.size()) - i10; size2 > 0; size2--) {
            super.poll();
        }
        return super.addAll(collection);
    }

    @Override // java.util.concurrent.ConcurrentLinkedQueue, java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public void clear() {
        super.clear();
    }

    public E get(int i10) {
        Iterator<E> it = iterator();
        E next = null;
        for (int i11 = 0; i11 <= i10 && it.hasNext(); i11++) {
            next = it.next();
        }
        return next;
    }

    public int getLimit() {
        return this.f22873a;
    }

    @Override // java.util.concurrent.ConcurrentLinkedQueue, java.util.Queue
    public boolean offer(E e10) {
        if (this.f22874b) {
            super.remove(e10);
        }
        if (super.size() >= this.f22873a) {
            super.poll();
        }
        return super.offer(e10);
    }

    public E peekLast() {
        Iterator<E> it = iterator();
        E next = null;
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    @Override // java.util.concurrent.ConcurrentLinkedQueue, java.util.Queue
    public E poll() {
        return (E) super.poll();
    }

    @Override // java.util.AbstractQueue, java.util.Queue
    public E remove() {
        try {
            return (E) super.remove();
        } catch (NoSuchElementException unused) {
            Logger.w("LimitQueue", "remove failed, limitQueue is empty");
            return null;
        }
    }
}
