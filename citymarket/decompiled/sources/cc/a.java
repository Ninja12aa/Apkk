package cc;

import com.google.maps.android.BuildConfig;
import java.io.PrintStream;
import je.m;

/* loaded from: classes3.dex */
class a extends le.a {

    /* renamed from: b, reason: collision with root package name */
    private static int f5917b = 10;

    /* renamed from: a, reason: collision with root package name */
    private int f5918a = 0;

    a() {
    }

    @Override // le.a, je.g
    public void j(m mVar) {
        int i10 = this.f5918a;
        if (i10 >= f5917b) {
            return;
        }
        if (i10 == 0) {
            PrintStream printStream = System.err;
            printStream.println("Warning: validation was turned on but an org.xml.sax.ErrorHandler was not");
            printStream.println("set, which is probably not what is desired.  Parser will use a default");
            printStream.println("ErrorHandler to print the first " + f5917b + " errors.  Please call");
            printStream.println("the 'setErrorHandler' method to fix this.");
        }
        String e10 = mVar.e();
        if (e10 == null) {
            e10 = BuildConfig.TRAVIS;
        }
        System.err.println("Error: URI=" + e10 + " Line=" + mVar.c() + ": " + mVar.getMessage());
        this.f5918a = this.f5918a + 1;
    }
}
