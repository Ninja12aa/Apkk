package K7;

import java.util.Random;
import kotlin.jvm.internal.k;

/* loaded from: classes.dex */
public final class b extends a {

    /* renamed from: c, reason: collision with root package name */
    public final E4.b f4114c = new E4.b(3);

    @Override // K7.a
    public final Random d() {
        Object obj = this.f4114c.get();
        k.e(obj, "get(...)");
        return (Random) obj;
    }
}
