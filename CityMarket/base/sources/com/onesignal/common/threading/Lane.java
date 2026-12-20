package com.onesignal.common.threading;

import com.google.mlkit.common.MlKitException;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p316te.X;

/* JADX INFO: compiled from: DispatcherLanes.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B1\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u000e\u001a\u0004\b\u0016\u0010\u0010j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001a¨\u0006\u001b"}, d2 = {"Lcom/onesignal/common/threading/Lane;", "", "", "core", "max", "queueCapacity", "", "threadName", "priority", "<init>", "(Ljava/lang/String;IIIILjava/lang/String;I)V", "Lte/C;", "fallbackDispatcher", "()Lte/C;", "I", "getCore", "()I", "getMax", "getQueueCapacity", "Ljava/lang/String;", "getThreadName", "()Ljava/lang/String;", "getPriority", "IO", "DEFAULT", "SERIAL_IO", "INGRESS", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public enum Lane {
    IO(2, 3, MlKitException.CODE_SCANNER_UNAVAILABLE, "OneSignal-IO", 4),
    DEFAULT(2, 3, MlKitException.CODE_SCANNER_UNAVAILABLE, "OneSignal-Default", 5),
    SERIAL_IO(1, 1, Integer.MAX_VALUE, "OneSignal-SerialIO", 4),
    INGRESS(1, 1, Integer.MAX_VALUE, "OneSignal-Ingress", 4);

    private static final /* synthetic */ p092fd.a $ENTRIES = p092fd.b.a(values());
    private final int core;
    private final int max;
    private final int priority;
    private final int queueCapacity;

    @NotNull
    private final String threadName;

    /* JADX INFO: compiled from: DispatcherLanes.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f25663a;

        static {
            int[] iArr = new int[Lane.values().length];
            try {
                iArr[Lane.IO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Lane.DEFAULT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Lane.SERIAL_IO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Lane.INGRESS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f25663a = iArr;
        }
    }

    Lane(int i10, int i11, int i12, String str, int i13) {
        this.core = i10;
        this.max = i11;
        this.queueCapacity = i12;
        this.threadName = str;
        this.priority = i13;
    }

    @NotNull
    public static p092fd.a<Lane> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final p316te.C fallbackDispatcher() {
        int i10 = a.f25663a[ordinal()];
        if (i10 == 1) {
            Ae.b bVar = X.f36277a;
            return Ae.a.f186c;
        }
        if (i10 == 2) {
            return X.f36277a;
        }
        if (i10 != 3 && i10 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        Ae.b bVar2 = X.f36277a;
        return Ae.a.f186c.Z0(1, null);
    }

    public final int getCore() {
        return this.core;
    }

    public final int getMax() {
        return this.max;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final int getQueueCapacity() {
        return this.queueCapacity;
    }

    @NotNull
    public final String getThreadName() {
        return this.threadName;
    }
}
