package Ee;

import Ie.AbstractC0659b;
import java.lang.annotation.Annotation;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.LazyThreadSafetyMode;
import p174kotlin.Metadata;
import p174kotlin.collections.C2978n;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.H;
import p174kotlin.collections.I;
import p174kotlin.collections.l;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.J;

/* JADX INFO: compiled from: SealedSerializer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001b\n\u0002\b\u0003\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003BI\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0014\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00060\b\u0012\u0014\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\n0\b¢\u0006\u0004\b\f\u0010\rBY\b\u0011\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0014\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00060\b\u0012\u0014\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\n0\b\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\b¢\u0006\u0004\b\f\u0010\u0010¨\u0006\u0011"}, d2 = {"LEe/f;", "", "T", "LIe/b;", "", "serialName", "Lkotlin/reflect/c;", "baseClass", "", "subclasses", "LEe/b;", "subclassSerializers", "<init>", "(Ljava/lang/String;Lkotlin/reflect/c;[Lkotlin/reflect/c;[LEe/b;)V", "", "classAnnotations", "(Ljava/lang/String;Lkotlin/reflect/c;[Lkotlin/reflect/c;[LEe/b;[Ljava/lang/annotation/Annotation;)V", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class f<T> extends AbstractC0659b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p174kotlin.reflect.c<T> f1803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final List<? extends Annotation> f1804b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Object f1805c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Map<p174kotlin.reflect.c<? extends T>, b<? extends T>> f1806d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f1807e;

    /* JADX INFO: compiled from: _Collections.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0001¨\u0006\u0002"}, d2 = {"Ee/f$a", "", "kotlin-stdlib"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Iterable f1808a;

        public a(Iterable iterable) {
            this.f1808a = iterable;
        }
    }

    public f(@NotNull String serialName, @NotNull p174kotlin.reflect.c<T> baseClass, @NotNull p174kotlin.reflect.c<? extends T>[] subclasses, @NotNull b<? extends T>[] subclassSerializers) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        Intrinsics.checkNotNullParameter(subclasses, "subclasses");
        Intrinsics.checkNotNullParameter(subclassSerializers, "subclassSerializers");
        this.f1803a = baseClass;
        this.f1804b = EmptyList.f31207a;
        this.f1805c = m.a(LazyThreadSafetyMode.PUBLICATION, new e(0, serialName, this));
        if (subclasses.length != subclassSerializers.length) {
            throw new IllegalArgumentException("All subclasses of sealed class " + baseClass.q() + " should be marked @Serializable");
        }
        Map<p174kotlin.reflect.c<? extends T>, b<? extends T>> mapN = I.n(C2978n.J(subclasses, subclassSerializers));
        this.f1806d = mapN;
        a aVar = new a(mapN.entrySet());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : aVar.f1808a) {
            String f3294c = ((b) entry.getValue()).a().getF2487a();
            Object obj = linkedHashMap.get(f3294c);
            if (obj == null) {
                linkedHashMap.containsKey(f3294c);
            }
            Map.Entry entry2 = (Map.Entry) obj;
            if (entry2 != null) {
                throw new IllegalStateException(("Multiple sealed subclasses of '" + this.f1803a + "' have the same serial name '" + f3294c + "': '" + entry2.getKey() + "', '" + entry.getKey() + '\'').toString());
            }
            linkedHashMap.put(f3294c, entry);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(H.c(linkedHashMap.size()));
        for (Map.Entry entry3 : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry3.getKey(), (b) ((Map.Entry) entry3.getValue()).getValue());
        }
        this.f1807e = linkedHashMap2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public f(@NotNull String serialName, @NotNull p174kotlin.reflect.c<T> baseClass, @NotNull p174kotlin.reflect.c<? extends T>[] subclasses, @NotNull b<? extends T>[] subclassSerializers, @NotNull Annotation[] classAnnotations) {
        this(serialName, baseClass, subclasses, subclassSerializers);
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        Intrinsics.checkNotNullParameter(subclasses, "subclasses");
        Intrinsics.checkNotNullParameter(subclassSerializers, "subclassSerializers");
        Intrinsics.checkNotNullParameter(classAnnotations, "classAnnotations");
        this.f1804b = l.b(classAnnotations);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Zc.l, java.lang.Object] */
    @Override // Ee.h, Ee.a
    @NotNull
    public final Ge.f a() {
        return (Ge.f) this.f1805c.getValue();
    }

    @Override // Ie.AbstractC0659b
    @Nullable
    public final Ee.a<T> e(@NotNull He.c decoder, @Nullable String str) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        b bVar = (b) this.f1807e.get(str);
        return bVar != null ? bVar : super.e(decoder, str);
    }

    @Override // Ie.AbstractC0659b
    @Nullable
    public final h<T> f(@NotNull He.f encoder, @NotNull T value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        b<? extends T> bVarF = this.f1806d.get(J.f31221a.b(value.getClass()));
        if (bVarF == null) {
            bVarF = super.f(encoder, value);
        }
        if (bVarF != null) {
            return bVarF;
        }
        return null;
    }

    @Override // Ie.AbstractC0659b
    @NotNull
    public final p174kotlin.reflect.c<T> g() {
        return this.f1803a;
    }
}
