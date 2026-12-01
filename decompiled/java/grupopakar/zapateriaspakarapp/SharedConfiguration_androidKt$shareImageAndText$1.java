package com.grupopakar.zapateriaspakarapp;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.core.content.FileProvider;
import androidx.webkit.ProxyConfig;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import java.io.File;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* compiled from: SharedConfiguration.android.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.SharedConfiguration_androidKt$shareImageAndText$1", f = "SharedConfiguration.android.kt", i = {}, l = {68}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class SharedConfiguration_androidKt$shareImageAndText$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Object $context;
    final /* synthetic */ String $imagePath;
    final /* synthetic */ String $text;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SharedConfiguration_androidKt$shareImageAndText$1(String str, Object obj, String str2, Continuation<? super SharedConfiguration_androidKt$shareImageAndText$1> continuation) {
        super(2, continuation);
        this.$imagePath = str;
        this.$context = obj;
        this.$text = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SharedConfiguration_androidKt$shareImageAndText$1(this.$imagePath, this.$context, this.$text, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SharedConfiguration_androidKt$shareImageAndText$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0054  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        File file;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (StringsKt.startsWith$default(this.$imagePath, ProxyConfig.MATCH_HTTP, false, 2, (Object) null)) {
                this.label = 1;
                obj = BuildersKt.withContext(Dispatchers.getIO(), new SharedConfiguration_androidKt$shareImageAndText$1$imageFile$1(this.$context, this.$imagePath, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                file = new File(this.$imagePath);
                if (file.exists()) {
                    return Unit.INSTANCE;
                }
                Object obj2 = this.$context;
                Uri uriForFile = FileProvider.getUriForFile((Context) obj2, ((Context) obj2).getPackageName() + ".provider", file);
                Intrinsics.checkNotNullExpressionValue(uriForFile, "getUriForFile(...)");
                Intent intent = new Intent("android.intent.action.SEND");
                String str = this.$text;
                intent.setType("image/*");
                intent.putExtra("android.intent.extra.TEXT", str);
                intent.putExtra("android.intent.extra.STREAM", uriForFile);
                intent.addFlags(1);
                ((Context) this.$context).startActivity(Intent.createChooser(intent, Strings.lb_shared_product));
                return Unit.INSTANCE;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        file = (File) obj;
        if (file.exists()) {
        }
    }
}
