package coil.intercept;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import coil.ComponentRegistry;
import coil.EventListener;
import coil.bitmap.BitmapPool;
import coil.bitmap.BitmapReferenceCounter;
import coil.decode.DataSource;
import coil.decode.DecodeUtils;
import coil.decode.DrawableDecoderService;
import coil.decode.Options;
import coil.fetch.DrawableResult;
import coil.fetch.FetchResult;
import coil.fetch.Fetcher;
import coil.fetch.SourceResult;
import coil.intercept.Interceptor;
import coil.memory.MemoryCache;
import coil.memory.MemoryCacheService;
import coil.memory.RealMemoryCache;
import coil.memory.RequestService;
import coil.memory.StrongMemoryCache;
import coil.request.ImageRequest;
import coil.request.ImageResult;
import coil.request.Parameters;
import coil.request.SuccessResult;
import coil.size.OriginalSize;
import coil.size.PixelSize;
import coil.size.Size;
import coil.transform.Transformation;
import coil.util.Bitmaps;
import coil.util.ComponentRegistries;
import coil.util.Extensions;
import coil.util.Logger;
import coil.util.Requests;
import coil.util.SystemCallbacks;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.JobKt;

/* compiled from: EngineInterceptor.kt */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 A2\u00020\u0001:\u0001ABO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0002\u0010\u0014J;\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0081Hø\u0001\u0000¢\u0006\u0004\b \u0010!J5\u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010$\u001a\u00020%2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0'2\u0006\u0010\u001a\u001a\u00020\u001bH\u0001¢\u0006\u0002\b(JG\u0010)\u001a\u00020\u00162\u0006\u0010$\u001a\u00020%2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0'2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010*\u001a\u00020+2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001fH\u0082Hø\u0001\u0000¢\u0006\u0002\u0010,J\u0019\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u000200H\u0096@ø\u0001\u0000¢\u0006\u0002\u00101J\u0010\u00102\u001a\u0002032\u0006\u0010$\u001a\u00020%H\u0002J/\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u00010#2\u0006\u00107\u001a\u0002082\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0001¢\u0006\u0002\b9J*\u0010:\u001a\u0002052\b\u00106\u001a\u0004\u0018\u00010#2\u0006\u00107\u001a\u0002082\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010;\u001a\u0002032\u0006\u0010<\u001a\u00020=H\u0002J*\u0010>\u001a\u0002052\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010?\u001a\u0004\u0018\u00010#2\u0006\u0010<\u001a\u00020=2\u0006\u0010@\u001a\u000205H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006B"}, d2 = {"Lcoil/intercept/EngineInterceptor;", "Lcoil/intercept/Interceptor;", "registry", "Lcoil/ComponentRegistry;", "bitmapPool", "Lcoil/bitmap/BitmapPool;", "referenceCounter", "Lcoil/bitmap/BitmapReferenceCounter;", "strongMemoryCache", "Lcoil/memory/StrongMemoryCache;", "memoryCacheService", "Lcoil/memory/MemoryCacheService;", "requestService", "Lcoil/memory/RequestService;", "systemCallbacks", "Lcoil/util/SystemCallbacks;", "drawableDecoder", "Lcoil/decode/DrawableDecoderService;", "logger", "Lcoil/util/Logger;", "(Lcoil/ComponentRegistry;Lcoil/bitmap/BitmapPool;Lcoil/bitmap/BitmapReferenceCounter;Lcoil/memory/StrongMemoryCache;Lcoil/memory/MemoryCacheService;Lcoil/memory/RequestService;Lcoil/util/SystemCallbacks;Lcoil/decode/DrawableDecoderService;Lcoil/util/Logger;)V", "applyTransformations", "Lcoil/fetch/DrawableResult;", "result", "request", "Lcoil/request/ImageRequest;", "size", "Lcoil/size/Size;", SDKConstants.PARAM_GAME_REQUESTS_OPTIONS, "Lcoil/decode/Options;", "eventListener", "Lcoil/EventListener;", "applyTransformations$coil_base_release", "(Lcoil/fetch/DrawableResult;Lcoil/request/ImageRequest;Lcoil/size/Size;Lcoil/decode/Options;Lcoil/EventListener;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "computeMemoryCacheKey", "Lcoil/memory/MemoryCache$Key;", "data", "", "fetcher", "Lcoil/fetch/Fetcher;", "computeMemoryCacheKey$coil_base_release", "execute", "type", "", "(Ljava/lang/Object;Lcoil/fetch/Fetcher;Lcoil/request/ImageRequest;ILcoil/size/Size;Lcoil/EventListener;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "intercept", "Lcoil/request/ImageResult;", "chain", "Lcoil/intercept/Interceptor$Chain;", "(Lcoil/intercept/Interceptor$Chain;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "invalidateData", "", "isCachedValueValid", "", "cacheKey", "cacheValue", "Lcoil/memory/RealMemoryCache$Value;", "isCachedValueValid$coil_base_release", "isSizeValid", "validateDrawable", "drawable", "Landroid/graphics/drawable/Drawable;", "writeToMemoryCache", SDKConstants.PARAM_KEY, "isSampled", "Companion", "coil-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes3.dex */
public final class EngineInterceptor implements Interceptor {
    private static final String TAG = "EngineInterceptor";
    private final BitmapPool bitmapPool;
    private final DrawableDecoderService drawableDecoder;
    private final Logger logger;
    private final MemoryCacheService memoryCacheService;
    private final BitmapReferenceCounter referenceCounter;
    private final ComponentRegistry registry;
    private final RequestService requestService;
    private final StrongMemoryCache strongMemoryCache;
    private final SystemCallbacks systemCallbacks;

    public EngineInterceptor(ComponentRegistry registry, BitmapPool bitmapPool, BitmapReferenceCounter referenceCounter, StrongMemoryCache strongMemoryCache, MemoryCacheService memoryCacheService, RequestService requestService, SystemCallbacks systemCallbacks, DrawableDecoderService drawableDecoder, Logger logger) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        Intrinsics.checkNotNullParameter(bitmapPool, "bitmapPool");
        Intrinsics.checkNotNullParameter(referenceCounter, "referenceCounter");
        Intrinsics.checkNotNullParameter(strongMemoryCache, "strongMemoryCache");
        Intrinsics.checkNotNullParameter(memoryCacheService, "memoryCacheService");
        Intrinsics.checkNotNullParameter(requestService, "requestService");
        Intrinsics.checkNotNullParameter(systemCallbacks, "systemCallbacks");
        Intrinsics.checkNotNullParameter(drawableDecoder, "drawableDecoder");
        this.registry = registry;
        this.bitmapPool = bitmapPool;
        this.referenceCounter = referenceCounter;
        this.strongMemoryCache = strongMemoryCache;
        this.memoryCacheService = memoryCacheService;
        this.requestService = requestService;
        this.systemCallbacks = systemCallbacks;
        this.drawableDecoder = drawableDecoder;
        this.logger = logger;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    @Override // coil.intercept.Interceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object intercept(Interceptor.Chain chain, Continuation<? super ImageResult> continuation) {
        EngineInterceptor$intercept$1 engineInterceptor$intercept$1;
        int i;
        EngineInterceptor engineInterceptor;
        Interceptor.Chain chain2 = chain;
        if (continuation instanceof EngineInterceptor$intercept$1) {
            engineInterceptor$intercept$1 = (EngineInterceptor$intercept$1) continuation;
            if ((engineInterceptor$intercept$1.label & Integer.MIN_VALUE) != 0) {
                engineInterceptor$intercept$1.label -= Integer.MIN_VALUE;
                EngineInterceptor$intercept$1 engineInterceptor$intercept$12 = engineInterceptor$intercept$1;
                Object obj = engineInterceptor$intercept$12.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = engineInterceptor$intercept$12.label;
                boolean z = true;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    try {
                        if (!(chain2 instanceof RealInterceptorChain)) {
                            throw new IllegalStateException("Check failed.".toString());
                        }
                        ImageRequest request = chain.getRequest();
                        Context context = request.getContext();
                        Object data = request.getData();
                        Size size = chain.getSize();
                        EventListener eventListener = ((RealInterceptorChain) chain2).getEventListener();
                        eventListener.mapStart(request, data);
                        Object mapData = ComponentRegistries.mapData(this.registry, data);
                        eventListener.mapEnd(request, mapData);
                        Fetcher<Object> fetcher = Requests.fetcher(request, mapData);
                        if (fetcher == null) {
                            fetcher = ComponentRegistries.requireFetcher(this.registry, mapData);
                        }
                        Fetcher<Object> fetcher2 = fetcher;
                        MemoryCache.Key memoryCacheKey = request.getMemoryCacheKey();
                        if (memoryCacheKey == null) {
                            memoryCacheKey = computeMemoryCacheKey$coil_base_release(request, mapData, fetcher2, size);
                        }
                        MemoryCache.Key key = memoryCacheKey;
                        RealMemoryCache.Value value = request.getMemoryCachePolicy().getReadEnabled() ? this.memoryCacheService.get(key) : null;
                        if (value != null && isCachedValueValid$coil_base_release(key, value, request, size)) {
                            Bitmap bitmap = value.getBitmap();
                            Resources resources = context.getResources();
                            Intrinsics.checkNotNullExpressionValue(resources, "context.resources");
                            BitmapDrawable bitmapDrawable = new BitmapDrawable(resources, bitmap);
                            boolean isSampled = value.getIsSampled();
                            DataSource dataSource = DataSource.MEMORY_CACHE;
                            if (((RealInterceptorChain) chain2).getCached() == null) {
                                z = false;
                            }
                            return new SuccessResult(bitmapDrawable, request, new ImageResult.Metadata(key, isSampled, dataSource, z));
                        }
                        CoroutineDispatcher dispatcher = request.getDispatcher();
                        EngineInterceptor$intercept$2 engineInterceptor$intercept$2 = new EngineInterceptor$intercept$2(this, request, value, mapData, fetcher2, chain, size, eventListener, key, null);
                        engineInterceptor$intercept$12.L$0 = this;
                        engineInterceptor$intercept$12.L$1 = chain2;
                        engineInterceptor$intercept$12.label = 1;
                        obj = BuildersKt.withContext(dispatcher, engineInterceptor$intercept$2, engineInterceptor$intercept$12);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } catch (Throwable th) {
                        th = th;
                        engineInterceptor = this;
                        if (!(th instanceof CancellationException)) {
                        }
                    }
                } else if (i == 1) {
                    Interceptor.Chain chain3 = (Interceptor.Chain) engineInterceptor$intercept$12.L$1;
                    engineInterceptor = (EngineInterceptor) engineInterceptor$intercept$12.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                    } catch (Throwable th2) {
                        th = th2;
                        chain2 = chain3;
                        if (!(th instanceof CancellationException)) {
                            throw th;
                        }
                        return engineInterceptor.requestService.errorResult(chain2.getRequest(), th);
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return obj;
            }
        }
        engineInterceptor$intercept$1 = new EngineInterceptor$intercept$1(this, continuation);
        EngineInterceptor$intercept$1 engineInterceptor$intercept$122 = engineInterceptor$intercept$1;
        Object obj2 = engineInterceptor$intercept$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = engineInterceptor$intercept$122.label;
        boolean z2 = true;
        if (i != 0) {
        }
        return obj2;
    }

    public final MemoryCache.Key computeMemoryCacheKey$coil_base_release(ImageRequest request, Object data, Fetcher<Object> fetcher, Size size) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(fetcher, "fetcher");
        Intrinsics.checkNotNullParameter(size, "size");
        String key = fetcher.key(data);
        if (key == null) {
            return null;
        }
        if (request.getTransformations().isEmpty()) {
            MemoryCache.Key.Companion companion = MemoryCache.Key.INSTANCE;
            return new MemoryCache.Key.Complex(key, CollectionsKt.emptyList(), null, request.getParameters().cacheKeys());
        }
        MemoryCache.Key.Companion companion2 = MemoryCache.Key.INSTANCE;
        List<Transformation> transformations = request.getTransformations();
        Parameters parameters = request.getParameters();
        ArrayList arrayList = new ArrayList(transformations.size());
        int size2 = transformations.size() - 1;
        if (size2 >= 0) {
            int i = 0;
            while (true) {
                int i2 = i + 1;
                arrayList.add(transformations.get(i).key());
                if (i2 > size2) {
                    break;
                }
                i = i2;
            }
        }
        return new MemoryCache.Key.Complex(key, arrayList, size, parameters.cacheKeys());
    }

    public final boolean isCachedValueValid$coil_base_release(MemoryCache.Key cacheKey, RealMemoryCache.Value cacheValue, ImageRequest request, Size size) {
        Intrinsics.checkNotNullParameter(cacheValue, "cacheValue");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(size, "size");
        if (!isSizeValid(cacheKey, cacheValue, request, size)) {
            return false;
        }
        if (this.requestService.isConfigValidForHardware(request, Bitmaps.getSafeConfig(cacheValue.getBitmap()))) {
            return true;
        }
        Logger logger = this.logger;
        if (logger != null && logger.getLevel() <= 3) {
            logger.log(TAG, 3, request.getData() + ": Cached bitmap is hardware-backed, which is incompatible with the request.", null);
        }
        return false;
    }

    private final boolean isSizeValid(MemoryCache.Key cacheKey, RealMemoryCache.Value cacheValue, ImageRequest request, Size size) {
        int width;
        int height;
        if (size instanceof OriginalSize) {
            if (cacheValue.getIsSampled()) {
                Logger logger = this.logger;
                if (logger != null && logger.getLevel() <= 3) {
                    logger.log(TAG, 3, request.getData() + ": Requested original size, but cached image is sampled.", null);
                }
                return false;
            }
        } else if (size instanceof PixelSize) {
            MemoryCache.Key.Complex complex = cacheKey instanceof MemoryCache.Key.Complex ? (MemoryCache.Key.Complex) cacheKey : null;
            Size size2 = complex == null ? null : complex.getSize();
            if (size2 instanceof PixelSize) {
                PixelSize pixelSize = (PixelSize) size2;
                width = pixelSize.getWidth();
                height = pixelSize.getHeight();
            } else {
                if (!Intrinsics.areEqual(size2, OriginalSize.INSTANCE) && size2 != null) {
                    throw new NoWhenBranchMatchedException();
                }
                Bitmap bitmap = cacheValue.getBitmap();
                width = bitmap.getWidth();
                height = bitmap.getHeight();
            }
            PixelSize pixelSize2 = (PixelSize) size;
            if (Math.abs(width - pixelSize2.getWidth()) <= 1 && Math.abs(height - pixelSize2.getHeight()) <= 1) {
                return true;
            }
            DecodeUtils decodeUtils = DecodeUtils.INSTANCE;
            double computeSizeMultiplier = DecodeUtils.computeSizeMultiplier(width, height, pixelSize2.getWidth(), pixelSize2.getHeight(), request.getScale());
            if (computeSizeMultiplier != 1.0d && !Requests.getAllowInexactSize(request)) {
                Logger logger2 = this.logger;
                if (logger2 != null && logger2.getLevel() <= 3) {
                    logger2.log(TAG, 3, request.getData() + ": Cached image's request size (" + width + ", " + height + ") does not exactly match the requested size (" + pixelSize2.getWidth() + ", " + pixelSize2.getHeight() + ", " + request.getScale() + ").", null);
                }
                return false;
            }
            if (computeSizeMultiplier <= 1.0d || !cacheValue.getIsSampled()) {
                return true;
            }
            Logger logger3 = this.logger;
            if (logger3 != null && logger3.getLevel() <= 3) {
                logger3.log(TAG, 3, request.getData() + ": Cached image's request size (" + width + ", " + height + ") is smaller than the requested size (" + pixelSize2.getWidth() + ", " + pixelSize2.getHeight() + ", " + request.getScale() + ").", null);
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void invalidateData(Object data) {
        if (!(data instanceof BitmapDrawable)) {
            if (data instanceof Bitmap) {
                this.referenceCounter.setValid((Bitmap) data, false);
            }
        } else {
            BitmapReferenceCounter bitmapReferenceCounter = this.referenceCounter;
            Bitmap bitmap = ((BitmapDrawable) data).getBitmap();
            if (bitmap != null) {
                bitmapReferenceCounter.setValid(bitmap, false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void validateDrawable(Drawable drawable) {
        BitmapDrawable bitmapDrawable = drawable instanceof BitmapDrawable ? (BitmapDrawable) drawable : null;
        Bitmap bitmap = bitmapDrawable != null ? bitmapDrawable.getBitmap() : null;
        if (bitmap != null) {
            this.referenceCounter.setValid(bitmap, true);
            this.referenceCounter.increment(bitmap);
        }
    }

    private final Object execute(Object obj, Fetcher<Object> fetcher, ImageRequest imageRequest, int i, Size size, EventListener eventListener, Continuation<? super DrawableResult> continuation) {
        Options options = this.requestService.options(imageRequest, size, this.systemCallbacks.get_isOnline());
        eventListener.fetchStart(imageRequest, fetcher, options);
        BitmapPool bitmapPool = this.bitmapPool;
        InlineMarker.mark(0);
        Object fetch = fetcher.fetch(bitmapPool, obj, size, options, continuation);
        InlineMarker.mark(1);
        FetchResult fetchResult = (FetchResult) fetch;
        eventListener.fetchEnd(imageRequest, fetcher, options, fetchResult);
        Continuation continuation2 = null;
        if (fetchResult instanceof SourceResult) {
            try {
                InlineMarker.mark(3);
                continuation2.getContext();
                throw null;
            } catch (Throwable th) {
                Extensions.closeQuietly(((SourceResult) fetchResult).getSource());
                throw th;
            }
        }
        if (!(fetchResult instanceof DrawableResult)) {
            throw new NoWhenBranchMatchedException();
        }
        InlineMarker.mark(3);
        continuation2.getContext();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x016e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x016f -> B:10:0x0171). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object applyTransformations$coil_base_release(DrawableResult drawableResult, ImageRequest imageRequest, Size size, Options options, EventListener eventListener, Continuation<? super DrawableResult> continuation) {
        EngineInterceptor$applyTransformations$1 engineInterceptor$applyTransformations$1;
        EngineInterceptor engineInterceptor;
        int i;
        Bitmap input;
        ImageRequest imageRequest2;
        EventListener eventListener2;
        DrawableResult drawableResult2;
        List<Transformation> list;
        EngineInterceptor engineInterceptor2;
        int i2;
        DrawableResult drawableResult3;
        int i3;
        Bitmap bitmap;
        EngineInterceptor$applyTransformations$1 engineInterceptor$applyTransformations$12;
        Size size2;
        int i4;
        Object transform;
        if (continuation instanceof EngineInterceptor$applyTransformations$1) {
            engineInterceptor$applyTransformations$1 = (EngineInterceptor$applyTransformations$1) continuation;
            if ((engineInterceptor$applyTransformations$1.label & Integer.MIN_VALUE) != 0) {
                engineInterceptor$applyTransformations$1.label -= Integer.MIN_VALUE;
                engineInterceptor = this;
                Object obj = engineInterceptor$applyTransformations$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = engineInterceptor$applyTransformations$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    List<Transformation> transformations = imageRequest.getTransformations();
                    if (transformations.isEmpty()) {
                        return drawableResult;
                    }
                    if (!(drawableResult.getDrawable() instanceof BitmapDrawable)) {
                        Logger logger = this.logger;
                        if (logger != null && logger.getLevel() <= 4) {
                            logger.log(TAG, 4, "Converting drawable of type " + ((Object) drawableResult.getDrawable().getClass().getCanonicalName()) + " to apply transformations: " + transformations, null);
                        }
                        input = this.drawableDecoder.convert(drawableResult.getDrawable(), options.getConfig(), size, options.getScale(), options.getAllowInexactSize());
                    } else {
                        input = ((BitmapDrawable) drawableResult.getDrawable()).getBitmap();
                        Bitmap.Config[] configArr = RequestService.VALID_TRANSFORMATION_CONFIGS;
                        Intrinsics.checkNotNullExpressionValue(input, "resultBitmap");
                        if (!ArraysKt.contains(configArr, Bitmaps.getSafeConfig(input))) {
                            Logger logger2 = this.logger;
                            if (logger2 != null && logger2.getLevel() <= 4) {
                                logger2.log(TAG, 4, "Converting bitmap with config " + Bitmaps.getSafeConfig(input) + " to apply transformations: " + transformations, null);
                            }
                            input = this.drawableDecoder.convert(drawableResult.getDrawable(), options.getConfig(), size, options.getScale(), options.getAllowInexactSize());
                        }
                    }
                    Intrinsics.checkNotNullExpressionValue(input, "input");
                    imageRequest2 = imageRequest;
                    eventListener2 = eventListener;
                    eventListener2.transformStart(imageRequest2, input);
                    int size3 = transformations.size() - 1;
                    if (size3 < 0) {
                        drawableResult2 = drawableResult;
                        Intrinsics.checkNotNullExpressionValue(input, "output");
                        eventListener2.transformEnd(imageRequest2, input);
                        Resources resources = imageRequest2.getContext().getResources();
                        Intrinsics.checkNotNullExpressionValue(resources, "context.resources");
                        return DrawableResult.copy$default(drawableResult2, new BitmapDrawable(resources, input), false, null, 6, null);
                    }
                    list = transformations;
                    engineInterceptor2 = engineInterceptor;
                    i2 = 0;
                    drawableResult3 = drawableResult;
                    i3 = size3;
                    bitmap = input;
                    engineInterceptor$applyTransformations$12 = engineInterceptor$applyTransformations$1;
                    size2 = size;
                    i4 = i2 + 1;
                    Transformation transformation = list.get(i2);
                    BitmapPool bitmapPool = engineInterceptor2.bitmapPool;
                    Intrinsics.checkNotNullExpressionValue(bitmap, "bitmap");
                    engineInterceptor$applyTransformations$12.L$0 = engineInterceptor2;
                    engineInterceptor$applyTransformations$12.L$1 = drawableResult3;
                    engineInterceptor$applyTransformations$12.L$2 = imageRequest2;
                    engineInterceptor$applyTransformations$12.L$3 = size2;
                    engineInterceptor$applyTransformations$12.L$4 = eventListener2;
                    engineInterceptor$applyTransformations$12.L$5 = list;
                    engineInterceptor$applyTransformations$12.I$0 = i4;
                    engineInterceptor$applyTransformations$12.I$1 = i3;
                    engineInterceptor$applyTransformations$12.label = 1;
                    transform = transformation.transform(bitmapPool, bitmap, size2, engineInterceptor$applyTransformations$12);
                    if (transform != coroutine_suspended) {
                    }
                } else if (i == 1) {
                    int i5 = engineInterceptor$applyTransformations$1.I$1;
                    int i6 = engineInterceptor$applyTransformations$1.I$0;
                    List<Transformation> list2 = (List) engineInterceptor$applyTransformations$1.L$5;
                    EventListener eventListener3 = (EventListener) engineInterceptor$applyTransformations$1.L$4;
                    Size size4 = (Size) engineInterceptor$applyTransformations$1.L$3;
                    ImageRequest imageRequest3 = (ImageRequest) engineInterceptor$applyTransformations$1.L$2;
                    drawableResult2 = (DrawableResult) engineInterceptor$applyTransformations$1.L$1;
                    engineInterceptor2 = (EngineInterceptor) engineInterceptor$applyTransformations$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    i4 = i6;
                    imageRequest2 = imageRequest3;
                    list = list2;
                    eventListener2 = eventListener3;
                    engineInterceptor$applyTransformations$12 = engineInterceptor$applyTransformations$1;
                    size2 = size4;
                    i3 = i5;
                    Object obj2 = obj;
                    bitmap = (Bitmap) obj2;
                    JobKt.ensureActive(engineInterceptor$applyTransformations$12.getContext());
                    if (i4 <= i3) {
                        input = bitmap;
                        Intrinsics.checkNotNullExpressionValue(input, "output");
                        eventListener2.transformEnd(imageRequest2, input);
                        Resources resources2 = imageRequest2.getContext().getResources();
                        Intrinsics.checkNotNullExpressionValue(resources2, "context.resources");
                        return DrawableResult.copy$default(drawableResult2, new BitmapDrawable(resources2, input), false, null, 6, null);
                    }
                    drawableResult3 = drawableResult2;
                    i2 = i4;
                    i4 = i2 + 1;
                    Transformation transformation2 = list.get(i2);
                    BitmapPool bitmapPool2 = engineInterceptor2.bitmapPool;
                    Intrinsics.checkNotNullExpressionValue(bitmap, "bitmap");
                    engineInterceptor$applyTransformations$12.L$0 = engineInterceptor2;
                    engineInterceptor$applyTransformations$12.L$1 = drawableResult3;
                    engineInterceptor$applyTransformations$12.L$2 = imageRequest2;
                    engineInterceptor$applyTransformations$12.L$3 = size2;
                    engineInterceptor$applyTransformations$12.L$4 = eventListener2;
                    engineInterceptor$applyTransformations$12.L$5 = list;
                    engineInterceptor$applyTransformations$12.I$0 = i4;
                    engineInterceptor$applyTransformations$12.I$1 = i3;
                    engineInterceptor$applyTransformations$12.label = 1;
                    transform = transformation2.transform(bitmapPool2, bitmap, size2, engineInterceptor$applyTransformations$12);
                    if (transform != coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    drawableResult2 = drawableResult3;
                    obj2 = transform;
                    bitmap = (Bitmap) obj2;
                    JobKt.ensureActive(engineInterceptor$applyTransformations$12.getContext());
                    if (i4 <= i3) {
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        engineInterceptor = this;
        engineInterceptor$applyTransformations$1 = new EngineInterceptor$applyTransformations$1(engineInterceptor, continuation);
        Object obj3 = engineInterceptor$applyTransformations$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = engineInterceptor$applyTransformations$1.label;
        if (i != 0) {
        }
    }

    private final Object applyTransformations$coil_base_release$$forInline(DrawableResult drawableResult, ImageRequest imageRequest, Size size, Options options, EventListener eventListener, Continuation<? super DrawableResult> continuation) {
        Bitmap bitmap;
        List<Transformation> transformations = imageRequest.getTransformations();
        if (transformations.isEmpty()) {
            return drawableResult;
        }
        Continuation continuation2 = null;
        if (!(drawableResult.getDrawable() instanceof BitmapDrawable)) {
            Logger logger = this.logger;
            if (logger != null && logger.getLevel() <= 4) {
                logger.log(TAG, 4, "Converting drawable of type " + ((Object) drawableResult.getDrawable().getClass().getCanonicalName()) + " to apply transformations: " + transformations, null);
            }
            bitmap = this.drawableDecoder.convert(drawableResult.getDrawable(), options.getConfig(), size, options.getScale(), options.getAllowInexactSize());
        } else {
            bitmap = ((BitmapDrawable) drawableResult.getDrawable()).getBitmap();
            Bitmap.Config[] configArr = RequestService.VALID_TRANSFORMATION_CONFIGS;
            Intrinsics.checkNotNullExpressionValue(bitmap, "resultBitmap");
            if (!ArraysKt.contains(configArr, Bitmaps.getSafeConfig(bitmap))) {
                Logger logger2 = this.logger;
                if (logger2 != null && logger2.getLevel() <= 4) {
                    logger2.log(TAG, 4, "Converting bitmap with config " + Bitmaps.getSafeConfig(bitmap) + " to apply transformations: " + transformations, null);
                }
                bitmap = this.drawableDecoder.convert(drawableResult.getDrawable(), options.getConfig(), size, options.getScale(), options.getAllowInexactSize());
            }
        }
        Intrinsics.checkNotNullExpressionValue(bitmap, "input");
        eventListener.transformStart(imageRequest, bitmap);
        if (transformations.size() - 1 < 0) {
            Intrinsics.checkNotNullExpressionValue(bitmap, "output");
            eventListener.transformEnd(imageRequest, bitmap);
            Resources resources = imageRequest.getContext().getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "context.resources");
            return DrawableResult.copy$default(drawableResult, new BitmapDrawable(resources, bitmap), false, null, 6, null);
        }
        Transformation transformation = transformations.get(0);
        BitmapPool bitmapPool = this.bitmapPool;
        Intrinsics.checkNotNullExpressionValue(bitmap, "bitmap");
        InlineMarker.mark(3);
        InlineMarker.mark(0);
        Object transform = transformation.transform(bitmapPool, bitmap, size, null);
        InlineMarker.mark(1);
        InlineMarker.mark(3);
        continuation2.getContext();
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean writeToMemoryCache(ImageRequest request, MemoryCache.Key key, Drawable drawable, boolean isSampled) {
        if (request.getMemoryCachePolicy().getWriteEnabled() && key != null) {
            BitmapDrawable bitmapDrawable = drawable instanceof BitmapDrawable ? (BitmapDrawable) drawable : null;
            Bitmap bitmap = bitmapDrawable != null ? bitmapDrawable.getBitmap() : null;
            if (bitmap != null) {
                this.strongMemoryCache.set(key, bitmap, isSampled);
                return true;
            }
        }
        return false;
    }
}
