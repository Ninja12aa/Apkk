package expo.modules.filesystem;

import expo.modules.filesystem.unifiedfile.UnifiedFileInterface;
import java.io.InputStream;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.BufferedSink;
import okio.Okio;

/* compiled from: FileSystemUploadTask.kt */
@Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\n\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u001b\u0010\u0002\u001a\u00020\u00038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u000f"}, d2 = {"expo/modules/filesystem/FileSystemUploadTaskKt$asRequestBody$1", "Lokhttp3/RequestBody;", "resolvedLength", "", "getResolvedLength", "()J", "resolvedLength$delegate", "Lkotlin/Lazy;", "contentType", "Lokhttp3/MediaType;", "contentLength", "writeTo", "", "sink", "Lokio/BufferedSink;", "expo-file-system_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class FileSystemUploadTaskKt$asRequestBody$1 extends RequestBody {
    final /* synthetic */ String $contentType;
    final /* synthetic */ UnifiedFileInterface $this_asRequestBody;

    /* renamed from: resolvedLength$delegate, reason: from kotlin metadata */
    private final Lazy resolvedLength;

    FileSystemUploadTaskKt$asRequestBody$1(final UnifiedFileInterface unifiedFileInterface, String str) {
        this.$this_asRequestBody = unifiedFileInterface;
        this.$contentType = str;
        this.resolvedLength = LazyKt.lazy(new Function0() { // from class: expo.modules.filesystem.FileSystemUploadTaskKt$asRequestBody$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                long length;
                length = UnifiedFileInterface.this.length();
                return Long.valueOf(length);
            }
        });
    }

    private final long getResolvedLength() {
        return ((Number) this.resolvedLength.getValue()).longValue();
    }

    @Override // okhttp3.RequestBody
    /* renamed from: contentType */
    public MediaType get$contentType() {
        String str = this.$contentType;
        if (str != null) {
            return MediaType.INSTANCE.parse(str);
        }
        return null;
    }

    @Override // okhttp3.RequestBody
    public long contentLength() {
        return getResolvedLength();
    }

    @Override // okhttp3.RequestBody
    public void writeTo(BufferedSink sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        InputStream inputStream = this.$this_asRequestBody.inputStream();
        try {
            sink.writeAll(Okio.source(inputStream));
            CloseableKt.closeFinally(inputStream, null);
        } finally {
        }
    }
}
