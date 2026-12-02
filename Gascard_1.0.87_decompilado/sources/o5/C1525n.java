package o5;

import O2.J7;
import P5.InterfaceC0599t;
import android.content.Context;
import io.sentry.C1174q;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import s0.InterfaceC1650h;
import s5.C1686n;
import w5.EnumC1877a;
import x5.AbstractC1907g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: o5.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1525n extends AbstractC1907g implements Function2 {

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ int f12273X;

    /* renamed from: Y, reason: collision with root package name */
    public Ref$ObjectRef f12274Y;

    /* renamed from: Z, reason: collision with root package name */
    public int f12275Z;

    /* renamed from: a0, reason: collision with root package name */
    public final /* synthetic */ String f12276a0;

    /* renamed from: b0, reason: collision with root package name */
    public final /* synthetic */ C1506C f12277b0;

    /* renamed from: c0, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f12278c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1525n(String str, C1506C c1506c, Ref$ObjectRef ref$ObjectRef, v5.e eVar, int i6) {
        super(2, eVar);
        this.f12273X = i6;
        this.f12276a0 = str;
        this.f12277b0 = c1506c;
        this.f12278c0 = ref$ObjectRef;
    }

    @Override // x5.AbstractC1901a
    public final v5.e e(Object obj, v5.e eVar) {
        switch (this.f12273X) {
            case 0:
                return new C1525n(this.f12276a0, this.f12277b0, this.f12278c0, eVar, 0);
            case 1:
                return new C1525n(this.f12276a0, this.f12277b0, this.f12278c0, eVar, 1);
            case 2:
                return new C1525n(this.f12276a0, this.f12277b0, this.f12278c0, eVar, 2);
            default:
                return new C1525n(this.f12276a0, this.f12277b0, this.f12278c0, eVar, 3);
        }
    }

    @Override // x5.AbstractC1901a
    public final Object h(Object obj) {
        Ref$ObjectRef ref$ObjectRef;
        Ref$ObjectRef ref$ObjectRef2;
        Ref$ObjectRef ref$ObjectRef3;
        Ref$ObjectRef ref$ObjectRef4;
        switch (this.f12273X) {
            case 0:
                EnumC1877a enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
                int i6 = this.f12275Z;
                if (i6 != 0) {
                    if (i6 == 1) {
                        ref$ObjectRef = this.f12274Y;
                        J7.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    J7.b(obj);
                    v0.c cVar = new v0.c(this.f12276a0);
                    Context context = this.f12277b0.f12233H;
                    if (context != null) {
                        C1524m c1524m = new C1524m(((InterfaceC1650h) ((C1174q) AbstractC1507D.a(context)).f10241H).M(), cVar, 0);
                        Ref$ObjectRef ref$ObjectRef5 = this.f12278c0;
                        this.f12274Y = ref$ObjectRef5;
                        this.f12275Z = 1;
                        Object c6 = S5.t.c(c1524m, this);
                        if (c6 != enumC1877a) {
                            ref$ObjectRef = ref$ObjectRef5;
                            obj = c6;
                        } else {
                            return enumC1877a;
                        }
                    } else {
                        G5.i.i("context");
                        throw null;
                    }
                }
                ref$ObjectRef.f11428H = obj;
                return C1686n.f12852a;
            case 1:
                EnumC1877a enumC1877a2 = EnumC1877a.COROUTINE_SUSPENDED;
                int i7 = this.f12275Z;
                if (i7 != 0) {
                    if (i7 == 1) {
                        ref$ObjectRef2 = this.f12274Y;
                        J7.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    J7.b(obj);
                    v0.c cVar2 = new v0.c(this.f12276a0);
                    C1506C c1506c = this.f12277b0;
                    Context context2 = c1506c.f12233H;
                    if (context2 != null) {
                        e3.m mVar = new e3.m(((InterfaceC1650h) ((C1174q) AbstractC1507D.a(context2)).f10241H).M(), cVar2, c1506c, 25);
                        Ref$ObjectRef ref$ObjectRef6 = this.f12278c0;
                        this.f12274Y = ref$ObjectRef6;
                        this.f12275Z = 1;
                        Object c7 = S5.t.c(mVar, this);
                        if (c7 != enumC1877a2) {
                            ref$ObjectRef2 = ref$ObjectRef6;
                            obj = c7;
                        } else {
                            return enumC1877a2;
                        }
                    } else {
                        G5.i.i("context");
                        throw null;
                    }
                }
                ref$ObjectRef2.f11428H = obj;
                return C1686n.f12852a;
            case 2:
                EnumC1877a enumC1877a3 = EnumC1877a.COROUTINE_SUSPENDED;
                int i8 = this.f12275Z;
                if (i8 != 0) {
                    if (i8 == 1) {
                        ref$ObjectRef3 = this.f12274Y;
                        J7.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    J7.b(obj);
                    v0.c cVar3 = new v0.c(this.f12276a0);
                    Context context3 = this.f12277b0.f12233H;
                    if (context3 != null) {
                        C1524m c1524m2 = new C1524m(((InterfaceC1650h) ((C1174q) AbstractC1507D.a(context3)).f10241H).M(), cVar3, 1);
                        Ref$ObjectRef ref$ObjectRef7 = this.f12278c0;
                        this.f12274Y = ref$ObjectRef7;
                        this.f12275Z = 1;
                        Object c8 = S5.t.c(c1524m2, this);
                        if (c8 != enumC1877a3) {
                            ref$ObjectRef3 = ref$ObjectRef7;
                            obj = c8;
                        } else {
                            return enumC1877a3;
                        }
                    } else {
                        G5.i.i("context");
                        throw null;
                    }
                }
                ref$ObjectRef3.f11428H = obj;
                return C1686n.f12852a;
            default:
                EnumC1877a enumC1877a4 = EnumC1877a.COROUTINE_SUSPENDED;
                int i9 = this.f12275Z;
                if (i9 != 0) {
                    if (i9 == 1) {
                        ref$ObjectRef4 = this.f12274Y;
                        J7.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    J7.b(obj);
                    v0.c cVar4 = new v0.c(this.f12276a0);
                    Context context4 = this.f12277b0.f12233H;
                    if (context4 != null) {
                        C1524m c1524m3 = new C1524m(((InterfaceC1650h) ((C1174q) AbstractC1507D.a(context4)).f10241H).M(), cVar4, 2);
                        Ref$ObjectRef ref$ObjectRef8 = this.f12278c0;
                        this.f12274Y = ref$ObjectRef8;
                        this.f12275Z = 1;
                        Object c9 = S5.t.c(c1524m3, this);
                        if (c9 != enumC1877a4) {
                            ref$ObjectRef4 = ref$ObjectRef8;
                            obj = c9;
                        } else {
                            return enumC1877a4;
                        }
                    } else {
                        G5.i.i("context");
                        throw null;
                    }
                }
                ref$ObjectRef4.f11428H = obj;
                return C1686n.f12852a;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC0599t interfaceC0599t = (InterfaceC0599t) obj;
        v5.e eVar = (v5.e) obj2;
        switch (this.f12273X) {
            case 0:
                return ((C1525n) e(interfaceC0599t, eVar)).h(C1686n.f12852a);
            case 1:
                return ((C1525n) e(interfaceC0599t, eVar)).h(C1686n.f12852a);
            case 2:
                return ((C1525n) e(interfaceC0599t, eVar)).h(C1686n.f12852a);
            default:
                return ((C1525n) e(interfaceC0599t, eVar)).h(C1686n.f12852a);
        }
    }
}
