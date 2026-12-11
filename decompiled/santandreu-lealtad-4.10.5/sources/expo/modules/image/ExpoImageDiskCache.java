package expo.modules.image;

import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.cache.DiskCache;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ExpoImageDiskCache.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0096\u0002J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\u000e\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lexpo/modules/image/ExpoImageDiskCache;", "Lcom/bumptech/glide/load/engine/cache/DiskCache;", "delegate", "<init>", "(Lcom/bumptech/glide/load/engine/cache/DiskCache;)V", "get", "Ljava/io/File;", SDKConstants.PARAM_KEY, "Lcom/bumptech/glide/load/Key;", "put", "", "writer", "Lcom/bumptech/glide/load/engine/cache/DiskCache$Writer;", "delete", "clear", "Factory", "expo-image_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ExpoImageDiskCache implements DiskCache {
    private final DiskCache delegate;

    public ExpoImageDiskCache(DiskCache delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegate = delegate;
    }

    @Override // com.bumptech.glide.load.engine.cache.DiskCache
    public File get(Key key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.delegate.get(key);
    }

    @Override // com.bumptech.glide.load.engine.cache.DiskCache
    public void put(Key key, DiskCache.Writer writer) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(writer, "writer");
        this.delegate.delete(key);
        this.delegate.put(key, writer);
    }

    @Override // com.bumptech.glide.load.engine.cache.DiskCache
    public void delete(Key key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.delegate.delete(key);
    }

    @Override // com.bumptech.glide.load.engine.cache.DiskCache
    public void clear() {
        this.delegate.clear();
    }

    /* compiled from: ExpoImageDiskCache.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lexpo/modules/image/ExpoImageDiskCache$Factory;", "Lcom/bumptech/glide/load/engine/cache/DiskCache$Factory;", "delegate", "<init>", "(Lcom/bumptech/glide/load/engine/cache/DiskCache$Factory;)V", "build", "Lcom/bumptech/glide/load/engine/cache/DiskCache;", "expo-image_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Factory implements DiskCache.Factory {
        private final DiskCache.Factory delegate;

        public Factory(DiskCache.Factory delegate) {
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            this.delegate = delegate;
        }

        @Override // com.bumptech.glide.load.engine.cache.DiskCache.Factory
        public DiskCache build() {
            DiskCache build = this.delegate.build();
            return build != null ? new ExpoImageDiskCache(build) : null;
        }
    }
}
