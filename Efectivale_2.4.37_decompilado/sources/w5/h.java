package w5;

import java.util.Iterator;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.Sequence;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class h {

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a implements Sequence {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2 f15401a;

        public a(Function2 function2) {
            this.f15401a = function2;
        }

        @Override // kotlin.sequences.Sequence
        public Iterator iterator() {
            return h.a(this.f15401a);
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
