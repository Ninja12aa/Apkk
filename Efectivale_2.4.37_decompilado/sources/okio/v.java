package okio;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;
import okio.o0;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class v extends j {
    private final List b(o0 o0Var, boolean z6) {
        File file = o0Var.toFile();
        String[] list = file.list();
        if (list == null) {
            if (z6) {
                if (!file.exists()) {
                    throw new FileNotFoundException("no such file: " + o0Var);
                }
                throw new IOException("failed to list " + o0Var);
            }
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            s5.h.c(str);
            arrayList.add(o0Var.i(str));
        }
        kotlin.collections.m.u(arrayList);
        return arrayList;
    }

    private final void c(o0 o0Var) {
        if (!exists(o0Var)) {
            return;
        }
        throw new IOException(o0Var + " already exists.");
    }

    private final void j(o0 o0Var) {
        if (exists(o0Var)) {
            return;
        }
        throw new IOException(o0Var + " doesn't exist.");
    }

    @Override // okio.j
    public Sink appendingSink(o0 o0Var, boolean z6) {
        s5.h.f(o0Var, "file");
        if (z6) {
            j(o0Var);
        }
        return j0.d(o0Var.toFile(), true);
    }

    @Override // okio.j
    public void atomicMove(o0 o0Var, o0 o0Var2) {
        s5.h.f(o0Var, "source");
        s5.h.f(o0Var2, "target");
        if (o0Var.toFile().renameTo(o0Var2.toFile())) {
            return;
        }
        throw new IOException("failed to move " + o0Var + " to " + o0Var2);
    }

    @Override // okio.j
    public o0 canonicalize(o0 o0Var) {
        s5.h.f(o0Var, "path");
        File canonicalFile = o0Var.toFile().getCanonicalFile();
        if (canonicalFile.exists()) {
            o0.a aVar = o0.f14208e;
            s5.h.c(canonicalFile);
            return o0.a.d(aVar, canonicalFile, false, 1, null);
        }
        throw new FileNotFoundException("no such file");
    }

    @Override // okio.j
    public void createDirectory(o0 o0Var, boolean z6) {
        s5.h.f(o0Var, "dir");
        if (!o0Var.toFile().mkdir()) {
            i metadataOrNull = metadataOrNull(o0Var);
            if (metadataOrNull != null && metadataOrNull.e()) {
                if (z6) {
                    throw new IOException(o0Var + " already exists.");
                }
                return;
            }
            throw new IOException("failed to create directory: " + o0Var);
        }
    }

    @Override // okio.j
    public void createSymlink(o0 o0Var, o0 o0Var2) {
        s5.h.f(o0Var, "source");
        s5.h.f(o0Var2, "target");
        throw new IOException("unsupported");
    }

    @Override // okio.j
    public void delete(o0 o0Var, boolean z6) {
        s5.h.f(o0Var, "path");
        if (!Thread.interrupted()) {
            File file = o0Var.toFile();
            if (!file.delete()) {
                if (!file.exists()) {
                    if (z6) {
                        throw new FileNotFoundException("no such file: " + o0Var);
                    }
                    return;
                }
                throw new IOException("failed to delete " + o0Var);
            }
            return;
        }
        throw new InterruptedIOException("interrupted");
    }

    @Override // okio.j
    public List list(o0 o0Var) {
        s5.h.f(o0Var, "dir");
        List b7 = b(o0Var, true);
        s5.h.c(b7);
        return b7;
    }

    @Override // okio.j
    public List listOrNull(o0 o0Var) {
        s5.h.f(o0Var, "dir");
        return b(o0Var, false);
    }

    @Override // okio.j
    public i metadataOrNull(o0 o0Var) {
        s5.h.f(o0Var, "path");
        File file = o0Var.toFile();
        boolean isFile = file.isFile();
        boolean isDirectory = file.isDirectory();
        long lastModified = file.lastModified();
        long length = file.length();
        if (!isFile && !isDirectory && lastModified == 0 && length == 0 && !file.exists()) {
            return null;
        }
        return new i(isFile, isDirectory, null, Long.valueOf(length), null, Long.valueOf(lastModified), null, null, 128, null);
    }

    @Override // okio.j
    public h openReadOnly(o0 o0Var) {
        s5.h.f(o0Var, "file");
        return new u(false, new RandomAccessFile(o0Var.toFile(), "r"));
    }

    @Override // okio.j
    public h openReadWrite(o0 o0Var, boolean z6, boolean z7) {
        s5.h.f(o0Var, "file");
        if (z6 && z7) {
            throw new IllegalArgumentException("Cannot require mustCreate and mustExist at the same time.");
        }
        if (z6) {
            c(o0Var);
        }
        if (z7) {
            j(o0Var);
        }
        return new u(true, new RandomAccessFile(o0Var.toFile(), "rw"));
    }

    @Override // okio.j
    public Sink sink(o0 o0Var, boolean z6) {
        Sink c7;
        s5.h.f(o0Var, "file");
        if (z6) {
            c(o0Var);
        }
        c7 = k0.c(o0Var.toFile(), false, 1, null);
        return c7;
    }

    @Override // okio.j
    public Source source(o0 o0Var) {
        s5.h.f(o0Var, "file");
        return j0.h(o0Var.toFile());
    }

    public String toString() {
        return "JvmSystemFileSystem";
    }
}
