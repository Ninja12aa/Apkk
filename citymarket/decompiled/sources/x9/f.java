package x9;

import java.io.File;
import java.io.IOException;

/* loaded from: classes3.dex */
public class f extends IOException {

    /* renamed from: a, reason: collision with root package name */
    private final File f36143a;

    /* renamed from: b, reason: collision with root package name */
    private final File f36144b;

    /* renamed from: c, reason: collision with root package name */
    private final String f36145c;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public f(File file, File file2, String str) {
        super(r0);
        String b10;
        aa.k.f(file, "file");
        b10 = d.b(file, file2, str);
        this.f36143a = file;
        this.f36144b = file2;
        this.f36145c = str;
    }
}
