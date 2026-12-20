package org.apache.commons.collections4.functors;

import java.io.Serializable;
import org.apache.commons.collections4.Equator;
import org.apache.commons.collections4.Predicate;

/* loaded from: classes3.dex */
public final class EqualPredicate<T> implements Predicate<T>, Serializable {
    private static final long serialVersionUID = 5633766978029907089L;
    private final Equator<T> equator;
    private final T iValue;

    public EqualPredicate(T t10) {
        this(t10, null);
    }

    public static <T> Predicate<T> equalPredicate(T t10) {
        return t10 == null ? NullPredicate.nullPredicate() : new EqualPredicate(t10);
    }

    @Override // org.apache.commons.collections4.Predicate
    public boolean evaluate(T t10) {
        Equator<T> equator = this.equator;
        return equator != null ? equator.equate(this.iValue, t10) : this.iValue.equals(t10);
    }

    public Object getValue() {
        return this.iValue;
    }

    public EqualPredicate(T t10, Equator<T> equator) {
        this.iValue = t10;
        this.equator = equator;
    }

    public static <T> Predicate<T> equalPredicate(T t10, Equator<T> equator) {
        return t10 == null ? NullPredicate.nullPredicate() : new EqualPredicate(t10, equator);
    }
}
