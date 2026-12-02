package okhttp3.internal.idn;

import g5.r;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.BufferedSink;
import org.jetbrains.annotations.NotNull;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
@SourceDebugExtension
/* loaded from: classes.dex */
public final class IdnaMappingTable {

    @NotNull
    private final String mappings;

    @NotNull
    private final String ranges;

    @NotNull
    private final String sections;

    public IdnaMappingTable(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        h.f(str, "sections");
        h.f(str2, "ranges");
        h.f(str3, "mappings");
        this.sections = str;
        this.ranges = str2;
        this.mappings = str3;
    }

    private final int findRangesOffset(int i6, int i7, int i8) {
        int i9;
        int i10 = i6 & 127;
        int i11 = i8 - 1;
        while (true) {
            if (i7 <= i11) {
                i9 = (i7 + i11) / 2;
                int h6 = h.h(i10, this.ranges.charAt(i9 * 4));
                if (h6 < 0) {
                    i11 = i9 - 1;
                } else {
                    if (h6 <= 0) {
                        break;
                    }
                    i7 = i9 + 1;
                }
            } else {
                i9 = (-i7) - 1;
                break;
            }
        }
        if (i9 >= 0) {
            return i9 * 4;
        }
        return ((-i9) - 2) * 4;
    }

    private final int findSectionsIndex(int i6) {
        int i7;
        int i8 = (i6 & 2097024) >> 7;
        int length = (this.sections.length() / 4) - 1;
        int i9 = 0;
        while (true) {
            if (i9 <= length) {
                i7 = (i9 + length) / 2;
                int h6 = h.h(i8, IdnaMappingTableKt.read14BitInt(this.sections, i7 * 4));
                if (h6 < 0) {
                    length = i7 - 1;
                } else {
                    if (h6 <= 0) {
                        break;
                    }
                    i9 = i7 + 1;
                }
            } else {
                i7 = (-i9) - 1;
                break;
            }
        }
        if (i7 >= 0) {
            return i7 * 4;
        }
        return ((-i7) - 2) * 4;
    }

    @NotNull
    public final String getMappings() {
        return this.mappings;
    }

    @NotNull
    public final String getRanges() {
        return this.ranges;
    }

    @NotNull
    public final String getSections() {
        return this.sections;
    }

    public final boolean map(int i6, @NotNull BufferedSink bufferedSink) {
        int length;
        h.f(bufferedSink, "sink");
        int findSectionsIndex = findSectionsIndex(i6);
        int read14BitInt = IdnaMappingTableKt.read14BitInt(this.sections, findSectionsIndex + 2);
        if (findSectionsIndex + 4 < this.sections.length()) {
            length = IdnaMappingTableKt.read14BitInt(this.sections, findSectionsIndex + 6);
        } else {
            length = this.ranges.length() / 4;
        }
        int findRangesOffset = findRangesOffset(i6, read14BitInt, length);
        char charAt = this.ranges.charAt(findRangesOffset + 1);
        if (charAt >= 0 && charAt < '@') {
            int read14BitInt2 = IdnaMappingTableKt.read14BitInt(this.ranges, findRangesOffset + 2);
            bufferedSink.N(this.mappings, read14BitInt2, charAt + read14BitInt2);
            return true;
        }
        if ('@' <= charAt && charAt < 'P') {
            bufferedSink.n(i6 - (this.ranges.charAt(findRangesOffset + 3) | (((charAt & 15) << 14) | (this.ranges.charAt(findRangesOffset + 2) << 7))));
            return true;
        }
        if ('P' <= charAt && charAt < '`') {
            bufferedSink.n(i6 + (this.ranges.charAt(findRangesOffset + 3) | ((charAt & 15) << 14) | (this.ranges.charAt(findRangesOffset + 2) << 7)));
            return true;
        }
        if (charAt == 'w') {
            r rVar = r.f11914a;
            return true;
        }
        if (charAt == 'x') {
            bufferedSink.n(i6);
            return true;
        }
        if (charAt == 'y') {
            bufferedSink.n(i6);
            return false;
        }
        if (charAt == 'z') {
            bufferedSink.writeByte(this.ranges.charAt(findRangesOffset + 2));
            return true;
        }
        if (charAt == '{') {
            bufferedSink.writeByte(this.ranges.charAt(findRangesOffset + 2) | 128);
            return true;
        }
        if (charAt == '|') {
            bufferedSink.writeByte(this.ranges.charAt(findRangesOffset + 2));
            bufferedSink.writeByte(this.ranges.charAt(findRangesOffset + 3));
            return true;
        }
        if (charAt == '}') {
            bufferedSink.writeByte(this.ranges.charAt(findRangesOffset + 2) | 128);
            bufferedSink.writeByte(this.ranges.charAt(findRangesOffset + 3));
            return true;
        }
        if (charAt == '~') {
            bufferedSink.writeByte(this.ranges.charAt(findRangesOffset + 2));
            bufferedSink.writeByte(this.ranges.charAt(findRangesOffset + 3) | 128);
            return true;
        }
        if (charAt == 127) {
            bufferedSink.writeByte(this.ranges.charAt(findRangesOffset + 2) | 128);
            bufferedSink.writeByte(this.ranges.charAt(findRangesOffset + 3) | 128);
            return true;
        }
        throw new IllegalStateException(("unexpected rangesIndex for " + i6).toString());
    }
}
