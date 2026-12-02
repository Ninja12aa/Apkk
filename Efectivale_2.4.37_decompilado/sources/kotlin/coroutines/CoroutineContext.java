package kotlin.coroutines;

import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.jvm.functions.Function2;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SinceKotlin
@Metadata
/* loaded from: classes.dex */
public interface CoroutineContext {

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    /* loaded from: classes.dex */
    public interface Element extends CoroutineContext {

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        public static final class a {
            public static Object a(Element element, Object obj, Function2 function2) {
                h.f(function2, "operation");
                return function2.b(obj, element);
            }

            public static Element b(Element element, Key key) {
                h.f(key, "key");
                if (h.a(element.getKey(), key)) {
                    h.d(element, "null cannot be cast to non-null type E of kotlin.coroutines.CoroutineContext.Element.get");
                    return element;
                }
                return null;
            }
        }

        Key getKey();
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    /* loaded from: classes.dex */
    public interface Key<E extends Element> {
    }

    Object W(Object obj, Function2 function2);

    Element m(Key key);
}
