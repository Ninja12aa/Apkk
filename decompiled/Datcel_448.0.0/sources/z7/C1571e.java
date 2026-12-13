package z7;

import I7.p;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import kotlin.jvm.internal.q;
import org.apache.tika.utils.StringUtils;
import x7.C1502k;

/* renamed from: z7.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1571e implements k, Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final k f18071a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC1575i f18072b;

    public C1571e(InterfaceC1575i element, k left) {
        kotlin.jvm.internal.k.f(left, "left");
        kotlin.jvm.internal.k.f(element, "element");
        this.f18071a = left;
        this.f18072b = element;
    }

    private final void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() {
        int a2 = a();
        final k[] kVarArr = new k[a2];
        final q qVar = new q();
        fold(C1502k.f17666a, new p() { // from class: z7.b
            @Override // I7.p
            public final Object invoke(Object obj, Object obj2) {
                InterfaceC1575i element = (InterfaceC1575i) obj2;
                kotlin.jvm.internal.k.f((C1502k) obj, "<unused var>");
                kotlin.jvm.internal.k.f(element, "element");
                q qVar2 = qVar;
                int i9 = qVar2.f13729a;
                qVar2.f13729a = i9 + 1;
                kVarArr[i9] = element;
                return C1502k.f17666a;
            }
        });
        if (qVar.f13729a == a2) {
            return new C1570d(kVarArr);
        }
        throw new IllegalStateException("Check failed.");
    }

    public final int a() {
        int i9 = 2;
        C1571e c1571e = this;
        while (true) {
            k kVar = c1571e.f18071a;
            c1571e = kVar instanceof C1571e ? (C1571e) kVar : null;
            if (c1571e == null) {
                return i9;
            }
            i9++;
        }
    }

    public final boolean equals(Object obj) {
        boolean z8;
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1571e) {
            C1571e c1571e = (C1571e) obj;
            if (c1571e.a() == a()) {
                C1571e c1571e2 = this;
                while (true) {
                    InterfaceC1575i interfaceC1575i = c1571e2.f18072b;
                    if (!kotlin.jvm.internal.k.a(c1571e.get(interfaceC1575i.getKey()), interfaceC1575i)) {
                        z8 = false;
                        break;
                    }
                    k kVar = c1571e2.f18071a;
                    if (!(kVar instanceof C1571e)) {
                        kotlin.jvm.internal.k.d(kVar, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                        InterfaceC1575i interfaceC1575i2 = (InterfaceC1575i) kVar;
                        z8 = kotlin.jvm.internal.k.a(c1571e.get(interfaceC1575i2.getKey()), interfaceC1575i2);
                        break;
                    }
                    c1571e2 = (C1571e) kVar;
                }
                if (z8) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // z7.k
    public final Object fold(Object obj, p pVar) {
        return pVar.invoke(this.f18071a.fold(obj, pVar), this.f18072b);
    }

    @Override // z7.k
    public final InterfaceC1575i get(InterfaceC1576j key) {
        kotlin.jvm.internal.k.f(key, "key");
        C1571e c1571e = this;
        while (true) {
            InterfaceC1575i interfaceC1575i = c1571e.f18072b.get(key);
            if (interfaceC1575i != null) {
                return interfaceC1575i;
            }
            k kVar = c1571e.f18071a;
            if (!(kVar instanceof C1571e)) {
                return kVar.get(key);
            }
            c1571e = (C1571e) kVar;
        }
    }

    public final int hashCode() {
        return this.f18072b.hashCode() + this.f18071a.hashCode();
    }

    @Override // z7.k
    public final k minusKey(InterfaceC1576j key) {
        kotlin.jvm.internal.k.f(key, "key");
        InterfaceC1575i interfaceC1575i = this.f18072b;
        InterfaceC1575i interfaceC1575i2 = interfaceC1575i.get(key);
        k kVar = this.f18071a;
        if (interfaceC1575i2 != null) {
            return kVar;
        }
        k minusKey = kVar.minusKey(key);
        return minusKey == kVar ? this : minusKey == l.f18074a ? interfaceC1575i : new C1571e(interfaceC1575i, minusKey);
    }

    @Override // z7.k
    public final k plus(k context) {
        kotlin.jvm.internal.k.f(context, "context");
        return context == l.f18074a ? this : (k) context.fold(this, new C1569c(1));
    }

    public final String toString() {
        return "[" + ((String) fold(StringUtils.EMPTY, new C1569c(0))) + ']';
    }
}
