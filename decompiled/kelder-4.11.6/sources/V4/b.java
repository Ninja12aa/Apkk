package V4;

import F.h;
import java.util.Random;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class b extends a {

    /* renamed from: U, reason: collision with root package name */
    public final h f3551U = new h(5);

    @Override // V4.a
    public final Random b() {
        Object obj = this.f3551U.get();
        l.e(obj, "get(...)");
        return (Random) obj;
    }
}
