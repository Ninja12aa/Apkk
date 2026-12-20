package Ie;

import A.C0520e;
import A.C0521f;
import java.lang.annotation.Annotation;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.LazyThreadSafetyMode;
import p174kotlin.Metadata;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PluginGeneratedSerialDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0011\u0018\u00002\u00020\u00012\u00020\u0002B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"LIe/W;", "LGe/f;", "LIe/l;", "", "serialName", "LIe/z;", "generatedSerializer", "", "elementsCount", "<init>", "(Ljava/lang/String;LIe/z;I)V", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class W implements Ge.f, InterfaceC0669l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f3283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final InterfaceC0682z<?> f3284b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3285c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3286d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final String[] f3287e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final List<Annotation>[] f3288f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final boolean[] f3289g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public Object f3290h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final Object f3291i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final Object f3292j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final Object f3293k;

    public W(@NotNull String serialName, @Nullable InterfaceC0682z<?> interfaceC0682z, int i10) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        this.f3283a = serialName;
        this.f3284b = interfaceC0682z;
        this.f3285c = i10;
        this.f3286d = -1;
        String[] strArr = new String[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            strArr[i11] = "[UNINITIALIZED]";
        }
        this.f3287e = strArr;
        int i12 = this.f3285c;
        this.f3288f = new List[i12];
        this.f3289g = new boolean[i12];
        this.f3290h = p174kotlin.collections.I.f();
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.f3291i = kotlin.m.a(lazyThreadSafetyMode, new C0520e(this, 5));
        this.f3292j = kotlin.m.a(lazyThreadSafetyMode, new C0521f(this, 4));
        this.f3293k = kotlin.m.a(lazyThreadSafetyMode, new V(this, 0));
    }

    public /* synthetic */ W(String str, InterfaceC0682z interfaceC0682z, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i11 & 2) != 0 ? null : interfaceC0682z, i10);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Map] */
    @Override // Ie.InterfaceC0669l
    @NotNull
    public final Set<String> a() {
        return this.f3290h.keySet();
    }

    public final void b(@NotNull String name, boolean z10) {
        Intrinsics.checkNotNullParameter(name, "name");
        int i10 = this.f3286d + 1;
        this.f3286d = i10;
        String[] strArr = this.f3287e;
        strArr[i10] = name;
        this.f3289g[i10] = z10;
        this.f3288f[i10] = null;
        if (i10 == this.f3285c - 1) {
            HashMap map = new HashMap();
            int length = strArr.length;
            for (int i11 = 0; i11 < length; i11++) {
                map.put(strArr[i11], Integer.valueOf(i11));
            }
            this.f3290h = map;
        }
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [Zc.l, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v2, types: [Zc.l, java.lang.Object] */
    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof W) {
            Ge.f fVar = (Ge.f) obj;
            if (Intrinsics.a(this.f3283a, fVar.getF3296a()) && Arrays.equals((Ge.f[]) this.f3292j.getValue(), (Ge.f[]) ((W) obj).f3292j.getValue())) {
                int f3285c = fVar.getF2489c();
                int i10 = this.f3285c;
                if (i10 == f3285c) {
                    for (int i11 = 0; i11 < i10; i11++) {
                        if (Intrinsics.a(m(i11).getF3296a(), fVar.m(i11).getF3296a()) && Intrinsics.a(m(i11).getF2488b(), fVar.m(i11).getF2488b())) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // Ge.f
    @NotNull
    /* JADX INFO: renamed from: f */
    public final Ge.k getF2488b() {
        return Ge.l.a.f2504a;
    }

    @Override // Ge.f
    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getF3296a() {
        return this.f3283a;
    }

    @Override // Ge.f
    @NotNull
    public final List<Annotation> getAnnotations() {
        return EmptyList.f31207a;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Zc.l, java.lang.Object] */
    public int hashCode() {
        return ((Number) this.f3293k.getValue()).intValue();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    @Override // Ge.f
    public final int i(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Integer num = (Integer) this.f3290h.get(name);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // Ge.f
    /* JADX INFO: renamed from: j, reason: from getter */
    public final int getF2489c() {
        return this.f3285c;
    }

    @Override // Ge.f
    @NotNull
    public final String k(int i10) {
        return this.f3287e[i10];
    }

    @Override // Ge.f
    @NotNull
    public final List<Annotation> l(int i10) {
        List<Annotation> list = this.f3288f[i10];
        return list == null ? EmptyList.f31207a : list;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Zc.l, java.lang.Object] */
    @Override // Ge.f
    @NotNull
    public final Ge.f m(int i10) {
        return ((Ee.b[]) this.f3291i.getValue())[i10].a();
    }

    @Override // Ge.f
    public final boolean n(int i10) {
        return this.f3289g[i10];
    }

    @NotNull
    public final String toString() {
        return C.e(this);
    }
}
