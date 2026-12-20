package p024b8;

import Je.AbstractC0874a;
import P0.C0984d;
import P0.n0;
import P0.z0;
import java.io.FileInputStream;
import java.io.IOException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p156jd.b;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.Charsets;
import p174kotlin.text.n;

/* JADX INFO: compiled from: SessionConfigs.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lb8/j;", "LP0/n0;", "Lb8/i;", "<init>", "()V", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class j implements n0<i> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final j f16338a = new j();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final i f16339b = new i(null, null, null, null, null);

    private j() {
    }

    @Override // P0.n0
    public final i a() {
        return f16339b;
    }

    @Override // P0.n0
    @Nullable
    public final Object b(@NotNull FileInputStream fileInputStream) throws C0984d {
        try {
            AbstractC0874a.C0048a c0048a = AbstractC0874a.f4043d;
            byte[] bArrB = b.b(fileInputStream);
            Intrinsics.checkNotNullParameter(bArrB, "<this>");
            String str = new String(bArrB, Charsets.UTF_8);
            c0048a.getClass();
            return (i) c0048a.a(i.INSTANCE.serializer(), str);
        } catch (Exception e10) {
            throw new C0984d("Cannot parse session configs", e10);
        }
    }

    @Override // P0.n0
    public final Unit c(Object obj, z0 z0Var) throws IOException {
        z0Var.write(n.h(AbstractC0874a.f4043d.b(i.INSTANCE.serializer(), (i) obj)));
        return Unit.f31176a;
    }
}
