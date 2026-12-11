package io.opentelemetry.exporter.internal.compression;

import java.io.IOException;
import java.io.OutputStream;
import java.util.zip.GZIPOutputStream;

/* loaded from: classes4.dex */
public final class GzipCompressor implements Compressor {
    private static final GzipCompressor INSTANCE = new GzipCompressor();

    private GzipCompressor() {
    }

    public static GzipCompressor getInstance() {
        return INSTANCE;
    }

    @Override // io.opentelemetry.exporter.internal.compression.Compressor
    public String getEncoding() {
        return "gzip";
    }

    @Override // io.opentelemetry.exporter.internal.compression.Compressor
    public OutputStream compress(OutputStream outputStream) throws IOException {
        return new GZIPOutputStream(outputStream);
    }
}
