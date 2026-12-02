package coil.fetch;

import android.os.NetworkOnMainThreadException;
import android.webkit.MimeTypeMap;
import androidx.exifinterface.media.ExifInterface;
import coil.bitmap.BitmapPool;
import coil.decode.DataSource;
import coil.decode.Options;
import coil.fetch.Fetcher;
import coil.network.HttpException;
import coil.size.Size;
import coil.util.ContinuationCallback;
import coil.util.Extensions;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.MainCoroutineDispatcher;
import okhttp3.CacheControl;
import okhttp3.Call;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.BufferedSource;

/* compiled from: HttpFetcher.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b \u0018\u0000 \u0019*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0001\u0019B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J1\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0010J\u001f\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000b\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0001¢\u0006\u0002\b\u0016J\u0011\u0010\u0017\u001a\u00020\u0013*\u00028\u0000H&¢\u0006\u0002\u0010\u0018R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001a"}, d2 = {"Lcoil/fetch/HttpFetcher;", ExifInterface.GPS_DIRECTION_TRUE, "", "Lcoil/fetch/Fetcher;", "callFactory", "Lokhttp3/Call$Factory;", "(Lokhttp3/Call$Factory;)V", "fetch", "Lcoil/fetch/FetchResult;", "pool", "Lcoil/bitmap/BitmapPool;", "data", "size", "Lcoil/size/Size;", SDKConstants.PARAM_GAME_REQUESTS_OPTIONS, "Lcoil/decode/Options;", "(Lcoil/bitmap/BitmapPool;Ljava/lang/Object;Lcoil/size/Size;Lcoil/decode/Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMimeType", "", "Lokhttp3/HttpUrl;", SDKConstants.PARAM_A2U_BODY, "Lokhttp3/ResponseBody;", "getMimeType$coil_base_release", "toHttpUrl", "(Ljava/lang/Object;)Lokhttp3/HttpUrl;", "Companion", "coil-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes3.dex */
public abstract class HttpFetcher<T> implements Fetcher<T> {
    private static final String MIME_TYPE_TEXT_PLAIN = "text/plain";
    private final Call.Factory callFactory;
    private static final CacheControl CACHE_CONTROL_FORCE_NETWORK_NO_CACHE = new CacheControl.Builder().noCache().noStore().build();
    private static final CacheControl CACHE_CONTROL_NO_NETWORK_NO_CACHE = new CacheControl.Builder().noCache().onlyIfCached().build();

    @Override // coil.fetch.Fetcher
    public Object fetch(BitmapPool bitmapPool, T t, Size size, Options options, Continuation<? super FetchResult> continuation) {
        return fetch$suspendImpl(this, bitmapPool, t, size, options, continuation);
    }

    public abstract HttpUrl toHttpUrl(T t);

    public HttpFetcher(Call.Factory callFactory) {
        Intrinsics.checkNotNullParameter(callFactory, "callFactory");
        this.callFactory = callFactory;
    }

    @Override // coil.fetch.Fetcher
    public boolean handles(T t) {
        return Fetcher.DefaultImpls.handles(this, t);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:13:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object fetch$suspendImpl(HttpFetcher httpFetcher, BitmapPool bitmapPool, Object obj, Size size, Options options, Continuation continuation) {
        HttpFetcher$fetch$1 httpFetcher$fetch$1;
        int i;
        HttpUrl httpUrl;
        Response response;
        if (continuation instanceof HttpFetcher$fetch$1) {
            httpFetcher$fetch$1 = (HttpFetcher$fetch$1) continuation;
            if ((httpFetcher$fetch$1.label & Integer.MIN_VALUE) != 0) {
                httpFetcher$fetch$1.label -= Integer.MIN_VALUE;
                Object obj2 = httpFetcher$fetch$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = httpFetcher$fetch$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj2);
                    httpUrl = httpFetcher.toHttpUrl(obj);
                    Request.Builder headers = new Request.Builder().url(httpUrl).headers(options.getHeaders());
                    boolean readEnabled = options.getNetworkCachePolicy().getReadEnabled();
                    boolean readEnabled2 = options.getDiskCachePolicy().getReadEnabled();
                    if (!readEnabled && readEnabled2) {
                        headers.cacheControl(CacheControl.FORCE_CACHE);
                    } else if (!readEnabled || readEnabled2) {
                        if (!readEnabled && !readEnabled2) {
                            headers.cacheControl(CACHE_CONTROL_NO_NETWORK_NO_CACHE);
                        }
                    } else if (options.getDiskCachePolicy().getWriteEnabled()) {
                        headers.cacheControl(CacheControl.FORCE_NETWORK);
                    } else {
                        headers.cacheControl(CACHE_CONTROL_FORCE_NETWORK_NO_CACHE);
                    }
                    if (httpFetcher$fetch$1.get$context().get(CoroutineDispatcher.INSTANCE) instanceof MainCoroutineDispatcher) {
                        if (readEnabled) {
                            throw new NetworkOnMainThreadException();
                        }
                        response = httpFetcher.callFactory.newCall(headers.build()).execute();
                        if (!response.isSuccessful()) {
                            ResponseBody body = response.body();
                            if (body != null) {
                                body.close();
                            }
                            Intrinsics.checkNotNullExpressionValue(response, "response");
                            throw new HttpException(response);
                        }
                        ResponseBody body2 = response.body();
                        if (body2 == null) {
                            throw new IllegalStateException("Null response body!".toString());
                        }
                        BufferedSource source = body2.source();
                        Intrinsics.checkNotNullExpressionValue(source, "body.source()");
                        return new SourceResult(source, httpFetcher.getMimeType$coil_base_release(httpUrl, body2), response.cacheResponse() != null ? DataSource.DISK : DataSource.NETWORK);
                    }
                    Call newCall = httpFetcher.callFactory.newCall(headers.build());
                    Intrinsics.checkNotNullExpressionValue(newCall, "callFactory.newCall(request.build())");
                    httpFetcher$fetch$1.L$0 = httpFetcher;
                    httpFetcher$fetch$1.L$1 = httpUrl;
                    httpFetcher$fetch$1.L$2 = newCall;
                    httpFetcher$fetch$1.label = 1;
                    CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(httpFetcher$fetch$1), 1);
                    cancellableContinuationImpl.initCancellability();
                    CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
                    ContinuationCallback continuationCallback = new ContinuationCallback(newCall, cancellableContinuationImpl2);
                    newCall.enqueue(continuationCallback);
                    cancellableContinuationImpl2.invokeOnCancellation(continuationCallback);
                    obj2 = cancellableContinuationImpl.getResult();
                    if (obj2 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        DebugProbesKt.probeCoroutineSuspended(httpFetcher$fetch$1);
                    }
                    if (obj2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    HttpUrl httpUrl2 = (HttpUrl) httpFetcher$fetch$1.L$1;
                    HttpFetcher httpFetcher2 = (HttpFetcher) httpFetcher$fetch$1.L$0;
                    ResultKt.throwOnFailure(obj2);
                    httpUrl = httpUrl2;
                    httpFetcher = httpFetcher2;
                }
                response = (Response) obj2;
                if (!response.isSuccessful()) {
                }
            }
        }
        httpFetcher$fetch$1 = new HttpFetcher$fetch$1(httpFetcher, continuation);
        Object obj22 = httpFetcher$fetch$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = httpFetcher$fetch$1.label;
        if (i != 0) {
        }
        response = (Response) obj22;
        if (!response.isSuccessful()) {
        }
    }

    public final String getMimeType$coil_base_release(HttpUrl data, ResponseBody body) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(body, "body");
        MediaType contentType = body.contentType();
        String mediaType = contentType == null ? null : contentType.toString();
        if (mediaType == null || StringsKt.startsWith$default(mediaType, MIME_TYPE_TEXT_PLAIN, false, 2, (Object) null)) {
            MimeTypeMap singleton = MimeTypeMap.getSingleton();
            Intrinsics.checkNotNullExpressionValue(singleton, "getSingleton()");
            String mimeTypeFromUrl = Extensions.getMimeTypeFromUrl(singleton, data.toString());
            if (mimeTypeFromUrl != null) {
                return mimeTypeFromUrl;
            }
        }
        if (mediaType == null) {
            return null;
        }
        return StringsKt.substringBefore$default(mediaType, ';', (String) null, 2, (Object) null);
    }
}
