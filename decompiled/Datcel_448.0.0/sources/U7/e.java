package U7;

import Q7.E;
import java.util.ArrayList;
import x7.C1502k;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public abstract class e implements i {

    /* renamed from: a, reason: collision with root package name */
    public final z7.k f6858a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6859b;

    /* renamed from: c, reason: collision with root package name */
    public final S7.a f6860c;

    public e(z7.k kVar, int i9, S7.a aVar) {
        this.f6858a = kVar;
        this.f6859b = i9;
        this.f6860c = aVar;
    }

    @Override // U7.i
    public final T7.d C(z7.k kVar, int i9, S7.a aVar) {
        z7.k kVar2 = this.f6858a;
        z7.k plus = kVar.plus(kVar2);
        S7.a aVar2 = S7.a.f6302a;
        S7.a aVar3 = this.f6860c;
        int i10 = this.f6859b;
        if (aVar == aVar2) {
            if (i10 != -3) {
                if (i9 != -3) {
                    if (i10 != -2) {
                        if (i9 != -2) {
                            i9 += i10;
                            if (i9 < 0) {
                                i9 = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
                            }
                        }
                    }
                }
                i9 = i10;
            }
            aVar = aVar3;
        }
        return (kotlin.jvm.internal.k.a(plus, kVar2) && i9 == i10 && aVar == aVar3) ? this : b(plus, i9, aVar);
    }

    @Override // T7.d
    public Object E(T7.e eVar, InterfaceC1572f interfaceC1572f) {
        Object e9 = E.e(new c(eVar, this, null), interfaceC1572f);
        return e9 == A7.a.f168a ? e9 : C1502k.f17666a;
    }

    public abstract Object a(S7.r rVar, InterfaceC1572f interfaceC1572f);

    public abstract e b(z7.k kVar, int i9, S7.a aVar);

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        z7.l lVar = z7.l.f18074a;
        z7.k kVar = this.f6858a;
        if (kVar != lVar) {
            arrayList.add("context=" + kVar);
        }
        int i9 = this.f6859b;
        if (i9 != -3) {
            arrayList.add("capacity=" + i9);
        }
        S7.a aVar = S7.a.f6302a;
        S7.a aVar2 = this.f6860c;
        if (aVar2 != aVar) {
            arrayList.add("onBufferOverflow=" + aVar2);
        }
        return getClass().getSimpleName() + '[' + y7.g.T(arrayList, ", ", null, null, null, 62) + ']';
    }
}
