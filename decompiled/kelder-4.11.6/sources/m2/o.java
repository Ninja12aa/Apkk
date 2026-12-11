package m2;

import j2.C1467c;
import j2.InterfaceC1469e;
import j2.InterfaceC1471g;
import java.util.Set;

/* loaded from: classes.dex */
public final class o implements InterfaceC1471g {

    /* renamed from: a, reason: collision with root package name */
    public final Set f10909a;

    /* renamed from: b, reason: collision with root package name */
    public final j f10910b;

    /* renamed from: c, reason: collision with root package name */
    public final q f10911c;

    public o(Set set, j jVar, q qVar) {
        this.f10909a = set;
        this.f10910b = jVar;
        this.f10911c = qVar;
    }

    public final p a(String str, C1467c c1467c, InterfaceC1469e interfaceC1469e) {
        Set set = this.f10909a;
        if (set.contains(c1467c)) {
            return new p(this.f10910b, str, c1467c, interfaceC1469e, this.f10911c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", c1467c, set));
    }
}
