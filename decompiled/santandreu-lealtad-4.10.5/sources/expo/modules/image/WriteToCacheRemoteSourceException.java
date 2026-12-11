package expo.modules.image;

import com.facebook.share.internal.ShareConstants;
import expo.modules.kotlin.exception.CodedException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Exceptions.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lexpo/modules/image/WriteToCacheRemoteSourceException;", "Lexpo/modules/kotlin/exception/CodedException;", ShareConstants.MEDIA_URI, "", "<init>", "(Ljava/lang/String;)V", "expo-image_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class WriteToCacheRemoteSourceException extends CodedException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WriteToCacheRemoteSourceException(String uri) {
        super("Cannot write a remote image to the cache from the URL: '" + uri + "'. Pass a local file URI (for example one returned by 'expo-image-picker' or 'expo-file-system'), or use 'prefetch' to cache a remote image", null, 2, null);
        Intrinsics.checkNotNullParameter(uri, "uri");
    }
}
