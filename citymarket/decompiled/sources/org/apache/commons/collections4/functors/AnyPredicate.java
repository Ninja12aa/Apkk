package org.apache.commons.collections4.functors;

import java.util.Collection;
import org.apache.commons.collections4.Predicate;

/* loaded from: classes3.dex */
public final class AnyPredicate<T> extends AbstractQuantifierPredicate<T> {
    private static final long serialVersionUID = 7429999530934647542L;

    public AnyPredicate(Predicate<? super T>... predicateArr) {
        super(predicateArr);
    }

    public static <T> Predicate<T> anyPredicate(Collection<? extends Predicate<? super T>> collection) {
        Predicate<T>[] validate = FunctorUtils.validate(collection);
        return validate.length == 0 ? FalsePredicate.falsePredicate() : validate.length == 1 ? validate[0] : new AnyPredicate(validate);
    }

    @Override // org.apache.commons.collections4.Predicate
    public boolean evaluate(T t10) {
        for (Predicate<? super T> predicate : this.iPredicates) {
            if (predicate.evaluate(t10)) {
                return true;
            }
        }
        return false;
    }

    public static <T> Predicate<T> anyPredicate(Predicate<? super T>... predicateArr) {
        FunctorUtils.validate(predicateArr);
        return predicateArr.length == 0 ? FalsePredicate.falsePredicate() : predicateArr.length == 1 ? (Predicate<T>) predicateArr[0] : new AnyPredicate(FunctorUtils.copy(predicateArr));
    }
}
