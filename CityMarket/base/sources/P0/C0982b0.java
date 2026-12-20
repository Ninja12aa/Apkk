package P0;

import java.io.File;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: P0.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MultiProcessCoordinator.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Ljava/io/File;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
public final class C0982b0 extends Lambda implements Function0<File> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Y f5679a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0982b0(Y y10) {
        super(0);
        this.f5679a = y10;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final File invoke() {
        Y y10 = this.f5679a;
        File file = new File(y10.f5665b.getAbsolutePath() + y10.f5668e);
        Y.f(y10, file);
        return file;
    }
}
