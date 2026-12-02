package io.sentry;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Queue;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.sentry.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1150e extends AbstractCollection implements Queue, Serializable {

    /* renamed from: H, reason: collision with root package name */
    public transient Object[] f9873H;

    /* renamed from: L, reason: collision with root package name */
    public transient int f9874L = 0;

    /* renamed from: M, reason: collision with root package name */
    public transient int f9875M = 0;

    /* renamed from: Q, reason: collision with root package name */
    public transient boolean f9876Q = false;

    /* renamed from: X, reason: collision with root package name */
    public final int f9877X;

    public C1150e(int i6) {
        if (i6 > 0) {
            Object[] objArr = new Object[i6];
            this.f9873H = objArr;
            this.f9877X = objArr.length;
            return;
        }
        throw new IllegalArgumentException("The size must be greater than 0");
    }

    private void readObject(ObjectInputStream objectInputStream) {
        boolean z3;
        objectInputStream.defaultReadObject();
        int i6 = this.f9877X;
        this.f9873H = new Object[i6];
        int readInt = objectInputStream.readInt();
        for (int i7 = 0; i7 < readInt; i7++) {
            this.f9873H[i7] = objectInputStream.readObject();
        }
        this.f9874L = 0;
        if (readInt == i6) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.f9876Q = z3;
        if (z3) {
            this.f9875M = 0;
        } else {
            this.f9875M = readInt;
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        C1147d c1147d = new C1147d(this);
        while (c1147d.hasNext()) {
            objectOutputStream.writeObject(c1147d.next());
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Queue
    public final boolean add(Object obj) {
        if (obj != null) {
            int size = size();
            int i6 = this.f9877X;
            if (size == i6) {
                remove();
            }
            Object[] objArr = this.f9873H;
            int i7 = this.f9875M;
            int i8 = i7 + 1;
            this.f9875M = i8;
            objArr[i7] = obj;
            if (i8 >= i6) {
                this.f9875M = 0;
            }
            if (this.f9875M == this.f9874L) {
                this.f9876Q = true;
            }
            return true;
        }
        throw new NullPointerException("Attempted to add null object to queue");
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f9876Q = false;
        this.f9874L = 0;
        this.f9875M = 0;
        Arrays.fill(this.f9873H, (Object) null);
    }

    @Override // java.util.Queue
    public final Object element() {
        if (!isEmpty()) {
            return peek();
        }
        throw new NoSuchElementException("queue is empty");
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean isEmpty() {
        if (size() == 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C1147d(this);
    }

    @Override // java.util.Queue
    public final boolean offer(Object obj) {
        add(obj);
        return true;
    }

    @Override // java.util.Queue
    public final Object peek() {
        if (isEmpty()) {
            return null;
        }
        return this.f9873H[this.f9874L];
    }

    @Override // java.util.Queue
    public final Object poll() {
        if (isEmpty()) {
            return null;
        }
        return remove();
    }

    @Override // java.util.Queue
    public final Object remove() {
        if (!isEmpty()) {
            Object[] objArr = this.f9873H;
            int i6 = this.f9874L;
            Object obj = objArr[i6];
            if (obj != null) {
                int i7 = i6 + 1;
                this.f9874L = i7;
                objArr[i6] = null;
                if (i7 >= this.f9877X) {
                    this.f9874L = 0;
                }
                this.f9876Q = false;
            }
            return obj;
        }
        throw new NoSuchElementException("queue is empty");
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        int i6 = this.f9875M;
        int i7 = this.f9874L;
        int i8 = this.f9877X;
        if (i6 < i7) {
            return (i8 - i7) + i6;
        }
        if (i6 == i7) {
            if (this.f9876Q) {
                return i8;
            }
            return 0;
        }
        return i6 - i7;
    }
}
