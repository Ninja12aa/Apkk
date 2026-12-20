package Ie;

import java.util.Iterator;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CollectionSerializers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010&\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u0003*\u0014\b\u0003\u0010\u0005*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00042 \u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0006B%\b\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\b¢\u0006\u0004\b\u000b\u0010\f\u0082\u0001\u0001\r¨\u0006\u000e"}, d2 = {"LIe/N;", "Key", "Value", "Collection", "", "Builder", "LIe/a;", "", "LEe/b;", "keySerializer", "valueSerializer", "<init>", "(LEe/b;LEe/b;)V", "LIe/H;", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class N<Key, Value, Collection, Builder extends Map<Key, Value>> extends AbstractC0658a<Map.Entry<? extends Key, ? extends Value>, Collection, Builder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Ee.b<Key> f3268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Ee.b<Value> f3269b;

    private N(Ee.b<Key> bVar, Ee.b<Value> bVar2) {
        super(null);
        this.f3268a = bVar;
        this.f3269b = bVar2;
    }

    public /* synthetic */ N(Ee.b bVar, Ee.b bVar2, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar, bVar2);
    }

    @Override // Ee.h
    public final void d(@NotNull He.f encoder, Collection collection) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        h(collection);
        G g10 = ((H) this).f3256c;
        He.d dVarE = encoder.e(g10);
        Iterator<Map.Entry<? extends Key, ? extends Value>> itG = g(collection);
        int i10 = 0;
        while (itG.hasNext()) {
            Map.Entry<? extends Key, ? extends Value> next = itG.next();
            Key key = next.getKey();
            Value value = next.getValue();
            int i11 = i10 + 1;
            dVarE.v(g10, i10, this.f3268a, key);
            i10 += 2;
            dVarE.v(g10, i11, this.f3269b, value);
        }
        dVarE.c(g10);
    }

    @Override // Ie.AbstractC0658a
    public final void j(He.c decoder, int i10, Object obj, boolean z10) {
        int iL;
        Map builder = (Map) obj;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        int i11 = He.c.f2909a;
        G g10 = ((H) this).f3256c;
        Object objD = decoder.d(g10, i10, this.f3268a, null);
        if (z10) {
            iL = decoder.l(g10);
            if (iL != i10 + 1) {
                throw new IllegalArgumentException(android.support.v4.media.session.c.e(i10, iL, "Value must follow key in a map, index for key: ", ", returned index for value: ").toString());
            }
        } else {
            iL = i10 + 1;
        }
        boolean zContainsKey = builder.containsKey(objD);
        Ee.b<Value> bVar = this.f3269b;
        builder.put(objD, (!zContainsKey || (bVar.a().getF2488b() instanceof Ge.e)) ? decoder.d(g10, iL, bVar, null) : decoder.d(g10, iL, bVar, p174kotlin.collections.I.g(builder, objD)));
    }
}
