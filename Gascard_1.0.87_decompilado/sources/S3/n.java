package S3;

import a4.C0675d;
import java.io.IOException;
import java.io.StringWriter;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class n {
    public boolean d() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public final q e() {
        if (this instanceof q) {
            return (q) this;
        }
        throw new IllegalStateException("Not a JSON Object: " + this);
    }

    public String f() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public final String toString() {
        try {
            StringWriter stringWriter = new StringWriter();
            C0675d c0675d = new C0675d(stringWriter);
            c0675d.f5497X = true;
            V3.y yVar = V3.D.f4569a;
            i.e(c0675d, this);
            return stringWriter.toString();
        } catch (IOException e5) {
            throw new AssertionError(e5);
        }
    }
}
