package com.google.common.collect;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractIterator<T> extends l0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public State f20693a = State.NOT_READY;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public T f20694b;

    public enum State {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f20695a;

        static {
            int[] iArr = new int[State.values().length];
            f20695a = iArr;
            try {
                iArr[State.DONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20695a[State.READY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public abstract T a();

    @Override // java.util.Iterator
    public final boolean hasNext() {
        State state = this.f20693a;
        State state2 = State.FAILED;
        com.google.common.base.o.n(state != state2);
        int i10 = a.f20695a[this.f20693a.ordinal()];
        if (i10 == 1) {
            return false;
        }
        if (i10 == 2) {
            return true;
        }
        this.f20693a = state2;
        this.f20694b = a();
        if (this.f20693a == State.DONE) {
            return false;
        }
        this.f20693a = State.READY;
        return true;
    }

    @Override // java.util.Iterator
    public final T next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f20693a = State.NOT_READY;
        T t10 = this.f20694b;
        this.f20694b = null;
        return t10;
    }
}
