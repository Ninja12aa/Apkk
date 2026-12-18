package androidx.core.util;

import java.util.Objects;

/* loaded from: classes.dex */
public interface Predicate<T> {
    boolean test(T t);

    default Predicate<T> and(final Predicate<? super T> predicate) {
        Objects.requireNonNull(predicate);
        return new Predicate() { // from class: androidx.core.util.Predicate$$ExternalSyntheticLambda3
            @Override // androidx.core.util.Predicate
            public final boolean test(Object obj) {
                return Predicate.m31$r8$lambda$uZUHv8ZmP0g07RaYYSVB43_db0(Predicate.this, predicate, obj);
            }
        };
    }

    /* renamed from: $r8$lambda$uZUHv8ZmP0g07RaYY-SVB43_db0, reason: not valid java name */
    static /* synthetic */ boolean m31$r8$lambda$uZUHv8ZmP0g07RaYYSVB43_db0(Predicate predicate, Predicate predicate2, Object obj) {
        return predicate.test(obj) && predicate2.test(obj);
    }

    /* renamed from: $r8$lambda$kGvaRCl43ssAEbOtpN3jU-PWlfU, reason: not valid java name */
    static /* synthetic */ boolean m30$r8$lambda$kGvaRCl43ssAEbOtpN3jUPWlfU(Predicate predicate, Object obj) {
        return !predicate.test(obj);
    }

    default Predicate<T> negate() {
        return new Predicate() { // from class: androidx.core.util.Predicate$$ExternalSyntheticLambda4
            @Override // androidx.core.util.Predicate
            public final boolean test(Object obj) {
                return Predicate.m30$r8$lambda$kGvaRCl43ssAEbOtpN3jUPWlfU(Predicate.this, obj);
            }
        };
    }

    default Predicate<T> or(final Predicate<? super T> predicate) {
        Objects.requireNonNull(predicate);
        return new Predicate() { // from class: androidx.core.util.Predicate$$ExternalSyntheticLambda0
            @Override // androidx.core.util.Predicate
            public final boolean test(Object obj) {
                return Predicate.m29$r8$lambda$QAdXGRt3EQ4Q2LWWjQ0qP8TkFQ(Predicate.this, predicate, obj);
            }
        };
    }

    /* renamed from: $r8$lambda$QAdXGRt3EQ4Q2LWWjQ0qP8TkF-Q, reason: not valid java name */
    static /* synthetic */ boolean m29$r8$lambda$QAdXGRt3EQ4Q2LWWjQ0qP8TkFQ(Predicate predicate, Predicate predicate2, Object obj) {
        return predicate.test(obj) || predicate2.test(obj);
    }

    static <T> Predicate<T> isEqual(final Object obj) {
        if (obj == null) {
            return new Predicate() { // from class: androidx.core.util.Predicate$$ExternalSyntheticLambda1
                @Override // androidx.core.util.Predicate
                public final boolean test(Object obj2) {
                    boolean isNull;
                    isNull = Objects.isNull(obj2);
                    return isNull;
                }
            };
        }
        return new Predicate() { // from class: androidx.core.util.Predicate$$ExternalSyntheticLambda2
            @Override // androidx.core.util.Predicate
            public final boolean test(Object obj2) {
                boolean equals;
                equals = obj.equals(obj2);
                return equals;
            }
        };
    }

    static <T> Predicate<T> not(Predicate<? super T> predicate) {
        Objects.requireNonNull(predicate);
        return predicate.negate();
    }
}
