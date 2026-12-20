package Ge;

import java.util.Iterator;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: Iterables.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002"}, d2 = {"LGe/i;", "", "kotlin-stdlib"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class i implements Iterable<f>, p219nd.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f2501a;

    public i(f fVar) {
        this.f2501a = fVar;
    }

    @Override // java.lang.Iterable
    public final Iterator<f> iterator() {
        return new h(this.f2501a);
    }
}
