package io.reactivex.internal.util;

import io.reactivex.Observer;
import io.reactivex.functions.BiPredicate;
import io.reactivex.functions.Predicate;
import org.reactivestreams.Subscriber;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class AppendOnlyLinkedArrayList<T> {
    final int capacity;
    final Object[] head;
    int offset;
    Object[] tail;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface NonThrowingPredicate<T> extends Predicate<T> {
        @Override // io.reactivex.functions.Predicate
        boolean test(T t6);
    }

    public AppendOnlyLinkedArrayList(int i6) {
        this.capacity = i6;
        Object[] objArr = new Object[i6 + 1];
        this.head = objArr;
        this.tail = objArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0019, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <U> boolean accept(Subscriber<? super U> subscriber) {
        Object[] objArr = this.head;
        int i6 = this.capacity;
        while (true) {
            if (objArr == null) {
                return false;
            }
            for (int i7 = 0; i7 < i6; i7++) {
                Object[] objArr2 = objArr[i7];
                if (objArr2 == null) {
                    break;
                }
                if (NotificationLite.acceptFull(objArr2, subscriber)) {
                    return true;
                }
            }
            objArr = objArr[i6];
        }
    }

    public void add(T t6) {
        int i6 = this.capacity;
        int i7 = this.offset;
        if (i7 == i6) {
            Object[] objArr = new Object[i6 + 1];
            this.tail[i6] = objArr;
            this.tail = objArr;
            i7 = 0;
        }
        this.tail[i7] = t6;
        this.offset = i7 + 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0018, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void forEachWhile(NonThrowingPredicate<? super T> nonThrowingPredicate) {
        int i6 = this.capacity;
        for (Object[] objArr = this.head; objArr != null; objArr = (Object[]) objArr[i6]) {
            for (int i7 = 0; i7 < i6; i7++) {
                Object obj = objArr[i7];
                if (obj == null) {
                    break;
                } else {
                    if (nonThrowingPredicate.test(obj)) {
                        return;
                    }
                }
            }
        }
    }

    public void setFirst(T t6) {
        this.head[0] = t6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0019, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <U> boolean accept(Observer<? super U> observer) {
        Object[] objArr = this.head;
        int i6 = this.capacity;
        while (true) {
            if (objArr == null) {
                return false;
            }
            for (int i7 = 0; i7 < i6; i7++) {
                Object[] objArr2 = objArr[i7];
                if (objArr2 == null) {
                    break;
                }
                if (NotificationLite.acceptFull(objArr2, observer)) {
                    return true;
                }
            }
            objArr = objArr[i6];
        }
    }

    public <S> void forEachWhile(S s6, BiPredicate<? super S, ? super T> biPredicate) {
        Object[] objArr = this.head;
        int i6 = this.capacity;
        while (true) {
            for (int i7 = 0; i7 < i6; i7++) {
                Object obj = objArr[i7];
                if (obj == null || biPredicate.test(s6, obj)) {
                    return;
                }
            }
            objArr = (Object[]) objArr[i6];
        }
    }
}
