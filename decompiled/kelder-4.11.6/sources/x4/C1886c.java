package x4;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedHashSet;
import java.util.List;

/* renamed from: x4.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1886c extends RuntimeException {
    private static final long serialVersionUID = 3026362227162912146L;

    /* renamed from: S, reason: collision with root package name */
    public final List f12612S;

    /* renamed from: T, reason: collision with root package name */
    public final String f12613T;

    /* renamed from: U, reason: collision with root package name */
    public Throwable f12614U;

    public C1886c(Throwable... thArr) {
        List<Throwable> asList = Arrays.asList(thArr);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (asList != null) {
            for (Throwable th : asList) {
                if (th instanceof C1886c) {
                    linkedHashSet.addAll(((C1886c) th).f12612S);
                } else if (th != null) {
                    linkedHashSet.add(th);
                } else {
                    linkedHashSet.add(new NullPointerException("Throwable was null!"));
                }
            }
        } else {
            linkedHashSet.add(new NullPointerException("errors was null"));
        }
        if (linkedHashSet.isEmpty()) {
            throw new IllegalArgumentException("errors is empty");
        }
        List unmodifiableList = Collections.unmodifiableList(new ArrayList(linkedHashSet));
        this.f12612S = unmodifiableList;
        this.f12613T = unmodifiableList.size() + " exceptions occurred. ";
    }

    public static void a(StringBuilder sb, Throwable th, String str) {
        sb.append(str);
        sb.append(th);
        sb.append('\n');
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            sb.append("\t\tat ");
            sb.append(stackTraceElement);
            sb.append('\n');
        }
        if (th.getCause() != null) {
            sb.append("\tCaused by: ");
            a(sb, th.getCause(), FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
        }
    }

    public final void b(C1885b c1885b) {
        StringBuilder sb = new StringBuilder(128);
        sb.append(this);
        sb.append('\n');
        for (StackTraceElement stackTraceElement : getStackTrace()) {
            sb.append("\tat ");
            sb.append(stackTraceElement);
            sb.append('\n');
        }
        int i5 = 1;
        for (Throwable th : this.f12612S) {
            sb.append("  ComposedException ");
            sb.append(i5);
            sb.append(" :\n");
            a(sb, th, "\t");
            i5++;
        }
        String sb2 = sb.toString();
        switch (c1885b.f12610a) {
            case 0:
                ((PrintStream) c1885b.f12611b).println((Object) sb2);
                break;
            default:
                ((PrintWriter) c1885b.f12611b).println((Object) sb2);
                break;
        }
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable getCause() {
        int i5;
        try {
            if (this.f12614U == null) {
                String property = System.getProperty("line.separator");
                if (this.f12612S.size() > 1) {
                    IdentityHashMap identityHashMap = new IdentityHashMap();
                    StringBuilder sb = new StringBuilder();
                    sb.append("Multiple exceptions (");
                    sb.append(this.f12612S.size());
                    sb.append(")");
                    sb.append(property);
                    for (Throwable th : this.f12612S) {
                        int i6 = 0;
                        while (true) {
                            if (th != null) {
                                for (int i7 = 0; i7 < i6; i7++) {
                                    sb.append("  ");
                                }
                                sb.append("|-- ");
                                sb.append(th.getClass().getCanonicalName());
                                sb.append(": ");
                                String message = th.getMessage();
                                if (message == null || !message.contains(property)) {
                                    sb.append(message);
                                    sb.append(property);
                                } else {
                                    sb.append(property);
                                    for (String str : message.split(property)) {
                                        for (int i8 = 0; i8 < i6 + 2; i8++) {
                                            sb.append("  ");
                                        }
                                        sb.append(str);
                                        sb.append(property);
                                    }
                                }
                                int i9 = 0;
                                while (true) {
                                    i5 = i6 + 2;
                                    if (i9 >= i5) {
                                        break;
                                    }
                                    sb.append("  ");
                                    i9++;
                                }
                                StackTraceElement[] stackTrace = th.getStackTrace();
                                if (stackTrace.length > 0) {
                                    sb.append("at ");
                                    sb.append(stackTrace[0]);
                                    sb.append(property);
                                }
                                if (identityHashMap.containsKey(th)) {
                                    Throwable cause = th.getCause();
                                    if (cause != null) {
                                        for (int i10 = 0; i10 < i5; i10++) {
                                            sb.append("  ");
                                        }
                                        sb.append("|-- ");
                                        sb.append("(cause not expanded again) ");
                                        sb.append(cause.getClass().getCanonicalName());
                                        sb.append(": ");
                                        sb.append(cause.getMessage());
                                        sb.append(property);
                                    }
                                } else {
                                    identityHashMap.put(th, Boolean.TRUE);
                                    th = th.getCause();
                                    i6++;
                                }
                            }
                        }
                    }
                    this.f12614U = new C1884a(sb.toString().trim());
                } else {
                    this.f12614U = (Throwable) this.f12612S.get(0);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f12614U;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.f12613T;
    }

    @Override // java.lang.Throwable
    public final void printStackTrace() {
        printStackTrace(System.err);
    }

    @Override // java.lang.Throwable
    public final void printStackTrace(PrintStream printStream) {
        b(new C1885b(0, printStream));
    }

    @Override // java.lang.Throwable
    public final void printStackTrace(PrintWriter printWriter) {
        b(new C1885b(1, printWriter));
    }
}
