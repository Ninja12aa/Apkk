package x9;

import java.io.File;

/* loaded from: classes3.dex */
public final class o extends f {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(File file, File file2, String str) {
        super(file, file2, str);
        aa.k.f(file, "file");
    }

    public /* synthetic */ o(File file, File file2, String str, int i10, aa.g gVar) {
        this(file, (i10 & 2) != 0 ? null : file2, (i10 & 4) != 0 ? null : str);
    }
}
