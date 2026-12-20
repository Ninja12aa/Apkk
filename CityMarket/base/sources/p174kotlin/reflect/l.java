package p174kotlin.reflect;

import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: KProperty.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface l<T, V> extends j<V>, Function1<T, V> {

    /* JADX INFO: compiled from: KProperty.kt */
    public interface a<T, V> extends j.b<V>, Function1<T, V> {
    }

    @Override // p174kotlin.reflect.j
    @NotNull
    a<T, V> c();

    V get(T t10);
}
