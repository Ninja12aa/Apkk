package h8;

import aa.k;
import java.util.Collection;

/* loaded from: classes3.dex */
public final class b extends a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Object obj, Class cls, ea.a aVar) {
        super(cls.getSimpleName() + " configuration selector selected value " + obj + ". However it's not in the supported set of values. Supported parameters from: " + aVar.l() + " to " + aVar.m() + '.', null, 2, null);
        k.g(obj, "value");
        k.g(cls, "klass");
        k.g(aVar, "supportedRange");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Object obj, Class cls, Collection collection) {
        super(cls.getSimpleName() + " configuration selector selected value " + obj + ". However it's not in the supported set of values. Supported parameters: " + collection, null, 2, null);
        k.g(obj, "value");
        k.g(cls, "klass");
        k.g(collection, "supportedParameters");
    }
}
