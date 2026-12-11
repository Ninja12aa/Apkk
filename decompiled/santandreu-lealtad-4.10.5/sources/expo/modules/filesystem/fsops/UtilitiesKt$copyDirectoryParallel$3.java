package expo.modules.filesystem.fsops;

import expo.modules.filesystem.unifiedfile.UnifiedFileInterface;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.SemaphoreKt;

/* compiled from: Utilities.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "expo.modules.filesystem.fsops.UtilitiesKt$copyDirectoryParallel$3", f = "Utilities.kt", i = {}, l = {181}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
final class UtilitiesKt$copyDirectoryParallel$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function2<UnifiedFileInterface, UnifiedFileInterface, Unit> $copyFile;
    final /* synthetic */ UnifiedFileInterface $dest;
    final /* synthetic */ int $parallelism;
    final /* synthetic */ UnifiedFileInterface $source;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    UtilitiesKt$copyDirectoryParallel$3(UnifiedFileInterface unifiedFileInterface, UnifiedFileInterface unifiedFileInterface2, int i, Function2<? super UnifiedFileInterface, ? super UnifiedFileInterface, Unit> function2, Continuation<? super UtilitiesKt$copyDirectoryParallel$3> continuation) {
        super(2, continuation);
        this.$source = unifiedFileInterface;
        this.$dest = unifiedFileInterface2;
        this.$parallelism = i;
        this.$copyFile = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        UtilitiesKt$copyDirectoryParallel$3 utilitiesKt$copyDirectoryParallel$3 = new UtilitiesKt$copyDirectoryParallel$3(this.$source, this.$dest, this.$parallelism, this.$copyFile, continuation);
        utilitiesKt$copyDirectoryParallel$3.L$0 = obj;
        return utilitiesKt$copyDirectoryParallel$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((UtilitiesKt$copyDirectoryParallel$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            if (!this.$source.isDirectory()) {
                throw new IllegalArgumentException("Source must be directory".toString());
            }
            if (!this.$dest.isDirectory()) {
                throw new IllegalArgumentException("Dest must be directory".toString());
            }
            this.label = 1;
            if (invokeSuspend$walk(SemaphoreKt.Semaphore$default(this.$parallelism, 0, 2, null), coroutineScope, this.$copyFile, this.$source, this.$dest, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x011c A[Catch: all -> 0x016d, TRY_LEAVE, TryCatch #1 {all -> 0x016d, blocks: (B:12:0x010e, B:15:0x0116, B:17:0x011c, B:22:0x0134, B:57:0x0154, B:58:0x016c), top: B:11:0x010e }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0154 A[Catch: all -> 0x016d, TryCatch #1 {all -> 0x016d, blocks: (B:12:0x010e, B:15:0x0116, B:17:0x011c, B:22:0x0134, B:57:0x0154, B:58:0x016c), top: B:11:0x010e }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x0108 -> B:11:0x010e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object invokeSuspend$walk(kotlinx.coroutines.sync.Semaphore r15, kotlinx.coroutines.CoroutineScope r16, kotlin.jvm.functions.Function2<? super expo.modules.filesystem.unifiedfile.UnifiedFileInterface, ? super expo.modules.filesystem.unifiedfile.UnifiedFileInterface, kotlin.Unit> r17, expo.modules.filesystem.unifiedfile.UnifiedFileInterface r18, expo.modules.filesystem.unifiedfile.UnifiedFileInterface r19, kotlin.coroutines.Continuation<? super kotlin.Unit> r20) {
        /*
            Method dump skipped, instructions count: 381
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: expo.modules.filesystem.fsops.UtilitiesKt$copyDirectoryParallel$3.invokeSuspend$walk(kotlinx.coroutines.sync.Semaphore, kotlinx.coroutines.CoroutineScope, kotlin.jvm.functions.Function2, expo.modules.filesystem.unifiedfile.UnifiedFileInterface, expo.modules.filesystem.unifiedfile.UnifiedFileInterface, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
