package p378xd;

import java.util.ServiceLoader;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f37414a = new a();

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        b.a aVar = b.a.f37416a;
        ServiceLoader serviceLoaderLoad = ServiceLoader.load(b.class, b.class.getClassLoader());
        Intrinsics.c(serviceLoaderLoad);
        b bVar = (b) CollectionsKt.J(serviceLoaderLoad);
        if (bVar != null) {
            return bVar;
        }
        throw new IllegalStateException("No BuiltInsLoader implementation was found. Please ensure that the META-INF/services/ is not stripped from your application and that the Java virtual machine is not running under a security manager");
    }
}
