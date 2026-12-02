package j$.util.stream;

import j$.util.C1206d;
import j$.util.C1207e;
import j$.util.C1208f;
import j$.util.C1209g;
import java.util.function.Predicate;

/* loaded from: classes2.dex */
public final /* synthetic */ class M implements Predicate {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10989a;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f10989a) {
            case 0:
                return ((C1207e) obj).f10882a;
            case 1:
                return ((C1208f) obj).f10885a;
            case 2:
                return ((C1209g) obj).f10888a;
            default:
                return ((C1206d) obj).f10880a != null;
        }
    }
}
