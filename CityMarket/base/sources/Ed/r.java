package Ed;

import java.lang.reflect.Member;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.C2986p;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReflectJavaClass.kt */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r extends C2986p implements Function1<Member, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f1790a = new r();

    public r() {
        super(1, Member.class, "isSynthetic", "isSynthetic()Z", 0);
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Boolean invoke(Member member) {
        Member p10 = member;
        Intrinsics.checkNotNullParameter(p10, "p0");
        return Boolean.valueOf(p10.isSynthetic());
    }
}
