package androidx.room;

import android.content.Context;
import android.util.Log;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
class h implements SupportSQLiteOpenHelper {

    /* renamed from: b, reason: collision with root package name */
    private final Context f4427b;

    /* renamed from: e, reason: collision with root package name */
    private final String f4428e;

    /* renamed from: f, reason: collision with root package name */
    private final File f4429f;

    /* renamed from: g, reason: collision with root package name */
    private final int f4430g;

    /* renamed from: h, reason: collision with root package name */
    private final SupportSQLiteOpenHelper f4431h;

    /* renamed from: i, reason: collision with root package name */
    private a f4432i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f4433j;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(Context context, String str, File file, int i6, SupportSQLiteOpenHelper supportSQLiteOpenHelper) {
        this.f4427b = context;
        this.f4428e = str;
        this.f4429f = file;
        this.f4430g = i6;
        this.f4431h = supportSQLiteOpenHelper;
    }

    private void b(File file) {
        ReadableByteChannel channel;
        if (this.f4428e != null) {
            channel = Channels.newChannel(this.f4427b.getAssets().open(this.f4428e));
        } else if (this.f4429f != null) {
            channel = new FileInputStream(this.f4429f).getChannel();
        } else {
            throw new IllegalStateException("copyFromAssetPath and copyFromFile == null!");
        }
        File createTempFile = File.createTempFile("room-copy-helper", ".tmp", this.f4427b.getCacheDir());
        createTempFile.deleteOnExit();
        d0.d.a(channel, new FileOutputStream(createTempFile).getChannel());
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
            throw new IOException("Failed to create directories for " + file.getAbsolutePath());
        }
        if (createTempFile.renameTo(file)) {
            return;
        }
        throw new IOException("Failed to move intermediate file (" + createTempFile.getAbsolutePath() + ") to destination (" + file.getAbsolutePath() + ").");
    }

    private void j() {
        boolean z6;
        String databaseName = getDatabaseName();
        File databasePath = this.f4427b.getDatabasePath(databaseName);
        a aVar = this.f4432i;
        if (aVar != null && !aVar.f4334j) {
            z6 = false;
        } else {
            z6 = true;
        }
        d0.a aVar2 = new d0.a(databaseName, this.f4427b.getFilesDir(), z6);
        try {
            aVar2.b();
            if (!databasePath.exists()) {
                try {
                    b(databasePath);
                    aVar2.c();
                    return;
                } catch (IOException e6) {
                    throw new RuntimeException("Unable to copy database file.", e6);
                }
            }
            if (this.f4432i == null) {
                aVar2.c();
                return;
            }
            try {
                int c7 = d0.c.c(databasePath);
                int i6 = this.f4430g;
                if (c7 == i6) {
                    aVar2.c();
                    return;
                }
                if (this.f4432i.a(c7, i6)) {
                    aVar2.c();
                    return;
                }
                if (this.f4427b.deleteDatabase(databaseName)) {
                    try {
                        b(databasePath);
                    } catch (IOException e7) {
                        Log.w("ROOM", "Unable to copy database file.", e7);
                    }
                } else {
                    Log.w("ROOM", "Failed to delete database file (" + databaseName + ") for a copy destructive migration.");
                }
                aVar2.c();
                return;
            } catch (IOException e8) {
                Log.w("ROOM", "Unable to read database version.", e8);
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

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper
    public synchronized SupportSQLiteDatabase I() {
        try {
            if (!this.f4433j) {
                j();
                this.f4433j = true;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f4431h.I();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(a aVar) {
        this.f4432i = aVar;
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.f4431h.close();
        this.f4433j = false;
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper
    public String getDatabaseName() {
        return this.f4431h.getDatabaseName();
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper
    public void setWriteAheadLoggingEnabled(boolean z6) {
        this.f4431h.setWriteAheadLoggingEnabled(z6);
    }
}
