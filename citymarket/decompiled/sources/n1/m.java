package n1;

import android.graphics.Path;
import java.util.List;
import m1.s;

/* loaded from: classes.dex */
public class m extends a {

    /* renamed from: i, reason: collision with root package name */
    private final r1.n f31498i;

    /* renamed from: j, reason: collision with root package name */
    private final Path f31499j;

    /* renamed from: k, reason: collision with root package name */
    private List f31500k;

    public m(List list) {
        super(list);
        this.f31498i = new r1.n();
        this.f31499j = new Path();
    }

    @Override // n1.a
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public Path i(x1.a aVar, float f10) {
        this.f31498i.c((r1.n) aVar.f35842b, (r1.n) aVar.f35843c, f10);
        r1.n nVar = this.f31498i;
        List list = this.f31500k;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                nVar = ((s) this.f31500k.get(size)).h(nVar);
            }
        }
        w1.k.h(nVar, this.f31499j);
        return this.f31499j;
    }

    public void q(List list) {
        this.f31500k = list;
    }
}
