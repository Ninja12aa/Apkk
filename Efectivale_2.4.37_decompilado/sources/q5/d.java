package q5;

import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import kotlin.collections.m;
import s5.h;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class d extends c {
    public static final List a(Path path, String str) {
        h.f(path, "<this>");
        h.f(str, "glob");
        DirectoryStream<Path> newDirectoryStream = Files.newDirectoryStream(path, str);
        try {
            h.c(newDirectoryStream);
            List T = m.T(newDirectoryStream);
            p5.a.a(newDirectoryStream, null);
            return T;
        } finally {
        }
    }

    public static /* synthetic */ List b(Path path, String str, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = "*";
        }
        return a(path, str);
    }
}
