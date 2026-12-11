package C0;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.io.File;
import java.math.BigInteger;

/* loaded from: classes.dex */
public final class X extends kotlin.jvm.internal.m implements R4.a {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f591S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Object f592T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ X(int i5, Object obj) {
        super(0);
        this.f591S = i5;
        this.f592T = obj;
    }

    @Override // R4.a
    public final Object invoke() {
        String substring;
        switch (this.f591S) {
            case 0:
                Object obj = Y.f594e;
                File file = (File) this.f592T;
                synchronized (obj) {
                    Y.f593d.remove(file.getAbsolutePath());
                }
                return F4.p.f1660a;
            case 1:
                ((c5.F) this.f592T).dispose();
                return F4.p.f1660a;
            case 2:
                File file2 = (File) ((E0.a) this.f592T).invoke();
                String name = file2.getName();
                kotlin.jvm.internal.l.e(name, "getName(...)");
                int lastIndexOf = name.lastIndexOf(46, a5.o.d(name));
                if (lastIndexOf == -1) {
                    substring = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
                } else {
                    substring = name.substring(lastIndexOf + 1, name.length());
                    kotlin.jvm.internal.l.e(substring, "substring(...)");
                }
                if (substring.equals("preferences_pb")) {
                    File absoluteFile = file2.getAbsoluteFile();
                    kotlin.jvm.internal.l.e(absoluteFile, "file.absoluteFile");
                    return absoluteFile;
                }
                throw new IllegalStateException(("File extension for file: " + file2 + " does not match required extension for Preferences file: preferences_pb").toString());
            case 3:
                return androidx.lifecycle.T.e((androidx.lifecycle.e0) this.f592T);
            default:
                k1.h hVar = (k1.h) this.f592T;
                return BigInteger.valueOf(hVar.f10474S).shiftLeft(32).or(BigInteger.valueOf(hVar.f10475T)).shiftLeft(32).or(BigInteger.valueOf(hVar.f10476U));
        }
    }
}
