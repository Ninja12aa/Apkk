package okhttp3.internal.cache2;

import java.nio.channels.FileChannel;
import kotlin.Metadata;
import okio.e;
import org.jetbrains.annotations.NotNull;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public final class FileOperator {

    @NotNull
    private final FileChannel fileChannel;

    public FileOperator(@NotNull FileChannel fileChannel) {
        h.f(fileChannel, "fileChannel");
        this.fileChannel = fileChannel;
    }

    public final void read(long j6, @NotNull e eVar, long j7) {
        h.f(eVar, "sink");
        if (j7 >= 0) {
            long j8 = j6;
            long j9 = j7;
            while (j9 > 0) {
                long transferTo = this.fileChannel.transferTo(j8, j9, eVar);
                j8 += transferTo;
                j9 -= transferTo;
            }
            return;
        }
        throw new IndexOutOfBoundsException();
    }

    public final void write(long j6, @NotNull e eVar, long j7) {
        h.f(eVar, "source");
        if (j7 >= 0 && j7 <= eVar.size()) {
            long j8 = j6;
            long j9 = j7;
            while (j9 > 0) {
                long transferFrom = this.fileChannel.transferFrom(eVar, j8, j9);
                j8 += transferFrom;
                j9 -= transferFrom;
            }
            return;
        }
        throw new IndexOutOfBoundsException();
    }
}
