package com.onesignal.logger;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.Arrays;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ILogHttpSender.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\bHÆ\u0003J=\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/onesignal/logger/LogHttpRequest;", "", "url", "", "headers", "", "contentType", "body", "", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;[B)V", "getBody", "()[B", "getContentType", "()Ljava/lang/String;", "getHeaders", "()Ljava/util/Map;", "getUrl", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class LogHttpRequest {
    private final byte[] body;
    private final String contentType;
    private final Map<String, String> headers;
    private final String url;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LogHttpRequest copy$default(LogHttpRequest logHttpRequest, String str, Map map, String str2, byte[] bArr, int i, Object obj) {
        if ((i & 1) != 0) {
            str = logHttpRequest.url;
        }
        if ((i & 2) != 0) {
            map = logHttpRequest.headers;
        }
        if ((i & 4) != 0) {
            str2 = logHttpRequest.contentType;
        }
        if ((i & 8) != 0) {
            bArr = logHttpRequest.body;
        }
        return logHttpRequest.copy(str, map, str2, bArr);
    }

    /* renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public final Map<String, String> component2() {
        return this.headers;
    }

    /* renamed from: component3, reason: from getter */
    public final String getContentType() {
        return this.contentType;
    }

    /* renamed from: component4, reason: from getter */
    public final byte[] getBody() {
        return this.body;
    }

    public final LogHttpRequest copy(String url, Map<String, String> headers, String contentType, byte[] body) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(body, "body");
        return new LogHttpRequest(url, headers, contentType, body);
    }

    public String toString() {
        return "LogHttpRequest(url=" + this.url + ", headers=" + this.headers + ", contentType=" + this.contentType + ", body=" + Arrays.toString(this.body) + ')';
    }

    public LogHttpRequest(String url, Map<String, String> headers, String contentType, byte[] body) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(body, "body");
        this.url = url;
        this.headers = headers;
        this.contentType = contentType;
        this.body = body;
    }

    public final String getUrl() {
        return this.url;
    }

    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    public final String getContentType() {
        return this.contentType;
    }

    public final byte[] getBody() {
        return this.body;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LogHttpRequest)) {
            return false;
        }
        LogHttpRequest logHttpRequest = (LogHttpRequest) other;
        return Intrinsics.areEqual(this.url, logHttpRequest.url) && Intrinsics.areEqual(this.headers, logHttpRequest.headers) && Intrinsics.areEqual(this.contentType, logHttpRequest.contentType) && Arrays.equals(this.body, logHttpRequest.body);
    }

    public int hashCode() {
        return (((((this.url.hashCode() * 31) + this.headers.hashCode()) * 31) + this.contentType.hashCode()) * 31) + Arrays.hashCode(this.body);
    }
}
