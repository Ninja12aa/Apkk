package m1;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private final List f30840a = new ArrayList();

    void a(u uVar) {
        this.f30840a.add(uVar);
    }

    public void b(Path path) {
        for (int size = this.f30840a.size() - 1; size >= 0; size--) {
            w1.l.b(path, (u) this.f30840a.get(size));
        }
    }
}
