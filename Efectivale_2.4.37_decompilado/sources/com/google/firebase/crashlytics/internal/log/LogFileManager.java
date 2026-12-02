package com.google.firebase.crashlytics.internal.log;

import android.content.Context;
import com.google.firebase.crashlytics.internal.common.g;
import java.io.File;
import n3.e;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class LogFileManager {

    /* renamed from: d, reason: collision with root package name */
    private static final b f10534d = new b();

    /* renamed from: a, reason: collision with root package name */
    private final Context f10535a;

    /* renamed from: b, reason: collision with root package name */
    private final DirectoryProvider f10536b;

    /* renamed from: c, reason: collision with root package name */
    private FileLogStore f10537c;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface DirectoryProvider {
        File a();
    }

    public LogFileManager(Context context, DirectoryProvider directoryProvider) {
        this(context, directoryProvider, null);
    }

    private File d(String str) {
        return new File(this.f10536b.a(), "crashlytics-userlog-" + str + ".temp");
    }

    public void a() {
        this.f10537c.d();
    }

    public byte[] b() {
        return this.f10537c.c();
    }

    public String c() {
        return this.f10537c.b();
    }

    public final void e(String str) {
        this.f10537c.a();
        this.f10537c = f10534d;
        if (str == null) {
            return;
        }
        if (!g.k(this.f10535a, "com.crashlytics.CollectCustomLogs", true)) {
            e.f().b("Preferences requested no custom logs. Aborting log file creation.");
        } else {
            f(d(str), 65536);
        }
    }

    void f(File file, int i6) {
        this.f10537c = new com.google.firebase.crashlytics.internal.log.a(file, i6);
    }

    public void g(long j6, String str) {
        this.f10537c.e(j6, str);
    }

    public LogFileManager(Context context, DirectoryProvider directoryProvider, String str) {
        this.f10535a = context;
        this.f10536b = directoryProvider;
        this.f10537c = f10534d;
        e(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b implements FileLogStore {
        private b() {
        }

        @Override // com.google.firebase.crashlytics.internal.log.FileLogStore
        public String b() {
            return null;
        }

        @Override // com.google.firebase.crashlytics.internal.log.FileLogStore
        public byte[] c() {
            return null;
        }

        @Override // com.google.firebase.crashlytics.internal.log.FileLogStore
        public void a() {
        }

        @Override // com.google.firebase.crashlytics.internal.log.FileLogStore
        public void d() {
        }

        @Override // com.google.firebase.crashlytics.internal.log.FileLogStore
        public void e(long j6, String str) {
        }
    }
}
