package p110h;

import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Lambda;
import p267qd.c;

/* JADX INFO: compiled from: ActivityResultRegistry.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Integer;"}, k = 3, mv = {1, 8, 0}, xi = 48)
public final class f extends Lambda implements Function0<Integer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f28586a = new f();

    public f() {
        super(0);
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Integer invoke() {
        c.f35413a.getClass();
        return Integer.valueOf(c.f35414b.e().nextInt(2147418112) + 65536);
    }
}
