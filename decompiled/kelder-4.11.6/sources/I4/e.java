package I4;

import F4.p;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import kotlin.jvm.internal.t;

/* loaded from: classes.dex */
public final class e implements k, Serializable {

    /* renamed from: S, reason: collision with root package name */
    public final k f2127S;

    /* renamed from: T, reason: collision with root package name */
    public final i f2128T;

    public e(k left, i element) {
        kotlin.jvm.internal.l.f(left, "left");
        kotlin.jvm.internal.l.f(element, "element");
        this.f2127S = left;
        this.f2128T = element;
    }

    private final void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() {
        int b2 = b();
        final k[] kVarArr = new k[b2];
        final t tVar = new t();
        q(p.f1660a, new R4.p() { // from class: I4.b
            @Override // R4.p
            public final Object invoke(Object obj, Object obj2) {
                i element = (i) obj2;
                kotlin.jvm.internal.l.f((p) obj, "<unused var>");
                kotlin.jvm.internal.l.f(element, "element");
                t tVar2 = tVar;
                int i5 = tVar2.f10557S;
                tVar2.f10557S = i5 + 1;
                kVarArr[i5] = element;
                return p.f1660a;
            }
        });
        if (tVar.f10557S == b2) {
            return new d(kVarArr);
        }
        throw new IllegalStateException("Check failed.");
    }

    public final int b() {
        int i5 = 2;
        e eVar = this;
        while (true) {
            k kVar = eVar.f2127S;
            eVar = kVar instanceof e ? (e) kVar : null;
            if (eVar == null) {
                return i5;
            }
            i5++;
        }
    }

    public final boolean equals(Object obj) {
        boolean z2;
        if (this == obj) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (eVar.b() == b()) {
                e eVar2 = this;
                while (true) {
                    i iVar = eVar2.f2128T;
                    if (!kotlin.jvm.internal.l.a(eVar.f(iVar.getKey()), iVar)) {
                        z2 = false;
                        break;
                    }
                    k kVar = eVar2.f2127S;
                    if (!(kVar instanceof e)) {
                        kotlin.jvm.internal.l.d(kVar, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                        i iVar2 = (i) kVar;
                        z2 = kotlin.jvm.internal.l.a(eVar.f(iVar2.getKey()), iVar2);
                        break;
                    }
                    eVar2 = (e) kVar;
                }
                if (z2) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // I4.k
    public final i f(j key) {
        kotlin.jvm.internal.l.f(key, "key");
        e eVar = this;
        while (true) {
            i f6 = eVar.f2128T.f(key);
            if (f6 != null) {
                return f6;
            }
            k kVar = eVar.f2127S;
            if (!(kVar instanceof e)) {
                return kVar.f(key);
            }
            eVar = (e) kVar;
        }
    }

    public final int hashCode() {
        return this.f2128T.hashCode() + this.f2127S.hashCode();
    }

    @Override // I4.k
    public final k m(k context) {
        kotlin.jvm.internal.l.f(context, "context");
        return context == l.f2130S ? this : (k) context.q(this, new c(1));
    }

    @Override // I4.k
    public final k p(j key) {
        kotlin.jvm.internal.l.f(key, "key");
        i iVar = this.f2128T;
        i f6 = iVar.f(key);
        k kVar = this.f2127S;
        if (f6 != null) {
            return kVar;
        }
        k p6 = kVar.p(key);
        return p6 == kVar ? this : p6 == l.f2130S ? iVar : new e(p6, iVar);
    }

    @Override // I4.k
    public final Object q(Object obj, R4.p pVar) {
        return pVar.invoke(this.f2127S.q(obj, pVar), this.f2128T);
    }

    public final String toString() {
        return "[" + ((String) q(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING, new c(0))) + ']';
    }
}
