package J0;

import java.util.List;
import org.apache.tika.utils.StringUtils;
import v0.C1369l;
import x4.AbstractC1451L;
import x4.C1448I;
import x4.i0;

/* loaded from: classes.dex */
public final class i extends j {

    /* renamed from: y, reason: collision with root package name */
    public final String f3337y;

    /* renamed from: z, reason: collision with root package name */
    public final AbstractC1451L f3338z;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public i(String str, long j9, long j10, String str2, String str3) {
        this(str, null, StringUtils.EMPTY, 0L, -1, -9223372036854775807L, null, str2, str3, j9, j10, false, i0.f17552e);
        C1448I c1448i = AbstractC1451L.f17499b;
    }

    public i(String str, i iVar, String str2, long j9, int i9, long j10, C1369l c1369l, String str3, String str4, long j11, long j12, boolean z8, List list) {
        super(str, iVar, j9, i9, j10, c1369l, str3, str4, j11, j12, z8);
        this.f3337y = str2;
        this.f3338z = AbstractC1451L.D(list);
    }
}
