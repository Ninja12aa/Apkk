package P0;

import android.os.ParcelFileDescriptor;
import androidx.datastore.core.NativeSharedCounter;
import com.medallia.digital.mobilesdk.C2527f4;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;
import kotlin.SynchronizedLazyImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;
import p316te.C3279g;
import p363we.C3323c;
import p363we.InterfaceC3325e;

/* JADX INFO: compiled from: MultiProcessCoordinator.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"LP0/Y;", "LP0/V;", "Lkotlin/coroutines/CoroutineContext;", "context", "Ljava/io/File;", Constants.FILE, "<init>", "(Lkotlin/coroutines/CoroutineContext;Ljava/io/File;)V", "a", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Y implements V {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public static final a f5660j = new a(null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public static final String f5661k = "Resource deadlock would occur";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final long f5662l = 10;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final long f5663m = C2527f4.b.f24736b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final CoroutineContext f5664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final File f5665b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final C3323c f5666c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f5667d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f5668e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final String f5669f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final Ce.d f5670g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f5671h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f5672i;

    /* JADX INFO: compiled from: MultiProcessCoordinator.android.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"LP0/Y$a;", "", "<init>", "()V", "", "DEADLOCK_ERROR_MESSAGE", "Ljava/lang/String;", "", "INITIAL_WAIT_MILLIS", "J", "MAX_WAIT_MILLIS", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Can't wrap try/catch for region: R(4:31|17|18|33) */
        /* JADX WARN: Code duplicated, block: B:7:0x0016  */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0058, code lost:
        
            r11 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0059, code lost:
        
            r1 = r11.getMessage();
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x005d, code lost:
        
            if (r1 == null) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0068, code lost:
        
            r0.f5655a = r12;
            r0.f5656b = r3;
            r0.f5659e = 1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0072, code lost:
        
            if (p316te.P.a(r3, r0) == r13) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x0079, code lost:
        
            throw r11;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:?, code lost:
        
            return r13;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0072 -> B:27:0x0075). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static final java.lang.Object a(P0.Y.a r11, java.io.FileOutputStream r12, p077ed.c r13) throws java.io.IOException {
            /*
                r11.getClass()
                boolean r0 = r13 instanceof P0.X
                if (r0 == 0) goto L16
                r0 = r13
                P0.X r0 = (P0.X) r0
                int r1 = r0.f5659e
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L16
                int r1 = r1 - r2
                r0.f5659e = r1
                goto L1b
            L16:
                P0.X r0 = new P0.X
                r0.<init>(r11, r13)
            L1b:
                java.lang.Object r11 = r0.f5657c
                kotlin.coroutines.intrinsics.CoroutineSingletons r13 = p174kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r0.f5659e
                r2 = 1
                if (r1 == 0) goto L36
                if (r1 != r2) goto L2e
                long r3 = r0.f5656b
                java.io.FileOutputStream r12 = r0.f5655a
                kotlin.q.b(r11)
                goto L75
            L2e:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L36:
                kotlin.q.b(r11)
                long r3 = P0.Y.f5662l
            L3b:
                long r5 = P0.Y.f5663m
                int r11 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            */
            //  java.lang.String r1 = "lockFileStream.getChanne…LUE, /* shared= */ false)"
            /*
                if (r11 > 0) goto L7a
                java.nio.channels.FileChannel r5 = r12.getChannel()     // Catch: java.io.IOException -> L58
                r6 = 0
                r8 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                r10 = 0
                java.nio.channels.FileLock r11 = r5.lock(r6, r8, r10)     // Catch: java.io.IOException -> L58
                p174kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, r1)     // Catch: java.io.IOException -> L58
                r13 = r11
                goto L8d
            L58:
                r11 = move-exception
                java.lang.String r1 = r11.getMessage()
                if (r1 == 0) goto L79
                java.lang.String r5 = P0.Y.f5661k
                r6 = 0
                boolean r1 = p174kotlin.text.StringsKt.B(r1, r5, r6)
                if (r1 != r2) goto L79
                r0.f5655a = r12
                r0.f5656b = r3
                r0.f5659e = r2
                java.lang.Object r11 = p316te.P.a(r3, r0)
                if (r11 != r13) goto L75
                goto L8d
            L75:
                r11 = 2
                long r5 = (long) r11
                long r3 = r3 * r5
                goto L3b
            L79:
                throw r11
            L7a:
                java.nio.channels.FileChannel r5 = r12.getChannel()
                r6 = 0
                r8 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                r10 = 0
                java.nio.channels.FileLock r13 = r5.lock(r6, r8, r10)
                p174kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r13, r1)
            L8d:
                return r13
            */
            throw new UnsupportedOperationException("Method not decompiled: P0.Y.a.a(P0.Y$a, java.io.FileOutputStream, ed.c):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MultiProcessCoordinator.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LP0/o0;", "invoke", "()LP0/o0;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    public static final class b extends Lambda implements Function0<o0> {
        public b() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final o0 invoke() throws Throwable {
            o0.f5783b.getClass();
            System.loadLibrary("datastore_shared_counter");
            C0982b0 produceFile = new C0982b0(Y.this);
            Intrinsics.checkNotNullParameter(produceFile, "produceFile");
            ParcelFileDescriptor parcelFileDescriptor = null;
            try {
                ParcelFileDescriptor parcelFileDescriptorOpen = ParcelFileDescriptor.open((File) produceFile.invoke(), 939524096);
                try {
                    int fd2 = parcelFileDescriptorOpen.getFd();
                    NativeSharedCounter nativeSharedCounter = o0.f5784c;
                    if (nativeSharedCounter.nativeTruncateFile(fd2) != 0) {
                        throw new IOException("Failed to truncate counter file");
                    }
                    long jNativeCreateSharedCounter = nativeSharedCounter.nativeCreateSharedCounter(fd2);
                    if (jNativeCreateSharedCounter < 0) {
                        throw new IOException("Failed to mmap counter file");
                    }
                    o0 o0Var = new o0(jNativeCreateSharedCounter, null);
                    parcelFileDescriptorOpen.close();
                    return o0Var;
                } catch (Throwable th) {
                    th = th;
                    parcelFileDescriptor = parcelFileDescriptorOpen;
                    if (parcelFileDescriptor != null) {
                        parcelFileDescriptor.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    /* JADX INFO: compiled from: MultiProcessCoordinator.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Ljava/io/File;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class c extends Lambda implements Function0<File> {
        public c() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final File invoke() {
            Y y10 = Y.this;
            File file = new File(y10.f5665b.getAbsolutePath() + y10.f5667d);
            Y.f(y10, file);
            return file;
        }
    }

    public Y(@NotNull CoroutineContext context, @NotNull File file) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(file, "file");
        this.f5664a = context;
        this.f5665b = file;
        i0.f5714b.getClass();
        Intrinsics.checkNotNullParameter(file, "file");
        this.f5666c = new C3323c(new h0(file, null), null, 0, null, 14, null);
        this.f5667d = ".lock";
        this.f5668e = ".version";
        this.f5669f = "fcntl failed: EAGAIN";
        this.f5670g = Ce.e.a();
        this.f5671h = kotlin.m.b(new c());
        this.f5672i = kotlin.m.b(new b());
    }

    public static final void f(Y y10, File file) {
        y10.getClass();
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                throw new IOException("Unable to create parent directories of " + file);
            }
        }
        if (file.exists()) {
            return;
        }
        file.createNewFile();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x006e  */
    /* JADX WARN: Code duplicated, block: B:60:0x00dd A[Catch: all -> 0x00e1, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00e1, blocks: (B:60:0x00dd, B:72:0x00f6, B:73:0x00f9), top: B:82:0x0027, outer: #7 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:72:0x00f6 A[Catch: all -> 0x00e1, TRY_ENTER, TryCatch #0 {all -> 0x00e1, blocks: (B:60:0x00dd, B:72:0x00f6, B:73:0x00f9), top: B:82:0x0027, outer: #7 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v2, types: [P0.d0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v3, types: [Ce.a] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r5v0, types: [int, java.io.Closeable] */
    @Override // P0.V
    @Nullable
    public final Object a(@NotNull Function2 function2, @NotNull p077ed.c cVar) throws Throwable {
        ?? d0Var;
        String message;
        FileLock fileLockTryLock;
        FileLock fileLock;
        Ce.d dVar;
        boolean z10;
        FileInputStream fileInputStream;
        Ce.d dVar2;
        boolean z11;
        ?? r10 = function2;
        if (cVar instanceof d0) {
            d0 d0Var2 = (d0) cVar;
            int i10 = d0Var2.f5692g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                d0Var2.f5692g = i10 - Integer.MIN_VALUE;
                d0Var = d0Var2;
            } else {
                d0Var = new d0(this, cVar);
            }
        } else {
            d0Var = new d0(this, cVar);
        }
        Object objInvoke = d0Var.f5690e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        ?? r11 = d0Var.f5692g;
        try {
            try {
                if (r11 != 0) {
                    if (r11 == 1) {
                        z11 = d0Var.f5689d;
                        dVar2 = d0Var.f5686a;
                        kotlin.q.b(objInvoke);
                        if (z11) {
                            dVar2.b(null);
                        }
                        return objInvoke;
                    }
                    if (r11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z10 = d0Var.f5689d;
                    fileLock = d0Var.f5688c;
                    fileInputStream = d0Var.f5687b;
                    dVar = d0Var.f5686a;
                    try {
                        kotlin.q.b(objInvoke);
                        if (fileLock != null) {
                            fileLock.release();
                        }
                        p156jd.c.a(fileInputStream, null);
                        if (z10) {
                            dVar.b(null);
                        }
                        return objInvoke;
                    } catch (Throwable th) {
                        th = th;
                        if (fileLock != null) {
                            fileLock.release();
                        }
                        throw th;
                    }
                }
                kotlin.q.b(objInvoke);
                Ce.d dVar3 = this.f5670g;
                boolean zF = dVar3.f(null);
                try {
                    if (!zF) {
                        Boolean bool = Boolean.FALSE;
                        d0Var.f5686a = dVar3;
                        d0Var.f5689d = zF;
                        d0Var.f5692g = 1;
                        objInvoke = r10.invoke(bool, d0Var);
                        if (objInvoke == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        dVar2 = dVar3;
                        z11 = zF;
                        if (z11) {
                            dVar2.b(null);
                        }
                        return objInvoke;
                    }
                    FileInputStream fileInputStream2 = new FileInputStream((File) this.f5671h.getValue());
                    try {
                        try {
                            fileLockTryLock = fileInputStream2.getChannel().tryLock(0L, Long.MAX_VALUE, true);
                        } catch (IOException e10) {
                            String message2 = e10.getMessage();
                            if ((message2 == null || !p174kotlin.text.n.q(message2, this.f5669f, false)) && ((message = e10.getMessage()) == null || !p174kotlin.text.n.q(message, f5661k, false))) {
                                throw e10;
                            }
                            fileLockTryLock = null;
                        }
                        try {
                            Boolean boolValueOf = Boolean.valueOf(fileLockTryLock != null);
                            d0Var.f5686a = dVar3;
                            d0Var.f5687b = fileInputStream2;
                            d0Var.f5688c = fileLockTryLock;
                            d0Var.f5689d = zF;
                            d0Var.f5692g = 2;
                            objInvoke = r10.invoke(boolValueOf, d0Var);
                            if (objInvoke == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            dVar = dVar3;
                            z10 = zF;
                            fileInputStream = fileInputStream2;
                            fileLock = fileLockTryLock;
                            if (fileLock != null) {
                                fileLock.release();
                            }
                            p156jd.c.a(fileInputStream, null);
                            if (z10) {
                                dVar.b(null);
                            }
                            return objInvoke;
                        } catch (Throwable th2) {
                            th = th2;
                            fileLock = fileLockTryLock;
                            if (fileLock != null) {
                                fileLock.release();
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        fileLock = null;
                        if (fileLock != null) {
                            fileLock.release();
                        }
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    d0Var = dVar3;
                    r10 = zF;
                    if (r10 != 0) {
                        d0Var.b(null);
                    }
                    throw th;
                }
            } catch (Throwable th5) {
                try {
                    throw th5;
                } catch (Throwable th6) {
                    p156jd.c.a(r11, th5);
                    throw th6;
                }
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }

    @Override // P0.V
    @Nullable
    public final Object b(@NotNull G g10) {
        SynchronizedLazyImpl synchronizedLazyImpl = this.f5672i;
        if (synchronizedLazyImpl.a()) {
            return new Integer(o0.f5784c.nativeIncrementAndGetCounterValue(((o0) synchronizedLazyImpl.getValue()).f5785a));
        }
        return C3279g.h(this.f5664a, new C0980a0(this, null), g10);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00b6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:42:0x00bd A[Catch: all -> 0x00c1, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x00c1, blocks: (B:42:0x00bd, B:57:0x00dc, B:58:0x00df), top: B:68:0x0022, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00dc A[Catch: all -> 0x00c1, TRY_ENTER, TryCatch #1 {all -> 0x00c1, blocks: (B:42:0x00bd, B:57:0x00dc, B:58:0x00df), top: B:68:0x0022, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [Ce.a] */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4, types: [Ce.a] */
    /* JADX WARN: Type inference failed for: r10v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.io.Closeable, java.lang.Object, kotlin.coroutines.intrinsics.CoroutineSingletons] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v9, types: [Ce.a] */
    @Override // P0.V
    @Nullable
    public final Object c(@NotNull Function1 function1, @NotNull p077ed.c cVar) throws Throwable {
        c0 c0Var;
        Y y10;
        FileOutputStream fileOutputStream;
        Throwable th;
        Function1 function2;
        Closeable closeable;
        ?? r10;
        ?? r11;
        FileLock fileLock;
        FileLock fileLock2;
        Object objInvoke;
        Closeable closeable2;
        ?? r12;
        ?? r13;
        if (cVar instanceof c0) {
            c0Var = (c0) cVar;
            int i10 = c0Var.f5685f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0Var.f5685f = i10 - Integer.MIN_VALUE;
            } else {
                c0Var = new c0(this, cVar);
            }
        } else {
            c0Var = new c0(this, cVar);
        }
        ?? r14 = c0Var.f5683d;
        ?? r15 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = c0Var.f5685f;
        try {
            try {
                try {
                    if (i11 == 0) {
                        kotlin.q.b(r14);
                        Ce.d dVar = this.f5670g;
                        c0Var.f5680a = this;
                        c0Var.f5681b = function1;
                        c0Var.f5682c = dVar;
                        c0Var.f5685f = 1;
                        if (dVar.a(c0Var, null) == r15) {
                            return r15;
                        }
                        y10 = this;
                        r14 = dVar;
                    } else {
                        if (i11 != 1) {
                            if (i11 != 2) {
                                if (i11 != 3) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                fileLock = (FileLock) c0Var.f5682c;
                                closeable2 = (Closeable) c0Var.f5681b;
                                Ce.a aVar = (Ce.a) c0Var.f5680a;
                                try {
                                    kotlin.q.b(r14);
                                    r13 = aVar;
                                    r12 = r14;
                                    if (fileLock != null) {
                                        fileLock.release();
                                    }
                                    try {
                                        p156jd.c.a(closeable2, null);
                                        r13.b(null);
                                        return r12;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        r14 = r13;
                                        r14.b(null);
                                        throw th;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    if (fileLock != null) {
                                        fileLock.release();
                                    }
                                    throw th;
                                }
                            }
                            closeable = (Closeable) c0Var.f5682c;
                            r10 = (Ce.a) c0Var.f5681b;
                            function2 = (Function1) c0Var.f5680a;
                            try {
                                kotlin.q.b(r14);
                                r10 = r10;
                                r11 = r14;
                                fileLock2 = (FileLock) r11;
                                try {
                                    c0Var.f5680a = r10;
                                    c0Var.f5681b = closeable;
                                    c0Var.f5682c = fileLock2;
                                    c0Var.f5685f = 3;
                                    objInvoke = function2.invoke(c0Var);
                                    if (objInvoke == r15) {
                                        return r15;
                                    }
                                    closeable2 = closeable;
                                    fileLock = fileLock2;
                                    r12 = objInvoke;
                                    r13 = r10;
                                    if (fileLock != null) {
                                        fileLock.release();
                                    }
                                    p156jd.c.a(closeable2, null);
                                    r13.b(null);
                                    return r12;
                                } catch (Throwable th4) {
                                    fileLock = fileLock2;
                                    th = th4;
                                    if (fileLock != null) {
                                        fileLock.release();
                                    }
                                    throw th;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                fileLock = null;
                                if (fileLock != null) {
                                    fileLock.release();
                                }
                                throw th;
                            }
                        }
                        Ce.a aVar2 = (Ce.a) c0Var.f5682c;
                        Function1 function3 = (Function1) c0Var.f5681b;
                        y10 = (Y) c0Var.f5680a;
                        kotlin.q.b(r14);
                        r14 = aVar2;
                        function1 = function3;
                    }
                    a aVar3 = f5660j;
                    c0Var.f5680a = function1;
                    c0Var.f5681b = r14;
                    c0Var.f5682c = fileOutputStream;
                    c0Var.f5685f = 2;
                    Object objA = a.a(aVar3, fileOutputStream, c0Var);
                    if (objA == r15) {
                        return r15;
                    }
                    function2 = function1;
                    closeable = fileOutputStream;
                    r10 = r14;
                    r11 = objA;
                    fileLock2 = (FileLock) r11;
                    c0Var.f5680a = r10;
                    c0Var.f5681b = closeable;
                    c0Var.f5682c = fileLock2;
                    c0Var.f5685f = 3;
                    objInvoke = function2.invoke(c0Var);
                    if (objInvoke == r15) {
                        return r15;
                    }
                    closeable2 = closeable;
                    fileLock = fileLock2;
                    r12 = objInvoke;
                    r13 = r10;
                    if (fileLock != null) {
                        fileLock.release();
                    }
                    p156jd.c.a(closeable2, null);
                    r13.b(null);
                    return r12;
                } catch (Throwable th6) {
                    th = th6;
                    fileLock = null;
                    if (fileLock != null) {
                        fileLock.release();
                    }
                    throw th;
                }
                fileOutputStream = new FileOutputStream((File) y10.f5671h.getValue());
            } catch (Throwable th7) {
                th = th7;
                r14.b(null);
                throw th;
            }
        } catch (Throwable th8) {
            r14 = c0Var;
            try {
                throw th8;
            } catch (Throwable th9) {
                p156jd.c.a(r15, th8);
                throw th9;
            }
        }
    }

    @Override // P0.V
    @NotNull
    public final InterfaceC3325e<Unit> d() {
        return this.f5666c;
    }

    @Override // P0.V
    @Nullable
    public final Object e(@NotNull p077ed.c cVar) {
        SynchronizedLazyImpl synchronizedLazyImpl = this.f5672i;
        if (synchronizedLazyImpl.a()) {
            return new Integer(o0.f5784c.nativeGetCounterValue(((o0) synchronizedLazyImpl.getValue()).f5785a));
        }
        return C3279g.h(this.f5664a, new Z(this, null), cVar);
    }
}
