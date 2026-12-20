package org.apache.commons.collections4.functors;

import java.util.Collection;
import org.apache.commons.collections4.Predicate;

/* loaded from: classes3.dex */
public final class AllPredicate<T> extends AbstractQuantifierPredicate<T> {
    private static final long serialVersionUID = -3094696765038308799L;

    public AllPredicate(Predicate<? super T>... predicateArr) {
        super(predicateArr);
    }

    public static <T> Predicate<T> allPredicate(Collection<? extends Predicate<? super T>> collection) {
        Predicate[] validate = FunctorUtils.validate(collection);
        return validate.length == 0 ? TruePredicate.truePredicate() : validate.length == 1 ? FunctorUtils.coerce(validate[0]) : new AllPredicate(validate);
    }

    @Override // org.apache.commons.collections4.Predicate
    public boolean evaluate(T t10) {
        for (Predicate<? super T> predicate : this.iPredicates) {
            if (!predicate.evaluate(t10)) {
                return false;
            }
        }
        return true;
    }

    public static <T> Predicate<T> allPredicate(Predicate<? super T>... predicateArr) {
        FunctorUtils.validate(predicateArr);
        return predicateArr.length == 0 ? TruePredicate.truePredicate() : predicateArr.length == 1 ? FunctorUtils.coerce(predicateArr[0]) : new AllPredicate(FunctorUtils.copy(predicateArr));
    }
}
