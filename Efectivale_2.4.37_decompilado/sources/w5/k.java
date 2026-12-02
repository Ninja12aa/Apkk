package w5;

import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.Sequence;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class k extends i {

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a implements Sequence {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Iterator f15403a;

        public a(Iterator it) {
            this.f15403a = it;
        }

        @Override // kotlin.sequences.Sequence
        public Iterator iterator() {
            return this.f15403a;
        }
    }

    public static Sequence d(Iterator it) {
        s5.h.f(it, "<this>");
        return e(new a(it));
    }

    public static final Sequence e(Sequence sequence) {
        s5.h.f(sequence, "<this>");
        if (sequence instanceof w5.a) {
            return sequence;
        }
        return new w5.a(sequence);
    }

    public static Sequence f(final Object obj, Function1 function1) {
        s5.h.f(function1, "nextFunction");
        if (obj == null) {
            return c.f15391a;
        }
        return new d(new Function0() { // from class: w5.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object g6;
                g6 = k.g(obj);
                return g6;
            }
        }, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object g(Object obj) {
        return obj;
    }
}
