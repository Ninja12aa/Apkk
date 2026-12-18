package w5;

import java.util.Iterator;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.Sequence;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class h {

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public static final class a implements Sequence {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2 f15387a;

        public a(Function2 function2) {
            this.f15387a = function2;
        }

        @Override // kotlin.sequences.Sequence
        public Iterator iterator() {
            return h.a(this.f15387a);
        }
    }

    public static final Iterator a(Function2 function2) {
        s5.h.f(function2, "block");
        e eVar = new e();
        eVar.e(k5.b.a(function2, eVar, eVar));
        return eVar;
    }

    public static Sequence b(Function2 function2) {
        s5.h.f(function2, "block");
        return new a(function2);
    }
}
