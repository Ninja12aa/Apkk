package c0;

import f0.C0712b;
import java.util.Set;
import x7.C1502k;
import z7.InterfaceC1572f;

/* renamed from: c0.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0510s implements T7.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9678a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ T7.e f9679b;

    public /* synthetic */ C0510s(T7.e eVar, int i9) {
        this.f9678a = i9;
        this.f9679b = eVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007e  */
    @Override // T7.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Object obj, InterfaceC1572f interfaceC1572f) {
        C0509r c0509r;
        int i9;
        p7.y yVar;
        int i10;
        switch (this.f9678a) {
            case 0:
                if (interfaceC1572f instanceof C0509r) {
                    c0509r = (C0509r) interfaceC1572f;
                    int i11 = c0509r.f9676b;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        c0509r.f9676b = i11 - Integer.MIN_VALUE;
                        Object obj2 = c0509r.f9675a;
                        A7.a aVar = A7.a.f168a;
                        i9 = c0509r.f9676b;
                        if (i9 != 0) {
                            p8.a.B(obj2);
                            AbstractC0495h0 abstractC0495h0 = (AbstractC0495h0) obj;
                            if (abstractC0495h0 instanceof C0481a0) {
                                throw ((C0481a0) abstractC0495h0).f9596b;
                            }
                            if (!(abstractC0495h0 instanceof C0484c)) {
                                if (abstractC0495h0 instanceof C0478Y ? true : abstractC0495h0 instanceof C0497i0) {
                                    throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                                }
                                throw new B6.b();
                            }
                            Object obj3 = ((C0484c) abstractC0495h0).f9602b;
                            c0509r.f9676b = 1;
                            if (this.f9679b.a(obj3, c0509r) == aVar) {
                                return aVar;
                            }
                        } else {
                            if (i9 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            p8.a.B(obj2);
                        }
                        return C1502k.f17666a;
                    }
                }
                c0509r = new C0509r(this, interfaceC1572f);
                Object obj22 = c0509r.f9675a;
                A7.a aVar2 = A7.a.f168a;
                i9 = c0509r.f9676b;
                if (i9 != 0) {
                }
                return C1502k.f17666a;
            default:
                if (interfaceC1572f instanceof p7.y) {
                    yVar = (p7.y) interfaceC1572f;
                    int i12 = yVar.f15097b;
                    if ((i12 & Integer.MIN_VALUE) != 0) {
                        yVar.f15097b = i12 - Integer.MIN_VALUE;
                        Object obj4 = yVar.f15096a;
                        A7.a aVar3 = A7.a.f168a;
                        i10 = yVar.f15097b;
                        if (i10 != 0) {
                            p8.a.B(obj4);
                            Set keySet = ((C0712b) obj).a().keySet();
                            yVar.f15097b = 1;
                            if (this.f9679b.a(keySet, yVar) == aVar3) {
                                return aVar3;
                            }
                        } else {
                            if (i10 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            p8.a.B(obj4);
                        }
                        return C1502k.f17666a;
                    }
                }
                yVar = new p7.y(this, interfaceC1572f);
                Object obj42 = yVar.f15096a;
                A7.a aVar32 = A7.a.f168a;
                i10 = yVar.f15097b;
                if (i10 != 0) {
                }
                return C1502k.f17666a;
        }
    }
}
