package s8;

import java.io.PrintStream;

/* loaded from: classes.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public static final int f16056a;

    /* renamed from: b, reason: collision with root package name */
    public static final int f16057b;

    static {
        int i9;
        String[] strArr = {"System.out", "stdout", "sysout"};
        String property = System.getProperty("slf4j.internal.report.stream");
        int i10 = 2;
        if (property != null && !property.isEmpty()) {
            for (int i11 = 0; i11 < 3; i11++) {
                if (strArr[i11].equalsIgnoreCase(property)) {
                    i9 = 2;
                    break;
                }
            }
        }
        i9 = 1;
        f16056a = i9;
        String property2 = System.getProperty("slf4j.internal.verbosity");
        if (property2 != null && !property2.isEmpty()) {
            if (property2.equalsIgnoreCase("DEBUG")) {
                i10 = 1;
            } else if (property2.equalsIgnoreCase("ERROR")) {
                i10 = 4;
            } else if (property2.equalsIgnoreCase("WARN")) {
                i10 = 3;
            }
        }
        f16057b = i10;
    }

    public static final void a(String str, Throwable th) {
        b().println("SLF4J(E): " + str);
        b().println("SLF4J(E): Reported exception:");
        th.printStackTrace(b());
    }

    public static PrintStream b() {
        return B.j.d(f16056a) != 1 ? System.err : System.out;
    }

    public static final void c(String str) {
        if (B.j.d(3) >= B.j.d(f16057b)) {
            b().println("SLF4J(W): " + str);
        }
    }
}
