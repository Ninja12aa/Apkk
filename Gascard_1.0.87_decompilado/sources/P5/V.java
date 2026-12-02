package P5;

import g5.InterfaceC1022p;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import kotlin.jvm.functions.Function1;
import q4.C1623b;
import s5.C1686n;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class V extends G5.g implements Function1 {

    /* renamed from: b0, reason: collision with root package name */
    public final /* synthetic */ int f3768b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ V(int i6, Object obj, Class cls, String str, String str2, int i7, int i8, int i9) {
        super(i6, obj, cls, str, str2, i7, i8);
        this.f3768b0 = i9;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f3768b0) {
            case 0:
                ((W) this.f1116L).l((Throwable) obj);
                return C1686n.f12852a;
            case 1:
                C1623b c1623b = (C1623b) obj;
                ((R4.i) this.f1116L).getClass();
                if (c1623b == null) {
                    u4.b bVar = (u4.b) o4.f.c().a(u4.b.class);
                    bVar.getClass();
                    return bVar.a(u4.c.f13592d0);
                }
                return ((u4.b) o4.f.c().a(u4.b.class)).a(c1623b);
            default:
                InterfaceC1022p interfaceC1022p = (InterfaceC1022p) obj;
                G5.i.f("p0", interfaceC1022p);
                ((ActivityPluginBinding) this.f1116L).g(interfaceC1022p);
                return C1686n.f12852a;
        }
    }
}
