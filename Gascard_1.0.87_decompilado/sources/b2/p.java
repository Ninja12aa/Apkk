package b2;

import B0.RunnableC0042e;
import g2.C1004a;
import g2.InterfaceC1005b;
import java.util.HashMap;
import q2.C1567k;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final i f6222a;

    /* renamed from: b, reason: collision with root package name */
    public final String f6223b;

    /* renamed from: c, reason: collision with root package name */
    public final Y1.c f6224c;

    /* renamed from: d, reason: collision with root package name */
    public final Y1.e f6225d;

    /* renamed from: e, reason: collision with root package name */
    public final q f6226e;

    public p(i iVar, String str, Y1.c cVar, Y1.e eVar, q qVar) {
        this.f6222a = iVar;
        this.f6223b = str;
        this.f6224c = cVar;
        this.f6225d = eVar;
        this.f6226e = qVar;
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [u.f0, java.lang.Object] */
    public final void a(Y1.a aVar) {
        B1.a aVar2 = new B1.a(21);
        q qVar = this.f6226e;
        InterfaceC1005b interfaceC1005b = qVar.f6230c;
        Y1.d dVar = aVar.f5278b;
        C1567k a6 = i.a();
        i iVar = this.f6222a;
        a6.G(iVar.f6206a);
        if (dVar != null) {
            a6.f12440Q = dVar;
            a6.f12439M = iVar.f6207b;
            i g6 = a6.g();
            ?? obj = new Object();
            obj.f13244Y = new HashMap();
            obj.f13242Q = Long.valueOf(qVar.f6228a.d());
            obj.f13243X = Long.valueOf(qVar.f6229b.d());
            obj.f13239H = this.f6223b;
            obj.f13241M = new l(this.f6224c, (byte[]) this.f6225d.apply(aVar.f5277a));
            obj.f13240L = null;
            C1004a c1004a = (C1004a) interfaceC1005b;
            c1004a.f7600b.execute(new RunnableC0042e(c1004a, g6, aVar2, obj.d()));
            return;
        }
        throw new NullPointerException("Null priority");
    }
}
