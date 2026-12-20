package h8;

import aa.k;
import java.util.Collection;

/* loaded from: classes3.dex */
public final class d extends a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Class cls, Collection collection) {
        super(cls.getSimpleName() + " configuration selector couldn't select a value. Supported parameters: " + collection, null, 2, null);
        k.g(cls, "klass");
        k.g(collection, "supportedParameters");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(String str, ea.a aVar) {
        super(str + " configuration selector couldn't select a value. Supported parameters from: " + aVar.l() + " to " + aVar.m() + '.', null, 2, null);
        k.g(str, "configurationName");
        k.g(aVar, "supportedRange");
    }
}
