package Y7;

import Je.AbstractC0874a;
import P0.C0984d;
import P0.n0;
import P0.z0;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.Charsets;

/* JADX INFO: compiled from: SessionData.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LY7/C;", "LP0/n0;", "LY7/B;", "LY7/L;", "sessionGenerator", "<init>", "(LY7/L;)V", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C implements n0<B> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final L f9914a;

    public C(@NotNull L sessionGenerator) {
        Intrinsics.checkNotNullParameter(sessionGenerator, "sessionGenerator");
        this.f9914a = sessionGenerator;
    }

    @Override // P0.n0
    public final B a() {
        return new B(this.f9914a.a(null), (T) null, (Map) null, 6, (DefaultConstructorMarker) null);
    }

    @Override // P0.n0
    @Nullable
    public final Object b(@NotNull FileInputStream fileInputStream) throws C0984d {
        try {
            AbstractC0874a.C0048a c0048a = AbstractC0874a.f4043d;
            byte[] bArrB = p156jd.b.b(fileInputStream);
            Intrinsics.checkNotNullParameter(bArrB, "<this>");
            String str = new String(bArrB, Charsets.UTF_8);
            c0048a.getClass();
            return (B) c0048a.a(B.INSTANCE.serializer(), str);
        } catch (Exception e10) {
            throw new C0984d("Cannot parse session data", e10);
        }
    }

    @Override // P0.n0
    public final Unit c(Object obj, z0 z0Var) throws IOException {
        z0Var.write(p174kotlin.text.n.h(AbstractC0874a.f4043d.b(B.INSTANCE.serializer(), (B) obj)));
        return Unit.f31176a;
    }
}
