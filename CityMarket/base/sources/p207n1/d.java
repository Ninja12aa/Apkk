package p207n1;

import java.util.ArrayList;
import java.util.Iterator;
import p174kotlin.Metadata;
import p174kotlin.collections.p;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;
import p287s1.g;
import p287s1.k;

/* JADX INFO: compiled from: AutoClosingRoomOpenHelper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0005\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Ls1/g;", "db", "invoke", "(Ls1/g;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class d extends Lambda implements Function1<g, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b.C0421b f33455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function1<k, Object> f33456b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public d(b.C0421b c0421b, Function1<? super k, Object> function1) {
        super(1);
        this.f33455a = c0421b;
        this.f33456b = function1;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(g gVar) {
        g db2 = gVar;
        Intrinsics.checkNotNullParameter(db2, "db");
        b.C0421b c0421b = this.f33455a;
        k kVarI = db2.I(c0421b.f33447a);
        ArrayList<Object> arrayList = c0421b.f33449c;
        Iterator<Object> it = arrayList.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            it.next();
            int i11 = i10 + 1;
            if (i10 < 0) {
                p.l();
                throw null;
            }
            Object obj = arrayList.get(i10);
            if (obj == null) {
                kVarI.A0(i11);
            } else if (obj instanceof Long) {
                kVarI.X(i11, ((Number) obj).longValue());
            } else if (obj instanceof Double) {
                kVarI.N(i11, ((Number) obj).doubleValue());
            } else if (obj instanceof String) {
                kVarI.A(i11, (String) obj);
            } else if (obj instanceof byte[]) {
                kVarI.a0(i11, (byte[]) obj);
            }
            i10 = i11;
        }
        return this.f33456b.invoke(kVarI);
    }
}
