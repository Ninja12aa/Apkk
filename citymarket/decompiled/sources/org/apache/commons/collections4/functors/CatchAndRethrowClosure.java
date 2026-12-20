package org.apache.commons.collections4.functors;

import org.apache.commons.collections4.Closure;
import org.apache.commons.collections4.FunctorException;

/* loaded from: classes3.dex */
public abstract class CatchAndRethrowClosure<E> implements Closure<E> {
    @Override // org.apache.commons.collections4.Closure
    public void execute(E e10) {
        try {
            executeAndThrow(e10);
        } catch (RuntimeException e11) {
            throw e11;
        } catch (Throwable th) {
            throw new FunctorException(th);
        }
    }

    protected abstract void executeAndThrow(E e10);
}
