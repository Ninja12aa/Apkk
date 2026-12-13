package N5;

import Q4.i;
import java.util.Collections;
import java.util.Map;
import s3.k;

/* loaded from: classes.dex */
public final class a extends c {
    public final /* synthetic */ int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(k kVar, i iVar, int i9) {
        super(kVar, iVar);
        this.m = i9;
    }

    @Override // N5.c
    public final String d() {
        switch (this.m) {
        }
        return "GET";
    }

    @Override // N5.c
    public Map h() {
        switch (this.m) {
            case 2:
                return Collections.singletonMap("alt", "media");
            default:
                return super.h();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(k kVar, i iVar, long j9) {
        super(kVar, iVar);
        this.m = 2;
        if (j9 != 0) {
            q("Range", "bytes=" + j9 + "-");
        }
    }
}
