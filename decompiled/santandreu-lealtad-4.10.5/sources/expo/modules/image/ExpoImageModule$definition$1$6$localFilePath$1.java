package expo.modules.image;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.core.graphics.drawable.DrawableKt;
import expo.modules.kotlin.types.Either;
import java.io.File;
import java.io.FileOutputStream;
import java.net.URL;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ExpoImageModule.kt */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Ljava/io/File;", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "expo.modules.image.ExpoImageModule$definition$1$6$localFilePath$1", f = "ExpoImageModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
final class ExpoImageModule$definition$1$6$localFilePath$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super File>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ boolean $isImageRef;
    final /* synthetic */ Either<URL, Image> $source;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ExpoImageModule$definition$1$6$localFilePath$1(boolean z, Either<URL, Image> either, Context context, Continuation<? super ExpoImageModule$definition$1$6$localFilePath$1> continuation) {
        super(2, continuation);
        this.$isImageRef = z;
        this.$source = either;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ExpoImageModule$definition$1$6$localFilePath$1(this.$isImageRef, this.$source, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super File> continuation) {
        return ((ExpoImageModule$definition$1$6$localFilePath$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (this.$isImageRef) {
            Bitmap bitmap$default = DrawableKt.toBitmap$default(this.$source.getSecondType(Reflection.getOrCreateKotlinClass(Image.class)).getRef(), 0, 0, null, 7, null);
            File createTempFile = File.createTempFile("expo-image-cache-seed", null, this.$context.getCacheDir());
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
                try {
                    bitmap$default.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                    CloseableKt.closeFinally(fileOutputStream, null);
                    return createTempFile;
                } finally {
                }
            } catch (Exception unused) {
                createTempFile.delete();
                throw new WriteToCacheEncodeException();
            }
        } else {
            URL firstType = this.$source.getFirstType(Reflection.getOrCreateKotlinClass(URL.class));
            if (!Intrinsics.areEqual(firstType.getProtocol(), "file")) {
                String url = firstType.toString();
                Intrinsics.checkNotNullExpressionValue(url, "toString(...)");
                throw new WriteToCacheRemoteSourceException(url);
            }
            File file = new File(firstType.toURI());
            if (file.exists()) {
                return file;
            }
            String absolutePath = file.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            throw new WriteToCacheReadException(absolutePath);
        }
    }
}
