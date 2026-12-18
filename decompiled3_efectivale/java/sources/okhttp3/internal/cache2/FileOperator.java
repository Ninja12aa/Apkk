package okhttp3.internal.cache2;

import java.nio.channels.FileChannel;
import kotlin.Metadata;
import okio.e;
import org.jetbrains.annotations.NotNull;
import s5.h;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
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
