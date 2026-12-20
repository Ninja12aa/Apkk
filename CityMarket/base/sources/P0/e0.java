package P0;

import java.io.File;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: MultiProcessDataStoreFactory.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Ljava/io/File;", "it", "LP0/V;", "invoke", "(Ljava/io/File;)LP0/V;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
public final class e0 extends Lambda implements Function1<File, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p316te.G f5693a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(p316te.G g10) {
        super(1);
        this.f5693a = g10;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final V invoke(File file) {
        File it = file;
        Intrinsics.checkNotNullParameter(it, "it");
        return new Y(this.f5693a.getF15310b(), it);
    }
}
