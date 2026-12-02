package okio;

import java.io.Closeable;
import java.nio.file.FileSystem;
import java.util.List;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.Sequence;
import okio.o0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class j implements Closeable {

    @NotNull
    public static final a Companion = new a(null);

    @JvmField
    @NotNull
    public static final j RESOURCES;

    @JvmField
    @NotNull
    public static final j SYSTEM;

    @JvmField
    @NotNull
    public static final o0 SYSTEM_TEMPORARY_DIRECTORY;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {
        public /* synthetic */ a(s5.f fVar) {
            this();
        }

        public final j a(FileSystem fileSystem) {
            s5.h.f(fileSystem, "<this>");
            return new f0(fileSystem);
        }

        private a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [kotlin.jvm.functions.Function1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* renamed from: -write$default, reason: not valid java name */
    public static /* synthetic */ Object m18write$default(j jVar, o0 o0Var, boolean z6, Function1 function1, int i6, Object obj) {
        ?? r42;
        if (obj == null) {
            if ((i6 & 2) != 0) {
                z6 = false;
            }
            s5.h.f(o0Var, "file");
            s5.h.f(function1, "writerAction");
            BufferedSink b7 = j0.b(jVar.sink(o0Var, z6));
            Object th = null;
            try {
                Object invoke = function1.invoke(b7);
                s5.g.b(1);
                if (b7 != null) {
                    try {
                        b7.close();
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                s5.g.a(1);
                r42 = th;
                th = invoke;
            } catch (Throwable th3) {
                s5.g.b(1);
                if (b7 != null) {
                    try {
                        b7.close();
                    } catch (Throwable th4) {
                        g5.b.a(th3, th4);
                    }
                }
                s5.g.a(1);
                r42 = th3;
            }
            if (r42 == 0) {
                return th;
            }
            throw r42;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: write");
    }

    static {
        j vVar;
        try {
            Class.forName("java.nio.file.Files");
            vVar = new i0();
        } catch (ClassNotFoundException unused) {
            vVar = new v();
        }
        SYSTEM = vVar;
        o0.a aVar = o0.f14208e;
        String property = System.getProperty("java.io.tmpdir");
        s5.h.e(property, "getProperty(...)");
        SYSTEM_TEMPORARY_DIRECTORY = o0.a.e(aVar, property, false, 1, null);
        ClassLoader classLoader = c6.l.class.getClassLoader();
        s5.h.e(classLoader, "getClassLoader(...)");
        RESOURCES = new c6.l(classLoader, false, null, 4, null);
    }

    public static /* synthetic */ Sink appendingSink$default(j jVar, o0 o0Var, boolean z6, int i6, Object obj) {
        if (obj == null) {
            if ((i6 & 2) != 0) {
                z6 = false;
            }
            return jVar.appendingSink(o0Var, z6);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: appendingSink");
    }

    public static /* synthetic */ void createDirectories$default(j jVar, o0 o0Var, boolean z6, int i6, Object obj) {
        if (obj == null) {
            if ((i6 & 2) != 0) {
                z6 = false;
            }
            jVar.createDirectories(o0Var, z6);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createDirectories");
    }

    public static /* synthetic */ void createDirectory$default(j jVar, o0 o0Var, boolean z6, int i6, Object obj) {
        if (obj == null) {
            if ((i6 & 2) != 0) {
                z6 = false;
            }
            jVar.createDirectory(o0Var, z6);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createDirectory");
    }

    public static /* synthetic */ void delete$default(j jVar, o0 o0Var, boolean z6, int i6, Object obj) {
        if (obj == null) {
            if ((i6 & 2) != 0) {
                z6 = false;
            }
            jVar.delete(o0Var, z6);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: delete");
    }

    public static /* synthetic */ void deleteRecursively$default(j jVar, o0 o0Var, boolean z6, int i6, Object obj) {
        if (obj == null) {
            if ((i6 & 2) != 0) {
                z6 = false;
            }
            jVar.deleteRecursively(o0Var, z6);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: deleteRecursively");
    }

    @JvmStatic
    @JvmName
    @NotNull
    public static final j get(@NotNull FileSystem fileSystem) {
        return Companion.a(fileSystem);
    }

    public static /* synthetic */ Sequence listRecursively$default(j jVar, o0 o0Var, boolean z6, int i6, Object obj) {
        if (obj == null) {
            if ((i6 & 2) != 0) {
                z6 = false;
            }
            return jVar.listRecursively(o0Var, z6);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: listRecursively");
    }

    public static /* synthetic */ h openReadWrite$default(j jVar, o0 o0Var, boolean z6, boolean z7, int i6, Object obj) {
        if (obj == null) {
            if ((i6 & 2) != 0) {
                z6 = false;
            }
            if ((i6 & 4) != 0) {
                z7 = false;
            }
            return jVar.openReadWrite(o0Var, z6, z7);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openReadWrite");
    }

    public static /* synthetic */ Sink sink$default(j jVar, o0 o0Var, boolean z6, int i6, Object obj) {
        if (obj == null) {
            if ((i6 & 2) != 0) {
                z6 = false;
            }
            return jVar.sink(o0Var, z6);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sink");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    @JvmName
    /* renamed from: -read, reason: not valid java name */
    public final <T> T m19read(@NotNull o0 o0Var, @NotNull Function1<? super BufferedSource, ? extends T> function1) {
        ?? r52;
        s5.h.f(o0Var, "file");
        s5.h.f(function1, "readerAction");
        BufferedSource c7 = j0.c(source(o0Var));
        T th = null;
        try {
            ?? invoke = function1.invoke(c7);
            s5.g.b(1);
            if (c7 != null) {
                try {
                    c7.close();
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            s5.g.a(1);
            T t6 = th;
            th = invoke;
            r52 = t6;
        } catch (Throwable th3) {
            s5.g.b(1);
            if (c7 != null) {
                try {
                    c7.close();
                } catch (Throwable th4) {
                    g5.b.a(th3, th4);
                }
            }
            s5.g.a(1);
            r52 = th3;
        }
        if (r52 == 0) {
            return th;
        }
        throw r52;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    @JvmName
    /* renamed from: -write, reason: not valid java name */
    public final <T> T m20write(@NotNull o0 o0Var, boolean z6, @NotNull Function1<? super BufferedSink, ? extends T> function1) {
        ?? r52;
        s5.h.f(o0Var, "file");
        s5.h.f(function1, "writerAction");
        BufferedSink b7 = j0.b(sink(o0Var, z6));
        T th = null;
        try {
            ?? invoke = function1.invoke(b7);
            s5.g.b(1);
            if (b7 != null) {
                try {
                    b7.close();
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            s5.g.a(1);
            T t6 = th;
            th = invoke;
            r52 = t6;
        } catch (Throwable th3) {
            s5.g.b(1);
            if (b7 != null) {
                try {
                    b7.close();
                } catch (Throwable th4) {
                    g5.b.a(th3, th4);
                }
            }
            s5.g.a(1);
            r52 = th3;
        }
        if (r52 == 0) {
            return th;
        }
        throw r52;
    }

    @NotNull
    public final Sink appendingSink(@NotNull o0 o0Var) {
        s5.h.f(o0Var, "file");
        return appendingSink(o0Var, false);
    }

    public abstract Sink appendingSink(o0 o0Var, boolean z6);

    public abstract void atomicMove(o0 o0Var, o0 o0Var2);

    public abstract o0 canonicalize(o0 o0Var);

    public void copy(@NotNull o0 o0Var, @NotNull o0 o0Var2) {
        s5.h.f(o0Var, "source");
        s5.h.f(o0Var2, "target");
        c6.d.b(this, o0Var, o0Var2);
    }

    public final void createDirectories(@NotNull o0 o0Var, boolean z6) {
        s5.h.f(o0Var, "dir");
        c6.d.c(this, o0Var, z6);
    }

    public final void createDirectory(@NotNull o0 o0Var) {
        s5.h.f(o0Var, "dir");
        createDirectory(o0Var, false);
    }

    public abstract void createDirectory(o0 o0Var, boolean z6);

    public abstract void createSymlink(o0 o0Var, o0 o0Var2);

    public final void delete(@NotNull o0 o0Var) {
        s5.h.f(o0Var, "path");
        delete(o0Var, false);
    }

    public abstract void delete(o0 o0Var, boolean z6);

    public void deleteRecursively(@NotNull o0 o0Var, boolean z6) {
        s5.h.f(o0Var, "fileOrDirectory");
        c6.d.d(this, o0Var, z6);
    }

    public final boolean exists(@NotNull o0 o0Var) {
        s5.h.f(o0Var, "path");
        return c6.d.e(this, o0Var);
    }

    public abstract List list(o0 o0Var);

    public abstract List listOrNull(o0 o0Var);

    public Sequence listRecursively(o0 o0Var, boolean z6) {
        s5.h.f(o0Var, "dir");
        return c6.d.f(this, o0Var, z6);
    }

    @NotNull
    public final i metadata(@NotNull o0 o0Var) {
        s5.h.f(o0Var, "path");
        return c6.d.g(this, o0Var);
    }

    public abstract i metadataOrNull(o0 o0Var);

    public abstract h openReadOnly(o0 o0Var);

    @NotNull
    public final h openReadWrite(@NotNull o0 o0Var) {
        s5.h.f(o0Var, "file");
        return openReadWrite(o0Var, false, false);
    }

    public abstract h openReadWrite(o0 o0Var, boolean z6, boolean z7);

    @NotNull
    public final Sink sink(@NotNull o0 o0Var) {
        s5.h.f(o0Var, "file");
        return sink(o0Var, false);
    }

    public abstract Sink sink(o0 o0Var, boolean z6);

    public abstract Source source(o0 o0Var);

    public final void createDirectories(@NotNull o0 o0Var) {
        s5.h.f(o0Var, "dir");
        createDirectories(o0Var, false);
    }

    public final void deleteRecursively(@NotNull o0 o0Var) {
        s5.h.f(o0Var, "fileOrDirectory");
        deleteRecursively(o0Var, false);
    }

    @NotNull
    public final Sequence<o0> listRecursively(@NotNull o0 o0Var) {
        s5.h.f(o0Var, "dir");
        return listRecursively(o0Var, false);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
