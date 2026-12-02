package okio;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.nio.channels.FileChannel;
import java.nio.file.CopyOption;
import java.nio.file.FileSystem;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import okio.o0;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class f0 extends i0 {

    /* renamed from: b, reason: collision with root package name */
    private final FileSystem f14182b;

    public f0(FileSystem fileSystem) {
        s5.h.f(fileSystem, "nioFileSystem");
        this.f14182b = fileSystem;
    }

    private final Path B(o0 o0Var) {
        Path path = this.f14182b.getPath(o0Var.toString(), new String[0]);
        s5.h.e(path, "getPath(...)");
        return path;
    }

    private final List b(o0 o0Var, boolean z6) {
        Path B = B(o0Var);
        try {
            List b7 = q5.a.b(B, null, 1, null);
            ArrayList arrayList = new ArrayList();
            Iterator it = b7.iterator();
            while (it.hasNext()) {
                arrayList.add(o0.a.f(o0.f14208e, d0.a(it.next()), false, 1, null));
            }
            kotlin.collections.m.u(arrayList);
            return arrayList;
        } catch (Exception unused) {
            if (!z6) {
                return null;
            }
            if (!Files.exists(B, (LinkOption[]) Arrays.copyOf(new LinkOption[0], 0))) {
                throw new FileNotFoundException("no such file: " + o0Var);
            }
            throw new IOException("failed to list " + o0Var);
        }
    }

    @Override // okio.v, okio.j
    public Sink appendingSink(o0 o0Var, boolean z6) {
        StandardOpenOption standardOpenOption;
        StandardOpenOption standardOpenOption2;
        s5.h.f(o0Var, "file");
        List c7 = kotlin.collections.m.c();
        standardOpenOption = StandardOpenOption.APPEND;
        c7.add(standardOpenOption);
        if (!z6) {
            standardOpenOption2 = StandardOpenOption.CREATE;
            c7.add(standardOpenOption2);
        }
        List a7 = kotlin.collections.m.a(c7);
        Path B = B(o0Var);
        StandardOpenOption[] standardOpenOptionArr = (StandardOpenOption[]) a7.toArray(new StandardOpenOption[0]);
        OpenOption[] openOptionArr = (OpenOption[]) Arrays.copyOf(standardOpenOptionArr, standardOpenOptionArr.length);
        OutputStream newOutputStream = Files.newOutputStream(B, (OpenOption[]) Arrays.copyOf(openOptionArr, openOptionArr.length));
        s5.h.e(newOutputStream, "newOutputStream(...)");
        return j0.e(newOutputStream);
    }

    @Override // okio.i0, okio.v, okio.j
    public void atomicMove(o0 o0Var, o0 o0Var2) {
        StandardCopyOption standardCopyOption;
        StandardCopyOption standardCopyOption2;
        s5.h.f(o0Var, "source");
        s5.h.f(o0Var2, "target");
        try {
            Path B = B(o0Var);
            Path B2 = B(o0Var2);
            standardCopyOption = StandardCopyOption.ATOMIC_MOVE;
            standardCopyOption2 = StandardCopyOption.REPLACE_EXISTING;
            s5.h.e(Files.move(B, B2, (CopyOption[]) Arrays.copyOf(new CopyOption[]{standardCopyOption, standardCopyOption2}, 2)), "move(...)");
        } catch (UnsupportedOperationException unused) {
            throw new IOException("atomic move not supported");
        } catch (NoSuchFileException e6) {
            throw new FileNotFoundException(e6.getMessage());
        }
    }

    @Override // okio.v, okio.j
    public o0 canonicalize(o0 o0Var) {
        s5.h.f(o0Var, "path");
        try {
            o0.a aVar = o0.f14208e;
            Path realPath = B(o0Var).toRealPath(new LinkOption[0]);
            s5.h.e(realPath, "toRealPath(...)");
            return o0.a.f(aVar, realPath, false, 1, null);
        } catch (NoSuchFileException unused) {
            throw new FileNotFoundException("no such file: " + o0Var);
        }
    }

    @Override // okio.j, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f14182b.close();
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0011, code lost:
    
        if (r0.e() == true) goto L8;
     */
    @Override // okio.v, okio.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void createDirectory(o0 o0Var, boolean z6) {
        boolean z7;
        s5.h.f(o0Var, "dir");
        i metadataOrNull = metadataOrNull(o0Var);
        if (metadataOrNull != null) {
            z7 = true;
        }
        z7 = false;
        if (z7 && z6) {
            throw new IOException(o0Var + " already exists.");
        }
        try {
            s5.h.e(Files.createDirectory(B(o0Var), (FileAttribute[]) Arrays.copyOf(new FileAttribute[0], 0)), "createDirectory(...)");
        } catch (IOException e6) {
            if (z7) {
                return;
            }
            throw new IOException("failed to create directory: " + o0Var, e6);
        }
    }

    @Override // okio.i0, okio.v, okio.j
    public void createSymlink(o0 o0Var, o0 o0Var2) {
        s5.h.f(o0Var, "source");
        s5.h.f(o0Var2, "target");
        s5.h.e(Files.createSymbolicLink(B(o0Var), B(o0Var2), (FileAttribute[]) Arrays.copyOf(new FileAttribute[0], 0)), "createSymbolicLink(...)");
    }

    @Override // okio.v, okio.j
    public void delete(o0 o0Var, boolean z6) {
        s5.h.f(o0Var, "path");
        if (!Thread.interrupted()) {
            Path B = B(o0Var);
            try {
                Files.delete(B);
                return;
            } catch (NoSuchFileException unused) {
                if (!z6) {
                    return;
                }
                throw new FileNotFoundException("no such file: " + o0Var);
            } catch (IOException unused2) {
                if (Files.exists(B, (LinkOption[]) Arrays.copyOf(new LinkOption[0], 0))) {
                    throw new IOException("failed to delete " + o0Var);
                }
                return;
            }
        }
        throw new InterruptedIOException("interrupted");
    }

    @Override // okio.v, okio.j
    public List list(o0 o0Var) {
        s5.h.f(o0Var, "dir");
        List b7 = b(o0Var, true);
        s5.h.c(b7);
        return b7;
    }

    @Override // okio.v, okio.j
    public List listOrNull(o0 o0Var) {
        s5.h.f(o0Var, "dir");
        return b(o0Var, false);
    }

    @Override // okio.i0, okio.v, okio.j
    public i metadataOrNull(o0 o0Var) {
        s5.h.f(o0Var, "path");
        return m(B(o0Var));
    }

    @Override // okio.v, okio.j
    public h openReadOnly(o0 o0Var) {
        StandardOpenOption standardOpenOption;
        s5.h.f(o0Var, "file");
        try {
            Path B = B(o0Var);
            standardOpenOption = StandardOpenOption.READ;
            FileChannel open = FileChannel.open(B, standardOpenOption);
            s5.h.c(open);
            return new w(false, open);
        } catch (NoSuchFileException unused) {
            throw new FileNotFoundException("no such file: " + o0Var);
        }
    }

    @Override // okio.v, okio.j
    public h openReadWrite(o0 o0Var, boolean z6, boolean z7) {
        StandardOpenOption standardOpenOption;
        StandardOpenOption standardOpenOption2;
        StandardOpenOption standardOpenOption3;
        StandardOpenOption standardOpenOption4;
        s5.h.f(o0Var, "file");
        if (z6 && z7) {
            throw new IllegalArgumentException("Cannot require mustCreate and mustExist at the same time.");
        }
        List c7 = kotlin.collections.m.c();
        standardOpenOption = StandardOpenOption.READ;
        c7.add(standardOpenOption);
        standardOpenOption2 = StandardOpenOption.WRITE;
        c7.add(standardOpenOption2);
        if (z6) {
            standardOpenOption4 = StandardOpenOption.CREATE_NEW;
            c7.add(standardOpenOption4);
        } else if (!z7) {
            standardOpenOption3 = StandardOpenOption.CREATE;
            c7.add(standardOpenOption3);
        }
        List a7 = kotlin.collections.m.a(c7);
        try {
            Path B = B(o0Var);
            StandardOpenOption[] standardOpenOptionArr = (StandardOpenOption[]) a7.toArray(new StandardOpenOption[0]);
            FileChannel open = FileChannel.open(B, (OpenOption[]) Arrays.copyOf(standardOpenOptionArr, standardOpenOptionArr.length));
            s5.h.c(open);
            return new w(true, open);
        } catch (NoSuchFileException unused) {
            throw new FileNotFoundException("no such file: " + o0Var);
        }
    }

    @Override // okio.v, okio.j
    public Sink sink(o0 o0Var, boolean z6) {
        StandardOpenOption standardOpenOption;
        s5.h.f(o0Var, "file");
        List c7 = kotlin.collections.m.c();
        if (z6) {
            standardOpenOption = StandardOpenOption.CREATE_NEW;
            c7.add(standardOpenOption);
        }
        List a7 = kotlin.collections.m.a(c7);
        try {
            Path B = B(o0Var);
            StandardOpenOption[] standardOpenOptionArr = (StandardOpenOption[]) a7.toArray(new StandardOpenOption[0]);
            OpenOption[] openOptionArr = (OpenOption[]) Arrays.copyOf(standardOpenOptionArr, standardOpenOptionArr.length);
            OutputStream newOutputStream = Files.newOutputStream(B, (OpenOption[]) Arrays.copyOf(openOptionArr, openOptionArr.length));
            s5.h.e(newOutputStream, "newOutputStream(...)");
            return j0.e(newOutputStream);
        } catch (NoSuchFileException unused) {
            throw new FileNotFoundException("no such file: " + o0Var);
        }
    }

    @Override // okio.v, okio.j
    public Source source(o0 o0Var) {
        s5.h.f(o0Var, "file");
        try {
            InputStream newInputStream = Files.newInputStream(B(o0Var), (OpenOption[]) Arrays.copyOf(new OpenOption[0], 0));
            s5.h.e(newInputStream, "newInputStream(...)");
            return j0.i(newInputStream);
        } catch (NoSuchFileException unused) {
            throw new FileNotFoundException("no such file: " + o0Var);
        }
    }

    @Override // okio.i0, okio.v
    public String toString() {
        String a7 = s5.q.a(this.f14182b.getClass()).a();
        s5.h.c(a7);
        return a7;
    }
}
