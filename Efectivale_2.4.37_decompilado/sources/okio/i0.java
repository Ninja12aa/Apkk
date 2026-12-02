package okio;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.FileSystemException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileAttribute;
import java.nio.file.attribute.FileTime;
import okio.o0;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class i0 extends v {
    private final Long y(FileTime fileTime) {
        Long valueOf = Long.valueOf(fileTime.toMillis());
        if (valueOf.longValue() != 0) {
            return valueOf;
        }
        return null;
    }

    @Override // okio.v, okio.j
    public void atomicMove(o0 o0Var, o0 o0Var2) {
        StandardCopyOption standardCopyOption;
        StandardCopyOption standardCopyOption2;
        s5.h.f(o0Var, "source");
        s5.h.f(o0Var2, "target");
        try {
            Path m6 = o0Var.m();
            Path m7 = o0Var2.m();
            standardCopyOption = StandardCopyOption.ATOMIC_MOVE;
            standardCopyOption2 = StandardCopyOption.REPLACE_EXISTING;
            Files.move(m6, m7, standardCopyOption, standardCopyOption2);
        } catch (UnsupportedOperationException unused) {
            throw new IOException("atomic move not supported");
        } catch (NoSuchFileException e6) {
            throw new FileNotFoundException(e6.getMessage());
        }
    }

    @Override // okio.v, okio.j
    public void createSymlink(o0 o0Var, o0 o0Var2) {
        s5.h.f(o0Var, "source");
        s5.h.f(o0Var2, "target");
        Files.createSymbolicLink(o0Var.m(), o0Var2.m(), new FileAttribute[0]);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final i m(Path path) {
        LinkOption linkOption;
        Path path2;
        o0 o0Var;
        Long l6;
        Long l7;
        s5.h.f(path, "nioPath");
        Long l8 = null;
        try {
            Class a7 = g0.a();
            linkOption = LinkOption.NOFOLLOW_LINKS;
            BasicFileAttributes readAttributes = Files.readAttributes(path, (Class<BasicFileAttributes>) a7, linkOption);
            if (readAttributes.isSymbolicLink()) {
                path2 = Files.readSymbolicLink(path);
            } else {
                path2 = null;
            }
            boolean isRegularFile = readAttributes.isRegularFile();
            boolean isDirectory = readAttributes.isDirectory();
            if (path2 != null) {
                o0Var = o0.a.f(o0.f14208e, path2, false, 1, null);
            } else {
                o0Var = null;
            }
            Long valueOf = Long.valueOf(readAttributes.size());
            FileTime creationTime = readAttributes.creationTime();
            if (creationTime != null) {
                l6 = y(creationTime);
            } else {
                l6 = null;
            }
            FileTime lastModifiedTime = readAttributes.lastModifiedTime();
            if (lastModifiedTime != null) {
                l7 = y(lastModifiedTime);
            } else {
                l7 = null;
            }
            FileTime lastAccessTime = readAttributes.lastAccessTime();
            if (lastAccessTime != null) {
                l8 = y(lastAccessTime);
            }
            return new i(isRegularFile, isDirectory, o0Var, valueOf, l6, l7, l8, null, 128, null);
        } catch (NoSuchFileException | FileSystemException unused) {
            return null;
        }
    }

    @Override // okio.v, okio.j
    public i metadataOrNull(o0 o0Var) {
        s5.h.f(o0Var, "path");
        return m(o0Var.m());
    }

    @Override // okio.v
    public String toString() {
        return "NioSystemFileSystem";
    }
}
