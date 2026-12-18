package tvo.webrtc;

/* loaded from: classes2.dex */
public interface Predicate<T> {
    Predicate<T> and(Predicate<? super T> predicate);

    Predicate<T> negate();

    Predicate<T> or(Predicate<? super T> predicate);

    boolean test(T t);

    /* renamed from: tvo.webrtc.Predicate$-CC, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final /* synthetic */ class CC {
        public static Predicate $default$or(final Predicate _this, final Predicate predicate) {
            return new Predicate<T>() { // from class: tvo.webrtc.Predicate.1
                @Override // tvo.webrtc.Predicate
                public /* synthetic */ Predicate and(Predicate predicate2) {
                    return CC.$default$and(this, predicate2);
                }

                @Override // tvo.webrtc.Predicate
                public /* synthetic */ Predicate negate() {
                    return CC.$default$negate(this);
                }

                @Override // tvo.webrtc.Predicate
                public /* synthetic */ Predicate or(Predicate predicate2) {
                    return CC.$default$or(this, predicate2);
                }

                @Override // tvo.webrtc.Predicate
                public boolean test(T t) {
                    return Predicate.this.test(t) || predicate.test(t);
                }
            };
        }

        public static Predicate $default$and(final Predicate _this, final Predicate predicate) {
            return new Predicate<T>() { // from class: tvo.webrtc.Predicate.2
                @Override // tvo.webrtc.Predicate
                public /* synthetic */ Predicate and(Predicate predicate2) {
                    return CC.$default$and(this, predicate2);
                }

                @Override // tvo.webrtc.Predicate
                public /* synthetic */ Predicate negate() {
                    return CC.$default$negate(this);
                }

                @Override // tvo.webrtc.Predicate
                public /* synthetic */ Predicate or(Predicate predicate2) {
                    return CC.$default$or(this, predicate2);
                }

                @Override // tvo.webrtc.Predicate
                public boolean test(T t) {
                    return Predicate.this.test(t) && predicate.test(t);
                }
            };
        }

        public static Predicate $default$negate(final Predicate _this) {
            return new Predicate<T>() { // from class: tvo.webrtc.Predicate.3
                @Override // tvo.webrtc.Predicate
                public /* synthetic */ Predicate and(Predicate predicate) {
                    return CC.$default$and(this, predicate);
                }

                @Override // tvo.webrtc.Predicate
                public /* synthetic */ Predicate negate() {
                    return CC.$default$negate(this);
                }

                @Override // tvo.webrtc.Predicate
                public /* synthetic */ Predicate or(Predicate predicate) {
                    return CC.$default$or(this, predicate);
                }

                @Override // tvo.webrtc.Predicate
                public boolean test(T t) {
                    return !Predicate.this.test(t);
                }
            };
        }
    }
}
