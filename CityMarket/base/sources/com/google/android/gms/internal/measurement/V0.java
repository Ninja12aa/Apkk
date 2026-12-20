package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class V0 implements U0 {
    @Override // com.google.android.gms.internal.measurement.U0
    public final StackTraceElement[] a(int i10) {
        if (!(i10 == -1 || i10 > 0)) {
            throw new IllegalArgumentException("maxDepth must be > 0 or -1");
        }
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        String name = AbstractC1583c.class.getName();
        int i11 = 3;
        boolean z10 = false;
        while (true) {
            if (i11 >= stackTrace.length) {
                i11 = -1;
                break;
            }
            if (stackTrace[i11].getClassName().equals(name)) {
                z10 = true;
            } else if (z10) {
                break;
            }
            i11++;
        }
        if (i11 == -1) {
            return new StackTraceElement[0];
        }
        int length = stackTrace.length - i11;
        if (i10 <= 0 || i10 >= length) {
            i10 = length;
        }
        StackTraceElement[] stackTraceElementArr = new StackTraceElement[i10];
        System.arraycopy(stackTrace, i11, stackTraceElementArr, 0, i10);
        return stackTraceElementArr;
    }
}
