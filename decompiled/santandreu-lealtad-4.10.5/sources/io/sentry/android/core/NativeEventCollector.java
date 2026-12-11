package io.sentry.android.core;

import androidx.core.app.NotificationCompat;
import io.sentry.SentryEnvelope;
import io.sentry.SentryEnvelopeItem;
import io.sentry.SentryEvent;
import io.sentry.SentryItemType;
import io.sentry.SentryLevel;
import io.sentry.cache.EnvelopeCache;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public final class NativeEventCollector {
    private static final String NATIVE_PLATFORM = "native";
    private static final long TIMESTAMP_TOLERANCE_MS = 5000;
    private final SentryAndroidOptions options;
    private final List<NativeEnvelopeMetadata> nativeEnvelopes = new ArrayList();
    private boolean collected = false;

    public NativeEventCollector(SentryAndroidOptions sentryAndroidOptions) {
        this.options = sentryAndroidOptions;
    }

    static final class NativeEnvelopeMetadata {
        private final File file;
        private final long timestampMs;

        NativeEnvelopeMetadata(File file, long j) {
            this.file = file;
            this.timestampMs = j;
        }

        File getFile() {
            return this.file;
        }

        long getTimestampMs() {
            return this.timestampMs;
        }
    }

    public static final class NativeEventData {
        private final SentryEnvelope envelope;
        private final SentryEvent event;
        private final File file;

        NativeEventData(SentryEvent sentryEvent, File file, SentryEnvelope sentryEnvelope) {
            this.event = sentryEvent;
            this.file = file;
            this.envelope = sentryEnvelope;
        }

        public SentryEvent getEvent() {
            return this.event;
        }

        public File getFile() {
            return this.file;
        }

        public SentryEnvelope getEnvelope() {
            return this.envelope;
        }
    }

    public void collect() {
        NativeEnvelopeMetadata extractNativeEnvelopeMetadata;
        if (this.collected) {
            return;
        }
        this.collected = true;
        String outboxPath = this.options.getOutboxPath();
        if (outboxPath == null) {
            this.options.getLogger().log(SentryLevel.DEBUG, "Outbox path is null, skipping native event collection.", new Object[0]);
            return;
        }
        File[] listFiles = new File(outboxPath).listFiles();
        if (listFiles == null) {
            this.options.getLogger().log(SentryLevel.DEBUG, "Outbox path is not a directory or an I/O error occurred: %s", outboxPath);
            return;
        }
        if (listFiles.length == 0) {
            this.options.getLogger().log(SentryLevel.DEBUG, "No envelope files found in outbox.", new Object[0]);
            return;
        }
        this.options.getLogger().log(SentryLevel.DEBUG, "Scanning %d files in outbox for native events.", Integer.valueOf(listFiles.length));
        for (File file : listFiles) {
            if (file.isFile() && isRelevantFileName(file.getName()) && (extractNativeEnvelopeMetadata = extractNativeEnvelopeMetadata(file)) != null) {
                this.nativeEnvelopes.add(extractNativeEnvelopeMetadata);
                this.options.getLogger().log(SentryLevel.DEBUG, "Found native event in outbox: %s (timestamp: %d)", file.getName(), Long.valueOf(extractNativeEnvelopeMetadata.getTimestampMs()));
            }
        }
        this.options.getLogger().log(SentryLevel.DEBUG, "Collected %d native events from outbox.", Integer.valueOf(this.nativeEnvelopes.size()));
    }

    public NativeEventData findAndRemoveMatchingNativeEvent(long j) {
        collect();
        for (NativeEnvelopeMetadata nativeEnvelopeMetadata : this.nativeEnvelopes) {
            long abs = Math.abs(j - nativeEnvelopeMetadata.getTimestampMs());
            if (abs <= 5000) {
                this.options.getLogger().log(SentryLevel.DEBUG, "Matched native event by timestamp (diff: %d ms)", Long.valueOf(abs));
                this.nativeEnvelopes.remove(nativeEnvelopeMetadata);
                return loadFullNativeEventData(nativeEnvelopeMetadata.getFile());
            }
        }
        return null;
    }

    public boolean deleteNativeEventFile(NativeEventData nativeEventData) {
        File file = nativeEventData.getFile();
        try {
            if (file.delete()) {
                this.options.getLogger().log(SentryLevel.DEBUG, "Deleted native event file from outbox: %s", file.getName());
                return true;
            }
            this.options.getLogger().log(SentryLevel.WARNING, "Failed to delete native event file: %s", file.getAbsolutePath());
            return false;
        } catch (Throwable th) {
            this.options.getLogger().log(SentryLevel.ERROR, th, "Error deleting native event file: %s", file.getAbsolutePath());
            return false;
        }
    }

    private NativeEnvelopeMetadata extractNativeEnvelopeMetadata(File file) {
        BufferedInputStream bufferedInputStream;
        int skipLine;
        try {
            bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            try {
                skipLine = skipLine(bufferedInputStream);
            } finally {
            }
        } catch (Throwable th) {
            this.options.getLogger().log(SentryLevel.DEBUG, th, "Error extracting metadata from envelope file: %s", file.getAbsolutePath());
        }
        if (skipLine < 0) {
            bufferedInputStream.close();
            return null;
        }
        long j = skipLine;
        while (j < 209715200) {
            String readLine = readLine(bufferedInputStream);
            if (readLine != null && !readLine.isEmpty()) {
                long length = j + readLine.length() + 1;
                ItemHeaderInfo parseItemHeader = parseItemHeader(readLine);
                if (parseItemHeader == null) {
                    break;
                }
                if (NotificationCompat.CATEGORY_EVENT.equals(parseItemHeader.type)) {
                    NativeEnvelopeMetadata extractMetadataFromEventPayload = extractMetadataFromEventPayload(bufferedInputStream, parseItemHeader.length, file);
                    if (extractMetadataFromEventPayload != null) {
                        bufferedInputStream.close();
                        return extractMetadataFromEventPayload;
                    }
                } else {
                    skipBytes(bufferedInputStream, parseItemHeader.length);
                }
                long j2 = length + parseItemHeader.length;
                int read = bufferedInputStream.read();
                if (read == -1) {
                    break;
                }
                j = j2 + 1;
                if (read != 10) {
                    break;
                }
            } else {
                break;
            }
        }
        bufferedInputStream.close();
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0057 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0017 A[ADDED_TO_REGION, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private io.sentry.android.core.NativeEventCollector.NativeEnvelopeMetadata extractMetadataFromEventPayload(java.io.InputStream r8, int r9, java.io.File r10) {
        /*
            r7 = this;
            r0 = 0
            io.sentry.android.core.NativeEventCollector$BoundedInputStream r1 = new io.sentry.android.core.NativeEventCollector$BoundedInputStream     // Catch: java.lang.Throwable -> L88
            r1.<init>(r8, r9)     // Catch: java.lang.Throwable -> L88
            java.io.InputStreamReader r8 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L7e
            java.nio.charset.Charset r9 = java.nio.charset.StandardCharsets.UTF_8     // Catch: java.lang.Throwable -> L7e
            r8.<init>(r1, r9)     // Catch: java.lang.Throwable -> L7e
            io.sentry.JsonObjectReader r9 = new io.sentry.JsonObjectReader     // Catch: java.lang.Throwable -> L74
            r9.<init>(r8)     // Catch: java.lang.Throwable -> L74
            r9.beginObject()     // Catch: java.lang.Throwable -> L74
            r2 = r0
            r3 = r2
        L17:
            io.sentry.vendor.gson.stream.JsonToken r4 = r9.peek()     // Catch: java.lang.Throwable -> L74
            io.sentry.vendor.gson.stream.JsonToken r5 = io.sentry.vendor.gson.stream.JsonToken.NAME     // Catch: java.lang.Throwable -> L74
            if (r4 != r5) goto L59
            java.lang.String r4 = r9.nextName()     // Catch: java.lang.Throwable -> L74
            int r5 = r4.hashCode()     // Catch: java.lang.Throwable -> L74
            r6 = 55126294(0x3492916, float:5.9115755E-37)
            if (r5 == r6) goto L3f
            r6 = 1874684019(0x6fbd6873, float:1.1723788E29)
            if (r5 == r6) goto L32
            goto L52
        L32:
            java.lang.String r5 = "platform"
            boolean r4 = r4.equals(r5)     // Catch: java.lang.Throwable -> L74
            if (r4 == 0) goto L52
            java.lang.String r2 = r9.nextStringOrNull()     // Catch: java.lang.Throwable -> L74
            goto L55
        L3f:
            java.lang.String r5 = "timestamp"
            boolean r4 = r4.equals(r5)     // Catch: java.lang.Throwable -> L74
            if (r4 == 0) goto L52
            io.sentry.android.core.SentryAndroidOptions r3 = r7.options     // Catch: java.lang.Throwable -> L74
            io.sentry.ILogger r3 = r3.getLogger()     // Catch: java.lang.Throwable -> L74
            java.util.Date r3 = r9.nextDateOrNull(r3)     // Catch: java.lang.Throwable -> L74
            goto L55
        L52:
            r9.skipValue()     // Catch: java.lang.Throwable -> L74
        L55:
            if (r2 == 0) goto L17
            if (r3 == 0) goto L17
        L59:
            java.lang.String r9 = "native"
            boolean r9 = r9.equals(r2)     // Catch: java.lang.Throwable -> L74
            if (r9 == 0) goto L6d
            if (r3 == 0) goto L6d
            io.sentry.android.core.NativeEventCollector$NativeEnvelopeMetadata r9 = new io.sentry.android.core.NativeEventCollector$NativeEnvelopeMetadata     // Catch: java.lang.Throwable -> L74
            long r2 = r3.getTime()     // Catch: java.lang.Throwable -> L74
            r9.<init>(r10, r2)     // Catch: java.lang.Throwable -> L74
            r0 = r9
        L6d:
            r8.close()     // Catch: java.lang.Throwable -> L7e
            r1.close()     // Catch: java.lang.Throwable -> L88
            return r0
        L74:
            r9 = move-exception
            r8.close()     // Catch: java.lang.Throwable -> L79
            goto L7d
        L79:
            r8 = move-exception
            r9.addSuppressed(r8)     // Catch: java.lang.Throwable -> L7e
        L7d:
            throw r9     // Catch: java.lang.Throwable -> L7e
        L7e:
            r8 = move-exception
            r1.close()     // Catch: java.lang.Throwable -> L83
            goto L87
        L83:
            r9 = move-exception
            r8.addSuppressed(r9)     // Catch: java.lang.Throwable -> L88
        L87:
            throw r8     // Catch: java.lang.Throwable -> L88
        L88:
            r8 = move-exception
            io.sentry.android.core.SentryAndroidOptions r9 = r7.options
            io.sentry.ILogger r9 = r9.getLogger()
            io.sentry.SentryLevel r1 = io.sentry.SentryLevel.DEBUG
            java.lang.String r10 = r10.getName()
            java.lang.Object[] r10 = new java.lang.Object[]{r10}
            java.lang.String r2 = "Error parsing event JSON from: %s"
            r9.log(r1, r8, r2, r10)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.NativeEventCollector.extractMetadataFromEventPayload(java.io.InputStream, int, java.io.File):io.sentry.android.core.NativeEventCollector$NativeEnvelopeMetadata");
    }

    private NativeEventData loadFullNativeEventData(File file) {
        BufferedInputStream bufferedInputStream;
        SentryEnvelope read;
        try {
            bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            try {
                read = this.options.getEnvelopeReader().read(bufferedInputStream);
            } finally {
            }
        } catch (Throwable th) {
            this.options.getLogger().log(SentryLevel.DEBUG, th, "Error loading envelope file: %s", file.getAbsolutePath());
        }
        if (read != null) {
            for (SentryEnvelopeItem sentryEnvelopeItem : read.getItems()) {
                if (SentryItemType.Event.equals(sentryEnvelopeItem.getHeader().getType())) {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(sentryEnvelopeItem.getData()), StandardCharsets.UTF_8));
                    try {
                        SentryEvent sentryEvent = (SentryEvent) this.options.getSerializer().deserialize(bufferedReader, SentryEvent.class);
                        if (sentryEvent != null && "native".equals(sentryEvent.getPlatform())) {
                            NativeEventData nativeEventData = new NativeEventData(sentryEvent, file, read);
                            bufferedReader.close();
                            bufferedInputStream.close();
                            return nativeEventData;
                        }
                        bufferedReader.close();
                    } finally {
                    }
                }
            }
            bufferedInputStream.close();
            return null;
        }
        bufferedInputStream.close();
        return null;
    }

    private static final class ItemHeaderInfo {
        final int length;
        final String type;

        ItemHeaderInfo(String str, int i) {
            this.type = str;
            this.length = i;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0057 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x001d A[ADDED_TO_REGION, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private io.sentry.android.core.NativeEventCollector.ItemHeaderInfo parseItemHeader(java.lang.String r8) {
        /*
            r7 = this;
            r0 = 0
            java.io.InputStreamReader r1 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L72
            java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream     // Catch: java.lang.Throwable -> L72
            java.nio.charset.Charset r3 = java.nio.charset.StandardCharsets.UTF_8     // Catch: java.lang.Throwable -> L72
            byte[] r8 = r8.getBytes(r3)     // Catch: java.lang.Throwable -> L72
            r2.<init>(r8)     // Catch: java.lang.Throwable -> L72
            java.nio.charset.Charset r8 = java.nio.charset.StandardCharsets.UTF_8     // Catch: java.lang.Throwable -> L72
            r1.<init>(r2, r8)     // Catch: java.lang.Throwable -> L72
            io.sentry.JsonObjectReader r8 = new io.sentry.JsonObjectReader     // Catch: java.lang.Throwable -> L68
            r8.<init>(r1)     // Catch: java.lang.Throwable -> L68
            r8.beginObject()     // Catch: java.lang.Throwable -> L68
            r2 = -1
            r3 = r0
        L1d:
            io.sentry.vendor.gson.stream.JsonToken r4 = r8.peek()     // Catch: java.lang.Throwable -> L68
            io.sentry.vendor.gson.stream.JsonToken r5 = io.sentry.vendor.gson.stream.JsonToken.NAME     // Catch: java.lang.Throwable -> L68
            if (r4 != r5) goto L59
            java.lang.String r4 = r8.nextName()     // Catch: java.lang.Throwable -> L68
            int r5 = r4.hashCode()     // Catch: java.lang.Throwable -> L68
            r6 = -1106363674(0xffffffffbe0e3ae6, float:-0.13889655)
            if (r5 == r6) goto L45
            r6 = 3575610(0x368f3a, float:5.010497E-39)
            if (r5 == r6) goto L38
            goto L52
        L38:
            java.lang.String r5 = "type"
            boolean r4 = r4.equals(r5)     // Catch: java.lang.Throwable -> L68
            if (r4 == 0) goto L52
            java.lang.String r3 = r8.nextStringOrNull()     // Catch: java.lang.Throwable -> L68
            goto L55
        L45:
            java.lang.String r5 = "length"
            boolean r4 = r4.equals(r5)     // Catch: java.lang.Throwable -> L68
            if (r4 == 0) goto L52
            int r2 = r8.nextInt()     // Catch: java.lang.Throwable -> L68
            goto L55
        L52:
            r8.skipValue()     // Catch: java.lang.Throwable -> L68
        L55:
            if (r3 == 0) goto L1d
            if (r2 < 0) goto L1d
        L59:
            if (r2 < 0) goto L64
            io.sentry.android.core.NativeEventCollector$ItemHeaderInfo r8 = new io.sentry.android.core.NativeEventCollector$ItemHeaderInfo     // Catch: java.lang.Throwable -> L68
            r8.<init>(r3, r2)     // Catch: java.lang.Throwable -> L68
            r1.close()     // Catch: java.lang.Throwable -> L72
            return r8
        L64:
            r1.close()     // Catch: java.lang.Throwable -> L72
            goto L83
        L68:
            r8 = move-exception
            r1.close()     // Catch: java.lang.Throwable -> L6d
            goto L71
        L6d:
            r1 = move-exception
            r8.addSuppressed(r1)     // Catch: java.lang.Throwable -> L72
        L71:
            throw r8     // Catch: java.lang.Throwable -> L72
        L72:
            r8 = move-exception
            io.sentry.android.core.SentryAndroidOptions r1 = r7.options
            io.sentry.ILogger r1 = r1.getLogger()
            io.sentry.SentryLevel r2 = io.sentry.SentryLevel.DEBUG
            r3 = 0
            java.lang.Object[] r3 = new java.lang.Object[r3]
            java.lang.String r4 = "Error parsing item header"
            r1.log(r2, r8, r4, r3)
        L83:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.NativeEventCollector.parseItemHeader(java.lang.String):io.sentry.android.core.NativeEventCollector$ItemHeaderInfo");
    }

    private String readLine(InputStream inputStream) throws IOException {
        StringBuilder sb = new StringBuilder();
        while (true) {
            int read = inputStream.read();
            if (read == -1) {
                if (sb.length() > 0) {
                    return sb.toString();
                }
                return null;
            }
            if (read == 10) {
                return sb.toString();
            }
            sb.append((char) read);
        }
    }

    private int skipLine(InputStream inputStream) throws IOException {
        int read;
        int i = 0;
        do {
            read = inputStream.read();
            if (read == -1) {
                if (i > 0) {
                    return i;
                }
                return -1;
            }
            i++;
        } while (read != 10);
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void skipBytes(InputStream inputStream, long j) throws IOException {
        while (j > 0) {
            long skip = inputStream.skip(j);
            if (skip != 0) {
                j -= skip;
            } else {
                if (inputStream.read() == -1) {
                    throw new EOFException("Unexpected end of stream while skipping bytes");
                }
                j--;
            }
        }
    }

    private boolean isRelevantFileName(String str) {
        return (str == null || str.startsWith("session") || str.startsWith(EnvelopeCache.PREFIX_PREVIOUS_SESSION_FILE) || str.startsWith(EnvelopeCache.STARTUP_CRASH_MARKER_FILE)) ? false : true;
    }

    private static final class BoundedInputStream extends InputStream {
        private final InputStream inner;
        private long remaining;

        BoundedInputStream(InputStream inputStream, int i) {
            this.inner = inputStream;
            this.remaining = i;
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            if (this.remaining <= 0) {
                return -1;
            }
            int read = this.inner.read();
            if (read != -1) {
                this.remaining--;
            }
            return read;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            long j = this.remaining;
            if (j <= 0) {
                return -1;
            }
            int read = this.inner.read(bArr, i, Math.min(i2, (int) j));
            if (read > 0) {
                this.remaining -= read;
            }
            return read;
        }

        @Override // java.io.InputStream
        public long skip(long j) throws IOException {
            long skip = this.inner.skip(Math.min(j, this.remaining));
            this.remaining -= skip;
            return skip;
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            return Math.min(this.inner.available(), (int) this.remaining);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            NativeEventCollector.skipBytes(this.inner, this.remaining);
            this.remaining = 0L;
        }
    }
}
