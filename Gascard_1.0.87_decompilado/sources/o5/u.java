package o5;

import O2.J7;
import java.util.Set;
import s0.C1646d;
import s0.C1659q;
import s0.M;
import s0.O;
import s0.P;
import s0.X;
import s0.Y;
import s5.C1677e;
import s5.C1686n;
import v0.C1827a;
import w5.EnumC1877a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class u implements S5.e {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f12302H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ S5.e f12303L;

    public /* synthetic */ u(S5.e eVar, int i6) {
        this.f12302H = i6;
        this.f12303L = eVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a2  */
    @Override // S5.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, v5.e eVar) {
        t tVar;
        int i6;
        C1659q c1659q;
        int i7;
        switch (this.f12302H) {
            case 0:
                if (eVar instanceof t) {
                    tVar = (t) eVar;
                    int i8 = tVar.f12300X;
                    if ((i8 & Integer.MIN_VALUE) != 0) {
                        tVar.f12300X = i8 - Integer.MIN_VALUE;
                        Object obj2 = tVar.f12299Q;
                        EnumC1877a enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
                        i6 = tVar.f12300X;
                        if (i6 == 0) {
                            if (i6 == 1) {
                                J7.b(obj2);
                            } else {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        } else {
                            J7.b(obj2);
                            Set keySet = ((C1827a) obj).a().keySet();
                            tVar.f12300X = 1;
                            if (this.f12303L.c(keySet, tVar) == enumC1877a) {
                                return enumC1877a;
                            }
                        }
                        return C1686n.f12852a;
                    }
                }
                tVar = new t(this, eVar);
                Object obj22 = tVar.f12299Q;
                EnumC1877a enumC1877a2 = EnumC1877a.COROUTINE_SUSPENDED;
                i6 = tVar.f12300X;
                if (i6 == 0) {
                }
                return C1686n.f12852a;
            default:
                if (eVar instanceof C1659q) {
                    c1659q = (C1659q) eVar;
                    int i9 = c1659q.f12718X;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        c1659q.f12718X = i9 - Integer.MIN_VALUE;
                        Object obj3 = c1659q.f12717Q;
                        EnumC1877a enumC1877a3 = EnumC1877a.COROUTINE_SUSPENDED;
                        i7 = c1659q.f12718X;
                        if (i7 == 0) {
                            if (i7 == 1) {
                                J7.b(obj3);
                            } else {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        } else {
                            J7.b(obj3);
                            X x6 = (X) obj;
                            if (!(x6 instanceof P)) {
                                if (x6 instanceof C1646d) {
                                    Object obj4 = ((C1646d) x6).f12671b;
                                    c1659q.f12718X = 1;
                                    if (this.f12303L.c(obj4, c1659q) == enumC1877a3) {
                                        return enumC1877a3;
                                    }
                                } else {
                                    if (!(x6 instanceof M) && !(x6 instanceof Y) && !(x6 instanceof O)) {
                                        throw new C1677e();
                                    }
                                    throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                                }
                            } else {
                                throw ((P) x6).f12643b;
                            }
                        }
                        return C1686n.f12852a;
                    }
                }
                c1659q = new C1659q(this, eVar);
                Object obj32 = c1659q.f12717Q;
                EnumC1877a enumC1877a32 = EnumC1877a.COROUTINE_SUSPENDED;
                i7 = c1659q.f12718X;
                if (i7 == 0) {
                }
                return C1686n.f12852a;
        }
    }
}
