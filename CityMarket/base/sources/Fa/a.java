package Fa;

import com.onesignal.logger.internal.ExportAttempt;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: LogExportRetry.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B!\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LFa/a;", "", "LFa/p;", "policy", "Lkotlin/Function0;", "", "nextRandom", "<init>", "(LFa/p;Lkotlin/jvm/functions/Function0;)V", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p f2190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Function0<Double> f2191b;

    /* JADX INFO: renamed from: Fa.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LogExportRetry.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Double;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class C0028a extends Lambda implements Function0<Double> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0028a f2192a = new C0028a();

        public C0028a() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final Double invoke() {
            p267qd.c.f35413a.getClass();
            return Double.valueOf(p267qd.c.f35414b.b());
        }
    }

    /* JADX INFO: compiled from: LogExportRetry.kt */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f2193a;

        static {
            int[] iArr = new int[ExportAttempt.values().length];
            try {
                iArr[ExportAttempt.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ExportAttempt.PERMANENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ExportAttempt.RETRYABLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f2193a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public a(@NotNull p policy, @NotNull Function0<Double> nextRandom) {
        Intrinsics.checkNotNullParameter(policy, "policy");
        Intrinsics.checkNotNullParameter(nextRandom, "nextRandom");
        this.f2190a = policy;
        this.f2191b = nextRandom;
    }

    public /* synthetic */ a(p pVar, Function0 function0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new p(0, 0L, 0L, 0.0d, 0.0d, 0L, 63, null) : pVar, (i10 & 2) != 0 ? C0028a.f2192a : function0);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0086 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x0087  */
    /* JADX WARN: Code duplicated, block: B:24:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:25:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:35:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:42:0x0110 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x0113  */
    /* JADX WARN: Code duplicated, block: B:46:0x0116  */
    /* JADX WARN: Code duplicated, block: B:47:0x0120 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:49:0x0123  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x010e -> B:13:0x003f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object a(@org.jetbrains.annotations.NotNull p316te.InterfaceC3302s r25, @org.jetbrains.annotations.NotNull Fa.m r26, @org.jetbrains.annotations.NotNull p077ed.c r27) {
        /*
            Method dump skipped, instruction units count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Fa.a.a(te.s, Fa.m, ed.c):java.lang.Object");
    }
}
