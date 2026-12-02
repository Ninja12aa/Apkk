package io.reactivex.internal.util;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.BooleanSupplier;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class QueueDrainHelper {
    static final long COMPLETED_MASK = Long.MIN_VALUE;
    static final long REQUESTED_MASK = Long.MAX_VALUE;

    private QueueDrainHelper() {
        throw new IllegalStateException("No instances!");
    }

    public static <T, U> boolean checkTerminated(boolean z6, boolean z7, Subscriber<?> subscriber, boolean z8, SimpleQueue<?> simpleQueue, QueueDrain<T, U> queueDrain) {
        if (queueDrain.cancelled()) {
            simpleQueue.clear();
            return true;
        }
        if (!z6) {
            return false;
        }
        if (z8) {
            if (!z7) {
                return false;
            }
            Throwable error = queueDrain.error();
            if (error != null) {
                subscriber.onError(error);
            } else {
                subscriber.onComplete();
            }
            return true;
        }
        Throwable error2 = queueDrain.error();
        if (error2 != null) {
            simpleQueue.clear();
            subscriber.onError(error2);
            return true;
        }
        if (!z7) {
            return false;
        }
        subscriber.onComplete();
        return true;
    }

    public static <T> SimpleQueue<T> createQueue(int i6) {
        if (i6 < 0) {
            return new SpscLinkedArrayQueue(-i6);
        }
        return new SpscArrayQueue(i6);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002e, code lost:
    
        r1 = r8.leave(-r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0033, code lost:
    
        if (r1 != 0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static <T, U> void drainLoop(SimplePlainQueue<T> simplePlainQueue, Observer<? super U> observer, boolean z6, Disposable disposable, ObservableQueueDrain<T, U> observableQueueDrain) {
        boolean z7;
        int i6 = 1;
        while (true) {
            SimplePlainQueue<T> simplePlainQueue2 = simplePlainQueue;
            Observer<? super U> observer2 = observer;
            boolean z8 = z6;
            Disposable disposable2 = disposable;
            ObservableQueueDrain<T, U> observableQueueDrain2 = observableQueueDrain;
            if (checkTerminated(observableQueueDrain.done(), simplePlainQueue.isEmpty(), observer2, z8, simplePlainQueue2, disposable2, observableQueueDrain2)) {
                return;
            }
            while (true) {
                boolean done = observableQueueDrain2.done();
                T poll = simplePlainQueue2.poll();
                if (poll == null) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                boolean z9 = z7;
                if (!checkTerminated(done, z7, observer2, z8, simplePlainQueue2, disposable2, observableQueueDrain2)) {
                    if (z9) {
                        break;
                    } else {
                        observableQueueDrain2.accept(observer2, poll);
                    }
                } else {
                    return;
                }
            }
            observer = observer2;
            z6 = z8;
            simplePlainQueue = simplePlainQueue2;
            disposable = disposable2;
            observableQueueDrain = observableQueueDrain2;
        }
    }

    public static <T, U> void drainMaxLoop(SimplePlainQueue<T> simplePlainQueue, Subscriber<? super U> subscriber, boolean z6, Disposable disposable, QueueDrain<T, U> queueDrain) {
        boolean z7;
        int i6 = 1;
        while (true) {
            boolean done = queueDrain.done();
            T poll = simplePlainQueue.poll();
            if (poll == null) {
                z7 = true;
            } else {
                z7 = false;
            }
            SimplePlainQueue<T> simplePlainQueue2 = simplePlainQueue;
            Subscriber<? super U> subscriber2 = subscriber;
            boolean z8 = z6;
            QueueDrain<T, U> queueDrain2 = queueDrain;
            if (checkTerminated(done, z7, subscriber2, z8, simplePlainQueue2, queueDrain2)) {
                if (disposable != null) {
                    disposable.dispose();
                    return;
                }
                return;
            }
            if (z7) {
                i6 = queueDrain2.leave(-i6);
                if (i6 == 0) {
                    return;
                }
            } else {
                long requested = queueDrain2.requested();
                if (requested != 0) {
                    if (queueDrain2.accept(subscriber2, poll) && requested != REQUESTED_MASK) {
                        queueDrain2.produced(1L);
                    }
                } else {
                    simplePlainQueue2.clear();
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    subscriber2.onError(new MissingBackpressureException("Could not emit value due to lack of requests."));
                    return;
                }
            }
            subscriber = subscriber2;
            z6 = z8;
            simplePlainQueue = simplePlainQueue2;
            queueDrain = queueDrain2;
        }
    }

    static boolean isCancelled(BooleanSupplier booleanSupplier) {
        try {
            return booleanSupplier.getAsBoolean();
        } catch (Throwable th) {
            Exceptions.throwIfFatal(th);
            return true;
        }
    }

    public static <T> void postComplete(Subscriber<? super T> subscriber, Queue<T> queue, AtomicLong atomicLong, BooleanSupplier booleanSupplier) {
        long j6;
        long j7;
        if (queue.isEmpty()) {
            subscriber.onComplete();
            return;
        }
        if (postCompleteDrain(atomicLong.get(), subscriber, queue, atomicLong, booleanSupplier)) {
            return;
        }
        do {
            j6 = atomicLong.get();
            if ((j6 & COMPLETED_MASK) == 0) {
                j7 = j6 | COMPLETED_MASK;
            } else {
                return;
            }
        } while (!atomicLong.compareAndSet(j6, j7));
        if (j6 != 0) {
            postCompleteDrain(j7, subscriber, queue, atomicLong, booleanSupplier);
        }
    }

    static <T> boolean postCompleteDrain(long j6, Subscriber<? super T> subscriber, Queue<T> queue, AtomicLong atomicLong, BooleanSupplier booleanSupplier) {
        long j7 = j6 & COMPLETED_MASK;
        while (true) {
            if (j7 != j6) {
                if (isCancelled(booleanSupplier)) {
                    return true;
                }
                T poll = queue.poll();
                if (poll == null) {
                    subscriber.onComplete();
                    return true;
                }
                subscriber.onNext(poll);
                j7++;
            } else {
                if (isCancelled(booleanSupplier)) {
                    return true;
                }
                if (queue.isEmpty()) {
                    subscriber.onComplete();
                    return true;
                }
                j6 = atomicLong.get();
                if (j6 == j7) {
                    long addAndGet = atomicLong.addAndGet(-(j7 & REQUESTED_MASK));
                    if ((REQUESTED_MASK & addAndGet) == 0) {
                        return false;
                    }
                    j7 = addAndGet & COMPLETED_MASK;
                    j6 = addAndGet;
                } else {
                    continue;
                }
            }
        }
    }

    public static <T> boolean postCompleteRequest(long j6, Subscriber<? super T> subscriber, Queue<T> queue, AtomicLong atomicLong, BooleanSupplier booleanSupplier) {
        long j7;
        long j8;
        do {
            j7 = atomicLong.get();
            j8 = REQUESTED_MASK & j7;
        } while (!atomicLong.compareAndSet(j7, BackpressureHelper.addCap(j8, j6) | (j7 & COMPLETED_MASK)));
        if (j7 == COMPLETED_MASK) {
            postCompleteDrain(j6 | COMPLETED_MASK, subscriber, queue, atomicLong, booleanSupplier);
            return true;
        }
        return false;
    }

    public static void request(Subscription subscription, int i6) {
        long j6;
        if (i6 < 0) {
            j6 = REQUESTED_MASK;
        } else {
            j6 = i6;
        }
        subscription.request(j6);
    }

    public static <T, U> boolean checkTerminated(boolean z6, boolean z7, Observer<?> observer, boolean z8, SimpleQueue<?> simpleQueue, Disposable disposable, ObservableQueueDrain<T, U> observableQueueDrain) {
        if (observableQueueDrain.cancelled()) {
            simpleQueue.clear();
            disposable.dispose();
            return true;
        }
        if (!z6) {
            return false;
        }
        if (z8) {
            if (!z7) {
                return false;
            }
            if (disposable != null) {
                disposable.dispose();
            }
            Throwable error = observableQueueDrain.error();
            if (error != null) {
                observer.onError(error);
            } else {
                observer.onComplete();
            }
            return true;
        }
        Throwable error2 = observableQueueDrain.error();
        if (error2 != null) {
            simpleQueue.clear();
            if (disposable != null) {
                disposable.dispose();
            }
            observer.onError(error2);
            return true;
        }
        if (!z7) {
            return false;
        }
        if (disposable != null) {
            disposable.dispose();
        }
        observer.onComplete();
        return true;
    }
}
