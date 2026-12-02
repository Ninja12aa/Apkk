package okhttp3.internal.ws;

import java.io.Closeable;
import java.util.zip.Deflater;
import kotlin.Metadata;
import okio.Sink;
import okio.e;
import okio.f;
import okio.g;
import org.jetbrains.annotations.NotNull;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public final class MessageDeflater implements Closeable {

    @NotNull
    private final e deflatedBytes;

    @NotNull
    private final Deflater deflater;

    @NotNull
    private final g deflaterSink;
    private final boolean noContextTakeover;

    public MessageDeflater(boolean z6) {
        this.noContextTakeover = z6;
        e eVar = new e();
        this.deflatedBytes = eVar;
        Deflater deflater = new Deflater(-1, true);
        this.deflater = deflater;
        this.deflaterSink = new g((Sink) eVar, deflater);
    }

    private final boolean endsWith(e eVar, f fVar) {
        return eVar.d0(eVar.size() - fVar.z(), fVar);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.deflaterSink.close();
    }

    public final void deflate(@NotNull e eVar) {
        f fVar;
        h.f(eVar, "buffer");
        if (this.deflatedBytes.size() == 0) {
            if (this.noContextTakeover) {
                this.deflater.reset();
            }
            this.deflaterSink.write(eVar, eVar.size());
            this.deflaterSink.flush();
            e eVar2 = this.deflatedBytes;
            fVar = MessageDeflaterKt.EMPTY_DEFLATE_BLOCK;
            if (endsWith(eVar2, fVar)) {
                long size = this.deflatedBytes.size() - 4;
                e.a t02 = e.t0(this.deflatedBytes, null, 1, null);
                try {
                    t02.j(size);
                    p5.a.a(t02, null);
                } finally {
                }
            } else {
                this.deflatedBytes.writeByte(0);
            }
            e eVar3 = this.deflatedBytes;
            eVar.write(eVar3, eVar3.size());
            return;
        }
        throw new IllegalArgumentException("Failed requirement.");
    }
}
