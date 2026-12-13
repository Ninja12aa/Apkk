package E0;

import android.os.Handler;
import java.util.concurrent.Executor;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.parser.ParsingReader;

/* loaded from: classes.dex */
public final /* synthetic */ class y implements Executor {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2013a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2014b;

    public /* synthetic */ y(Object obj, int i9) {
        this.f2013a = i9;
        this.f2014b = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f2013a) {
            case 0:
                ((Handler) this.f2014b).post(runnable);
                break;
            default:
                ParsingReader.lambda$new$0((Metadata) this.f2014b, runnable);
                break;
        }
    }
}
