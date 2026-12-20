package org.apache.commons.collections4.functors;

import java.util.Collection;
import org.apache.commons.collections4.Predicate;

/* loaded from: classes3.dex */
public final class NonePredicate<T> extends AbstractQuantifierPredicate<T> {
    private static final long serialVersionUID = 2007613066565892961L;

    public NonePredicate(Predicate<? super T>... predicateArr) {
        super(predicateArr);
    }

    public static <T> Predicate<T> nonePredicate(Collection<? extends Predicate<? super T>> collection) {
        Predicate[] validate = FunctorUtils.validate(collection);
        return validate.length == 0 ? TruePredicate.truePredicate() : new NonePredicate(validate);
    }

    @Override // org.apache.commons.collections4.Predicate
    public boolean evaluate(T t10) {
        for (Predicate<? super T> predicate : this.iPredicates) {
            if (predicate.evaluate(t10)) {
                return false;
            }
        }
        return true;
    }

    public static <T> Predicate<T> nonePredicate(Predicate<? super T>... predicateArr) {
        FunctorUtils.validate(predicateArr);
        return predicateArr.length == 0 ? TruePredicate.truePredicate() : new NonePredicate(FunctorUtils.copy(predicateArr));
    }
}
