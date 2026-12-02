package coil.util;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: ImageLoaderOptions.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcoil/util/ImageLoaderOptions;", "", "addLastModifiedToFileCacheKey", "", "launchInterceptorChainOnMainThread", "(ZZ)V", "getAddLastModifiedToFileCacheKey", "()Z", "getLaunchInterceptorChainOnMainThread", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "coil-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class ImageLoaderOptions {
    private final boolean addLastModifiedToFileCacheKey;
    private final boolean launchInterceptorChainOnMainThread;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ImageLoaderOptions() {
        this(r2, r2, 3, null);
        boolean z = false;
    }

    public static /* synthetic */ ImageLoaderOptions copy$default(ImageLoaderOptions imageLoaderOptions, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = imageLoaderOptions.addLastModifiedToFileCacheKey;
        }
        if ((i & 2) != 0) {
            z2 = imageLoaderOptions.launchInterceptorChainOnMainThread;
        }
        return imageLoaderOptions.copy(z, z2);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getAddLastModifiedToFileCacheKey() {
        return this.addLastModifiedToFileCacheKey;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getLaunchInterceptorChainOnMainThread() {
        return this.launchInterceptorChainOnMainThread;
    }

    public final ImageLoaderOptions copy(boolean addLastModifiedToFileCacheKey, boolean launchInterceptorChainOnMainThread) {
        return new ImageLoaderOptions(addLastModifiedToFileCacheKey, launchInterceptorChainOnMainThread);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageLoaderOptions)) {
            return false;
        }
        ImageLoaderOptions imageLoaderOptions = (ImageLoaderOptions) other;
        return this.addLastModifiedToFileCacheKey == imageLoaderOptions.addLastModifiedToFileCacheKey && this.launchInterceptorChainOnMainThread == imageLoaderOptions.launchInterceptorChainOnMainThread;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public int hashCode() {
        boolean z = this.addLastModifiedToFileCacheKey;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        boolean z2 = this.launchInterceptorChainOnMainThread;
        return i + (z2 ? 1 : z2 ? 1 : 0);
    }

    public String toString() {
        return "ImageLoaderOptions(addLastModifiedToFileCacheKey=" + this.addLastModifiedToFileCacheKey + ", launchInterceptorChainOnMainThread=" + this.launchInterceptorChainOnMainThread + ')';
    }

    public ImageLoaderOptions(boolean z, boolean z2) {
        this.addLastModifiedToFileCacheKey = z;
        this.launchInterceptorChainOnMainThread = z2;
    }

    public /* synthetic */ ImageLoaderOptions(boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? true : z2);
    }

    public final boolean getAddLastModifiedToFileCacheKey() {
        return this.addLastModifiedToFileCacheKey;
    }

    public final boolean getLaunchInterceptorChainOnMainThread() {
        return this.launchInterceptorChainOnMainThread;
    }
}
