package io.sentry.android.core.anr;

import io.sentry.util.p;
import java.io.DataOutputStream;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class f implements Comparable {

    /* renamed from: H, reason: collision with root package name */
    public final StackTraceElement[] f9080H;

    /* renamed from: L, reason: collision with root package name */
    public final long f9081L;

    public f(long j, StackTraceElement[] stackTraceElementArr) {
        this.f9081L = j;
        this.f9080H = stackTraceElementArr;
    }

    public final void a(DataOutputStream dataOutputStream) {
        boolean z3;
        dataOutputStream.writeShort(1);
        dataOutputStream.writeLong(this.f9081L);
        StackTraceElement[] stackTraceElementArr = this.f9080H;
        dataOutputStream.writeInt(stackTraceElementArr.length);
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            String className = stackTraceElement.getClassName();
            Charset charset = p.f10414a;
            String str = "";
            if (className == null) {
                className = "";
            }
            dataOutputStream.writeUTF(className);
            String methodName = stackTraceElement.getMethodName();
            if (methodName == null) {
                methodName = "";
            }
            dataOutputStream.writeUTF(methodName);
            String fileName = stackTraceElement.getFileName();
            if (fileName == null) {
                z3 = true;
            } else {
                z3 = false;
            }
            dataOutputStream.writeBoolean(z3);
            if (fileName != null) {
                str = fileName;
            }
            dataOutputStream.writeUTF(str);
            dataOutputStream.writeInt(stackTraceElement.getLineNumber());
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Long.compare(this.f9081L, ((f) obj).f9081L);
    }
}
