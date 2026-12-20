package Ke;

import Je.AbstractC0874a;
import androidx.datastore.preferences.protobuf.C1443e;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.EmptySet;
import p174kotlin.collections.O;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TreeJsonDecoder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0012\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"LKe/y;", "LKe/c;", "LJe/a;", "json", "LJe/A;", "value", "", "polymorphicDiscriminator", "LGe/f;", "polyDescriptor", "<init>", "(LJe/a;LJe/A;Ljava/lang/String;LGe/f;)V", "kotlinx-serialization-json"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class y extends AbstractC0884c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final Je.A f4499h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public final Ge.f f4500i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4501j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f4502k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(@NotNull AbstractC0874a json, @NotNull Je.A value, @Nullable String str, @Nullable Ge.f fVar) {
        super(json, value, str, null);
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(value, "value");
        this.f4499h = value;
        this.f4500i = fVar;
    }

    public /* synthetic */ y(AbstractC0874a abstractC0874a, Je.A a10, String str, Ge.f fVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC0874a, a10, (i10 & 4) != 0 ? null : str, (i10 & 8) != 0 ? null : fVar);
    }

    @Override // Ie.O
    @NotNull
    public String S(@NotNull Ge.f descriptor, int i10) {
        Object next;
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        AbstractC0874a abstractC0874a = this.f4466d;
        t.d(descriptor, abstractC0874a);
        String strK = descriptor.k(i10);
        if (!this.f4469g.f4081l || getF4467e().f4034a.keySet().contains(strK)) {
            return strK;
        }
        Intrinsics.checkNotNullParameter(abstractC0874a, "<this>");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(abstractC0874a, "<this>");
        C0893l c0893l = abstractC0874a.f4046c;
        B.x defaultValue = new B.x(3, descriptor, abstractC0874a);
        c0893l.getClass();
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        C0893l.a<Map<String, Integer>> key = t.f4488a;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        Object value = c0893l.a(descriptor, key);
        if (value == null) {
            value = defaultValue.invoke();
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            ConcurrentHashMap concurrentHashMap = c0893l.f4483a;
            Object concurrentHashMap2 = concurrentHashMap.get(descriptor);
            if (concurrentHashMap2 == null) {
                concurrentHashMap2 = new ConcurrentHashMap(2);
                concurrentHashMap.put(descriptor, concurrentHashMap2);
            }
            ((Map) concurrentHashMap2).put(key, value);
        }
        Map map = (Map) value;
        Iterator<T> it = getF4467e().f4034a.keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Integer num = (Integer) map.get((String) next);
            if (num != null && num.intValue() == i10) {
                break;
            }
        }
        String str = (String) next;
        return str != null ? str : strK;
    }

    @Override // Ke.AbstractC0884c
    @NotNull
    public Je.h V(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return (Je.h) p174kotlin.collections.I.g(getF4467e(), tag);
    }

    @Override // Ke.AbstractC0884c, Ie.i0, He.e
    @NotNull
    public final He.c a(@NotNull Ge.f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Ge.f fVar = this.f4500i;
        if (descriptor != fVar) {
            return super.a(descriptor);
        }
        Je.h hVarW = W();
        String f2487a = fVar.getF2487a();
        if (hVarW instanceof Je.A) {
            return new y(this.f4466d, (Je.A) hVarW, this.f4468f, fVar);
        }
        StringBuilder sb2 = new StringBuilder("Expected ");
        p174kotlin.jvm.internal.K k10 = p174kotlin.jvm.internal.J.f31221a;
        sb2.append(k10.b(Je.A.class).q());
        sb2.append(", but had ");
        sb2.append(k10.b(hVarW.getClass()).q());
        sb2.append(" as the serialized body of ");
        sb2.append(f2487a);
        sb2.append(" at element: ");
        sb2.append(U());
        throw s.e(-1, sb2.toString(), hVarW.toString());
    }

    @Override // Ke.AbstractC0884c
    @NotNull
    /* JADX INFO: renamed from: a0, reason: from getter and merged with bridge method [inline-methods] */
    public Je.A getF4493h() {
        return this.f4499h;
    }

    public final boolean b0(Ge.f fVar, int i10) {
        boolean z10 = (this.f4466d.f4044a.f4075f || fVar.n(i10) || !fVar.m(i10).h()) ? false : true;
        this.f4502k = z10;
        return z10;
    }

    @Override // Ke.AbstractC0884c, Ie.i0, He.c
    public void c(@NotNull Ge.f descriptor) {
        Set setF;
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        AbstractC0874a abstractC0874a = this.f4466d;
        if (t.c(descriptor, abstractC0874a) || (descriptor.getF2488b() instanceof Ge.d)) {
            return;
        }
        t.d(descriptor, abstractC0874a);
        if (this.f4469g.f4081l) {
            Intrinsics.checkNotNullParameter(descriptor, "<this>");
            Set setB = Ie.C.b(descriptor);
            Intrinsics.checkNotNullParameter(abstractC0874a, "<this>");
            Map map = (Map) abstractC0874a.f4046c.a(descriptor, t.f4488a);
            Set setKeySet = map != null ? map.keySet() : null;
            if (setKeySet == null) {
                setKeySet = EmptySet.f31178a;
            }
            setF = O.f(setB, setKeySet);
        } else {
            Intrinsics.checkNotNullParameter(descriptor, "<this>");
            setF = Ie.C.b(descriptor);
        }
        for (String str : getF4467e().f4034a.keySet()) {
            if (!setF.contains(str) && !Intrinsics.a(str, this.f4468f)) {
                StringBuilder sbQ = C1443e.q("Encountered an unknown key '", str, "' at element: ");
                sbQ.append(U());
                sbQ.append("\nUse 'ignoreUnknownKeys = true' in 'Json {}' builder or '@JsonIgnoreUnknownKeys' annotation to ignore unknown keys.\nJSON input: ");
                sbQ.append((Object) s.g(-1, getF4467e().toString()));
                throw s.d(-1, sbQ.toString());
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x007d  */
    /* JADX WARN: Code duplicated, block: B:28:0x008f  */
    /* JADX WARN: Code duplicated, block: B:29:0x0092  */
    /* JADX WARN: Code duplicated, block: B:31:0x0095  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c8 A[SYNTHETIC] */
    public int l(@NotNull Ge.f descriptor) {
        Je.h hVar;
        String f4095c;
        Je.D d10;
        AbstractC0874a abstractC0874a;
        int iB;
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        while (this.f4501j < descriptor.getF2489c()) {
            int i10 = this.f4501j;
            this.f4501j = i10 + 1;
            String tag = P(descriptor, i10);
            int i11 = this.f4501j - 1;
            boolean z10 = false;
            this.f4502k = false;
            if (getF4467e().containsKey(tag) || b0(descriptor, i11)) {
                if (!this.f4469g.f4077h) {
                    return i11;
                }
                boolean zN = descriptor.n(i11);
                Ge.f fVarM = descriptor.m(i11);
                if (zN && !fVarM.h()) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    if (((Je.h) getF4467e().get(tag)) instanceof Je.x) {
                        continue;
                    }
                }
                if (Intrinsics.a(fVarM.getF2488b(), Ge.k.b.f2503a)) {
                    if (fVarM.h()) {
                        Intrinsics.checkNotNullParameter(tag, "tag");
                        if (!(((Je.h) getF4467e().get(tag)) instanceof Je.x)) {
                            Intrinsics.checkNotNullParameter(tag, "tag");
                            hVar = (Je.h) getF4467e().get(tag);
                            f4095c = null;
                            if (hVar instanceof Je.D) {
                                d10 = (Je.D) hVar;
                            } else {
                                d10 = null;
                            }
                            if (d10 != null) {
                                Ie.A a10 = Je.i.f4086a;
                                Intrinsics.checkNotNullParameter(d10, "<this>");
                                if (!(d10 instanceof Je.x)) {
                                    f4095c = d10.getF4095c();
                                }
                            }
                            if (f4095c == null) {
                                abstractC0874a = this.f4466d;
                                iB = t.b(fVarM, abstractC0874a, f4095c);
                                if (!abstractC0874a.f4044a.f4075f && fVarM.h()) {
                                    z10 = true;
                                }
                                if (iB == -3 || ((!zN && !z10) || b0(descriptor, i11))) {
                                }
                            }
                        }
                    } else {
                        Intrinsics.checkNotNullParameter(tag, "tag");
                        hVar = (Je.h) getF4467e().get(tag);
                        f4095c = null;
                        if (hVar instanceof Je.D) {
                            d10 = (Je.D) hVar;
                        } else {
                            d10 = null;
                        }
                        if (d10 != null) {
                            Ie.A a11 = Je.i.f4086a;
                            Intrinsics.checkNotNullParameter(d10, "<this>");
                            if (!(d10 instanceof Je.x)) {
                                f4095c = d10.getF4095c();
                            }
                        }
                        if (f4095c == null) {
                            abstractC0874a = this.f4466d;
                            iB = t.b(fVarM, abstractC0874a, f4095c);
                            if (!abstractC0874a.f4044a.f4075f) {
                                z10 = true;
                            }
                            if (iB == -3) {
                            }
                        }
                    }
                }
                return i11;
            }
        }
        return -1;
    }

    @Override // Ke.AbstractC0884c, Ie.i0, He.e
    public final boolean v() {
        return !this.f4502k && super.v();
    }
}
