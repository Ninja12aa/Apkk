package kotlin.reflect;

import g5.r;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KMutableProperty;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public interface KMutableProperty0<V> extends KProperty0<V>, KMutableProperty<V> {

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    /* loaded from: classes.dex */
    public interface Setter<V> extends KMutableProperty.Setter<V>, Function1<V, r> {
    }
}
