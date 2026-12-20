package p174kotlin.reflect.jvm.internal.impl.types;

import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.reflect.jvm.internal.impl.name.c;
import p378xd.p;

/* JADX INFO: compiled from: TypeSubstitutor.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C0 implements Function1<c, Boolean> {
    @Override // p174kotlin.jvm.functions.Function1
    public final Boolean invoke(@NotNull c cVar) {
        c cVar2 = cVar;
        if (cVar2 != null) {
            return Boolean.valueOf(!cVar2.equals(p.a.f37518z));
        }
        throw new IllegalArgumentException("Argument for @NotNull parameter 'name' of kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor$1.invoke must not be null");
    }
}
