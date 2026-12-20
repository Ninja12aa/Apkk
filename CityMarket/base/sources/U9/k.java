package U9;

import java.util.List;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: FeatureManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "LU9/a;", "invoke", "()Ljava/util/List;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
public final class k extends Lambda implements Function0<List<? extends a>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f8368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r f8369b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List<String> f8370c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List<String> f8371d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(g gVar, r rVar, List<String> list, List<String> list2) {
        super(0);
        this.f8368a = gVar;
        this.f8369b = rVar;
        this.f8370c = list;
        this.f8371d = list2;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final List<? extends a> invoke() {
        g gVar = this.f8368a;
        boolean z10 = gVar.f8359d == null;
        if (z10) {
            gVar.f8359d = this.f8369b.f8381b;
        }
        return gVar.a(this.f8370c, true, this.f8371d, z10);
    }
}
