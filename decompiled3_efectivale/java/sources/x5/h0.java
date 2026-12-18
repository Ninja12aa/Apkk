package x5;

import java.io.Closeable;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class h0 extends r implements Closeable {

    /* renamed from: f, reason: collision with root package name */
    public static final a f15478f = new a(null);

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public static final class a extends kotlin.coroutines.b {

        /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
        /* renamed from: x5.h0$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        static final class C0174a extends s5.i implements Function1 {

            /* renamed from: b, reason: collision with root package name */
            public static final C0174a f15479b = new C0174a();

            C0174a() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final h0 invoke(CoroutineContext.Element element) {
                if (element instanceof h0) {
                    return (h0) element;
                }
                return null;
            }
        }

        public /* synthetic */ a(s5.f fVar) {
            this();
        }

        private a() {
            super(r.f15495e, C0174a.f15479b);
        }
    }
}
