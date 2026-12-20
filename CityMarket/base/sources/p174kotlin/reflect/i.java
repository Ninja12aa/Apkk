package p174kotlin.reflect;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: KProperty.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface i<T, V> extends l<T, V>, h<V> {

    /* JADX INFO: compiled from: KProperty.kt */
    public interface a<T, V> extends h.a<V>, Function2<T, V, Unit> {
    }

    @Override // p174kotlin.reflect.h
    @NotNull
    a<T, V> g();
}
