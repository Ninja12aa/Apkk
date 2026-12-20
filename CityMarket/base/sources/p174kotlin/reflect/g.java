package p174kotlin.reflect;

import kotlin.f;

/* JADX INFO: compiled from: KFunction.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface g<R> extends b<R>, f<R> {
    boolean isExternal();

    boolean isInfix();

    boolean isInline();

    boolean isOperator();

    @Override // p174kotlin.reflect.b
    boolean isSuspend();
}
