package expo.modules.filesystem.unifiedfile;

import androidx.media3.extractor.ts.TsExtractor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.SequenceScope;

/* compiled from: AssetFile.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlin/sequences/SequenceScope;", "Lexpo/modules/filesystem/unifiedfile/AssetFile;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "expo.modules.filesystem.unifiedfile.AssetFile$walkTopDown$1", f = "AssetFile.kt", i = {0, 1, 1}, l = {TsExtractor.TS_STREAM_TYPE_SPLICE_INFO, 140}, m = "invokeSuspend", n = {"$this$sequence", "$this$sequence", "$this$forEach$iv"}, s = {"L$0", "L$0", "L$1"})
/* loaded from: classes4.dex */
final class AssetFile$walkTopDown$1 extends RestrictedSuspendLambda implements Function2<SequenceScope<? super AssetFile>, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ AssetFile this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AssetFile$walkTopDown$1(AssetFile assetFile, Continuation<? super AssetFile$walkTopDown$1> continuation) {
        super(2, continuation);
        this.this$0 = assetFile;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AssetFile$walkTopDown$1 assetFile$walkTopDown$1 = new AssetFile$walkTopDown$1(this.this$0, continuation);
        assetFile$walkTopDown$1.L$0 = obj;
        return assetFile$walkTopDown$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(SequenceScope<? super AssetFile> sequenceScope, Continuation<? super Unit> continuation) {
        return ((AssetFile$walkTopDown$1) create(sequenceScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x00cf, code lost:
    
        if (r7.yieldAll(r13, r12) == r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x00d1, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0048, code lost:
    
        if (r1.yield(r12.this$0, r12) == r0) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0075  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x00cf -> B:6:0x00d2). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r12.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L33
            if (r1 == r3) goto L2b
            if (r1 != r2) goto L23
            int r1 = r12.I$1
            int r4 = r12.I$0
            java.lang.Object r5 = r12.L$2
            expo.modules.filesystem.unifiedfile.AssetFile r5 = (expo.modules.filesystem.unifiedfile.AssetFile) r5
            java.lang.Object r6 = r12.L$1
            java.lang.String[] r6 = (java.lang.String[]) r6
            java.lang.Object r7 = r12.L$0
            kotlin.sequences.SequenceScope r7 = (kotlin.sequences.SequenceScope) r7
            kotlin.ResultKt.throwOnFailure(r13)
            goto Ld2
        L23:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L2b:
            java.lang.Object r1 = r12.L$0
            kotlin.sequences.SequenceScope r1 = (kotlin.sequences.SequenceScope) r1
            kotlin.ResultKt.throwOnFailure(r13)
            goto L4c
        L33:
            kotlin.ResultKt.throwOnFailure(r13)
            java.lang.Object r13 = r12.L$0
            r1 = r13
            kotlin.sequences.SequenceScope r1 = (kotlin.sequences.SequenceScope) r1
            expo.modules.filesystem.unifiedfile.AssetFile r13 = r12.this$0
            r4 = r12
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r12.L$0 = r1
            r12.label = r3
            java.lang.Object r13 = r1.yield(r13, r4)
            if (r13 != r0) goto L4c
            goto Ld1
        L4c:
            expo.modules.filesystem.unifiedfile.AssetFile r13 = r12.this$0
            boolean r13 = r13.isDirectory()
            if (r13 == 0) goto Ld4
            expo.modules.filesystem.unifiedfile.AssetFile r13 = r12.this$0
            android.content.Context r13 = expo.modules.filesystem.unifiedfile.AssetFile.access$getContext$p(r13)
            android.content.res.AssetManager r13 = r13.getAssets()
            expo.modules.filesystem.unifiedfile.AssetFile r4 = r12.this$0
            java.lang.String r4 = r4.getPath()
            java.lang.String[] r13 = r13.list(r4)
            if (r13 == 0) goto Ld4
            expo.modules.filesystem.unifiedfile.AssetFile r4 = r12.this$0
            int r5 = r13.length
            r6 = 0
            r7 = r1
            r1 = r5
            r5 = r4
            r4 = r6
            r6 = r13
        L73:
            if (r4 >= r1) goto Ld4
            r13 = r6[r4]
            java.lang.String r8 = r5.getPath()
            java.lang.CharSequence r8 = (java.lang.CharSequence) r8
            int r8 = r8.length()
            if (r8 != 0) goto L84
            goto L9f
        L84:
            java.lang.String r8 = r5.getPath()
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.StringBuilder r8 = r9.append(r8)
            java.lang.String r9 = "/"
            java.lang.StringBuilder r8 = r8.append(r9)
            java.lang.StringBuilder r13 = r8.append(r13)
            java.lang.String r13 = r13.toString()
        L9f:
            expo.modules.filesystem.unifiedfile.AssetFile r8 = new expo.modules.filesystem.unifiedfile.AssetFile
            android.content.Context r9 = expo.modules.filesystem.unifiedfile.AssetFile.access$getContext$p(r5)
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "asset:///"
            r10.<init>(r11)
            java.lang.StringBuilder r13 = r10.append(r13)
            java.lang.String r13 = r13.toString()
            android.net.Uri r13 = android.net.Uri.parse(r13)
            r8.<init>(r9, r13)
            kotlin.sequences.Sequence r13 = r8.walkTopDown()
            r12.L$0 = r7
            r12.L$1 = r6
            r12.L$2 = r5
            r12.I$0 = r4
            r12.I$1 = r1
            r12.label = r2
            java.lang.Object r13 = r7.yieldAll(r13, r12)
            if (r13 != r0) goto Ld2
        Ld1:
            return r0
        Ld2:
            int r4 = r4 + r3
            goto L73
        Ld4:
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: expo.modules.filesystem.unifiedfile.AssetFile$walkTopDown$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
