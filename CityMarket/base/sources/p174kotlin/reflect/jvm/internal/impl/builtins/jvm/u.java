package p174kotlin.reflect.jvm.internal.impl.builtins.jvm;

import p174kotlin.jvm.internal.I;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.load.kotlin.B;
import p174kotlin.reflect.jvm.internal.impl.load.kotlin.F;
import p220ne.b;
import p394yd.InterfaceC3364b;

/* JADX INFO: compiled from: JvmBuiltInsCustomizer.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class u extends b.AbstractC0428b<InterfaceC3364b, JvmBuiltInsCustomizer.JDKMemberStatus> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f31564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I<JvmBuiltInsCustomizer.JDKMemberStatus> f31565b;

    public u(String str, I<JvmBuiltInsCustomizer.JDKMemberStatus> i10) {
        this.f31564a = str;
        this.f31565b = i10;
    }

    @Override // ne.b.d
    public final Object a() {
        JvmBuiltInsCustomizer.JDKMemberStatus jDKMemberStatus = this.f31565b.f31220a;
        return jDKMemberStatus == null ? JvmBuiltInsCustomizer.JDKMemberStatus.NOT_CONSIDERED : jDKMemberStatus;
    }

    /* JADX WARN: Type inference failed for: r3v10, types: [T, kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer$JDKMemberStatus] */
    /* JADX WARN: Type inference failed for: r3v4, types: [T, kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer$JDKMemberStatus] */
    /* JADX WARN: Type inference failed for: r3v5, types: [T, kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer$JDKMemberStatus] */
    /* JADX WARN: Type inference failed for: r3v6, types: [T, kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer$JDKMemberStatus] */
    @Override // p220ne.b.AbstractC0428b, ne.b.d
    public final boolean c(Object obj) {
        InterfaceC3364b javaClassDescriptor = (InterfaceC3364b) obj;
        Intrinsics.checkNotNullParameter(javaClassDescriptor, "javaClassDescriptor");
        String strA = B.a(F.f31718a, javaClassDescriptor, this.f31564a);
        x.f31568a.getClass();
        boolean zContains = x.f31570c.contains(strA);
        I<JvmBuiltInsCustomizer.JDKMemberStatus> i10 = this.f31565b;
        if (zContains) {
            i10.f31220a = JvmBuiltInsCustomizer.JDKMemberStatus.HIDDEN;
        } else if (x.f31572e.contains(strA)) {
            i10.f31220a = JvmBuiltInsCustomizer.JDKMemberStatus.VISIBLE;
        } else if (x.f31571d.contains(strA)) {
            i10.f31220a = JvmBuiltInsCustomizer.JDKMemberStatus.DEPRECATED_LIST_METHODS;
        } else if (x.f31569b.contains(strA)) {
            i10.f31220a = JvmBuiltInsCustomizer.JDKMemberStatus.DROP;
        }
        return i10.f31220a == null;
    }
}
