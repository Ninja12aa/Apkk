package okhttp3.internal.cache;

import g5.r;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import okio.Sink;
import okio.e;
import okio.m;
import org.jetbrains.annotations.NotNull;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public class FaultHidingSink extends m {
    private boolean hasErrors;

    @NotNull
    private final Function1<IOException, r> onException;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FaultHidingSink(@NotNull Sink sink, @NotNull Function1<? super IOException, r> function1) {
        super(sink);
        h.f(sink, "delegate");
        h.f(function1, "onException");
        this.onException = function1;
    }

    @Override // okio.m, okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            super.close();
        } catch (IOException e6) {
            this.hasErrors = true;
            this.onException.invoke(e6);
        }
    }

    @Override // okio.m, okio.Sink, java.io.Flushable
    public void flush() {
        if (this.hasErrors) {
            return;
        }
        try {
            super.flush();
        } catch (IOException e6) {
            this.hasErrors = true;
            this.onException.invoke(e6);
        }
    }

    @NotNull
    public final Function1<IOException, r> getOnException() {
        return this.onException;
    }

    @Override // okio.m, okio.Sink
    public void write(@NotNull e eVar, long j6) {
        h.f(eVar, "source");
        if (this.hasErrors) {
            eVar.skip(j6);
            return;
        }
        try {
            super.write(eVar, j6);
        } catch (IOException e6) {
            this.hasErrors = true;
            this.onException.invoke(e6);
        }
    }
}
