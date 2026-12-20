package n1;

import java.util.List;

/* loaded from: classes.dex */
public class e extends g {

    /* renamed from: i, reason: collision with root package name */
    private final r1.d f31486i;

    public e(List list) {
        super(list);
        r1.d dVar = (r1.d) ((x1.a) list.get(0)).f35842b;
        int e10 = dVar != null ? dVar.e() : 0;
        this.f31486i = new r1.d(new float[e10], new int[e10]);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // n1.a
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public r1.d i(x1.a aVar, float f10) {
        this.f31486i.f((r1.d) aVar.f35842b, (r1.d) aVar.f35843c, f10);
        return this.f31486i;
    }
}
