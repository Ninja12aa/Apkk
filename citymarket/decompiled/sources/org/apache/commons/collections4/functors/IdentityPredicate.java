package org.apache.commons.collections4.functors;

import java.io.Serializable;
import org.apache.commons.collections4.Predicate;

/* loaded from: classes3.dex */
public final class IdentityPredicate<T> implements Predicate<T>, Serializable {
    private static final long serialVersionUID = -89901658494523293L;
    private final T iValue;

    public IdentityPredicate(T t10) {
        this.iValue = t10;
    }

    public static <T> Predicate<T> identityPredicate(T t10) {
        return t10 == null ? NullPredicate.nullPredicate() : new IdentityPredicate(t10);
    }

    @Override // org.apache.commons.collections4.Predicate
    public boolean evaluate(T t10) {
        return this.iValue == t10;
    }

    public T getValue() {
        return this.iValue;
    }
}
