package io.sentry.android.core.anr;

import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.cache.tape.ObjectQueue;
import io.sentry.cache.tape.QueueFile;
import io.sentry.util.Objects;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes4.dex */
public class AnrProfileManager implements AutoCloseable {
    private static final int MAX_NUM_STACKTRACES = 120;
    private final ObjectQueue<AnrStackTrace> queue;

    public AnrProfileManager(SentryOptions sentryOptions) {
        this(sentryOptions, new File((String) Objects.requireNonNull(sentryOptions.getCacheDirPath(), "cacheDirPath is required"), "anr_profile"));
    }

    public AnrProfileManager(SentryOptions sentryOptions, File file) {
        QueueFile queueFile;
        ILogger logger = sentryOptions.getLogger();
        try {
            try {
                queueFile = new QueueFile.Builder(file).size(MAX_NUM_STACKTRACES).build();
            } catch (IOException unused) {
                if (!file.delete()) {
                    throw new IOException("Could not delete file");
                }
                queueFile = new QueueFile.Builder(file).size(MAX_NUM_STACKTRACES).build();
            }
        } catch (IOException e) {
            logger.log(SentryLevel.ERROR, "Failed to create stacktrace queue", e);
            queueFile = null;
        }
        if (queueFile == null) {
            this.queue = ObjectQueue.createEmpty();
        } else {
            this.queue = ObjectQueue.create(queueFile, new ObjectQueue.Converter<AnrStackTrace>() { // from class: io.sentry.android.core.anr.AnrProfileManager.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // io.sentry.cache.tape.ObjectQueue.Converter
                public AnrStackTrace from(byte[] bArr) throws IOException {
                    return AnrStackTrace.deserialize(new DataInputStream(new ByteArrayInputStream(bArr)));
                }

                @Override // io.sentry.cache.tape.ObjectQueue.Converter
                public void toStream(AnrStackTrace anrStackTrace, OutputStream outputStream) throws IOException {
                    DataOutputStream dataOutputStream = new DataOutputStream(outputStream);
                    try {
                        anrStackTrace.serialize(dataOutputStream);
                        dataOutputStream.flush();
                        outputStream.flush();
                        dataOutputStream.close();
                    } catch (Throwable th) {
                        try {
                            dataOutputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
            });
        }
    }

    public void clear() throws IOException {
        this.queue.clear();
    }

    public void add(AnrStackTrace anrStackTrace) throws IOException {
        this.queue.add(anrStackTrace);
    }

    public AnrProfile load() throws IOException {
        return new AnrProfile(this.queue.asList());
    }

    @Override // java.lang.AutoCloseable
    public void close() throws IOException {
        this.queue.close();
    }
}
