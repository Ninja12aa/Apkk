package b2;

import java.util.Set;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class o implements Y1.f {

    /* renamed from: a, reason: collision with root package name */
    public final Set f6219a;

    /* renamed from: b, reason: collision with root package name */
    public final i f6220b;

    /* renamed from: c, reason: collision with root package name */
    public final q f6221c;

    public o(Set set, i iVar, q qVar) {
        this.f6219a = set;
        this.f6220b = iVar;
        this.f6221c = qVar;
    }

    public final p a(String str, Y1.c cVar, Y1.e eVar) {
        Set set = this.f6219a;
        if (set.contains(cVar)) {
            return new p(this.f6220b, str, cVar, eVar, this.f6221c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", cVar, set));
    }
}
