package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.annotations.Nullable;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscriptions.BasicQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import org.reactivestreams.Subscriber;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class FlowableRange extends Flowable<Integer> {
    final int end;
    final int start;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static abstract class BaseRangeSubscription extends BasicQueueSubscription<Integer> {
        private static final long serialVersionUID = -2252972430506210021L;
        volatile boolean cancelled;
        final int end;
        int index;

        BaseRangeSubscription(int i6, int i7) {
            this.index = i6;
            this.end = i7;
        }

        @Override // io.reactivex.internal.subscriptions.BasicQueueSubscription, io.reactivex.internal.fuseable.QueueSubscription, org.reactivestreams.Subscription
        public final void cancel() {
            this.cancelled = true;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final void clear() {
            this.index = this.end;
        }

        abstract void fastPath();

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final boolean isEmpty() {
            if (this.index == this.end) {
                return true;
            }
            return false;
        }

        @Override // io.reactivex.internal.subscriptions.BasicQueueSubscription, io.reactivex.internal.fuseable.QueueSubscription, org.reactivestreams.Subscription
        public final void request(long j6) {
            if (SubscriptionHelper.validate(j6) && BackpressureHelper.add(this, j6) == 0) {
                if (j6 == Long.MAX_VALUE) {
                    fastPath();
                } else {
                    slowPath(j6);
                }
            }
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        public final int requestFusion(int i6) {
            return i6 & 1;
        }

        abstract void slowPath(long j6);

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        @Nullable
        public final Integer poll() {
            int i6 = this.index;
            if (i6 == this.end) {
                return null;
            }
            this.index = i6 + 1;
            return Integer.valueOf(i6);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static final class RangeConditionalSubscription extends BaseRangeSubscription {
        private static final long serialVersionUID = 2587302975077663557L;
        final ConditionalSubscriber<? super Integer> downstream;

        RangeConditionalSubscription(ConditionalSubscriber<? super Integer> conditionalSubscriber, int i6, int i7) {
            super(i6, i7);
            this.downstream = conditionalSubscriber;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableRange.BaseRangeSubscription
        void fastPath() {
            int i6 = this.end;
            ConditionalSubscriber<? super Integer> conditionalSubscriber = this.downstream;
            for (int i7 = this.index; i7 != i6; i7++) {
                if (!this.cancelled) {
                    conditionalSubscriber.tryOnNext(Integer.valueOf(i7));
                } else {
                    return;
                }
            }
            if (this.cancelled) {
                return;
            }
            conditionalSubscriber.onComplete();
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0036, code lost:
        
            r9.index = r1;
            r10 = addAndGet(-r5);
         */
        @Override // io.reactivex.internal.operators.flowable.FlowableRange.BaseRangeSubscription
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        void slowPath(long j6) {
            int i6 = this.end;
            int i7 = this.index;
            ConditionalSubscriber<? super Integer> conditionalSubscriber = this.downstream;
            do {
                long j7 = 0;
                while (true) {
                    if (j7 != j6 && i7 != i6) {
                        if (!this.cancelled) {
                            if (conditionalSubscriber.tryOnNext(Integer.valueOf(i7))) {
                                j7++;
                            }
                            i7++;
                        } else {
                            return;
                        }
                    } else if (i7 == i6) {
                        if (!this.cancelled) {
                            conditionalSubscriber.onComplete();
                            return;
                        }
                        return;
                    } else {
                        j6 = get();
                        if (j7 == j6) {
                            break;
                        }
                    }
                }
            } while (j6 != 0);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static final class RangeSubscription extends BaseRangeSubscription {
        private static final long serialVersionUID = 2587302975077663557L;
        final Subscriber<? super Integer> downstream;

        RangeSubscription(Subscriber<? super Integer> subscriber, int i6, int i7) {
            super(i6, i7);
            this.downstream = subscriber;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableRange.BaseRangeSubscription
        void fastPath() {
            int i6 = this.end;
            Subscriber<? super Integer> subscriber = this.downstream;
            for (int i7 = this.index; i7 != i6; i7++) {
                if (!this.cancelled) {
                    subscriber.onNext(Integer.valueOf(i7));
                } else {
                    return;
                }
            }
            if (this.cancelled) {
                return;
            }
            subscriber.onComplete();
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0033, code lost:
        
            r9.index = r1;
            r10 = addAndGet(-r5);
         */
        @Override // io.reactivex.internal.operators.flowable.FlowableRange.BaseRangeSubscription
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        void slowPath(long j6) {
            int i6 = this.end;
            int i7 = this.index;
            Subscriber<? super Integer> subscriber = this.downstream;
            do {
                long j7 = 0;
                while (true) {
                    if (j7 != j6 && i7 != i6) {
                        if (!this.cancelled) {
                            subscriber.onNext(Integer.valueOf(i7));
                            j7++;
                            i7++;
                        } else {
                            return;
                        }
                    } else if (i7 == i6) {
                        if (!this.cancelled) {
                            subscriber.onComplete();
                            return;
                        }
                        return;
                    } else {
                        j6 = get();
                        if (j7 == j6) {
                            break;
                        }
                    }
                }
            } while (j6 != 0);
        }
    }

    public FlowableRange(int i6, int i7) {
        this.start = i6;
        this.end = i6 + i7;
    }

    @Override // io.reactivex.Flowable
    public void subscribeActual(Subscriber<? super Integer> subscriber) {
        if (subscriber instanceof ConditionalSubscriber) {
            subscriber.onSubscribe(new RangeConditionalSubscription((ConditionalSubscriber) subscriber, this.start, this.end));
        } else {
            subscriber.onSubscribe(new RangeSubscription(subscriber, this.start, this.end));
        }
    }
}
