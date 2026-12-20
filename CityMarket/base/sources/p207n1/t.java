package p207n1;

import android.content.Context;
import android.util.Log;
import androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import java.util.concurrent.Callable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p156jd.c;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.internal.Intrinsics;
import p239p1.b;
import p287s1.g;
import p287s1.h;
import p303t1.d;
import p319u1.a;

/* JADX INFO: compiled from: SQLiteCopyOpenHelper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002BC\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u0001¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Ln1/t;", "Ls1/h;", "Ln1/f;", "Landroid/content/Context;", "context", "", "copyFromAssetPath", "Ljava/io/File;", "copyFromFile", "Ljava/util/concurrent/Callable;", "Ljava/io/InputStream;", "copyFromInputStream", "", "databaseVersion", "delegate", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/io/File;Ljava/util/concurrent/Callable;ILs1/h;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class t implements h, f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Context f33541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f33542b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final File f33543c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final Callable<InputStream> f33544d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f33545e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final h f33546f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public e f33547g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f33548h;

    public t(@NotNull Context context, @Nullable String str, @Nullable File file, @Nullable Callable<InputStream> callable, int i10, @NotNull h delegate) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f33541a = context;
        this.f33542b = str;
        this.f33543c = file;
        this.f33544d = callable;
        this.f33545e = i10;
        this.f33546f = delegate;
    }

    @Override // p207n1.f
    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final h getF33546f() {
        return this.f33546f;
    }

    public final void b(File file, boolean z10) throws IOException {
        ReadableByteChannel input;
        Context context = this.f33541a;
        String str = this.f33542b;
        if (str != null) {
            input = Channels.newChannel(context.getAssets().open(str));
            Intrinsics.checkNotNullExpressionValue(input, "newChannel(context.assets.open(copyFromAssetPath))");
        } else {
            File file2 = this.f33543c;
            if (file2 != null) {
                input = new FileInputStream(file2).getChannel();
                Intrinsics.checkNotNullExpressionValue(input, "FileInputStream(copyFromFile).channel");
            } else {
                Callable<InputStream> callable = this.f33544d;
                if (callable == null) {
                    throw new IllegalStateException("copyFromAssetPath, copyFromFile and copyFromInputStream are all null!");
                }
                try {
                    input = Channels.newChannel(callable.call());
                    Intrinsics.checkNotNullExpressionValue(input, "newChannel(inputStream)");
                } catch (Exception e10) {
                    throw new IOException("inputStreamCallable exception on call", e10);
                }
            }
        }
        File intermediateFile = File.createTempFile("room-copy-helper", ".tmp", context.getCacheDir());
        intermediateFile.deleteOnExit();
        FileChannel output = new FileOutputStream(intermediateFile).getChannel();
        Intrinsics.checkNotNullExpressionValue(output, "output");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(output, "output");
        try {
            output.transferFrom(input, 0L, Long.MAX_VALUE);
            output.force(false);
            input.close();
            output.close();
            File parentFile = file.getParentFile();
            if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
                throw new IOException("Failed to create directories for " + file.getAbsolutePath());
            }
            Intrinsics.checkNotNullExpressionValue(intermediateFile, "intermediateFile");
            e eVar = this.f33547g;
            if (eVar == null) {
                Intrinsics.l("databaseConfiguration");
                throw null;
            }
            if (eVar.f33471o != null) {
                try {
                    int iB = b.b(intermediateFile);
                    d dVar = new d();
                    h.b.f35742f.getClass();
                    Intrinsics.checkNotNullParameter(context, "context");
                    h.b.a aVar = new h.b.a(context);
                    aVar.f35749b = intermediateFile.getAbsolutePath();
                    s callback = new s(iB, iB >= 1 ? iB : 1);
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    aVar.f35750c = callback;
                    h hVarA = dVar.a(aVar.a());
                    try {
                        g db2 = z10 ? ((FrameworkSQLiteOpenHelper) hVarA).c0() : ((FrameworkSQLiteOpenHelper.OpenHelper) ((FrameworkSQLiteOpenHelper) hVarA).f15973f.getValue()).a(false);
                        e eVar2 = this.f33547g;
                        if (eVar2 == null) {
                            Intrinsics.l("databaseConfiguration");
                            throw null;
                        }
                        Intrinsics.c(eVar2.f33471o);
                        Intrinsics.checkNotNullParameter(db2, "db");
                        Unit unit = Unit.f31176a;
                        c.a(hVarA, null);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            c.a(hVarA, th);
                            throw th2;
                        }
                    }
                } catch (IOException e11) {
                    throw new RuntimeException("Malformed database file, unable to read version.", e11);
                }
            }
            if (intermediateFile.renameTo(file)) {
                return;
            }
            throw new IOException("Failed to move intermediate file (" + intermediateFile.getAbsolutePath() + ") to destination (" + file.getAbsolutePath() + ").");
        } catch (Throwable th3) {
            input.close();
            output.close();
            throw th3;
        }
    }

    @Override // p287s1.h
    @NotNull
    public final g c0() {
        if (!this.f33548h) {
            String f15969b = this.f33546f.getF15969b();
            if (f15969b == null) {
                throw new IllegalStateException("Required value was null.");
            }
            Context context = this.f33541a;
            File databaseFile = context.getDatabasePath(f15969b);
            e eVar = this.f33547g;
            if (eVar == null) {
                Intrinsics.l("databaseConfiguration");
                throw null;
            }
            File filesDir = context.getFilesDir();
            Intrinsics.checkNotNullExpressionValue(filesDir, "context.filesDir");
            a aVar = new a(f15969b, filesDir, eVar.f33474r);
            try {
                aVar.a(aVar.f36502a);
                if (databaseFile.exists()) {
                    try {
                        Intrinsics.checkNotNullExpressionValue(databaseFile, "databaseFile");
                        int iB = b.b(databaseFile);
                        int i10 = this.f33545e;
                        if (iB != i10) {
                            e eVar2 = this.f33547g;
                            if (eVar2 == null) {
                                Intrinsics.l("databaseConfiguration");
                                throw null;
                            }
                            if (!eVar2.a(iB, i10)) {
                                if (context.deleteDatabase(f15969b)) {
                                    try {
                                        b(databaseFile, true);
                                    } catch (IOException e10) {
                                        Log.w("ROOM", "Unable to copy database file.", e10);
                                    }
                                } else {
                                    Log.w("ROOM", "Failed to delete database file (" + f15969b + ") for a copy destructive migration.");
                                }
                            }
                        }
                    } catch (IOException e11) {
                        Log.w("ROOM", "Unable to read database version.", e11);
                    }
                } else {
                    try {
                        Intrinsics.checkNotNullExpressionValue(databaseFile, "databaseFile");
                        b(databaseFile, true);
                    } catch (IOException e12) {
                        throw new RuntimeException("Unable to copy database file.", e12);
                    }
                }
                aVar.b();
                this.f33548h = true;
            } catch (Throwable th) {
                aVar.b();
                throw th;
            }
        }
        return this.f33546f.c0();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.f33546f.close();
        this.f33548h = false;
    }

    @Override // p287s1.h
    @Nullable
    /* JADX INFO: renamed from: getDatabaseName */
    public final String getF15969b() {
        return this.f33546f.getF15969b();
    }

    @Override // p287s1.h
    public final void setWriteAheadLoggingEnabled(boolean z10) {
        this.f33546f.setWriteAheadLoggingEnabled(z10);
    }
}
