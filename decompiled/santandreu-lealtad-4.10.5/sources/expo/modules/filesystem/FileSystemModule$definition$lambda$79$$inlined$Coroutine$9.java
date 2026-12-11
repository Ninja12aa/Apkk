package expo.modules.filesystem;

import android.net.Uri;
import expo.modules.filesystem.FilePickerContractResult;
import expo.modules.kotlin.activityresult.AppContextActivityResultLauncher;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AsyncFunctionBuilder.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0010\u0010\u0003\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0004H\n¨\u0006\u0005"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "<destruct>", "", "expo/modules/kotlin/functions/AsyncFunctionBuilder$SuspendBody$3"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "expo.modules.filesystem.FileSystemModule$definition$lambda$79$$inlined$Coroutine$9", f = "FileSystemModule.kt", i = {0}, l = {271}, m = "invokeSuspend", n = {"options"}, s = {"L$0"})
/* loaded from: classes4.dex */
public final class FileSystemModule$definition$lambda$79$$inlined$Coroutine$9 extends SuspendLambda implements Function3<CoroutineScope, Object[], Continuation<? super Object>, Object> {
    final /* synthetic */ Ref.ObjectRef $filePickerLauncher$inlined;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileSystemModule$definition$lambda$79$$inlined$Coroutine$9(Continuation continuation, Ref.ObjectRef objectRef) {
        super(3, continuation);
        this.$filePickerLauncher$inlined = objectRef;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Object[] objArr, Continuation<? super Object> continuation) {
        return invoke2(coroutineScope, objArr, (Continuation<Object>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Object[] objArr, Continuation<Object> continuation) {
        FileSystemModule$definition$lambda$79$$inlined$Coroutine$9 fileSystemModule$definition$lambda$79$$inlined$Coroutine$9 = new FileSystemModule$definition$lambda$79$$inlined$Coroutine$9(continuation, this.$filePickerLauncher$inlined);
        fileSystemModule$definition$lambda$79$$inlined$Coroutine$9.L$0 = objArr;
        return fileSystemModule$definition$lambda$79$$inlined$Coroutine$9.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AppContextActivityResultLauncher appContextActivityResultLauncher;
        List<String> emptyList;
        PickFileOptions pickFileOptions;
        Boolean multipleFiles;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            PickFileOptions pickFileOptions2 = (PickFileOptions) ((Object[]) this.L$0)[0];
            if (this.$filePickerLauncher$inlined.element == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("filePickerLauncher");
                appContextActivityResultLauncher = null;
            } else {
                appContextActivityResultLauncher = (AppContextActivityResultLauncher) this.$filePickerLauncher$inlined.element;
            }
            Uri initialUri = pickFileOptions2 != null ? pickFileOptions2.getInitialUri() : null;
            if (pickFileOptions2 == null || (emptyList = pickFileOptions2.getMimeTypes()) == null) {
                emptyList = CollectionsKt.emptyList();
            }
            FilePickerContractOptions filePickerContractOptions = new FilePickerContractOptions(initialUri, emptyList, (pickFileOptions2 == null || (multipleFiles = pickFileOptions2.getMultipleFiles()) == null) ? false : multipleFiles.booleanValue(), PickerType.FILE);
            this.L$0 = pickFileOptions2;
            this.label = 1;
            Object launch = appContextActivityResultLauncher.launch((AppContextActivityResultLauncher) filePickerContractOptions, (Continuation) this);
            if (launch == coroutine_suspended) {
                return coroutine_suspended;
            }
            pickFileOptions = pickFileOptions2;
            obj = launch;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            pickFileOptions = (PickFileOptions) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        FilePickerContractResult filePickerContractResult = (FilePickerContractResult) obj;
        if (filePickerContractResult instanceof FilePickerContractResult.Success) {
            if (pickFileOptions != null ? Intrinsics.areEqual(pickFileOptions.getMultipleFiles(), Boxing.boxBoolean(true)) : false) {
                return ((FilePickerContractResult.Success) filePickerContractResult).getPaths();
            }
            return CollectionsKt.first((List) ((FilePickerContractResult.Success) filePickerContractResult).getPaths());
        }
        if (filePickerContractResult instanceof FilePickerContractResult.Cancelled) {
            throw new PickerCancelledException();
        }
        throw new NoWhenBranchMatchedException();
    }
}
