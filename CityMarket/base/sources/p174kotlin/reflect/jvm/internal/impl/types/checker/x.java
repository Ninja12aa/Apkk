package p174kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.Set;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public class x implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f32785a;

    public x(Set set) {
        this.f32785a = set;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        TypeIntersector typeIntersector = TypeIntersector.f32751a;
        return "This collections cannot be empty! input types: " + CollectionsKt.N(this.f32785a, null, null, null, 0, null, 63);
    }
}
