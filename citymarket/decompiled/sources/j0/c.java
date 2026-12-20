package j0;

import aa.k;
import androidx.lifecycle.j0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import z9.l;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    private final List f29490a = new ArrayList();

    public final void a(fa.b bVar, l lVar) {
        k.f(bVar, "clazz");
        k.f(lVar, "initializer");
        this.f29490a.add(new f(y9.a.a(bVar), lVar));
    }

    public final j0.b b() {
        f[] fVarArr = (f[]) this.f29490a.toArray(new f[0]);
        return new b((f[]) Arrays.copyOf(fVarArr, fVarArr.length));
    }
}
