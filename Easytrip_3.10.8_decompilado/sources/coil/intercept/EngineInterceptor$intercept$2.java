package coil.intercept;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import coil.ComponentRegistry;
import coil.EventListener;
import coil.bitmap.BitmapPool;
import coil.bitmap.BitmapReferenceCounter;
import coil.decode.DataSource;
import coil.decode.DecodeResult;
import coil.decode.Decoder;
import coil.decode.EmptyDecoder;
import coil.decode.Options;
import coil.fetch.DrawableResult;
import coil.fetch.FetchResult;
import coil.fetch.Fetcher;
import coil.fetch.SourceResult;
import coil.intercept.Interceptor;
import coil.memory.MemoryCache;
import coil.memory.RealMemoryCache;
import coil.memory.RequestService;
import coil.request.ImageRequest;
import coil.request.ImageResult;
import coil.request.SuccessResult;
import coil.size.Size;
import coil.transform.Transformation;
import coil.util.Bitmaps;
import coil.util.ComponentRegistries;
import coil.util.Extensions;
import coil.util.Logger;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: EngineInterceptor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lcoil/request/SuccessResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 5, 1}, xi = 48)
@DebugMetadata(c = "coil.intercept.EngineInterceptor$intercept$2", f = "EngineInterceptor.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2}, l = {398, TypedValues.CycleType.TYPE_WAVE_SHAPE, 473}, m = "invokeSuspend", n = {"this_$iv", "fetcher$iv", "request$iv", "size$iv", "eventListener$iv", "options$iv", "type$iv", "this_$iv", "request$iv", "size$iv", "eventListener$iv", "options$iv", "fetchResult$iv", "decoder$iv", "$this$foldIndices$iv$iv$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$5"})
/* loaded from: classes3.dex */
public final class EngineInterceptor$intercept$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SuccessResult>, Object> {
    final /* synthetic */ Interceptor.Chain $chain;
    final /* synthetic */ EventListener $eventListener;
    final /* synthetic */ Fetcher<Object> $fetcher;
    final /* synthetic */ Object $mappedData;
    final /* synthetic */ MemoryCache.Key $memoryCacheKey;
    final /* synthetic */ ImageRequest $request;
    final /* synthetic */ Size $size;
    final /* synthetic */ RealMemoryCache.Value $value;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    final /* synthetic */ EngineInterceptor this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EngineInterceptor$intercept$2(EngineInterceptor engineInterceptor, ImageRequest imageRequest, RealMemoryCache.Value value, Object obj, Fetcher<Object> fetcher, Interceptor.Chain chain, Size size, EventListener eventListener, MemoryCache.Key key, Continuation<? super EngineInterceptor$intercept$2> continuation) {
        super(2, continuation);
        this.this$0 = engineInterceptor;
        this.$request = imageRequest;
        this.$value = value;
        this.$mappedData = obj;
        this.$fetcher = fetcher;
        this.$chain = chain;
        this.$size = size;
        this.$eventListener = eventListener;
        this.$memoryCacheKey = key;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EngineInterceptor$intercept$2(this.this$0, this.$request, this.$value, this.$mappedData, this.$fetcher, this.$chain, this.$size, this.$eventListener, this.$memoryCacheKey, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SuccessResult> continuation) {
        return ((EngineInterceptor$intercept$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x02f2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x02ff  */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12, types: [android.graphics.drawable.BitmapDrawable] */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x02f0 -> B:7:0x02f3). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object fetch;
        EngineInterceptor engineInterceptor;
        Fetcher<?> fetcher;
        ImageRequest imageRequest;
        EventListener eventListener;
        Options options;
        Size size;
        int i;
        BitmapReferenceCounter bitmapReferenceCounter;
        FetchResult fetchResult;
        EmptyDecoder decoder;
        ComponentRegistry componentRegistry;
        Object decode;
        ImageRequest imageRequest2;
        EngineInterceptor engineInterceptor2;
        Options options2;
        EventListener eventListener2;
        Size size2;
        DrawableResult drawableResult;
        ImageRequest imageRequest3;
        EngineInterceptor engineInterceptor3;
        EventListener eventListener3;
        Size size3;
        List<Transformation> transformations;
        Bitmap input;
        MemoryCache.Key key;
        DrawableResult drawableResult2;
        DrawableResult drawableResult3;
        List<Transformation> list;
        int i2;
        EngineInterceptor engineInterceptor4;
        EventListener eventListener4;
        int i3;
        ImageRequest imageRequest4;
        Size size4;
        int i4;
        Object transform;
        ?? r6;
        boolean writeToMemoryCache;
        Bitmap bitmap;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = this.label;
        if (i5 == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.invalidateData(this.$request.getData());
            if (this.$value != null) {
                bitmapReferenceCounter = this.this$0.referenceCounter;
                bitmapReferenceCounter.decrement(this.$value.getBitmap());
            }
            EngineInterceptor engineInterceptor5 = this.this$0;
            Object obj2 = this.$mappedData;
            Fetcher<?> fetcher2 = this.$fetcher;
            ImageRequest imageRequest5 = this.$request;
            int requestType = ((RealInterceptorChain) this.$chain).getRequestType();
            Size size5 = this.$size;
            EventListener eventListener5 = this.$eventListener;
            Options options3 = engineInterceptor5.requestService.options(imageRequest5, size5, engineInterceptor5.systemCallbacks.get_isOnline());
            eventListener5.fetchStart(imageRequest5, fetcher2, options3);
            this.L$0 = engineInterceptor5;
            this.L$1 = fetcher2;
            this.L$2 = imageRequest5;
            this.L$3 = size5;
            this.L$4 = eventListener5;
            this.L$5 = options3;
            this.I$0 = requestType;
            this.label = 1;
            fetch = fetcher2.fetch(engineInterceptor5.bitmapPool, obj2, size5, options3, this);
            if (fetch == coroutine_suspended) {
                return coroutine_suspended;
            }
            engineInterceptor = engineInterceptor5;
            fetcher = fetcher2;
            imageRequest = imageRequest5;
            eventListener = eventListener5;
            options = options3;
            size = size5;
            i = requestType;
        } else if (i5 == 1) {
            i = this.I$0;
            Options options4 = (Options) this.L$5;
            EventListener eventListener6 = (EventListener) this.L$4;
            Size size6 = (Size) this.L$3;
            ImageRequest imageRequest6 = (ImageRequest) this.L$2;
            Fetcher<?> fetcher3 = (Fetcher) this.L$1;
            EngineInterceptor engineInterceptor6 = (EngineInterceptor) this.L$0;
            ResultKt.throwOnFailure(obj);
            options = options4;
            eventListener = eventListener6;
            fetcher = fetcher3;
            fetch = obj;
            imageRequest = imageRequest6;
            engineInterceptor = engineInterceptor6;
            size = size6;
        } else if (i5 == 2) {
            decoder = (Decoder) this.L$6;
            fetchResult = (FetchResult) this.L$5;
            options2 = (Options) this.L$4;
            EventListener eventListener7 = (EventListener) this.L$3;
            size2 = (Size) this.L$2;
            imageRequest2 = (ImageRequest) this.L$1;
            engineInterceptor2 = (EngineInterceptor) this.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                eventListener2 = eventListener7;
                decode = obj;
                DecodeResult decodeResult = (DecodeResult) decode;
                eventListener2.decodeEnd(imageRequest2, decoder, options2, decodeResult);
                drawableResult = new DrawableResult(decodeResult.getDrawable(), decodeResult.isSampled(), ((SourceResult) fetchResult).getDataSource());
                eventListener3 = eventListener2;
                options = options2;
                size3 = size2;
                EngineInterceptor engineInterceptor7 = engineInterceptor2;
                imageRequest3 = imageRequest2;
                engineInterceptor3 = engineInterceptor7;
                JobKt.ensureActive(get$context());
                transformations = imageRequest3.getTransformations();
                if (transformations.isEmpty()) {
                    key = null;
                    Drawable drawable = drawableResult.getDrawable();
                    if (drawable instanceof BitmapDrawable) {
                    }
                    if (r6 != 0) {
                        bitmap.prepareToDraw();
                        Unit unit = Unit.INSTANCE;
                    }
                    Drawable drawable2 = drawableResult.getDrawable();
                    boolean isSampled = drawableResult.getIsSampled();
                    DataSource dataSource = drawableResult.getDataSource();
                    this.this$0.validateDrawable(drawable2);
                    writeToMemoryCache = this.this$0.writeToMemoryCache(this.$request, this.$memoryCacheKey, drawable2, isSampled);
                    ImageRequest imageRequest7 = this.$request;
                    MemoryCache.Key key2 = this.$memoryCacheKey;
                    if (Boxing.boxBoolean(writeToMemoryCache).booleanValue()) {
                    }
                    return new SuccessResult(drawable2, imageRequest7, new ImageResult.Metadata(key, isSampled, dataSource, ((RealInterceptorChain) this.$chain).getCached() != null));
                }
                if (drawableResult.getDrawable() instanceof BitmapDrawable) {
                    input = ((BitmapDrawable) drawableResult.getDrawable()).getBitmap();
                    Bitmap.Config[] configArr = RequestService.VALID_TRANSFORMATION_CONFIGS;
                    Intrinsics.checkNotNullExpressionValue(input, "resultBitmap");
                    if (!ArraysKt.contains(configArr, Bitmaps.getSafeConfig(input))) {
                        Logger logger = engineInterceptor3.logger;
                        if (logger != null) {
                            if (logger.getLevel() <= 4) {
                                logger.log("EngineInterceptor", 4, "Converting bitmap with config " + Bitmaps.getSafeConfig(input) + " to apply transformations: " + transformations, null);
                            }
                            Unit unit2 = Unit.INSTANCE;
                        }
                        input = engineInterceptor3.drawableDecoder.convert(drawableResult.getDrawable(), options.getConfig(), size3, options.getScale(), options.getAllowInexactSize());
                    }
                } else {
                    Logger logger2 = engineInterceptor3.logger;
                    if (logger2 != null) {
                        if (logger2.getLevel() <= 4) {
                            logger2.log("EngineInterceptor", 4, "Converting drawable of type " + ((Object) drawableResult.getDrawable().getClass().getCanonicalName()) + " to apply transformations: " + transformations, null);
                        }
                        Unit unit3 = Unit.INSTANCE;
                    }
                    input = engineInterceptor3.drawableDecoder.convert(drawableResult.getDrawable(), options.getConfig(), size3, options.getScale(), options.getAllowInexactSize());
                }
                Intrinsics.checkNotNullExpressionValue(input, "input");
                eventListener3.transformStart(imageRequest3, input);
                int size7 = transformations.size() - 1;
                if (size7 < 0) {
                    key = null;
                    drawableResult2 = drawableResult;
                    Intrinsics.checkNotNullExpressionValue(input, "output");
                    eventListener3.transformEnd(imageRequest3, input);
                    Resources resources = imageRequest3.getContext().getResources();
                    Intrinsics.checkNotNullExpressionValue(resources, "context.resources");
                    drawableResult = DrawableResult.copy$default(drawableResult2, new BitmapDrawable(resources, input), false, null, 6, null);
                    Drawable drawable3 = drawableResult.getDrawable();
                    if (drawable3 instanceof BitmapDrawable) {
                    }
                    if (r6 != 0) {
                    }
                    Drawable drawable22 = drawableResult.getDrawable();
                    boolean isSampled2 = drawableResult.getIsSampled();
                    DataSource dataSource2 = drawableResult.getDataSource();
                    this.this$0.validateDrawable(drawable22);
                    writeToMemoryCache = this.this$0.writeToMemoryCache(this.$request, this.$memoryCacheKey, drawable22, isSampled2);
                    ImageRequest imageRequest72 = this.$request;
                    MemoryCache.Key key22 = this.$memoryCacheKey;
                    if (Boxing.boxBoolean(writeToMemoryCache).booleanValue()) {
                    }
                    return new SuccessResult(drawable22, imageRequest72, new ImageResult.Metadata(key, isSampled2, dataSource2, ((RealInterceptorChain) this.$chain).getCached() != null));
                }
                drawableResult3 = drawableResult;
                list = transformations;
                i2 = size7;
                engineInterceptor4 = engineInterceptor3;
                eventListener4 = eventListener3;
                i3 = 0;
                Size size8 = size3;
                imageRequest4 = imageRequest3;
                size4 = size8;
                i4 = i3 + 1;
                Transformation transformation = list.get(i3);
                BitmapPool bitmapPool = engineInterceptor4.bitmapPool;
                Intrinsics.checkNotNullExpressionValue(input, "bitmap");
                this.L$0 = imageRequest4;
                this.L$1 = size4;
                this.L$2 = eventListener4;
                this.L$3 = engineInterceptor4;
                this.L$4 = drawableResult3;
                this.L$5 = list;
                key = null;
                this.L$6 = null;
                this.I$0 = i4;
                this.I$1 = i2;
                this.label = 3;
                transform = transformation.transform(bitmapPool, input, size4, this);
                if (transform == coroutine_suspended) {
                }
                input = (Bitmap) transform;
                JobKt.ensureActive(get$context());
                if (i4 > i2) {
                }
            } catch (Throwable th) {
                th = th;
                Extensions.closeQuietly(((SourceResult) fetchResult).getSource());
                throw th;
            }
        } else {
            if (i5 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i2 = this.I$1;
            int i6 = this.I$0;
            list = (List) this.L$5;
            drawableResult3 = (DrawableResult) this.L$4;
            engineInterceptor4 = (EngineInterceptor) this.L$3;
            eventListener4 = (EventListener) this.L$2;
            size4 = (Size) this.L$1;
            imageRequest4 = (ImageRequest) this.L$0;
            ResultKt.throwOnFailure(obj);
            transform = obj;
            i4 = i6;
            key = null;
            input = (Bitmap) transform;
            JobKt.ensureActive(get$context());
            if (i4 > i2) {
                drawableResult2 = drawableResult3;
                eventListener3 = eventListener4;
                imageRequest3 = imageRequest4;
                Intrinsics.checkNotNullExpressionValue(input, "output");
                eventListener3.transformEnd(imageRequest3, input);
                Resources resources2 = imageRequest3.getContext().getResources();
                Intrinsics.checkNotNullExpressionValue(resources2, "context.resources");
                drawableResult = DrawableResult.copy$default(drawableResult2, new BitmapDrawable(resources2, input), false, null, 6, null);
                Drawable drawable32 = drawableResult.getDrawable();
                r6 = drawable32 instanceof BitmapDrawable ? (BitmapDrawable) drawable32 : key;
                if (r6 != 0 && (bitmap = r6.getBitmap()) != null) {
                    bitmap.prepareToDraw();
                    Unit unit4 = Unit.INSTANCE;
                }
                Drawable drawable222 = drawableResult.getDrawable();
                boolean isSampled22 = drawableResult.getIsSampled();
                DataSource dataSource22 = drawableResult.getDataSource();
                this.this$0.validateDrawable(drawable222);
                writeToMemoryCache = this.this$0.writeToMemoryCache(this.$request, this.$memoryCacheKey, drawable222, isSampled22);
                ImageRequest imageRequest722 = this.$request;
                MemoryCache.Key key222 = this.$memoryCacheKey;
                if (Boxing.boxBoolean(writeToMemoryCache).booleanValue()) {
                    key = key222;
                }
                return new SuccessResult(drawable222, imageRequest722, new ImageResult.Metadata(key, isSampled22, dataSource22, ((RealInterceptorChain) this.$chain).getCached() != null));
            }
            i3 = i4;
            i4 = i3 + 1;
            Transformation transformation2 = list.get(i3);
            BitmapPool bitmapPool2 = engineInterceptor4.bitmapPool;
            Intrinsics.checkNotNullExpressionValue(input, "bitmap");
            this.L$0 = imageRequest4;
            this.L$1 = size4;
            this.L$2 = eventListener4;
            this.L$3 = engineInterceptor4;
            this.L$4 = drawableResult3;
            this.L$5 = list;
            key = null;
            this.L$6 = null;
            this.I$0 = i4;
            this.I$1 = i2;
            this.label = 3;
            transform = transformation2.transform(bitmapPool2, input, size4, this);
            if (transform == coroutine_suspended) {
                return coroutine_suspended;
            }
            input = (Bitmap) transform;
            JobKt.ensureActive(get$context());
            if (i4 > i2) {
            }
        }
        FetchResult fetchResult2 = (FetchResult) fetch;
        eventListener.fetchEnd(imageRequest, fetcher, options, fetchResult2);
        if (fetchResult2 instanceof SourceResult) {
            try {
                JobKt.ensureActive(get$context());
                if (i == 0 && imageRequest.getTarget() == null && !imageRequest.getMemoryCachePolicy().getWriteEnabled()) {
                    decoder = EmptyDecoder.INSTANCE;
                } else {
                    decoder = imageRequest.getDecoder();
                    if (decoder == null) {
                        componentRegistry = engineInterceptor.registry;
                        decoder = ComponentRegistries.requireDecoder(componentRegistry, imageRequest.getData(), ((SourceResult) fetchResult2).getSource(), ((SourceResult) fetchResult2).getMimeType());
                    }
                }
                eventListener.decodeStart(imageRequest, decoder, options);
                this.L$0 = engineInterceptor;
                this.L$1 = imageRequest;
                this.L$2 = size;
                this.L$3 = eventListener;
                this.L$4 = options;
                this.L$5 = fetchResult2;
                this.L$6 = decoder;
                this.label = 2;
                EngineInterceptor engineInterceptor8 = engineInterceptor;
                ImageRequest imageRequest8 = imageRequest;
                Size size9 = size;
                EventListener eventListener8 = eventListener;
                decode = decoder.decode(engineInterceptor.bitmapPool, ((SourceResult) fetchResult2).getSource(), size, options, this);
                if (decode == coroutine_suspended) {
                    return coroutine_suspended;
                }
                imageRequest2 = imageRequest8;
                engineInterceptor2 = engineInterceptor8;
                fetchResult = fetchResult2;
                options2 = options;
                eventListener2 = eventListener8;
                size2 = size9;
                DecodeResult decodeResult2 = (DecodeResult) decode;
                eventListener2.decodeEnd(imageRequest2, decoder, options2, decodeResult2);
                drawableResult = new DrawableResult(decodeResult2.getDrawable(), decodeResult2.isSampled(), ((SourceResult) fetchResult).getDataSource());
                eventListener3 = eventListener2;
                options = options2;
                size3 = size2;
                EngineInterceptor engineInterceptor72 = engineInterceptor2;
                imageRequest3 = imageRequest2;
                engineInterceptor3 = engineInterceptor72;
                JobKt.ensureActive(get$context());
                transformations = imageRequest3.getTransformations();
                if (transformations.isEmpty()) {
                }
            } catch (Throwable th2) {
                th = th2;
                fetchResult = fetchResult2;
                Extensions.closeQuietly(((SourceResult) fetchResult).getSource());
                throw th;
            }
        } else {
            EngineInterceptor engineInterceptor9 = engineInterceptor;
            ImageRequest imageRequest9 = imageRequest;
            Size size10 = size;
            EventListener eventListener9 = eventListener;
            if (!(fetchResult2 instanceof DrawableResult)) {
                throw new NoWhenBranchMatchedException();
            }
            drawableResult = (DrawableResult) fetchResult2;
            imageRequest3 = imageRequest9;
            engineInterceptor3 = engineInterceptor9;
            eventListener3 = eventListener9;
            size3 = size10;
            JobKt.ensureActive(get$context());
            transformations = imageRequest3.getTransformations();
            if (transformations.isEmpty()) {
            }
        }
    }
}
