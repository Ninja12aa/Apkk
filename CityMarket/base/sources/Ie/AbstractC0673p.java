package Ie;

import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Ie.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CollectionSerializers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0004B\u0017\b\u0004\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\b\u0082\u0001\u0002\t\n¨\u0006\u000b"}, d2 = {"LIe/p;", "Element", "Collection", "Builder", "LIe/a;", "LEe/b;", "elementSerializer", "<init>", "(LEe/b;)V", "LIe/q;", "LIe/Z;", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AbstractC0673p<Element, Collection, Builder> extends AbstractC0658a<Element, Collection, Builder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Ee.b<Element> f3337a;

    private AbstractC0673p(Ee.b<Element> bVar) {
        super(null);
        this.f3337a = bVar;
    }

    public /* synthetic */ AbstractC0673p(Ee.b bVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar);
    }

    @Override // Ee.h
    public void d(@NotNull He.f encoder, Collection collection) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        int iH = h(collection);
        Ge.f fVarA = a();
        He.d dVarE = encoder.e(fVarA);
        Iterator<Element> itG = g(collection);
        for (int i10 = 0; i10 < iH; i10++) {
            dVarE.v(a(), i10, this.f3337a, itG.next());
        }
        dVarE.c(fVarA);
    }

    @Override // Ie.AbstractC0658a
    public void j(@NotNull He.c decoder, int i10, Builder builder, boolean z10) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Ge.f fVarA = a();
        int i11 = He.c.f2909a;
        m(i10, builder, decoder.d(fVarA, i10, this.f3337a, null));
    }

    public abstract void m(int i10, Object obj, Object obj2);
}
