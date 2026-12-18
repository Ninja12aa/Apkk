package z;

import androidx.lifecycle.ViewModelProvider;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KClass;
import s5.h;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private final List f15535a = new ArrayList();

    public final void a(KClass kClass, Function1 function1) {
        h.f(kClass, "clazz");
        h.f(function1, "initializer");
        this.f15535a.add(new d(r5.a.a(kClass), function1));
    }

    public final ViewModelProvider.Factory b() {
        d[] dVarArr = (d[]) this.f15535a.toArray(new d[0]);
        return new a((d[]) Arrays.copyOf(dVarArr, dVarArr.length));
    }
}
