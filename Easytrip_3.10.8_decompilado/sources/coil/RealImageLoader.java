package coil;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.lifecycle.Lifecycle;
import coil.EventListener;
import coil.ImageLoader;
import coil.bitmap.BitmapPool;
import coil.bitmap.BitmapReferenceCounter;
import coil.decode.BitmapFactoryDecoder;
import coil.decode.DataSource;
import coil.decode.DrawableDecoderService;
import coil.fetch.AssetUriFetcher;
import coil.fetch.BitmapFetcher;
import coil.fetch.ContentUriFetcher;
import coil.fetch.DrawableFetcher;
import coil.fetch.FileFetcher;
import coil.fetch.HttpUriFetcher;
import coil.fetch.HttpUrlFetcher;
import coil.fetch.ResourceUriFetcher;
import coil.intercept.EngineInterceptor;
import coil.intercept.Interceptor;
import coil.intercept.RealInterceptorChain;
import coil.map.FileUriMapper;
import coil.map.ResourceIntMapper;
import coil.map.ResourceUriMapper;
import coil.map.StringMapper;
import coil.memory.DelegateService;
import coil.memory.MemoryCacheService;
import coil.memory.RealMemoryCache;
import coil.memory.RequestDelegate;
import coil.memory.RequestService;
import coil.memory.TargetDelegate;
import coil.memory.ViewTargetRequestManager;
import coil.request.BaseTargetDisposable;
import coil.request.DefaultRequestOptions;
import coil.request.Disposable;
import coil.request.ErrorResult;
import coil.request.ImageRequest;
import coil.request.ImageResult;
import coil.request.NullRequestData;
import coil.request.NullRequestDataException;
import coil.request.SuccessResult;
import coil.request.ViewTargetDisposable;
import coil.size.Size;
import coil.size.SizeResolver;
import coil.target.ViewTarget;
import coil.util.Extensions;
import coil.util.ImageLoaderOptions;
import coil.util.Lifecycles;
import coil.util.Logger;
import coil.util.SystemCallbacks;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.File;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import okhttp3.Call;
import okhttp3.HttpUrl;

/* compiled from: RealImageLoader.kt */
@Metadata(d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 ]2\u00020\u0001:\u0001]BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0002\u0010\u0014J\u0010\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020<H\u0016J\u0019\u0010=\u001a\u00020>2\u0006\u0010;\u001a\u00020<H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010?J;\u0010@\u001a\u00020>2\u0006\u0010;\u001a\u00020<2\u0006\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020D2\b\u0010E\u001a\u0004\u0018\u00010F2\u0006\u0010G\u001a\u00020HH\u0082Hø\u0001\u0000¢\u0006\u0002\u0010IJ!\u0010J\u001a\u00020>2\u0006\u0010K\u001a\u00020<2\u0006\u0010A\u001a\u00020BH\u0083@ø\u0001\u0000¢\u0006\u0002\u0010LJ\b\u0010M\u001a\u00020NH\u0016J\u0018\u0010O\u001a\u00020P2\u0006\u0010;\u001a\u00020<2\u0006\u0010G\u001a\u00020HH\u0002J)\u0010Q\u001a\u00020P2\u0006\u0010R\u001a\u00020S2\u0006\u0010T\u001a\u00020U2\u0006\u0010G\u001a\u00020HH\u0082Hø\u0001\u0000¢\u0006\u0002\u0010VJ)\u0010W\u001a\u00020P2\u0006\u0010R\u001a\u00020X2\u0006\u0010T\u001a\u00020U2\u0006\u0010G\u001a\u00020HH\u0082Hø\u0001\u0000¢\u0006\u0002\u0010YJ\u000e\u0010Z\u001a\u00020P2\u0006\u0010[\u001a\u00020BJ\b\u0010\\\u001a\u00020PH\u0016R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0014\u0010%\u001a\b\u0012\u0004\u0012\u00020'0&X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u000e\u0010.\u001a\u00020/X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u000e\u00102\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u000204X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u000206X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006^"}, d2 = {"Lcoil/RealImageLoader;", "Lcoil/ImageLoader;", "context", "Landroid/content/Context;", "defaults", "Lcoil/request/DefaultRequestOptions;", "bitmapPool", "Lcoil/bitmap/BitmapPool;", "memoryCache", "Lcoil/memory/RealMemoryCache;", "callFactory", "Lokhttp3/Call$Factory;", "eventListenerFactory", "Lcoil/EventListener$Factory;", "componentRegistry", "Lcoil/ComponentRegistry;", SDKConstants.PARAM_GAME_REQUESTS_OPTIONS, "Lcoil/util/ImageLoaderOptions;", "logger", "Lcoil/util/Logger;", "(Landroid/content/Context;Lcoil/request/DefaultRequestOptions;Lcoil/bitmap/BitmapPool;Lcoil/memory/RealMemoryCache;Lokhttp3/Call$Factory;Lcoil/EventListener$Factory;Lcoil/ComponentRegistry;Lcoil/util/ImageLoaderOptions;Lcoil/util/Logger;)V", "getBitmapPool", "()Lcoil/bitmap/BitmapPool;", "getCallFactory", "()Lokhttp3/Call$Factory;", "getComponentRegistry", "()Lcoil/ComponentRegistry;", "getContext", "()Landroid/content/Context;", "getDefaults", "()Lcoil/request/DefaultRequestOptions;", "delegateService", "Lcoil/memory/DelegateService;", "drawableDecoder", "Lcoil/decode/DrawableDecoderService;", "getEventListenerFactory", "()Lcoil/EventListener$Factory;", "interceptors", "", "Lcoil/intercept/Interceptor;", "isShutdown", "Ljava/util/concurrent/atomic/AtomicBoolean;", "getLogger", "()Lcoil/util/Logger;", "getMemoryCache", "()Lcoil/memory/RealMemoryCache;", "memoryCacheService", "Lcoil/memory/MemoryCacheService;", "getOptions", "()Lcoil/util/ImageLoaderOptions;", "registry", "requestService", "Lcoil/memory/RequestService;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "systemCallbacks", "Lcoil/util/SystemCallbacks;", "enqueue", "Lcoil/request/Disposable;", "request", "Lcoil/request/ImageRequest;", "execute", "Lcoil/request/ImageResult;", "(Lcoil/request/ImageRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executeChain", "type", "", "size", "Lcoil/size/Size;", "cached", "Landroid/graphics/Bitmap;", "eventListener", "Lcoil/EventListener;", "(Lcoil/request/ImageRequest;ILcoil/size/Size;Landroid/graphics/Bitmap;Lcoil/EventListener;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executeMain", "initialRequest", "(Lcoil/request/ImageRequest;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "newBuilder", "Lcoil/ImageLoader$Builder;", "onCancel", "", "onError", "result", "Lcoil/request/ErrorResult;", "targetDelegate", "Lcoil/memory/TargetDelegate;", "(Lcoil/request/ErrorResult;Lcoil/memory/TargetDelegate;Lcoil/EventListener;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onSuccess", "Lcoil/request/SuccessResult;", "(Lcoil/request/SuccessResult;Lcoil/memory/TargetDelegate;Lcoil/EventListener;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onTrimMemory", FirebaseAnalytics.Param.LEVEL, "shutdown", "Companion", "coil-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes3.dex */
public final class RealImageLoader implements ImageLoader {
    private static final String TAG = "RealImageLoader";
    private final BitmapPool bitmapPool;
    private final Call.Factory callFactory;
    private final ComponentRegistry componentRegistry;
    private final Context context;
    private final DefaultRequestOptions defaults;
    private final DelegateService delegateService;
    private final DrawableDecoderService drawableDecoder;
    private final EventListener.Factory eventListenerFactory;
    private final List<Interceptor> interceptors;
    private final AtomicBoolean isShutdown;
    private final Logger logger;
    private final RealMemoryCache memoryCache;
    private final MemoryCacheService memoryCacheService;
    private final ImageLoaderOptions options;
    private final ComponentRegistry registry;
    private final RequestService requestService;
    private final CoroutineScope scope;
    private final SystemCallbacks systemCallbacks;

    public RealImageLoader(Context context, DefaultRequestOptions defaults, BitmapPool bitmapPool, RealMemoryCache memoryCache, Call.Factory callFactory, EventListener.Factory eventListenerFactory, ComponentRegistry componentRegistry, ImageLoaderOptions options, Logger logger) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(defaults, "defaults");
        Intrinsics.checkNotNullParameter(bitmapPool, "bitmapPool");
        Intrinsics.checkNotNullParameter(memoryCache, "memoryCache");
        Intrinsics.checkNotNullParameter(callFactory, "callFactory");
        Intrinsics.checkNotNullParameter(eventListenerFactory, "eventListenerFactory");
        Intrinsics.checkNotNullParameter(componentRegistry, "componentRegistry");
        Intrinsics.checkNotNullParameter(options, "options");
        this.context = context;
        this.defaults = defaults;
        this.bitmapPool = bitmapPool;
        this.memoryCache = memoryCache;
        this.callFactory = callFactory;
        this.eventListenerFactory = eventListenerFactory;
        this.componentRegistry = componentRegistry;
        this.options = options;
        this.logger = logger;
        CompletableJob SupervisorJob$default = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null);
        Dispatchers dispatchers = Dispatchers.INSTANCE;
        this.scope = CoroutineScopeKt.CoroutineScope(SupervisorJob$default.plus(Dispatchers.getMain().getImmediate()).plus(new RealImageLoader$special$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.INSTANCE, this)));
        this.delegateService = new DelegateService(this, getMemoryCache().getReferenceCounter(), logger);
        MemoryCacheService memoryCacheService = new MemoryCacheService(getMemoryCache().getReferenceCounter(), getMemoryCache().getStrongMemoryCache(), getMemoryCache().getWeakMemoryCache());
        this.memoryCacheService = memoryCacheService;
        RequestService requestService = new RequestService(logger);
        this.requestService = requestService;
        DrawableDecoderService drawableDecoderService = new DrawableDecoderService(getBitmapPool());
        this.drawableDecoder = drawableDecoderService;
        SystemCallbacks systemCallbacks = new SystemCallbacks(this, context);
        this.systemCallbacks = systemCallbacks;
        ComponentRegistry build = componentRegistry.newBuilder().add(new StringMapper(), String.class).add(new FileUriMapper(), Uri.class).add(new ResourceUriMapper(context), Uri.class).add(new ResourceIntMapper(context), Integer.class).add(new HttpUriFetcher(callFactory), Uri.class).add(new HttpUrlFetcher(callFactory), HttpUrl.class).add(new FileFetcher(options.getAddLastModifiedToFileCacheKey()), File.class).add(new AssetUriFetcher(context), Uri.class).add(new ContentUriFetcher(context), Uri.class).add(new ResourceUriFetcher(context, drawableDecoderService), Uri.class).add(new DrawableFetcher(drawableDecoderService), Drawable.class).add(new BitmapFetcher(), Bitmap.class).add(new BitmapFactoryDecoder(context)).build();
        this.registry = build;
        this.interceptors = CollectionsKt.plus((Collection<? extends EngineInterceptor>) build.getInterceptors$coil_base_release(), new EngineInterceptor(build, getBitmapPool(), getMemoryCache().getReferenceCounter(), getMemoryCache().getStrongMemoryCache(), memoryCacheService, requestService, systemCallbacks, drawableDecoderService, logger));
        this.isShutdown = new AtomicBoolean(false);
    }

    public final Context getContext() {
        return this.context;
    }

    @Override // coil.ImageLoader
    public DefaultRequestOptions getDefaults() {
        return this.defaults;
    }

    @Override // coil.ImageLoader
    public BitmapPool getBitmapPool() {
        return this.bitmapPool;
    }

    @Override // coil.ImageLoader
    public RealMemoryCache getMemoryCache() {
        return this.memoryCache;
    }

    public final Call.Factory getCallFactory() {
        return this.callFactory;
    }

    public final EventListener.Factory getEventListenerFactory() {
        return this.eventListenerFactory;
    }

    public final ComponentRegistry getComponentRegistry() {
        return this.componentRegistry;
    }

    public final ImageLoaderOptions getOptions() {
        return this.options;
    }

    public final Logger getLogger() {
        return this.logger;
    }

    @Override // coil.ImageLoader
    public Disposable enqueue(ImageRequest request) {
        Job launch$default;
        Intrinsics.checkNotNullParameter(request, "request");
        launch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new RealImageLoader$enqueue$job$1(this, request, null), 3, null);
        if (request.getTarget() instanceof ViewTarget) {
            return new ViewTargetDisposable(Extensions.getRequestManager(((ViewTarget) request.getTarget()).getView()).setCurrentRequestJob(launch$default), (ViewTarget) request.getTarget());
        }
        return new BaseTargetDisposable(launch$default);
    }

    @Override // coil.ImageLoader
    public Object execute(ImageRequest imageRequest, Continuation<? super ImageResult> continuation) {
        if (imageRequest.getTarget() instanceof ViewTarget) {
            ViewTargetRequestManager requestManager = Extensions.getRequestManager(((ViewTarget) imageRequest.getTarget()).getView());
            Job job = (Job) continuation.getContext().get(Job.INSTANCE);
            Intrinsics.checkNotNull(job);
            requestManager.setCurrentRequestJob(job);
        }
        Dispatchers dispatchers = Dispatchers.INSTANCE;
        return BuildersKt.withContext(Dispatchers.getMain().getImmediate(), new RealImageLoader$execute$2(this, imageRequest, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(4:(2:3|(4:5|6|7|8))|7|8|(3:(0)|(1:225)|(1:88))) */
    /* JADX WARN: Code restructure failed: missing block: B:263:0x014d, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:264:0x014e, code lost:
    
        r16 = " - ";
        r1 = r9;
        r5 = r5;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:8:0x002e. Please report as an issue. */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x0150: MOVE (r1 I:??[OBJECT, ARRAY]) = (r9 I:??[OBJECT, ARRAY]), block:B:264:0x014e */
    /* JADX WARN: Removed duplicated region for block: B:100:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02ce A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0504  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0286 A[Catch: all -> 0x0461, TryCatch #1 {all -> 0x0461, blocks: (B:169:0x0261, B:171:0x0286, B:175:0x02a2), top: B:168:0x0261 }] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02a2 A[Catch: all -> 0x0461, TRY_LEAVE, TryCatch #1 {all -> 0x0461, blocks: (B:169:0x0261, B:171:0x0286, B:175:0x02a2), top: B:168:0x0261 }] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0209 A[Catch: all -> 0x0466, TryCatch #3 {all -> 0x0466, blocks: (B:193:0x01ee, B:197:0x0209, B:198:0x0211, B:214:0x021e, B:216:0x020e, B:217:0x01f5), top: B:192:0x01ee }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0505 A[Catch: all -> 0x004e, TRY_LEAVE, TryCatch #9 {all -> 0x004e, blocks: (B:13:0x0049, B:14:0x04f7, B:19:0x0505, B:34:0x0492, B:36:0x0496, B:39:0x04d3, B:43:0x04a8, B:45:0x04af, B:46:0x04d0, B:47:0x0512, B:48:0x0515), top: B:7:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:200:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0256 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x022d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x021e A[Catch: all -> 0x0466, TRY_LEAVE, TryCatch #3 {all -> 0x0466, blocks: (B:193:0x01ee, B:197:0x0209, B:198:0x0211, B:214:0x021e, B:216:0x020e, B:217:0x01f5), top: B:192:0x01ee }] */
    /* JADX WARN: Removed duplicated region for block: B:216:0x020e A[Catch: all -> 0x0466, TryCatch #3 {all -> 0x0466, blocks: (B:193:0x01ee, B:197:0x0209, B:198:0x0211, B:214:0x021e, B:216:0x020e, B:217:0x01f5), top: B:192:0x01ee }] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x01f5 A[Catch: all -> 0x0466, TryCatch #3 {all -> 0x0466, blocks: (B:193:0x01ee, B:197:0x0209, B:198:0x0211, B:214:0x021e, B:216:0x020e, B:217:0x01f5), top: B:192:0x01ee }] */
    /* JADX WARN: Removed duplicated region for block: B:228:0x01e9 A[Catch: all -> 0x047a, TRY_LEAVE, TryCatch #20 {all -> 0x047a, blocks: (B:188:0x01db, B:201:0x0223, B:203:0x0238, B:228:0x01e9), top: B:187:0x01db }] */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0446 A[Catch: all -> 0x0450, TRY_LEAVE, TryCatch #11 {all -> 0x0450, blocks: (B:24:0x0438, B:29:0x0446, B:108:0x041b, B:116:0x03f0, B:121:0x040e, B:122:0x0418), top: B:115:0x03f0 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0496 A[Catch: all -> 0x004e, TryCatch #9 {all -> 0x004e, blocks: (B:13:0x0049, B:14:0x04f7, B:19:0x0505, B:34:0x0492, B:36:0x0496, B:39:0x04d3, B:43:0x04a8, B:45:0x04af, B:46:0x04d0, B:47:0x0512, B:48:0x0515), top: B:7:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0512 A[Catch: all -> 0x004e, TRY_ENTER, TryCatch #9 {all -> 0x004e, blocks: (B:13:0x0049, B:14:0x04f7, B:19:0x0505, B:34:0x0492, B:36:0x0496, B:39:0x04d3, B:43:0x04a8, B:45:0x04af, B:46:0x04d0, B:47:0x0512, B:48:0x0515), top: B:7:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0355 A[Catch: all -> 0x0389, TRY_LEAVE, TryCatch #5 {all -> 0x0389, blocks: (B:57:0x034b, B:73:0x0355), top: B:56:0x034b }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x03a9 A[Catch: all -> 0x03be, TryCatch #23 {all -> 0x03be, blocks: (B:79:0x039b, B:81:0x03a9, B:83:0x03ad, B:86:0x03b6, B:87:0x03bd), top: B:78:0x039b }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0031  */
    /* JADX WARN: Type inference failed for: r5v0, types: [coil.memory.RequestDelegate, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object executeMain(ImageRequest imageRequest, int i, Continuation<? super ImageResult> continuation) {
        RealImageLoader$executeMain$1 realImageLoader$executeMain$1;
        ?? r5;
        String str;
        String str2;
        ImageRequest imageRequest2;
        TargetDelegate targetDelegate;
        EventListener eventListener;
        RequestDelegate requestDelegate;
        ErrorResult errorResult;
        ImageRequest imageRequest3;
        EventListener eventListener2;
        RequestDelegate requestDelegate2;
        ImageRequest.Listener listener;
        RealImageLoader realImageLoader;
        EventListener eventListener3;
        RealImageLoader realImageLoader2;
        RequestDelegate requestDelegate3;
        Bitmap bitmap;
        BitmapDrawable bitmapDrawable;
        ImageRequest.Listener listener2;
        Object size;
        int i2;
        Bitmap bitmap2;
        Object obj;
        RealImageLoader realImageLoader3;
        RequestDelegate requestDelegate4;
        RequestDelegate requestDelegate5;
        RequestDelegate requestDelegate6;
        Object obj2;
        RealImageLoader realImageLoader4;
        RequestDelegate requestDelegate7;
        Object obj3;
        RequestDelegate requestDelegate8;
        EventListener eventListener4;
        RealImageLoader realImageLoader5;
        ImageResult imageResult;
        String str3;
        RealImageLoader realImageLoader6;
        SuccessResult successResult;
        ImageRequest request;
        ImageResult.Metadata metadata;
        ImageRequest imageRequest4;
        EventListener eventListener5;
        TargetDelegate targetDelegate2;
        RequestDelegate requestDelegate9;
        ImageResult imageResult2;
        ErrorResult errorResult2;
        ImageRequest request2;
        StringBuilder sb;
        RequestDelegate requestDelegate10;
        BitmapReferenceCounter referenceCounter;
        Drawable drawable;
        Bitmap bitmap3;
        ImageRequest.Listener listener3;
        BitmapReferenceCounter referenceCounter2;
        Drawable drawable2;
        Bitmap bitmap4;
        ImageRequest.Listener listener4;
        RealImageLoader realImageLoader7 = this;
        int i3 = i;
        try {
            if (continuation instanceof RealImageLoader$executeMain$1) {
                realImageLoader$executeMain$1 = (RealImageLoader$executeMain$1) continuation;
                if ((realImageLoader$executeMain$1.label & Integer.MIN_VALUE) != 0) {
                    realImageLoader$executeMain$1.label -= Integer.MIN_VALUE;
                    Object obj4 = realImageLoader$executeMain$1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    r5 = realImageLoader$executeMain$1.label;
                    switch (r5) {
                        case 0:
                            ResultKt.throwOnFailure(obj4);
                            if (realImageLoader7.isShutdown.get()) {
                                throw new IllegalStateException("The image loader is shutdown.".toString());
                            }
                            imageRequest2 = ImageRequest.newBuilder$default(imageRequest, null, 1, null).defaults(getDefaults()).build();
                            eventListener = getEventListenerFactory().create(imageRequest2);
                            targetDelegate = realImageLoader7.delegateService.createTargetDelegate(imageRequest2.getTarget(), i3, eventListener);
                            DelegateService delegateService = realImageLoader7.delegateService;
                            Job job = (Job) realImageLoader$executeMain$1.getContext().get(Job.INSTANCE);
                            Intrinsics.checkNotNull(job);
                            RequestDelegate createRequestDelegate = delegateService.createRequestDelegate(imageRequest2, targetDelegate, job);
                            try {
                                if (Intrinsics.areEqual(imageRequest2.getData(), NullRequestData.INSTANCE)) {
                                    str = " - ";
                                    str2 = "🚨 Failed - ";
                                    try {
                                        throw new NullRequestDataException();
                                    } catch (Throwable th) {
                                        th = th;
                                        realImageLoader7 = this;
                                        requestDelegate = createRequestDelegate;
                                        if (th instanceof CancellationException) {
                                        }
                                    }
                                } else {
                                    try {
                                        try {
                                            if (i3 == 0) {
                                                try {
                                                    Lifecycle lifecycle = imageRequest2.getLifecycle();
                                                    if (!lifecycle.getState().isAtLeast(Lifecycle.State.STARTED)) {
                                                        realImageLoader$executeMain$1.L$0 = realImageLoader7;
                                                        realImageLoader$executeMain$1.L$1 = imageRequest2;
                                                        realImageLoader$executeMain$1.L$2 = eventListener;
                                                        realImageLoader$executeMain$1.L$3 = targetDelegate;
                                                        realImageLoader$executeMain$1.L$4 = createRequestDelegate;
                                                        realImageLoader$executeMain$1.I$0 = i3;
                                                        realImageLoader$executeMain$1.label = 1;
                                                        if (Lifecycles.observeStarted(lifecycle, realImageLoader$executeMain$1) == coroutine_suspended) {
                                                            return coroutine_suspended;
                                                        }
                                                        realImageLoader = realImageLoader7;
                                                        requestDelegate4 = createRequestDelegate;
                                                        eventListener3 = eventListener;
                                                        realImageLoader2 = realImageLoader;
                                                        requestDelegate3 = requestDelegate4;
                                                        RealMemoryCache.Value value = realImageLoader2.memoryCacheService.get(imageRequest2.getPlaceholderMemoryCacheKey());
                                                        bitmap = value == null ? null : value.getBitmap();
                                                        Extensions.setMetadata(targetDelegate, null);
                                                        if (bitmap == null) {
                                                            bitmapDrawable = null;
                                                        } else {
                                                            Resources resources = imageRequest2.getContext().getResources();
                                                            Intrinsics.checkNotNullExpressionValue(resources, "context.resources");
                                                            bitmapDrawable = new BitmapDrawable(resources, bitmap);
                                                        }
                                                        targetDelegate.start(bitmapDrawable == null ? imageRequest2.getPlaceholder() : bitmapDrawable, bitmap);
                                                        eventListener3.onStart(imageRequest2);
                                                        listener2 = imageRequest2.getListener();
                                                        if (listener2 != null) {
                                                            listener2.onStart(imageRequest2);
                                                            Unit unit = Unit.INSTANCE;
                                                        }
                                                        BitmapReferenceCounter referenceCounter3 = realImageLoader2.getMemoryCache().getReferenceCounter();
                                                        if (bitmap != null) {
                                                            try {
                                                                referenceCounter3.decrement(bitmap);
                                                            } catch (Throwable th2) {
                                                                th = th2;
                                                                str = " - ";
                                                                realImageLoader7 = realImageLoader2;
                                                                str2 = "🚨 Failed - ";
                                                                eventListener = eventListener3;
                                                                requestDelegate = requestDelegate3;
                                                                if (th instanceof CancellationException) {
                                                                }
                                                            }
                                                        }
                                                        eventListener3.resolveSizeStart(imageRequest2);
                                                        SizeResolver sizeResolver = imageRequest2.getSizeResolver();
                                                        realImageLoader$executeMain$1.L$0 = realImageLoader2;
                                                        realImageLoader$executeMain$1.L$1 = imageRequest2;
                                                        realImageLoader$executeMain$1.L$2 = eventListener3;
                                                        realImageLoader$executeMain$1.L$3 = targetDelegate;
                                                        realImageLoader$executeMain$1.L$4 = requestDelegate3;
                                                        realImageLoader$executeMain$1.L$5 = bitmap;
                                                        realImageLoader$executeMain$1.I$0 = i3;
                                                        realImageLoader$executeMain$1.label = 2;
                                                        size = sizeResolver.size(realImageLoader$executeMain$1);
                                                        if (size == coroutine_suspended) {
                                                            return coroutine_suspended;
                                                        }
                                                        i2 = i3;
                                                        bitmap2 = bitmap;
                                                        RealImageLoader realImageLoader8 = realImageLoader2;
                                                        eventListener = eventListener3;
                                                        obj = size;
                                                        realImageLoader3 = realImageLoader8;
                                                        requestDelegate6 = requestDelegate3;
                                                        try {
                                                            Size size2 = (Size) obj;
                                                            eventListener.resolveSizeEnd(imageRequest2, size2);
                                                            RealInterceptorChain realInterceptorChain = new RealInterceptorChain(imageRequest2, i2, realImageLoader3.interceptors, 0, imageRequest2, size2, bitmap2, eventListener);
                                                            if (realImageLoader3.getOptions().getLaunchInterceptorChainOnMainThread()) {
                                                                CoroutineDispatcher dispatcher = imageRequest2.getDispatcher();
                                                                RealImageLoader$executeChain$2 realImageLoader$executeChain$2 = new RealImageLoader$executeChain$2(realInterceptorChain, imageRequest2, null);
                                                                realImageLoader$executeMain$1.L$0 = realImageLoader3;
                                                                realImageLoader$executeMain$1.L$1 = imageRequest2;
                                                                realImageLoader$executeMain$1.L$2 = eventListener;
                                                                realImageLoader$executeMain$1.L$3 = targetDelegate;
                                                                realImageLoader$executeMain$1.L$4 = requestDelegate6;
                                                                realImageLoader$executeMain$1.L$5 = null;
                                                                realImageLoader$executeMain$1.label = 4;
                                                                Object withContext = BuildersKt.withContext(dispatcher, realImageLoader$executeChain$2, realImageLoader$executeMain$1);
                                                                obj2 = withContext;
                                                                if (withContext == coroutine_suspended) {
                                                                    return coroutine_suspended;
                                                                }
                                                            } else {
                                                                realImageLoader$executeMain$1.L$0 = realImageLoader3;
                                                                realImageLoader$executeMain$1.L$1 = imageRequest2;
                                                                realImageLoader$executeMain$1.L$2 = eventListener;
                                                                realImageLoader$executeMain$1.L$3 = targetDelegate;
                                                                realImageLoader$executeMain$1.L$4 = requestDelegate6;
                                                                realImageLoader$executeMain$1.L$5 = null;
                                                                realImageLoader$executeMain$1.label = 3;
                                                                Object proceed = realInterceptorChain.proceed(imageRequest2, realImageLoader$executeMain$1);
                                                                obj2 = proceed;
                                                                if (proceed == coroutine_suspended) {
                                                                    return coroutine_suspended;
                                                                }
                                                            }
                                                            realImageLoader4 = realImageLoader3;
                                                            obj3 = obj2;
                                                            requestDelegate7 = requestDelegate6;
                                                            requestDelegate8 = requestDelegate7;
                                                            eventListener4 = eventListener;
                                                            realImageLoader5 = realImageLoader4;
                                                            try {
                                                                imageResult = (ImageResult) obj3;
                                                                if (imageResult instanceof SuccessResult) {
                                                                    str = " - ";
                                                                    try {
                                                                        if (imageResult instanceof ErrorResult) {
                                                                            errorResult2 = (ErrorResult) imageResult;
                                                                            request2 = errorResult2.getRequest();
                                                                            Logger logger = realImageLoader5.getLogger();
                                                                            if (logger == null) {
                                                                                str2 = "🚨 Failed - ";
                                                                            } else {
                                                                                if (logger.getLevel() <= 4) {
                                                                                    str2 = "🚨 Failed - ";
                                                                                    try {
                                                                                        sb = new StringBuilder(str2);
                                                                                        sb.append(request2.getData());
                                                                                    } catch (Throwable th3) {
                                                                                        th = th3;
                                                                                    }
                                                                                    try {
                                                                                        sb.append(str);
                                                                                        sb.append(errorResult2.getThrowable());
                                                                                        str = str;
                                                                                        logger.log(TAG, 4, sb.toString(), null);
                                                                                    } catch (Throwable th4) {
                                                                                        th = th4;
                                                                                        str = str;
                                                                                        realImageLoader7 = realImageLoader5;
                                                                                        requestDelegate = requestDelegate8;
                                                                                        eventListener = eventListener4;
                                                                                        if (th instanceof CancellationException) {
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    str2 = "🚨 Failed - ";
                                                                                }
                                                                                Unit unit2 = Unit.INSTANCE;
                                                                            }
                                                                            Extensions.setMetadata(targetDelegate, null);
                                                                            realImageLoader$executeMain$1.L$0 = realImageLoader5;
                                                                            realImageLoader$executeMain$1.L$1 = imageRequest2;
                                                                            realImageLoader$executeMain$1.L$2 = eventListener4;
                                                                            realImageLoader$executeMain$1.L$3 = targetDelegate;
                                                                            realImageLoader$executeMain$1.L$4 = requestDelegate8;
                                                                            realImageLoader$executeMain$1.L$5 = imageResult;
                                                                            realImageLoader$executeMain$1.L$6 = errorResult2;
                                                                            realImageLoader$executeMain$1.L$7 = request2;
                                                                            realImageLoader$executeMain$1.label = 6;
                                                                            if (targetDelegate.error(errorResult2, realImageLoader$executeMain$1) == coroutine_suspended) {
                                                                                return coroutine_suspended;
                                                                            }
                                                                            eventListener4.onError(request2, errorResult2.getThrowable());
                                                                            listener4 = request2.getListener();
                                                                            if (listener4 == null) {
                                                                                listener4.onError(request2, errorResult2.getThrowable());
                                                                                Unit unit3 = Unit.INSTANCE;
                                                                            }
                                                                        }
                                                                        requestDelegate8.complete();
                                                                        return imageResult;
                                                                    } catch (Throwable th5) {
                                                                        th = th5;
                                                                        str2 = "🚨 Failed - ";
                                                                    }
                                                                } else {
                                                                    try {
                                                                        SuccessResult successResult2 = (SuccessResult) imageResult;
                                                                        try {
                                                                            request = successResult2.getRequest();
                                                                            metadata = successResult2.getMetadata();
                                                                            DataSource dataSource = metadata.getDataSource();
                                                                            Logger logger2 = realImageLoader5.getLogger();
                                                                            if (logger2 == null) {
                                                                                str = " - ";
                                                                                str3 = "🚨 Failed - ";
                                                                            } else {
                                                                                str = " - ";
                                                                                try {
                                                                                    str3 = "🚨 Failed - ";
                                                                                    if (logger2.getLevel() <= 4) {
                                                                                        try {
                                                                                            logger2.log(TAG, 4, Extensions.getEmoji(dataSource) + " Successful (" + dataSource.name() + ") - " + request.getData(), null);
                                                                                        } catch (Throwable th6) {
                                                                                            th = th6;
                                                                                            realImageLoader7 = realImageLoader5;
                                                                                            realImageLoader6 = realImageLoader7;
                                                                                            successResult = successResult2;
                                                                                            try {
                                                                                                referenceCounter = realImageLoader6.getMemoryCache().getReferenceCounter();
                                                                                                drawable = successResult.getDrawable();
                                                                                                if (drawable != null) {
                                                                                                    Boxing.boxBoolean(referenceCounter.decrement(bitmap3));
                                                                                                }
                                                                                                throw th;
                                                                                            } catch (Throwable th7) {
                                                                                                th = th7;
                                                                                                requestDelegate = requestDelegate8;
                                                                                                eventListener = eventListener4;
                                                                                                str2 = str3;
                                                                                                if (th instanceof CancellationException) {
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    Unit unit4 = Unit.INSTANCE;
                                                                                } catch (Throwable th8) {
                                                                                    th = th8;
                                                                                    str3 = "🚨 Failed - ";
                                                                                    realImageLoader7 = realImageLoader5;
                                                                                    realImageLoader6 = realImageLoader7;
                                                                                    successResult = successResult2;
                                                                                    referenceCounter = realImageLoader6.getMemoryCache().getReferenceCounter();
                                                                                    drawable = successResult.getDrawable();
                                                                                    if (drawable != null) {
                                                                                    }
                                                                                    throw th;
                                                                                }
                                                                            }
                                                                            Extensions.setMetadata(targetDelegate, metadata);
                                                                            realImageLoader$executeMain$1.L$0 = realImageLoader5;
                                                                            realImageLoader$executeMain$1.L$1 = imageRequest2;
                                                                            realImageLoader$executeMain$1.L$2 = eventListener4;
                                                                            realImageLoader$executeMain$1.L$3 = targetDelegate;
                                                                            realImageLoader$executeMain$1.L$4 = requestDelegate8;
                                                                            realImageLoader$executeMain$1.L$5 = imageResult;
                                                                            realImageLoader$executeMain$1.L$6 = realImageLoader5;
                                                                            realImageLoader$executeMain$1.L$7 = successResult2;
                                                                            realImageLoader$executeMain$1.L$8 = request;
                                                                            realImageLoader$executeMain$1.L$9 = metadata;
                                                                            realImageLoader$executeMain$1.label = 5;
                                                                            if (targetDelegate.success(successResult2, realImageLoader$executeMain$1) == coroutine_suspended) {
                                                                                return coroutine_suspended;
                                                                            }
                                                                            realImageLoader7 = realImageLoader5;
                                                                            imageRequest4 = imageRequest2;
                                                                            successResult = successResult2;
                                                                            eventListener5 = eventListener4;
                                                                            targetDelegate2 = targetDelegate;
                                                                            requestDelegate9 = requestDelegate8;
                                                                            imageResult2 = imageResult;
                                                                            realImageLoader6 = realImageLoader7;
                                                                            try {
                                                                                eventListener5.onSuccess(request, metadata);
                                                                                listener3 = request.getListener();
                                                                                if (listener3 == null) {
                                                                                    listener3.onSuccess(request, metadata);
                                                                                    Unit unit5 = Unit.INSTANCE;
                                                                                }
                                                                                try {
                                                                                    referenceCounter2 = realImageLoader6.getMemoryCache().getReferenceCounter();
                                                                                    drawable2 = successResult.getDrawable();
                                                                                    if (drawable2 != null && (drawable2 instanceof BitmapDrawable) && (bitmap4 = ((BitmapDrawable) drawable2).getBitmap()) != null) {
                                                                                        Boxing.boxBoolean(referenceCounter2.decrement(bitmap4));
                                                                                    }
                                                                                    imageResult = imageResult2;
                                                                                    requestDelegate8 = requestDelegate9;
                                                                                    requestDelegate8.complete();
                                                                                    return imageResult;
                                                                                } catch (Throwable th9) {
                                                                                    th = th9;
                                                                                    requestDelegate = requestDelegate9;
                                                                                    targetDelegate = targetDelegate2;
                                                                                    eventListener = eventListener5;
                                                                                    str2 = str3;
                                                                                    imageRequest2 = imageRequest4;
                                                                                    if (th instanceof CancellationException) {
                                                                                        realImageLoader7.onCancel(imageRequest2, eventListener);
                                                                                        throw th;
                                                                                    }
                                                                                    ErrorResult errorResult3 = realImageLoader7.requestService.errorResult(imageRequest2, th);
                                                                                    ImageRequest request3 = errorResult3.getRequest();
                                                                                    Logger logger3 = realImageLoader7.getLogger();
                                                                                    if (logger3 != null) {
                                                                                        if (logger3.getLevel() <= 4) {
                                                                                            logger3.log(TAG, 4, str2 + request3.getData() + str + errorResult3.getThrowable(), null);
                                                                                        }
                                                                                        Unit unit6 = Unit.INSTANCE;
                                                                                    }
                                                                                    Extensions.setMetadata(targetDelegate, null);
                                                                                    realImageLoader$executeMain$1.L$0 = eventListener;
                                                                                    realImageLoader$executeMain$1.L$1 = requestDelegate;
                                                                                    realImageLoader$executeMain$1.L$2 = errorResult3;
                                                                                    realImageLoader$executeMain$1.L$3 = request3;
                                                                                    realImageLoader$executeMain$1.L$4 = null;
                                                                                    realImageLoader$executeMain$1.L$5 = null;
                                                                                    realImageLoader$executeMain$1.L$6 = null;
                                                                                    realImageLoader$executeMain$1.L$7 = null;
                                                                                    realImageLoader$executeMain$1.L$8 = null;
                                                                                    realImageLoader$executeMain$1.L$9 = null;
                                                                                    realImageLoader$executeMain$1.label = 7;
                                                                                    if (targetDelegate.error(errorResult3, realImageLoader$executeMain$1) == coroutine_suspended) {
                                                                                        return coroutine_suspended;
                                                                                    }
                                                                                    errorResult = errorResult3;
                                                                                    imageRequest3 = request3;
                                                                                    eventListener2 = eventListener;
                                                                                    requestDelegate2 = requestDelegate;
                                                                                    eventListener2.onError(imageRequest3, errorResult.getThrowable());
                                                                                    listener = imageRequest3.getListener();
                                                                                    if (listener == null) {
                                                                                    }
                                                                                    return errorResult;
                                                                                }
                                                                            } catch (Throwable th10) {
                                                                                th = th10;
                                                                                requestDelegate8 = requestDelegate9;
                                                                                targetDelegate = targetDelegate2;
                                                                                eventListener4 = eventListener5;
                                                                                imageRequest2 = imageRequest4;
                                                                                referenceCounter = realImageLoader6.getMemoryCache().getReferenceCounter();
                                                                                drawable = successResult.getDrawable();
                                                                                if (drawable != null && (drawable instanceof BitmapDrawable) && (bitmap3 = ((BitmapDrawable) drawable).getBitmap()) != null) {
                                                                                    Boxing.boxBoolean(referenceCounter.decrement(bitmap3));
                                                                                }
                                                                                throw th;
                                                                            }
                                                                        } catch (Throwable th11) {
                                                                            th = th11;
                                                                            str = " - ";
                                                                        }
                                                                    } catch (Throwable th12) {
                                                                        th = th12;
                                                                        str = " - ";
                                                                        str3 = "🚨 Failed - ";
                                                                        realImageLoader7 = realImageLoader5;
                                                                        requestDelegate = requestDelegate8;
                                                                        eventListener = eventListener4;
                                                                        str2 = str3;
                                                                        if (th instanceof CancellationException) {
                                                                        }
                                                                    }
                                                                }
                                                            } catch (Throwable th13) {
                                                                th = th13;
                                                                str = " - ";
                                                                str2 = "🚨 Failed - ";
                                                            }
                                                        } catch (Throwable th14) {
                                                            th = th14;
                                                            str = " - ";
                                                            requestDelegate5 = requestDelegate6;
                                                            str2 = "🚨 Failed - ";
                                                            realImageLoader7 = realImageLoader3;
                                                            requestDelegate = requestDelegate5;
                                                            if (th instanceof CancellationException) {
                                                            }
                                                        }
                                                    }
                                                } catch (Throwable th15) {
                                                    th = th15;
                                                    str = " - ";
                                                    RequestDelegate requestDelegate11 = createRequestDelegate;
                                                    str2 = "🚨 Failed - ";
                                                    requestDelegate = requestDelegate11;
                                                    if (th instanceof CancellationException) {
                                                    }
                                                }
                                            }
                                            Extensions.setMetadata(targetDelegate, null);
                                            if (bitmap == null) {
                                            }
                                            targetDelegate.start(bitmapDrawable == null ? imageRequest2.getPlaceholder() : bitmapDrawable, bitmap);
                                            eventListener3.onStart(imageRequest2);
                                            listener2 = imageRequest2.getListener();
                                            if (listener2 != null) {
                                            }
                                            BitmapReferenceCounter referenceCounter32 = realImageLoader2.getMemoryCache().getReferenceCounter();
                                            if (bitmap != null) {
                                            }
                                            eventListener3.resolveSizeStart(imageRequest2);
                                            SizeResolver sizeResolver2 = imageRequest2.getSizeResolver();
                                            realImageLoader$executeMain$1.L$0 = realImageLoader2;
                                            realImageLoader$executeMain$1.L$1 = imageRequest2;
                                            realImageLoader$executeMain$1.L$2 = eventListener3;
                                            realImageLoader$executeMain$1.L$3 = targetDelegate;
                                            realImageLoader$executeMain$1.L$4 = requestDelegate3;
                                            realImageLoader$executeMain$1.L$5 = bitmap;
                                            realImageLoader$executeMain$1.I$0 = i3;
                                            realImageLoader$executeMain$1.label = 2;
                                            size = sizeResolver2.size(realImageLoader$executeMain$1);
                                            if (size == coroutine_suspended) {
                                            }
                                        } catch (Throwable th16) {
                                            str = " - ";
                                            str2 = "🚨 Failed - ";
                                            try {
                                                BitmapReferenceCounter referenceCounter4 = realImageLoader2.getMemoryCache().getReferenceCounter();
                                                if (bitmap != null) {
                                                    referenceCounter4.decrement(bitmap);
                                                }
                                                throw th16;
                                            } catch (Throwable th17) {
                                                th = th17;
                                                realImageLoader7 = realImageLoader2;
                                                eventListener = eventListener3;
                                                requestDelegate = requestDelegate3;
                                                if (th instanceof CancellationException) {
                                                }
                                            }
                                        }
                                        RealMemoryCache.Value value2 = realImageLoader2.memoryCacheService.get(imageRequest2.getPlaceholderMemoryCacheKey());
                                        if (value2 == null) {
                                        }
                                    } catch (Throwable th18) {
                                        th = th18;
                                        str = " - ";
                                        str2 = "🚨 Failed - ";
                                    }
                                    eventListener3 = eventListener;
                                    realImageLoader2 = realImageLoader7;
                                    requestDelegate3 = createRequestDelegate;
                                }
                            } catch (Throwable th19) {
                                th = th19;
                                str = " - ";
                                str2 = "🚨 Failed - ";
                            }
                            break;
                        case 1:
                            i3 = realImageLoader$executeMain$1.I$0;
                            RequestDelegate requestDelegate12 = (RequestDelegate) realImageLoader$executeMain$1.L$4;
                            targetDelegate = (TargetDelegate) realImageLoader$executeMain$1.L$3;
                            eventListener = (EventListener) realImageLoader$executeMain$1.L$2;
                            imageRequest2 = (ImageRequest) realImageLoader$executeMain$1.L$1;
                            realImageLoader = (RealImageLoader) realImageLoader$executeMain$1.L$0;
                            ResultKt.throwOnFailure(obj4);
                            requestDelegate4 = requestDelegate12;
                            eventListener3 = eventListener;
                            realImageLoader2 = realImageLoader;
                            requestDelegate3 = requestDelegate4;
                            RealMemoryCache.Value value22 = realImageLoader2.memoryCacheService.get(imageRequest2.getPlaceholderMemoryCacheKey());
                            if (value22 == null) {
                            }
                            Extensions.setMetadata(targetDelegate, null);
                            if (bitmap == null) {
                            }
                            targetDelegate.start(bitmapDrawable == null ? imageRequest2.getPlaceholder() : bitmapDrawable, bitmap);
                            eventListener3.onStart(imageRequest2);
                            listener2 = imageRequest2.getListener();
                            if (listener2 != null) {
                            }
                            BitmapReferenceCounter referenceCounter322 = realImageLoader2.getMemoryCache().getReferenceCounter();
                            if (bitmap != null) {
                            }
                            eventListener3.resolveSizeStart(imageRequest2);
                            SizeResolver sizeResolver22 = imageRequest2.getSizeResolver();
                            realImageLoader$executeMain$1.L$0 = realImageLoader2;
                            realImageLoader$executeMain$1.L$1 = imageRequest2;
                            realImageLoader$executeMain$1.L$2 = eventListener3;
                            realImageLoader$executeMain$1.L$3 = targetDelegate;
                            realImageLoader$executeMain$1.L$4 = requestDelegate3;
                            realImageLoader$executeMain$1.L$5 = bitmap;
                            realImageLoader$executeMain$1.I$0 = i3;
                            realImageLoader$executeMain$1.label = 2;
                            size = sizeResolver22.size(realImageLoader$executeMain$1);
                            if (size == coroutine_suspended) {
                            }
                            break;
                        case 2:
                            int i4 = realImageLoader$executeMain$1.I$0;
                            Bitmap bitmap5 = (Bitmap) realImageLoader$executeMain$1.L$5;
                            RequestDelegate requestDelegate13 = (RequestDelegate) realImageLoader$executeMain$1.L$4;
                            targetDelegate = (TargetDelegate) realImageLoader$executeMain$1.L$3;
                            EventListener eventListener6 = (EventListener) realImageLoader$executeMain$1.L$2;
                            imageRequest2 = (ImageRequest) realImageLoader$executeMain$1.L$1;
                            realImageLoader3 = (RealImageLoader) realImageLoader$executeMain$1.L$0;
                            try {
                                ResultKt.throwOnFailure(obj4);
                                i2 = i4;
                                bitmap2 = bitmap5;
                                requestDelegate6 = requestDelegate13;
                                eventListener = eventListener6;
                                obj = obj4;
                                Size size22 = (Size) obj;
                                eventListener.resolveSizeEnd(imageRequest2, size22);
                                RealInterceptorChain realInterceptorChain2 = new RealInterceptorChain(imageRequest2, i2, realImageLoader3.interceptors, 0, imageRequest2, size22, bitmap2, eventListener);
                                if (realImageLoader3.getOptions().getLaunchInterceptorChainOnMainThread()) {
                                }
                                realImageLoader4 = realImageLoader3;
                                obj3 = obj2;
                                requestDelegate7 = requestDelegate6;
                                requestDelegate8 = requestDelegate7;
                                eventListener4 = eventListener;
                                realImageLoader5 = realImageLoader4;
                                imageResult = (ImageResult) obj3;
                                if (imageResult instanceof SuccessResult) {
                                }
                            } catch (Throwable th20) {
                                th = th20;
                                str = " - ";
                                requestDelegate5 = requestDelegate13;
                                eventListener = eventListener6;
                                str2 = "🚨 Failed - ";
                                realImageLoader7 = realImageLoader3;
                                requestDelegate = requestDelegate5;
                                if (th instanceof CancellationException) {
                                }
                            }
                            break;
                        case 3:
                            RequestDelegate requestDelegate14 = (RequestDelegate) realImageLoader$executeMain$1.L$4;
                            targetDelegate = (TargetDelegate) realImageLoader$executeMain$1.L$3;
                            eventListener = (EventListener) realImageLoader$executeMain$1.L$2;
                            imageRequest2 = (ImageRequest) realImageLoader$executeMain$1.L$1;
                            realImageLoader4 = (RealImageLoader) realImageLoader$executeMain$1.L$0;
                            requestDelegate10 = requestDelegate14;
                            ResultKt.throwOnFailure(obj4);
                            obj3 = obj4;
                            requestDelegate7 = requestDelegate10;
                            requestDelegate8 = requestDelegate7;
                            eventListener4 = eventListener;
                            realImageLoader5 = realImageLoader4;
                            imageResult = (ImageResult) obj3;
                            if (imageResult instanceof SuccessResult) {
                            }
                            break;
                        case 4:
                            RequestDelegate requestDelegate15 = (RequestDelegate) realImageLoader$executeMain$1.L$4;
                            targetDelegate = (TargetDelegate) realImageLoader$executeMain$1.L$3;
                            eventListener = (EventListener) realImageLoader$executeMain$1.L$2;
                            imageRequest2 = (ImageRequest) realImageLoader$executeMain$1.L$1;
                            realImageLoader4 = (RealImageLoader) realImageLoader$executeMain$1.L$0;
                            requestDelegate10 = requestDelegate15;
                            ResultKt.throwOnFailure(obj4);
                            obj3 = obj4;
                            requestDelegate7 = requestDelegate10;
                            requestDelegate8 = requestDelegate7;
                            eventListener4 = eventListener;
                            realImageLoader5 = realImageLoader4;
                            imageResult = (ImageResult) obj3;
                            if (imageResult instanceof SuccessResult) {
                            }
                            break;
                        case 5:
                            ImageResult.Metadata metadata2 = (ImageResult.Metadata) realImageLoader$executeMain$1.L$9;
                            request = (ImageRequest) realImageLoader$executeMain$1.L$8;
                            successResult = (SuccessResult) realImageLoader$executeMain$1.L$7;
                            realImageLoader6 = (RealImageLoader) realImageLoader$executeMain$1.L$6;
                            imageResult2 = (ImageResult) realImageLoader$executeMain$1.L$5;
                            requestDelegate9 = (RequestDelegate) realImageLoader$executeMain$1.L$4;
                            targetDelegate2 = (TargetDelegate) realImageLoader$executeMain$1.L$3;
                            eventListener5 = (EventListener) realImageLoader$executeMain$1.L$2;
                            imageRequest4 = (ImageRequest) realImageLoader$executeMain$1.L$1;
                            RealImageLoader realImageLoader9 = (RealImageLoader) realImageLoader$executeMain$1.L$0;
                            try {
                                ResultKt.throwOnFailure(obj4);
                                metadata = metadata2;
                                str3 = "🚨 Failed - ";
                                realImageLoader7 = realImageLoader9;
                                str = " - ";
                                eventListener5.onSuccess(request, metadata);
                                listener3 = request.getListener();
                                if (listener3 == null) {
                                }
                                referenceCounter2 = realImageLoader6.getMemoryCache().getReferenceCounter();
                                drawable2 = successResult.getDrawable();
                                if (drawable2 != null) {
                                    Boxing.boxBoolean(referenceCounter2.decrement(bitmap4));
                                    break;
                                }
                                imageResult = imageResult2;
                                requestDelegate8 = requestDelegate9;
                                requestDelegate8.complete();
                                return imageResult;
                            } catch (Throwable th21) {
                                th = th21;
                                str3 = "🚨 Failed - ";
                                requestDelegate8 = requestDelegate9;
                                targetDelegate = targetDelegate2;
                                eventListener4 = eventListener5;
                                realImageLoader7 = realImageLoader9;
                                str = " - ";
                                imageRequest2 = imageRequest4;
                                referenceCounter = realImageLoader6.getMemoryCache().getReferenceCounter();
                                drawable = successResult.getDrawable();
                                if (drawable != null) {
                                }
                                throw th;
                            }
                        case 6:
                            request2 = (ImageRequest) realImageLoader$executeMain$1.L$7;
                            errorResult2 = (ErrorResult) realImageLoader$executeMain$1.L$6;
                            imageResult = (ImageResult) realImageLoader$executeMain$1.L$5;
                            requestDelegate8 = (RequestDelegate) realImageLoader$executeMain$1.L$4;
                            targetDelegate = (TargetDelegate) realImageLoader$executeMain$1.L$3;
                            eventListener4 = (EventListener) realImageLoader$executeMain$1.L$2;
                            imageRequest2 = (ImageRequest) realImageLoader$executeMain$1.L$1;
                            realImageLoader5 = (RealImageLoader) realImageLoader$executeMain$1.L$0;
                            try {
                                ResultKt.throwOnFailure(obj4);
                                str = " - ";
                                str2 = "🚨 Failed - ";
                                eventListener4.onError(request2, errorResult2.getThrowable());
                                listener4 = request2.getListener();
                                if (listener4 == null) {
                                }
                                requestDelegate8.complete();
                                return imageResult;
                            } catch (Throwable th22) {
                                th = th22;
                                str = " - ";
                                realImageLoader7 = realImageLoader5;
                                str2 = "🚨 Failed - ";
                                requestDelegate = requestDelegate8;
                                eventListener = eventListener4;
                                if (th instanceof CancellationException) {
                                }
                            }
                            break;
                        case 7:
                            imageRequest3 = (ImageRequest) realImageLoader$executeMain$1.L$3;
                            errorResult = (ErrorResult) realImageLoader$executeMain$1.L$2;
                            RequestDelegate requestDelegate16 = (RequestDelegate) realImageLoader$executeMain$1.L$1;
                            eventListener2 = (EventListener) realImageLoader$executeMain$1.L$0;
                            ResultKt.throwOnFailure(obj4);
                            requestDelegate2 = requestDelegate16;
                            eventListener2.onError(imageRequest3, errorResult.getThrowable());
                            listener = imageRequest3.getListener();
                            if (listener == null) {
                                listener.onError(imageRequest3, errorResult.getThrowable());
                                Unit unit7 = Unit.INSTANCE;
                            }
                            return errorResult;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
            }
            switch (r5) {
            }
        } finally {
            r5.complete();
        }
        realImageLoader$executeMain$1 = new RealImageLoader$executeMain$1(realImageLoader7, continuation);
        Object obj42 = realImageLoader$executeMain$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r5 = realImageLoader$executeMain$1.label;
    }

    public final void onTrimMemory(int level) {
        getMemoryCache().getStrongMemoryCache().trimMemory(level);
        getMemoryCache().getWeakMemoryCache().trimMemory(level);
        getBitmapPool().trimMemory(level);
    }

    @Override // coil.ImageLoader
    public void shutdown() {
        if (this.isShutdown.getAndSet(true)) {
            return;
        }
        CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
        this.systemCallbacks.shutdown();
        getMemoryCache().clear();
        getBitmapPool().clear();
    }

    @Override // coil.ImageLoader
    public ImageLoader.Builder newBuilder() {
        return new ImageLoader.Builder(this);
    }

    private final Object executeChain(ImageRequest imageRequest, int i, Size size, Bitmap bitmap, EventListener eventListener, Continuation<? super ImageResult> continuation) {
        RealInterceptorChain realInterceptorChain = new RealInterceptorChain(imageRequest, i, this.interceptors, 0, imageRequest, size, bitmap, eventListener);
        if (getOptions().getLaunchInterceptorChainOnMainThread()) {
            InlineMarker.mark(0);
            Object proceed = realInterceptorChain.proceed(imageRequest, continuation);
            InlineMarker.mark(1);
            return proceed;
        }
        CoroutineDispatcher dispatcher = imageRequest.getDispatcher();
        RealImageLoader$executeChain$2 realImageLoader$executeChain$2 = new RealImageLoader$executeChain$2(realInterceptorChain, imageRequest, null);
        InlineMarker.mark(0);
        Object withContext = BuildersKt.withContext(dispatcher, realImageLoader$executeChain$2, continuation);
        InlineMarker.mark(1);
        return withContext;
    }

    /* JADX WARN: Finally extract failed */
    private final Object onSuccess(SuccessResult successResult, TargetDelegate targetDelegate, EventListener eventListener, Continuation<? super Unit> continuation) {
        Bitmap bitmap;
        Bitmap bitmap2;
        try {
            ImageRequest request = successResult.getRequest();
            ImageResult.Metadata metadata = successResult.getMetadata();
            DataSource dataSource = metadata.getDataSource();
            Logger logger = getLogger();
            if (logger != null && logger.getLevel() <= 4) {
                logger.log(TAG, 4, Extensions.getEmoji(dataSource) + " Successful (" + dataSource.name() + ") - " + request.getData(), null);
            }
            Extensions.setMetadata(targetDelegate, metadata);
            InlineMarker.mark(0);
            targetDelegate.success(successResult, continuation);
            InlineMarker.mark(1);
            eventListener.onSuccess(request, metadata);
            ImageRequest.Listener listener = request.getListener();
            if (listener != null) {
                listener.onSuccess(request, metadata);
            }
            InlineMarker.finallyStart(1);
            BitmapReferenceCounter referenceCounter = getMemoryCache().getReferenceCounter();
            Drawable drawable = successResult.getDrawable();
            if (drawable != null && (drawable instanceof BitmapDrawable) && (bitmap2 = ((BitmapDrawable) drawable).getBitmap()) != null) {
                referenceCounter.decrement(bitmap2);
            }
            InlineMarker.finallyEnd(1);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            InlineMarker.finallyStart(1);
            BitmapReferenceCounter referenceCounter2 = getMemoryCache().getReferenceCounter();
            Drawable drawable2 = successResult.getDrawable();
            if (drawable2 != null && (drawable2 instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) drawable2).getBitmap()) != null) {
                referenceCounter2.decrement(bitmap);
            }
            InlineMarker.finallyEnd(1);
            throw th;
        }
    }

    private final Object onError(ErrorResult errorResult, TargetDelegate targetDelegate, EventListener eventListener, Continuation<? super Unit> continuation) {
        ImageRequest request = errorResult.getRequest();
        Logger logger = getLogger();
        if (logger != null && logger.getLevel() <= 4) {
            logger.log(TAG, 4, "🚨 Failed - " + request.getData() + " - " + errorResult.getThrowable(), null);
        }
        Extensions.setMetadata(targetDelegate, null);
        InlineMarker.mark(0);
        targetDelegate.error(errorResult, continuation);
        InlineMarker.mark(1);
        eventListener.onError(request, errorResult.getThrowable());
        ImageRequest.Listener listener = request.getListener();
        if (listener != null) {
            listener.onError(request, errorResult.getThrowable());
        }
        return Unit.INSTANCE;
    }

    private final void onCancel(ImageRequest request, EventListener eventListener) {
        Logger logger = this.logger;
        if (logger != null && logger.getLevel() <= 4) {
            logger.log(TAG, 4, Intrinsics.stringPlus("🏗  Cancelled - ", request.getData()), null);
        }
        eventListener.onCancel(request);
        ImageRequest.Listener listener = request.getListener();
        if (listener == null) {
            return;
        }
        listener.onCancel(request);
    }
}
