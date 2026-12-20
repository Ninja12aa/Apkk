package androidx.room;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;

/* loaded from: classes.dex */
class j implements t0.c {

    /* renamed from: a, reason: collision with root package name */
    private final Context f4560a;

    /* renamed from: b, reason: collision with root package name */
    private final String f4561b;

    /* renamed from: c, reason: collision with root package name */
    private final File f4562c;

    /* renamed from: d, reason: collision with root package name */
    private final int f4563d;

    /* renamed from: e, reason: collision with root package name */
    private final t0.c f4564e;

    /* renamed from: f, reason: collision with root package name */
    private a f4565f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f4566g;

    j(Context context, String str, File file, int i10, t0.c cVar) {
        this.f4560a = context;
        this.f4561b = str;
        this.f4562c = file;
        this.f4563d = i10;
        this.f4564e = cVar;
    }

    private void a(File file) {
        ReadableByteChannel channel;
        if (this.f4561b != null) {
            channel = Channels.newChannel(this.f4560a.getAssets().open(this.f4561b));
        } else {
            if (this.f4562c == null) {
                throw new IllegalStateException("copyFromAssetPath and copyFromFile == null!");
            }
            channel = new FileInputStream(this.f4562c).getChannel();
        }
        File createTempFile = File.createTempFile("room-copy-helper", ".tmp", this.f4560a.getCacheDir());
        createTempFile.deleteOnExit();
        r0.d.a(channel, new FileOutputStream(createTempFile).getChannel());
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
            throw new IOException("Failed to create directories for " + file.getAbsolutePath());
        }
        if (createTempFile.renameTo(file)) {
            return;
        }
        throw new IOException("Failed to move intermediate file (" + createTempFile.getAbsolutePath() + ") to destination (" + file.getAbsolutePath() + ").");
    }

    private void c() {
        String databaseName = getDatabaseName();
        File databasePath = this.f4560a.getDatabasePath(databaseName);
        a aVar = this.f4565f;
        r0.a aVar2 = new r0.a(databaseName, this.f4560a.getFilesDir(), aVar == null || aVar.f4465j);
        try {
            aVar2.b();
            if (!databasePath.exists()) {
                try {
                    a(databasePath);
                    aVar2.c();
                    return;
                } catch (IOException e10) {
                    throw new RuntimeException("Unable to copy database file.", e10);
                }
            }
            if (this.f4565f == null) {
                aVar2.c();
                return;
            }
            try {
                int c10 = r0.c.c(databasePath);
                int i10 = this.f4563d;
                if (c10 == i10) {
                    aVar2.c();
                    return;
                }
                if (this.f4565f.a(c10, i10)) {
                    aVar2.c();
                    return;
                }
                if (this.f4560a.deleteDatabase(databaseName)) {
                    try {
                        a(databasePath);
                    } catch (IOException e11) {
                        Log.w("ROOM", "Unable to copy database file.", e11);
                    }
                } else {
                    Log.w("ROOM", "Failed to delete database file (" + databaseName + ") for a copy destructive migration.");
                }
                aVar2.c();
                return;
            } catch (IOException e12) {
                Log.w("ROOM", "Unable to read database version.", e12);
                aVar2.c();
                return;
            }
        } catch (Throwable th) {
            aVar2.c();
            throw th;
        }
        aVar2.c();
        throw th;
    }

    void b(a aVar) {
        this.f4565f = aVar;
    }

    @Override // t0.c, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.f4564e.close();
        this.f4566g = false;
    }

    @Override // t0.c
    public String getDatabaseName() {
        return this.f4564e.getDatabaseName();
    }

    @Override // t0.c
    public synchronized t0.b h0() {
        try {
            if (!this.f4566g) {
                c();
                this.f4566g = true;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f4564e.h0();
    }

    @Override // t0.c
    public void setWriteAheadLoggingEnabled(boolean z10) {
        this.f4564e.setWriteAheadLoggingEnabled(z10);
    }
}
