package C0;

import java.io.File;
import java.util.LinkedHashSet;

/* renamed from: C0.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0059p extends kotlin.jvm.internal.m implements R4.a {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f706S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ T f707T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0059p(T t3, int i5) {
        super(0);
        this.f706S = i5;
        this.f707T = t3;
    }

    @Override // R4.a
    public final Object invoke() {
        switch (this.f706S) {
            case 0:
                return ((C0041b0) this.f707T.j.getValue()).f613c;
            default:
                Y y6 = this.f707T.f571a;
                File canonicalFile = ((File) y6.f597c.invoke()).getCanonicalFile();
                synchronized (Y.f594e) {
                    String path = canonicalFile.getAbsolutePath();
                    LinkedHashSet linkedHashSet = Y.f593d;
                    if (linkedHashSet.contains(path)) {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + path + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                    kotlin.jvm.internal.l.e(path, "path");
                    linkedHashSet.add(path);
                }
                return new C0041b0(canonicalFile, y6.f595a, (InterfaceC0049f0) y6.f596b.invoke(canonicalFile), new X(0, canonicalFile));
        }
    }
}
