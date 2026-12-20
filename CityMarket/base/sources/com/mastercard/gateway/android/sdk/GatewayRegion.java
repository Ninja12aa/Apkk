package com.mastercard.gateway.android.sdk;

import B.l;
import androidx.camera.camera2.pipe.internal.j;
import org.jetbrains.annotations.NotNull;
import p092fd.b;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: GatewaySDK.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007j\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018¨\u0006\u0019"}, d2 = {"Lcom/mastercard/gateway/android/sdk/GatewayRegion;", "", "prefix", "", "(Ljava/lang/String;ILjava/lang/String;)V", "apiBaseUrl", "getApiBaseUrl", "()Ljava/lang/String;", "baseUrl", "getBaseUrl", "ASIA_PACIFIC", "EUROPE", "NORTH_AMERICA", "INDIA", "CHINA", "MTF", "QA01", "QA02", "QA03", "QA04", "QA05", "QA06", "QA07", "PEAT", "SAUDI_ARABIA", "gateway-android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public enum GatewayRegion {
    ASIA_PACIFIC("ap.gateway.mastercard.com"),
    EUROPE("eu.gateway.mastercard.com"),
    NORTH_AMERICA("na.gateway.mastercard.com"),
    INDIA("in.gateway.mastercard.com"),
    CHINA("gateway.sspriceless.cn"),
    MTF("mtf.gateway.mastercard.com"),
    QA01("qa01.gateway.mastercard.com"),
    QA02("qa02.gateway.mastercard.com"),
    QA03("qa03.gateway.mastercard.com"),
    QA04("qa04.gateway.mastercard.com"),
    QA05("qa05.gateway.mastercard.com"),
    QA06("qa06.gateway.mastercard.com"),
    QA07("qa07.gateway.mastercard.com"),
    PEAT("perf.gateway.mastercard.com"),
    SAUDI_ARABIA("ksa.gateway.mastercard.com");

    private static final /* synthetic */ p092fd.a $ENTRIES = b.a(values());

    @NotNull
    private final String apiBaseUrl;

    @NotNull
    private final String baseUrl;

    GatewayRegion(String str) {
        String strK = l.k("https://", str);
        this.baseUrl = strK;
        this.apiBaseUrl = j.l(strK, "/api/rest/");
    }

    @NotNull
    public static p092fd.a<GatewayRegion> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getApiBaseUrl() {
        return this.apiBaseUrl;
    }

    @NotNull
    public final String getBaseUrl() {
        return this.baseUrl;
    }
}
