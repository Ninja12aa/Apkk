package k6;

/* loaded from: classes.dex */
public final class b extends d {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f13705c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(Z5.a aVar, int i9) {
        super(aVar);
        this.f13705c = i9;
    }

    @Override // E4.g
    public final String o() {
        switch (this.f13705c) {
            case 0:
                if (((Z5.a) this.f2062a).f8176b < 48) {
                    throw V5.i.f7080c;
                }
                StringBuilder sb = new StringBuilder();
                s(8, sb);
                p2.b bVar = (p2.b) this.f2063b;
                int o8 = p2.b.o(48, 2, (Z5.a) bVar.f14912b);
                sb.append("(392");
                sb.append(o8);
                sb.append(')');
                sb.append(bVar.m(50, null).f13709c);
                return sb.toString();
            case 1:
                if (((Z5.a) this.f2062a).f8176b < 48) {
                    throw V5.i.f7080c;
                }
                StringBuilder sb2 = new StringBuilder();
                s(8, sb2);
                p2.b bVar2 = (p2.b) this.f2063b;
                int o9 = p2.b.o(48, 2, (Z5.a) bVar2.f14912b);
                sb2.append("(393");
                sb2.append(o9);
                sb2.append(')');
                int o10 = p2.b.o(50, 10, (Z5.a) bVar2.f14912b);
                if (o10 / 100 == 0) {
                    sb2.append('0');
                }
                if (o10 / 10 == 0) {
                    sb2.append('0');
                }
                sb2.append(o10);
                sb2.append(bVar2.m(60, null).f13709c);
                return sb2.toString();
            default:
                StringBuilder b9 = B.j.b("(01)");
                int length = b9.length();
                p2.b bVar3 = (p2.b) this.f2063b;
                b9.append(p2.b.o(4, 4, (Z5.a) bVar3.f14912b));
                t(b9, 8, length);
                return bVar3.l(48, b9);
        }
    }
}
