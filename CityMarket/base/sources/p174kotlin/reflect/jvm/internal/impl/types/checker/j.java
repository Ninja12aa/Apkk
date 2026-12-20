package p174kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.List;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.reflect.jvm.internal.impl.types.F0;

/* JADX INFO: loaded from: classes3.dex */
public class j implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f32764a;

    public j(n nVar) {
        this.f32764a = nVar;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        Function0<? extends List<? extends F0>> function0 = this.f32764a.f32770b;
        if (function0 != null) {
            return function0.invoke();
        }
        return null;
    }
}
