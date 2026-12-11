package expo.modules.filesystem.fsops;

import android.net.Uri;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import expo.modules.filesystem.UnableToCopyException;
import expo.modules.filesystem.unifiedfile.JavaFile;
import expo.modules.filesystem.unifiedfile.SAFDocumentFile;
import expo.modules.filesystem.unifiedfile.UnifiedFileInterface;
import expo.modules.kotlin.exception.Exceptions;
import java.nio.file.Path;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DestinationSink.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\r\u000e\u000f\u0010B\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH¦@¢\u0006\u0002\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0004\u0011\u0012\u0013\u0014¨\u0006\u0015"}, d2 = {"Lexpo/modules/filesystem/fsops/DestinationSink;", "", "spec", "Lexpo/modules/filesystem/fsops/DestinationSpec;", "<init>", "(Lexpo/modules/filesystem/fsops/DestinationSpec;)V", "getSpec", "()Lexpo/modules/filesystem/fsops/DestinationSpec;", "receiveFrom", "Landroid/net/Uri;", "source", "Lexpo/modules/filesystem/unifiedfile/UnifiedFileInterface;", "(Lexpo/modules/filesystem/unifiedfile/UnifiedFileInterface;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LocalFile", "SAF", "ContentResource", "Asset", "Lexpo/modules/filesystem/fsops/DestinationSink$Asset;", "Lexpo/modules/filesystem/fsops/DestinationSink$ContentResource;", "Lexpo/modules/filesystem/fsops/DestinationSink$LocalFile;", "Lexpo/modules/filesystem/fsops/DestinationSink$SAF;", "expo-file-system_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public abstract class DestinationSink {
    private final DestinationSpec spec;

    public /* synthetic */ DestinationSink(DestinationSpec destinationSpec, DefaultConstructorMarker defaultConstructorMarker) {
        this(destinationSpec);
    }

    public abstract Object receiveFrom(UnifiedFileInterface unifiedFileInterface, Continuation<? super Uri> continuation);

    private DestinationSink(DestinationSpec destinationSpec) {
        this.spec = destinationSpec;
    }

    public final DestinationSpec getSpec() {
        return this.spec;
    }

    /* compiled from: DestinationSink.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u000f"}, d2 = {"Lexpo/modules/filesystem/fsops/DestinationSink$LocalFile;", "Lexpo/modules/filesystem/fsops/DestinationSink;", "spec", "Lexpo/modules/filesystem/fsops/DestinationSpec;", TypedValues.AttributesType.S_TARGET, "Lexpo/modules/filesystem/unifiedfile/JavaFile;", "<init>", "(Lexpo/modules/filesystem/fsops/DestinationSpec;Lexpo/modules/filesystem/unifiedfile/JavaFile;)V", "getTarget", "()Lexpo/modules/filesystem/unifiedfile/JavaFile;", "receiveFrom", "Landroid/net/Uri;", "source", "Lexpo/modules/filesystem/unifiedfile/UnifiedFileInterface;", "(Lexpo/modules/filesystem/unifiedfile/UnifiedFileInterface;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "expo-file-system_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class LocalFile extends DestinationSink {
        private final JavaFile target;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LocalFile(DestinationSpec spec, JavaFile target) {
            super(spec, null);
            Intrinsics.checkNotNullParameter(spec, "spec");
            Intrinsics.checkNotNullParameter(target, "target");
            this.target = target;
        }

        public final JavaFile getTarget() {
            return this.target;
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x0069, code lost:
        
            if (expo.modules.filesystem.fsops.UtilitiesKt.copyDirectoryParallel$default(r9, r2, r3, 0, r5, 8, null) == r0) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x007f, code lost:
        
            return r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x007d, code lost:
        
            if (expo.modules.filesystem.fsops.UtilitiesKt.copyDirectoryParallel$default(r9, r9, null, 0, r5, 12, null) == r0) goto L27;
         */
        /* JADX WARN: Removed duplicated region for block: B:16:0x0038  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
        @Override // expo.modules.filesystem.fsops.DestinationSink
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object receiveFrom(expo.modules.filesystem.unifiedfile.UnifiedFileInterface r9, kotlin.coroutines.Continuation<? super android.net.Uri> r10) {
            /*
                r8 = this;
                boolean r0 = r10 instanceof expo.modules.filesystem.fsops.DestinationSink$LocalFile$receiveFrom$1
                if (r0 == 0) goto L14
                r0 = r10
                expo.modules.filesystem.fsops.DestinationSink$LocalFile$receiveFrom$1 r0 = (expo.modules.filesystem.fsops.DestinationSink$LocalFile$receiveFrom$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r1 = r1 & r2
                if (r1 == 0) goto L14
                int r10 = r0.label
                int r10 = r10 - r2
                r0.label = r10
                goto L19
            L14:
                expo.modules.filesystem.fsops.DestinationSink$LocalFile$receiveFrom$1 r0 = new expo.modules.filesystem.fsops.DestinationSink$LocalFile$receiveFrom$1
                r0.<init>(r8, r10)
            L19:
                r5 = r0
                java.lang.Object r10 = r5.result
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L38
                if (r1 == r3) goto L33
                if (r1 != r2) goto L2b
                goto L33
            L2b:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L33:
                kotlin.ResultKt.throwOnFailure(r10)
                goto Lbe
            L38:
                kotlin.ResultKt.throwOnFailure(r10)
                boolean r10 = r9 instanceof expo.modules.filesystem.unifiedfile.JavaFile
                if (r10 == 0) goto La3
                r10 = r9
                expo.modules.filesystem.unifiedfile.JavaFile r10 = (expo.modules.filesystem.unifiedfile.JavaFile) r10
                boolean r1 = r10.isDirectory()
                r4 = 26
                if (r1 == 0) goto L80
                expo.modules.filesystem.unifiedfile.JavaFile r10 = r8.target
                r10.mkdir()
                int r10 = android.os.Build.VERSION.SDK_INT
                if (r10 < r4) goto L6c
                expo.modules.filesystem.unifiedfile.JavaFile r10 = r8.target
                r2 = r10
                expo.modules.filesystem.unifiedfile.UnifiedFileInterface r2 = (expo.modules.filesystem.unifiedfile.UnifiedFileInterface) r2
                r10 = r3
                expo.modules.filesystem.fsops.DestinationSink$LocalFile$$ExternalSyntheticLambda0 r3 = new expo.modules.filesystem.fsops.DestinationSink$LocalFile$$ExternalSyntheticLambda0
                r3.<init>()
                r5.label = r10
                r4 = 0
                r6 = 8
                r7 = 0
                r1 = r9
                java.lang.Object r9 = expo.modules.filesystem.fsops.UtilitiesKt.copyDirectoryParallel$default(r1, r2, r3, r4, r5, r6, r7)
                if (r9 != r0) goto Lbe
                goto L7f
            L6c:
                r1 = r9
                expo.modules.filesystem.unifiedfile.JavaFile r9 = r8.target
                expo.modules.filesystem.unifiedfile.UnifiedFileInterface r9 = (expo.modules.filesystem.unifiedfile.UnifiedFileInterface) r9
                r5.label = r2
                r3 = 0
                r4 = 0
                r6 = 12
                r7 = 0
                r2 = r9
                java.lang.Object r9 = expo.modules.filesystem.fsops.UtilitiesKt.copyDirectoryParallel$default(r1, r2, r3, r4, r5, r6, r7)
                if (r9 != r0) goto Lbe
            L7f:
                return r0
            L80:
                r1 = r9
                int r9 = android.os.Build.VERSION.SDK_INT
                if (r9 < r4) goto L9b
                java.nio.file.Path r9 = r10.toPath()
                java.lang.String r10 = "toPath(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r10)
                expo.modules.filesystem.unifiedfile.JavaFile r0 = r8.target
                java.nio.file.Path r0 = r0.toPath()
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r10)
                expo.modules.filesystem.fsops.NioUtilitiesKt.copyFileNio(r9, r0)
                goto Lbe
            L9b:
                expo.modules.filesystem.unifiedfile.JavaFile r9 = r8.target
                expo.modules.filesystem.unifiedfile.UnifiedFileInterface r9 = (expo.modules.filesystem.unifiedfile.UnifiedFileInterface) r9
                expo.modules.filesystem.fsops.UtilitiesKt.copyFileViaStream(r1, r9)
                goto Lbe
            La3:
                r1 = r9
                boolean r9 = r1.isDirectory()
                if (r9 == 0) goto Lb7
                expo.modules.filesystem.unifiedfile.JavaFile r9 = r8.target
                r9.mkdir()
                expo.modules.filesystem.unifiedfile.JavaFile r9 = r8.target
                expo.modules.filesystem.unifiedfile.UnifiedFileInterface r9 = (expo.modules.filesystem.unifiedfile.UnifiedFileInterface) r9
                expo.modules.filesystem.fsops.UtilitiesKt.copyDirectoryViaStream(r1, r9)
                goto Lbe
            Lb7:
                expo.modules.filesystem.unifiedfile.JavaFile r9 = r8.target
                expo.modules.filesystem.unifiedfile.UnifiedFileInterface r9 = (expo.modules.filesystem.unifiedfile.UnifiedFileInterface) r9
                expo.modules.filesystem.fsops.UtilitiesKt.copyFileWithChannelFallback(r1, r9)
            Lbe:
                expo.modules.filesystem.unifiedfile.JavaFile r9 = r8.target
                android.net.Uri r9 = r9.getUri()
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: expo.modules.filesystem.fsops.DestinationSink.LocalFile.receiveFrom(expo.modules.filesystem.unifiedfile.UnifiedFileInterface, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit receiveFrom$lambda$0(UnifiedFileInterface src, UnifiedFileInterface dst) {
            Intrinsics.checkNotNullParameter(src, "src");
            Intrinsics.checkNotNullParameter(dst, "dst");
            Path path = ((JavaFile) src).toPath();
            Intrinsics.checkNotNullExpressionValue(path, "toPath(...)");
            Path path2 = ((JavaFile) dst).toPath();
            Intrinsics.checkNotNullExpressionValue(path2, "toPath(...)");
            NioUtilitiesKt.copyFileNio(path, path2);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: DestinationSink.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\f¨\u0006\u0012"}, d2 = {"Lexpo/modules/filesystem/fsops/DestinationSink$SAF;", "Lexpo/modules/filesystem/fsops/DestinationSink;", "spec", "Lexpo/modules/filesystem/fsops/DestinationSpec;", TypedValues.AttributesType.S_TARGET, "Lexpo/modules/filesystem/unifiedfile/SAFDocumentFile;", "isContainer", "", "<init>", "(Lexpo/modules/filesystem/fsops/DestinationSpec;Lexpo/modules/filesystem/unifiedfile/SAFDocumentFile;Z)V", "getTarget", "()Lexpo/modules/filesystem/unifiedfile/SAFDocumentFile;", "()Z", "receiveFrom", "Landroid/net/Uri;", "source", "Lexpo/modules/filesystem/unifiedfile/UnifiedFileInterface;", "(Lexpo/modules/filesystem/unifiedfile/UnifiedFileInterface;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "expo-file-system_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class SAF extends DestinationSink {
        private final boolean isContainer;
        private final SAFDocumentFile target;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SAF(DestinationSpec spec, SAFDocumentFile target, boolean z) {
            super(spec, null);
            Intrinsics.checkNotNullParameter(spec, "spec");
            Intrinsics.checkNotNullParameter(target, "target");
            this.target = target;
            this.isContainer = z;
        }

        public /* synthetic */ SAF(DestinationSpec destinationSpec, SAFDocumentFile sAFDocumentFile, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(destinationSpec, sAFDocumentFile, (i & 4) != 0 ? false : z);
        }

        public final SAFDocumentFile getTarget() {
            return this.target;
        }

        /* renamed from: isContainer, reason: from getter */
        public final boolean getIsContainer() {
            return this.isContainer;
        }

        @Override // expo.modules.filesystem.fsops.DestinationSink
        public Object receiveFrom(UnifiedFileInterface unifiedFileInterface, Continuation<? super Uri> continuation) {
            SAFDocumentFile sAFDocumentFile;
            SAFDocumentFile sAFDocumentFile2;
            if (unifiedFileInterface.isDirectory()) {
                if (this.isContainer) {
                    String fileName = unifiedFileInterface.getFileName();
                    if (fileName == null) {
                        throw new Exceptions.IllegalStateException("Source has no directory name", null, 2, null);
                    }
                    sAFDocumentFile2 = this.target.createDirectory(fileName);
                    if (sAFDocumentFile2 == null) {
                        throw new Exceptions.IllegalStateException("Failed to create directory: " + fileName, null, 2, null);
                    }
                } else {
                    sAFDocumentFile2 = this.target;
                }
                UtilitiesKt.copyDirectoryViaStream(unifiedFileInterface, sAFDocumentFile2);
                return sAFDocumentFile2.getUri();
            }
            if (this.isContainer) {
                String fileName2 = unifiedFileInterface.getFileName();
                if (fileName2 == null) {
                    throw new Exceptions.IllegalStateException("Source has no file name", null, 2, null);
                }
                String type = unifiedFileInterface.getType();
                if (type == null) {
                    type = "*/*";
                }
                sAFDocumentFile = this.target.createFile(type, fileName2);
                if (sAFDocumentFile == null) {
                    throw new Exceptions.IllegalStateException("Failed to create file: " + fileName2, null, 2, null);
                }
            } else {
                sAFDocumentFile = this.target;
            }
            UtilitiesKt.copyFileWithChannelFallback(unifiedFileInterface, sAFDocumentFile);
            return sAFDocumentFile.getUri();
        }
    }

    /* compiled from: DestinationSink.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lexpo/modules/filesystem/fsops/DestinationSink$ContentResource;", "Lexpo/modules/filesystem/fsops/DestinationSink;", "spec", "Lexpo/modules/filesystem/fsops/DestinationSpec;", "<init>", "(Lexpo/modules/filesystem/fsops/DestinationSpec;)V", "receiveFrom", "Landroid/net/Uri;", "source", "Lexpo/modules/filesystem/unifiedfile/UnifiedFileInterface;", "(Lexpo/modules/filesystem/unifiedfile/UnifiedFileInterface;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "expo-file-system_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ContentResource extends DestinationSink {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ContentResource(DestinationSpec spec) {
            super(spec, null);
            Intrinsics.checkNotNullParameter(spec, "spec");
        }

        @Override // expo.modules.filesystem.fsops.DestinationSink
        public Object receiveFrom(UnifiedFileInterface unifiedFileInterface, Continuation<? super Uri> continuation) {
            throw new UnableToCopyException("Cannot copy to read-only destination");
        }
    }

    /* compiled from: DestinationSink.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lexpo/modules/filesystem/fsops/DestinationSink$Asset;", "Lexpo/modules/filesystem/fsops/DestinationSink;", "spec", "Lexpo/modules/filesystem/fsops/DestinationSpec;", "<init>", "(Lexpo/modules/filesystem/fsops/DestinationSpec;)V", "receiveFrom", "Landroid/net/Uri;", "source", "Lexpo/modules/filesystem/unifiedfile/UnifiedFileInterface;", "(Lexpo/modules/filesystem/unifiedfile/UnifiedFileInterface;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "expo-file-system_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Asset extends DestinationSink {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Asset(DestinationSpec spec) {
            super(spec, null);
            Intrinsics.checkNotNullParameter(spec, "spec");
        }

        @Override // expo.modules.filesystem.fsops.DestinationSink
        public Object receiveFrom(UnifiedFileInterface unifiedFileInterface, Continuation<? super Uri> continuation) {
            throw new UnableToCopyException("Cannot copy to read-only destination");
        }
    }
}
