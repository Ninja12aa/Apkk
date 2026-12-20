package p357w7;

import A7.i;

/* JADX INFO: compiled from: LogFileManager.java */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f36825c = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f36826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d f36827b;

    /* JADX INFO: compiled from: LogFileManager.java */
    public static final class b implements d {
        private b() {
        }

        @Override // p357w7.d
        public final void a() {
        }

        @Override // p357w7.d
        public final String b() {
            return null;
        }

        @Override // p357w7.d
        public final byte[] c() {
            return null;
        }

        @Override // p357w7.d
        public final void d() {
        }

        @Override // p357w7.d
        public final void e(long j10, String str) {
        }
    }

    public f(i iVar) {
        this.f36826a = iVar;
        this.f36827b = f36825c;
    }

    public f(i iVar, String str) {
        this(iVar);
        this.f36827b.a();
        this.f36827b = f36825c;
        if (str == null) {
            return;
        }
        this.f36827b = new k(this.f36826a.c(str, "userlog"), 65536);
    }
}
