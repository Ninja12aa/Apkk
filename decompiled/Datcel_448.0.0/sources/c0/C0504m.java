package c0;

import java.io.File;
import java.util.LinkedHashSet;

/* renamed from: c0.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0504m extends kotlin.jvm.internal.l implements I7.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9665a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0468N f9666b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0504m(C0468N c0468n, int i9) {
        super(0);
        this.f9665a = i9;
        this.f9666b = c0468n;
    }

    @Override // I7.a
    public final Object invoke() {
        switch (this.f9665a) {
            case 0:
                return ((C0475V) this.f9666b.f9553w.getValue()).f9582b;
            default:
                C0472S c0472s = this.f9666b.f9544a;
                File canonicalFile = ((File) c0472s.f9567b.invoke()).getCanonicalFile();
                synchronized (C0472S.f9565d) {
                    String path = canonicalFile.getAbsolutePath();
                    LinkedHashSet linkedHashSet = C0472S.f9564c;
                    if (linkedHashSet.contains(path)) {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + path + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                    kotlin.jvm.internal.k.e(path, "path");
                    linkedHashSet.add(path);
                }
                return new C0475V(canonicalFile, (C0493g0) c0472s.f9566a.invoke(canonicalFile), new Y1.g(canonicalFile, 2));
        }
    }
}
