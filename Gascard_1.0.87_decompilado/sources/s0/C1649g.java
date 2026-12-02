package s0;

import O2.J7;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function2;
import s5.C1686n;
import w5.EnumC1877a;
import x5.AbstractC1907g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: s0.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1649g extends AbstractC1907g implements Function2 {

    /* renamed from: X, reason: collision with root package name */
    public Iterator f12678X;

    /* renamed from: Y, reason: collision with root package name */
    public Object f12679Y;

    /* renamed from: Z, reason: collision with root package name */
    public int f12680Z;

    /* renamed from: a0, reason: collision with root package name */
    public /* synthetic */ Object f12681a0;

    /* renamed from: b0, reason: collision with root package name */
    public final /* synthetic */ List f12682b0;

    /* renamed from: c0, reason: collision with root package name */
    public final /* synthetic */ ArrayList f12683c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1649g(List list, ArrayList arrayList, v5.e eVar) {
        super(2, eVar);
        this.f12682b0 = list;
        this.f12683c0 = arrayList;
    }

    @Override // x5.AbstractC1901a
    public final v5.e e(Object obj, v5.e eVar) {
        C1649g c1649g = new C1649g(this.f12682b0, this.f12683c0, eVar);
        c1649g.f12681a0 = obj;
        return c1649g;
    }

    @Override // x5.AbstractC1901a
    public final Object h(Object obj) {
        Iterator it;
        List list;
        EnumC1877a enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
        int i6 = this.f12680Z;
        if (i6 != 0) {
            if (i6 != 1) {
                if (i6 == 2) {
                    it = this.f12678X;
                    list = (List) this.f12681a0;
                    J7.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                Object obj2 = this.f12679Y;
                Iterator it2 = this.f12678X;
                List list2 = (List) this.f12681a0;
                J7.b(obj);
                if (!((Boolean) obj).booleanValue()) {
                    obj = obj2;
                    it = it2;
                    list = list2;
                } else {
                    list2.add(new AbstractC1907g(1, null));
                    this.f12681a0 = list2;
                    this.f12678X = it2;
                    this.f12679Y = null;
                    this.f12680Z = 2;
                    throw null;
                }
            }
        } else {
            J7.b(obj);
            obj = this.f12681a0;
            it = this.f12682b0.iterator();
            list = this.f12683c0;
        }
        if (!it.hasNext()) {
            return obj;
        }
        if (it.next() == null) {
            this.f12681a0 = list;
            this.f12678X = it;
            this.f12679Y = obj;
            this.f12680Z = 1;
            throw null;
        }
        throw new ClassCastException();
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C1649g) e(obj, (v5.e) obj2)).h(C1686n.f12852a);
    }
}
