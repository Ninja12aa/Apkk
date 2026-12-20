package p252pe;

import java.util.Iterator;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.C2986p;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.sequences.Sequence;

/* JADX INFO: compiled from: _Sequences.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final /* synthetic */ class s extends C2986p implements Function1<Sequence<Object>, Iterator<Object>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f34546a = new s();

    public s() {
        super(1, Sequence.class, "iterator", "iterator()Ljava/util/Iterator;", 0);
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Iterator<Object> invoke(Sequence<Object> sequence) {
        Sequence<Object> p10 = sequence;
        Intrinsics.checkNotNullParameter(p10, "p0");
        return p10.iterator();
    }
}
