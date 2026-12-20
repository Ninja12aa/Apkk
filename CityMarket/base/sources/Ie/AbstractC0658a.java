package Ie;

import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Ie.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CollectionSerializers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\b\u0012\u0004\u0012\u00028\u00010\u0004B\t\b\u0004¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0001\u0002\u0007\b¨\u0006\t"}, d2 = {"LIe/a;", "Element", "Collection", "Builder", "LEe/b;", "<init>", "()V", "LIe/p;", "LIe/N;", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AbstractC0658a<Element, Collection, Builder> implements Ee.b<Collection> {
    private AbstractC0658a() {
    }

    public /* synthetic */ AbstractC0658a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public Collection b(@NotNull He.e decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return (Collection) i(decoder);
    }

    public abstract Builder e();

    public abstract int f(Builder builder);

    @NotNull
    public abstract Iterator<Element> g(Collection collection);

    public abstract int h(Collection collection);

    public final Object i(@NotNull He.e decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Builder builderE = e();
        int iF = f(builderE);
        He.c cVarA = decoder.a(a());
        int i10 = He.c.f2909a;
        while (true) {
            int iL = cVarA.l(a());
            if (iL == -1) {
                cVarA.c(a());
                return l(builderE);
            }
            j(cVarA, iL + iF, builderE, true);
        }
    }

    public abstract void j(@NotNull He.c cVar, int i10, Builder builder, boolean z10);

    public abstract Builder k(Collection collection);

    public abstract Collection l(Builder builder);
}
