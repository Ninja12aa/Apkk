package w1;

import java.util.List;
import kotlin.jvm.functions.Function2;
import s5.C1686n;
import u.RunnableC1758s;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class p extends G5.j implements Function2 {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ List f13938H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(List list) {
        super(2);
        this.f13938H = list;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        try {
            t1.s.c().execute(new RunnableC1758s((Integer) obj2, 7, this.f13938H));
        } catch (Exception unused) {
        }
        return C1686n.f12852a;
    }
}
