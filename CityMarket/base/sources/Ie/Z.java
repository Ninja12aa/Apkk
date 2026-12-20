package Ie;

import Ie.X;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CollectionSerializers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b!\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u000e\b\u0002\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00010\u00032\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0005B\u0017\b\u0000\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"LIe/Z;", "Element", "Array", "LIe/X;", "Builder", "LIe/p;", "LEe/b;", "primitiveSerializer", "<init>", "(LEe/b;)V", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class Z<Element, Array, Builder extends X<Array>> extends AbstractC0673p<Element, Array, Builder> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Y f3295b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z(@NotNull Ee.b<Element> primitiveSerializer) {
        super(primitiveSerializer, null);
        Intrinsics.checkNotNullParameter(primitiveSerializer, "primitiveSerializer");
        this.f3295b = new Y(primitiveSerializer.a());
    }

    @Override // Ee.h, Ee.a
    @NotNull
    public final Ge.f a() {
        return this.f3295b;
    }

    @Override // Ie.AbstractC0658a, Ee.a
    public final Array b(@NotNull He.e decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return (Array) i(decoder);
    }

    @Override // Ie.AbstractC0673p, Ee.h
    public final void d(@NotNull He.f encoder, Array array) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        int iH = h(array);
        Y y10 = this.f3295b;
        He.d dVarE = encoder.e(y10);
        o(dVarE, array, iH);
        dVarE.c(y10);
    }

    @Override // Ie.AbstractC0658a
    public final Object e() {
        return k(n());
    }

    @Override // Ie.AbstractC0658a
    public final int f(Object obj) {
        X x10 = (X) obj;
        Intrinsics.checkNotNullParameter(x10, "<this>");
        return x10.getF3347b();
    }

    @Override // Ie.AbstractC0658a
    @NotNull
    public final Iterator<Element> g(Array array) {
        throw new IllegalStateException("This method lead to boxing and must not be used, use writeContents instead");
    }

    @Override // Ie.AbstractC0658a
    public final Object l(Object obj) {
        X x10 = (X) obj;
        Intrinsics.checkNotNullParameter(x10, "<this>");
        return x10.a();
    }

    @Override // Ie.AbstractC0673p
    public final void m(int i10, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((X) obj, "<this>");
        throw new IllegalStateException("This method lead to boxing and must not be used, use Builder.append instead");
    }

    public abstract Array n();

    public abstract void o(@NotNull He.d dVar, Array array, int i10);
}
