package h8;

import aa.g;
import aa.k;

/* loaded from: classes3.dex */
public class a extends RuntimeException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(String str, Throwable th) {
        super(str, th);
        k.g(str, "message");
    }

    public /* synthetic */ a(String str, Throwable th, int i10, g gVar) {
        this(str, (i10 & 2) != 0 ? null : th);
    }
}
