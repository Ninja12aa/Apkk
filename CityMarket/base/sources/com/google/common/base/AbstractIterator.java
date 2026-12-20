package com.google.common.base;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractIterator<T> implements Iterator<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public State f20502a = State.NOT_READY;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public T f20503b;

    public enum State {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f20504a;

        static {
            int[] iArr = new int[State.values().length];
            f20504a = iArr;
            try {
                iArr[State.DONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20504a[State.READY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public abstract String a();

    @Override // java.util.Iterator
    public final boolean hasNext() {
        State state = this.f20502a;
        State state2 = State.FAILED;
        o.n(state != state2);
        int i10 = a.f20504a[this.f20502a.ordinal()];
        if (i10 == 1) {
            return false;
        }
        if (i10 == 2) {
            return true;
        }
        this.f20502a = state2;
        this.f20503b = (T) a();
        if (this.f20502a == State.DONE) {
            return false;
        }
        this.f20502a = State.READY;
        return true;
    }

    @Override // java.util.Iterator
    public final T next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f20502a = State.NOT_READY;
        T t10 = this.f20503b;
        this.f20503b = null;
        return t10;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
