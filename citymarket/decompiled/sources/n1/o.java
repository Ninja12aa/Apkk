package n1;

import java.util.List;

/* loaded from: classes.dex */
public class o extends g {

    class a extends x1.c {

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ x1.b f31507d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ x1.c f31508e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ p1.b f31509f;

        a(x1.b bVar, x1.c cVar, p1.b bVar2) {
            this.f31507d = bVar;
            this.f31508e = cVar;
            this.f31509f = bVar2;
        }

        @Override // x1.c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public p1.b a(x1.b bVar) {
            this.f31507d.h(bVar.f(), bVar.a(), ((p1.b) bVar.g()).f32521a, ((p1.b) bVar.b()).f32521a, bVar.d(), bVar.c(), bVar.e());
            String str = (String) this.f31508e.a(this.f31507d);
            p1.b bVar2 = (p1.b) (bVar.c() == 1.0f ? bVar.b() : bVar.g());
            this.f31509f.a(str, bVar2.f32522b, bVar2.f32523c, bVar2.f32524d, bVar2.f32525e, bVar2.f32526f, bVar2.f32527g, bVar2.f32528h, bVar2.f32529i, bVar2.f32530j, bVar2.f32531k, bVar2.f32532l, bVar2.f32533m);
            return this.f31509f;
        }
    }

    public o(List list) {
        super(list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // n1.a
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public p1.b i(x1.a aVar, float f10) {
        Object obj;
        Object obj2;
        x1.c cVar = this.f31467e;
        if (cVar != null) {
            float f11 = aVar.f35847g;
            Float f12 = aVar.f35848h;
            float floatValue = f12 == null ? Float.MAX_VALUE : f12.floatValue();
            Object obj3 = aVar.f35842b;
            p1.b bVar = (p1.b) obj3;
            Object obj4 = aVar.f35843c;
            obj = cVar.b(f11, floatValue, bVar, obj4 == null ? (p1.b) obj3 : (p1.b) obj4, f10, d(), f());
        } else {
            if (f10 == 1.0f && (obj2 = aVar.f35843c) != null) {
                return (p1.b) obj2;
            }
            obj = aVar.f35842b;
        }
        return (p1.b) obj;
    }

    public void q(x1.c cVar) {
        super.n(new a(new x1.b(), cVar, new p1.b()));
    }
}
