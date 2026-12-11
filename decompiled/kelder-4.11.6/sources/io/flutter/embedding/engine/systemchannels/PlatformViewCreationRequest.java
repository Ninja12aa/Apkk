package io.flutter.embedding.engine.systemchannels;

import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public class PlatformViewCreationRequest {
    public final int direction;
    public final RequestedDisplayMode displayMode;
    public final double logicalHeight;
    public final double logicalLeft;
    public final double logicalTop;
    public final double logicalWidth;
    public final ByteBuffer params;
    public final int viewId;
    public final String viewType;

    public enum RequestedDisplayMode {
        TEXTURE_WITH_VIRTUAL_FALLBACK,
        TEXTURE_WITH_HYBRID_FALLBACK,
        HYBRID_ONLY
    }

    public PlatformViewCreationRequest(int i5, String str, double d4, double d6, double d7, double d8, int i6, ByteBuffer byteBuffer) {
        this(i5, str, d4, d6, d7, d8, i6, RequestedDisplayMode.TEXTURE_WITH_VIRTUAL_FALLBACK, byteBuffer);
    }

    public static PlatformViewCreationRequest createHCPPRequest(int i5, String str, int i6, ByteBuffer byteBuffer) {
        return new PlatformViewCreationRequest(i5, str, 0.0d, 0.0d, 0.0d, 0.0d, i6, null, byteBuffer);
    }

    public static PlatformViewCreationRequest createHybridCompositionRequest(int i5, String str, int i6, ByteBuffer byteBuffer) {
        return new PlatformViewCreationRequest(i5, str, 0.0d, 0.0d, 0.0d, 0.0d, i6, RequestedDisplayMode.HYBRID_ONLY, byteBuffer);
    }

    public static PlatformViewCreationRequest createTLHCWithFallbackRequest(int i5, String str, double d4, double d6, double d7, double d8, int i6, boolean z2, ByteBuffer byteBuffer) {
        return new PlatformViewCreationRequest(i5, str, d4, d6, d7, d8, i6, z2 ? RequestedDisplayMode.TEXTURE_WITH_HYBRID_FALLBACK : RequestedDisplayMode.TEXTURE_WITH_VIRTUAL_FALLBACK, byteBuffer);
    }

    public PlatformViewCreationRequest(int i5, String str, double d4, double d6, double d7, double d8, int i6, RequestedDisplayMode requestedDisplayMode, ByteBuffer byteBuffer) {
        this.viewId = i5;
        this.viewType = str;
        this.logicalTop = d4;
        this.logicalLeft = d6;
        this.logicalWidth = d7;
        this.logicalHeight = d8;
        this.direction = i6;
        this.displayMode = requestedDisplayMode;
        this.params = byteBuffer;
    }
}
