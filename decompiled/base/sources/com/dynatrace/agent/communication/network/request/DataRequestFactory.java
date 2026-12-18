package com.dynatrace.agent.communication.network.request;

import com.dynatrace.agent.communication.network.CompressionToolkitKt;
import com.dynatrace.agent.communication.network.datasource.DataRequest;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;

/* compiled from: DataRequestFactory.kt */
/* loaded from: classes.dex */
public final class DataRequestFactory {
    private final Function0 timestampProvider;
    private final boolean useCompression;
    private final String version;

    public DataRequestFactory(String version, Function0 timestampProvider, boolean z) {
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(timestampProvider, "timestampProvider");
        this.version = version;
        this.timestampProvider = timestampProvider;
        this.useCompression = z;
    }

    public final Request createRequest(DataRequest dataRequest) {
        byte[] encodeToByteArray;
        MediaType mediaType;
        Compression compression;
        Intrinsics.checkNotNullParameter(dataRequest, "dataRequest");
        if (this.useCompression) {
            encodeToByteArray = CompressionToolkitKt.gzipDeflate(dataRequest.getBody());
            mediaType = MediaType.Companion.get("application/octet-stream");
            compression = Compression.GZIP;
        } else {
            encodeToByteArray = StringsKt.encodeToByteArray(dataRequest.getBody());
            mediaType = MediaType.Companion.get("application/json;charset=UTF-8");
            compression = Compression.UNCOMPRESSED;
        }
        byte[] bArr = encodeToByteArray;
        MediaType mediaType2 = mediaType;
        Headers.Builder add = new Headers.Builder().add("accept-encoding", "gzip");
        return new Request.Builder().post(RequestBody.Companion.create$default(RequestBody.Companion, bArr, mediaType2, 0, 0, 6, (Object) null)).headers(add.build()).url(HttpUrlExtensionsKt.buildWithQueryChecksum(HttpUrlExtensionsKt.addServerIdParameter(HttpUrlExtensionsKt.addRetryQueryParameters(HttpUrlExtensionsKt.addBodyQueryParameters(HttpUrlExtensionsKt.addBaseQueryParameters(HttpUrl.Companion.get(dataRequest.getEndPointInfo().getUrl()).newBuilder(), dataRequest.getEndPointInfo(), this.version, dataRequest.getServerData().getConfig().getRevision()), bArr, compression, dataRequest.isPriority() ? "high" : null, this.timestampProvider), dataRequest.getRetryInfo()), dataRequest.getServerId()))).build();
    }
}
