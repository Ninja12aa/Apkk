package okhttp3.internal.ws;

import java.io.Closeable;
import java.util.zip.Inflater;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Settings;
import okio.Source;
import okio.e;
import okio.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
@SourceDebugExtension
/* loaded from: classes.dex */
public final class MessageInflater implements Closeable {

    @NotNull
    private final e deflatedBytes = new e();

    @Nullable
    private Inflater inflater;

    @Nullable
    private s inflaterSource;
    private final boolean noContextTakeover;

    public MessageInflater(boolean z6) {
        this.noContextTakeover = z6;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        s sVar = this.inflaterSource;
        if (sVar != null) {
            sVar.close();
        }
        this.inflaterSource = null;
        this.inflater = null;
    }

    public final void inflate(@NotNull e eVar) {
        h.f(eVar, "buffer");
        if (this.deflatedBytes.size() == 0) {
            Inflater inflater = this.inflater;
            if (inflater == null) {
                inflater = new Inflater(true);
                this.inflater = inflater;
            }
            s sVar = this.inflaterSource;
            if (sVar == null) {
                sVar = new s((Source) this.deflatedBytes, inflater);
                this.inflaterSource = sVar;
            }
            if (this.noContextTakeover) {
                inflater.reset();
            }
            this.deflatedBytes.O(eVar);
            this.deflatedBytes.writeInt(Settings.DEFAULT_INITIAL_WINDOW_SIZE);
            long bytesRead = inflater.getBytesRead() + this.deflatedBytes.size();
            do {
                sVar.b(eVar, Long.MAX_VALUE);
                if (inflater.getBytesRead() >= bytesRead) {
                    break;
                }
            } while (!inflater.finished());
            if (inflater.getBytesRead() < bytesRead) {
                this.deflatedBytes.b();
                sVar.close();
                this.inflaterSource = null;
                this.inflater = null;
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Failed requirement.");
    }
}
