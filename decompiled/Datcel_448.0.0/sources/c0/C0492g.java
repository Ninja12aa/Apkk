package c0;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import x7.C1502k;
import z7.InterfaceC1572f;

/* renamed from: c0.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0492g extends B7.i implements I7.p {

    /* renamed from: a, reason: collision with root package name */
    public Iterator f9625a;

    /* renamed from: b, reason: collision with root package name */
    public Object f9626b;

    /* renamed from: c, reason: collision with root package name */
    public int f9627c;

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f9628d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f9629e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ArrayList f9630f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0492g(List list, ArrayList arrayList, InterfaceC1572f interfaceC1572f) {
        super(2, interfaceC1572f);
        this.f9629e = list;
        this.f9630f = arrayList;
    }

    @Override // B7.a
    public final InterfaceC1572f create(Object obj, InterfaceC1572f interfaceC1572f) {
        C0492g c0492g = new C0492g(this.f9629e, this.f9630f, interfaceC1572f);
        c0492g.f9628d = obj;
        return c0492g;
    }

    @Override // I7.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0492g) create(obj, (InterfaceC1572f) obj2)).invokeSuspend(C1502k.f17666a);
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        List list;
        A7.a aVar = A7.a.f168a;
        int i9 = this.f9627c;
        if (i9 == 0) {
            p8.a.B(obj);
            obj = this.f9628d;
            it = this.f9629e.iterator();
            list = this.f9630f;
        } else if (i9 == 1) {
            Object obj2 = this.f9626b;
            Iterator it2 = this.f9625a;
            List list2 = (List) this.f9628d;
            p8.a.B(obj);
            if (((Boolean) obj).booleanValue()) {
                list2.add(new C0490f(1, null));
                this.f9628d = list2;
                this.f9625a = it2;
                this.f9626b = null;
                this.f9627c = 2;
                throw null;
            }
            obj = obj2;
            it = it2;
            list = list2;
        } else {
            if (i9 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = this.f9625a;
            list = (List) this.f9628d;
            p8.a.B(obj);
        }
        if (!it.hasNext()) {
            return obj;
        }
        if (it.next() != null) {
            throw new ClassCastException();
        }
        this.f9628d = list;
        this.f9625a = it;
        this.f9626b = obj;
        this.f9627c = 1;
        throw null;
    }
}
