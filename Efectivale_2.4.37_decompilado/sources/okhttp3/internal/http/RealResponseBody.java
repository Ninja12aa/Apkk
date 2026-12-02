package okhttp3.internal.http;

import a6.b0;
import a6.v;
import kotlin.Metadata;
import okio.BufferedSource;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public final class RealResponseBody extends b0 {
    private final long contentLength;

    @Nullable
    private final String contentTypeString;

    @NotNull
    private final BufferedSource source;

    public RealResponseBody(@Nullable String str, long j6, @NotNull BufferedSource bufferedSource) {
        h.f(bufferedSource, "source");
        this.contentTypeString = str;
        this.contentLength = j6;
        this.source = bufferedSource;
    }

    @Override // a6.b0
    public long contentLength() {
        return this.contentLength;
    }

    @Override // a6.b0
    @Nullable
    public v contentType() {
        String str = this.contentTypeString;
        if (str != null) {
            return v.f359e.b(str);
        }
        return null;
    }

    @Override // a6.b0
    @NotNull
    public BufferedSource source() {
        return this.source;
    }
}
