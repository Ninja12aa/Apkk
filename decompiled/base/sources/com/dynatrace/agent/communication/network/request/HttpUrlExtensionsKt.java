package com.dynatrace.agent.communication.network.request;

import com.dynatrace.agent.communication.network.model.RetryInfo;
import com.dynatrace.agent.storage.db.EndPointInfo;
import java.util.zip.CRC32;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;

/* compiled from: HttpUrlExtensions.kt */
/* loaded from: classes.dex */
public final class HttpUrlExtensionsKt {
    public static final HttpUrl.Builder addBaseQueryParameters(HttpUrl.Builder builder, EndPointInfo endPointInfo, String version, long j) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(endPointInfo, "endPointInfo");
        Intrinsics.checkNotNullParameter(version, "version");
        builder.addQueryParameter("ty", "mb");
        builder.addQueryParameter("pv", "4");
        builder.addQueryParameter("tt", "android");
        builder.addQueryParameter("av", version);
        builder.addQueryParameter("ai", endPointInfo.getApplicationId());
        builder.addQueryParameter("cr", String.valueOf(j));
        return builder;
    }

    public static final HttpUrl.Builder addRetryQueryParameters(HttpUrl.Builder builder, RetryInfo retryInfo) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        if (retryInfo == null) {
            return builder;
        }
        builder.addQueryParameter("rc", String.valueOf(retryInfo.getCount()));
        if (retryInfo.getReason() != null) {
            builder.addQueryParameter("rr", retryInfo.getReason());
        }
        return builder;
    }

    public static final HttpUrl.Builder addBodyQueryParameters(HttpUrl.Builder builder, byte[] body, Compression compression, String str, Function0 timeStampGenerator) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(compression, "compression");
        Intrinsics.checkNotNullParameter(timeStampGenerator, "timeStampGenerator");
        builder.addQueryParameter("cy", "event");
        if (str != null) {
            builder.addQueryParameter("pr", str);
        }
        builder.addQueryParameter("bc", generateCrcChecksum(body));
        if (compression != Compression.UNCOMPRESSED) {
            builder.addQueryParameter("co", compression.getDescription());
        }
        builder.addQueryParameter("st", String.valueOf(((Number) timeStampGenerator.invoke()).longValue()));
        return builder;
    }

    public static final HttpUrl.Builder addServerIdParameter(HttpUrl.Builder builder, Integer num) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        if (num != null) {
            builder.addQueryParameter("si", String.valueOf(num.intValue()));
        }
        return builder;
    }

    public static final HttpUrl buildWithQueryChecksum(HttpUrl.Builder builder) {
        byte[] encodeToByteArray;
        Intrinsics.checkNotNullParameter(builder, "<this>");
        HttpUrl build = builder.build();
        String encodedQuery = build.encodedQuery();
        return build.newBuilder().addQueryParameter("qc", (encodedQuery == null || (encodeToByteArray = StringsKt.encodeToByteArray(encodedQuery)) == null) ? null : generateCrcChecksum(encodeToByteArray)).addQueryParameter("end", "1").build();
    }

    public static final String generateCrcChecksum(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        CRC32 crc32 = new CRC32();
        crc32.update(bArr);
        return String.valueOf(crc32.getValue());
    }
}
