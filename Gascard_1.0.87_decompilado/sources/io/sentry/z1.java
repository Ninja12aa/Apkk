package io.sentry;

import io.sentry.util.AutoClosableReentrantLock;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Queue;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class z1 implements Queue, Collection, Serializable {

    /* renamed from: H, reason: collision with root package name */
    public final C1150e f10491H;

    /* renamed from: L, reason: collision with root package name */
    public final AutoClosableReentrantLock f10492L = new Object();

    /* JADX WARN: Type inference failed for: r1v1, types: [io.sentry.util.AutoClosableReentrantLock, java.lang.Object] */
    public z1(C1150e c1150e) {
        this.f10491H = c1150e;
    }

    @Override // java.util.Queue, java.util.Collection
    public final boolean add(Object obj) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f10492L;
        autoClosableReentrantLock.a();
        try {
            boolean add = this.f10491H.add(obj);
            autoClosableReentrantLock.close();
            return add;
        } catch (Throwable th) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f10492L;
        autoClosableReentrantLock.a();
        try {
            boolean addAll = this.f10491H.addAll(collection);
            autoClosableReentrantLock.close();
            return addAll;
        } catch (Throwable th) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // java.util.Collection
    public final void clear() {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f10492L;
        autoClosableReentrantLock.a();
        try {
            this.f10491H.clear();
            autoClosableReentrantLock.close();
        } catch (Throwable th) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f10492L;
        autoClosableReentrantLock.a();
        try {
            boolean contains = this.f10491H.contains(obj);
            autoClosableReentrantLock.close();
            return contains;
        } catch (Throwable th) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f10492L;
        autoClosableReentrantLock.a();
        try {
            boolean containsAll = this.f10491H.containsAll(collection);
            autoClosableReentrantLock.close();
            return containsAll;
        } catch (Throwable th) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // java.util.Queue
    public final Object element() {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f10492L;
        autoClosableReentrantLock.a();
        try {
            Object element = this.f10491H.element();
            autoClosableReentrantLock.close();
            return element;
        } catch (Throwable th) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        AutoClosableReentrantLock autoClosableReentrantLock = this.f10492L;
        autoClosableReentrantLock.a();
        try {
            boolean equals = this.f10491H.equals(obj);
            autoClosableReentrantLock.close();
            return equals;
        } catch (Throwable th) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // java.util.Collection
    public final int hashCode() {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f10492L;
        autoClosableReentrantLock.a();
        try {
            int hashCode = this.f10491H.hashCode();
            autoClosableReentrantLock.close();
            return hashCode;
        } catch (Throwable th) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f10492L;
        autoClosableReentrantLock.a();
        try {
            boolean isEmpty = this.f10491H.isEmpty();
            autoClosableReentrantLock.close();
            return isEmpty;
        } catch (Throwable th) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return this.f10491H.iterator();
    }

    @Override // java.util.Queue
    public final boolean offer(Object obj) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f10492L;
        autoClosableReentrantLock.a();
        try {
            boolean offer = this.f10491H.offer(obj);
            autoClosableReentrantLock.close();
            return offer;
        } catch (Throwable th) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // java.util.Queue
    public final Object peek() {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f10492L;
        autoClosableReentrantLock.a();
        try {
            Object peek = this.f10491H.peek();
            autoClosableReentrantLock.close();
            return peek;
        } catch (Throwable th) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // java.util.Queue
    public final Object poll() {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f10492L;
        autoClosableReentrantLock.a();
        try {
            Object poll = this.f10491H.poll();
            autoClosableReentrantLock.close();
            return poll;
        } catch (Throwable th) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // java.util.Queue
    public final Object remove() {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f10492L;
        autoClosableReentrantLock.a();
        try {
            Object remove = this.f10491H.remove();
            autoClosableReentrantLock.close();
            return remove;
        } catch (Throwable th) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f10492L;
        autoClosableReentrantLock.a();
        try {
            boolean removeAll = this.f10491H.removeAll(collection);
            autoClosableReentrantLock.close();
            return removeAll;
        } catch (Throwable th) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f10492L;
        autoClosableReentrantLock.a();
        try {
            boolean retainAll = this.f10491H.retainAll(collection);
            autoClosableReentrantLock.close();
            return retainAll;
        } catch (Throwable th) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // java.util.Collection
    public final int size() {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f10492L;
        autoClosableReentrantLock.a();
        try {
            int size = this.f10491H.size();
            autoClosableReentrantLock.close();
            return size;
        } catch (Throwable th) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f10492L;
        autoClosableReentrantLock.a();
        try {
            Object[] array = this.f10491H.toArray();
            autoClosableReentrantLock.close();
            return array;
        } catch (Throwable th) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final String toString() {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f10492L;
        autoClosableReentrantLock.a();
        try {
            String obj = this.f10491H.toString();
            autoClosableReentrantLock.close();
            return obj;
        } catch (Throwable th) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f10492L;
        autoClosableReentrantLock.a();
        try {
            boolean remove = this.f10491H.remove(obj);
            autoClosableReentrantLock.close();
            return remove;
        } catch (Throwable th) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f10492L;
        autoClosableReentrantLock.a();
        try {
            Object[] array = this.f10491H.toArray(objArr);
            autoClosableReentrantLock.close();
            return array;
        } catch (Throwable th) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
