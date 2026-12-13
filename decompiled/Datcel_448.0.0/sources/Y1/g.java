package Y1;

import androidx.lifecycle.P;
import androidx.lifecycle.a0;
import b2.C0430i;
import c0.C0472S;
import java.io.File;
import java.math.BigInteger;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import org.apache.tika.utils.StringUtils;
import x7.C1502k;

/* loaded from: classes.dex */
public final class g extends l implements I7.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7830a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7831b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(Object obj, int i9) {
        super(0);
        this.f7830a = i9;
        this.f7831b = obj;
    }

    @Override // I7.a
    public final Object invoke() {
        switch (this.f7830a) {
            case 0:
                h hVar = (h) this.f7831b;
                return BigInteger.valueOf(hVar.f7833a).shiftLeft(32).or(BigInteger.valueOf(hVar.f7834b)).shiftLeft(32).or(BigInteger.valueOf(hVar.f7835c));
            case 1:
                return P.e((a0) this.f7831b);
            case 2:
                Object obj = C0472S.f9565d;
                File file = (File) this.f7831b;
                synchronized (obj) {
                    C0472S.f9564c.remove(file.getAbsolutePath());
                }
                return C1502k.f17666a;
            default:
                File file2 = (File) ((C0430i) this.f7831b).invoke();
                String name = file2.getName();
                k.e(name, "getName(...)");
                if (P7.h.Q(name, '.', StringUtils.EMPTY).equals("preferences_pb")) {
                    File absoluteFile = file2.getAbsoluteFile();
                    k.e(absoluteFile, "file.absoluteFile");
                    return absoluteFile;
                }
                throw new IllegalStateException(("File extension for file: " + file2 + " does not match required extension for Preferences file: preferences_pb").toString());
        }
    }
}
