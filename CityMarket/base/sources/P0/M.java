package P0;

import java.io.File;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: FileStorage.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "T", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
public final class M extends Lambda implements Function0<Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ File f5625a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M(File file) {
        super(0);
        this.f5625a = file;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Unit invoke() {
        L.f5618d.getClass();
        Object obj = L.f5620f;
        File file = this.f5625a;
        synchronized (obj) {
            L.f5619e.remove(file.getAbsolutePath());
        }
        return Unit.f31176a;
    }
}
