package eb;

import aa.g;
import aa.k;
import com.google.firebase.messaging.Constants;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import kb.b0;
import kb.d0;
import kb.q;
import kb.r;

/* loaded from: classes3.dex */
public interface a {

    /* renamed from: b, reason: collision with root package name */
    public static final C0206a f27376b = new C0206a(null);

    /* renamed from: a, reason: collision with root package name */
    public static final a f27375a = new C0206a.C0207a();

    /* renamed from: eb.a$a, reason: collision with other inner class name */
    public static final class C0206a {

        /* renamed from: eb.a$a$a, reason: collision with other inner class name */
        private static final class C0207a implements a {
            @Override // eb.a
            public d0 a(File file) {
                k.f(file, "file");
                return q.j(file);
            }

            @Override // eb.a
            public b0 b(File file) {
                b0 g10;
                b0 g11;
                k.f(file, "file");
                try {
                    g11 = r.g(file, false, 1, null);
                    return g11;
                } catch (FileNotFoundException unused) {
                    file.getParentFile().mkdirs();
                    g10 = r.g(file, false, 1, null);
                    return g10;
                }
            }

            @Override // eb.a
            public void c(File file) {
                k.f(file, "directory");
                File[] listFiles = file.listFiles();
                if (listFiles == null) {
                    throw new IOException("not a readable directory: " + file);
                }
                for (File file2 : listFiles) {
                    k.e(file2, "file");
                    if (file2.isDirectory()) {
                        c(file2);
                    }
                    if (!file2.delete()) {
                        throw new IOException("failed to delete " + file2);
                    }
                }
            }

            @Override // eb.a
            public boolean d(File file) {
                k.f(file, "file");
                return file.exists();
            }

            @Override // eb.a
            public void e(File file, File file2) {
                k.f(file, Constants.MessagePayloadKeys.FROM);
                k.f(file2, "to");
                f(file2);
                if (file.renameTo(file2)) {
                    return;
                }
                throw new IOException("failed to rename " + file + " to " + file2);
            }

            @Override // eb.a
            public void f(File file) {
                k.f(file, "file");
                if (file.delete() || !file.exists()) {
                    return;
                }
                throw new IOException("failed to delete " + file);
            }

            @Override // eb.a
            public b0 g(File file) {
                k.f(file, "file");
                try {
                    return q.a(file);
                } catch (FileNotFoundException unused) {
                    file.getParentFile().mkdirs();
                    return q.a(file);
                }
            }

            @Override // eb.a
            public long h(File file) {
                k.f(file, "file");
                return file.length();
            }

            public String toString() {
                return "FileSystem.SYSTEM";
            }
        }

        private C0206a() {
        }

        public /* synthetic */ C0206a(g gVar) {
            this();
        }
    }

    d0 a(File file);

    b0 b(File file);

    void c(File file);

    boolean d(File file);

    void e(File file, File file2);

    void f(File file);

    b0 g(File file);

    long h(File file);
}
