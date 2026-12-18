package okhttp3.internal.http;

import a6.v;
import a6.z;
import g5.r;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.BufferedSink;
import okio.j0;
import okio.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p5.a;
import s5.h;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@Metadata
@SourceDebugExtension
/* loaded from: classes.dex */
public final class GzipRequestBody extends z {

    @NotNull
    private final z delegate;

    public GzipRequestBody(@NotNull z zVar) {
        h.f(zVar, "delegate");
        this.delegate = zVar;
    }

    @Override // a6.z
    public long contentLength() {
        return -1L;
    }

    @Override // a6.z
    @Nullable
    public v contentType() {
        return this.delegate.contentType();
    }

    @NotNull
    public final z getDelegate() {
        return this.delegate;
    }

    @Override // a6.z
    public boolean isOneShot() {
        return this.delegate.isOneShot();
    }

    @Override // a6.z
    public void writeTo(@NotNull BufferedSink bufferedSink) {
        h.f(bufferedSink, "sink");
        BufferedSink b7 = j0.b(new p(bufferedSink));
        try {
            this.delegate.writeTo(b7);
            r rVar = r.f11911a;
            a.a(b7, null);
        } finally {
        }
    }
}
