package com.grupopakar.zapateriaspakarapp;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.location.Address;
import android.location.Geocoder;
import android.net.Uri;
import android.os.Build;
import android.util.Base64;
import androidx.activity.ComponentActivity;
import androidx.activity.compose.ActivityResultRegistryKt;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.ActivityResultRegistry;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.core.content.ContextCompat;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.oned.Code128Writer;
import com.grupopakar.zapateriaspakarapp.ui.ColorsApp;
import com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt;
import com.grupopakar.zapateriaspakarapp.utils.DataStoreManager;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.tasks.TasksKt;

/* compiled from: SharedConfiguration.android.kt */
@Metadata(d1 = {"\u0000j\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u001a\r\u0010\u0000\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0002\u001a\"\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u001a\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0006H\u0086@¢\u0006\u0002\u0010\u000e\u001a\u0010\u0010\u000f\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\t\u001a\u0010\u0010\u0010\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\t\u001a\u0018\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\t\u001a\u0018\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\t\u001a)\u0010\u0015\u001a\u00020\u00042\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0007¢\u0006\u0002\u0010\u001a\u001a\u0018\u0010\u001b\u001a\u00020\u001c2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0086@¢\u0006\u0002\u0010\u001d\u001a(\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020 2\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010!\u001a\u00020\u0006H\u0086@¢\u0006\u0002\u0010\"\u001a\u0018\u0010#\u001a\u00020\u001c2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0086@¢\u0006\u0002\u0010\u001d\u001a.\u0010$\u001a\u0010\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020&\u0018\u00010%2\u0006\u0010'\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0086@¢\u0006\u0002\u0010(\u001a\u0016\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001c0*2\b\u0010\b\u001a\u0004\u0018\u00010\t\u001a\"\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u00062\b\b\u0002\u0010.\u001a\u00020/2\b\b\u0002\u00100\u001a\u00020/¨\u00061"}, d2 = {"getAnchoScreen", "", "(Landroidx/compose/runtime/Composer;I)F", "shareImageAndText", "", "imagePath", "", "text", "context", "", "downloadImage", "Ljava/io/File;", "Landroid/content/Context;", "imageUrl", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showPermissionApp", "clearCache", "openDialer", "number", "convertFileToBase64", "fileUri", "OpenFileSelector", "onFileSelected", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "requestNotificationPermission", "", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "subscripeTopicFirebase", "dataStoreManager", "Lcom/grupopakar/zapateriaspakarapp/utils/DataStoreManager;", "idUser", "(Lcom/grupopakar/zapateriaspakarapp/utils/DataStoreManager;Ljava/lang/Object;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestCameraPermission", "getCoordinateCP", "Lkotlin/Pair;", "", "codigoPostal", "(Ljava/lang/String;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ConnectivityMonitor", "Lkotlinx/coroutines/flow/Flow;", "generateBarcode", "", "content", "width", "", "height", "composeApp_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class SharedConfiguration_androidKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OpenFileSelector$lambda$7(Function1 function1, Modifier modifier, int i, Composer composer, int i2) {
        OpenFileSelector(function1, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final float getAnchoScreen(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-236527080, i, -1, "com.grupopakar.zapateriaspakarapp.getAnchoScreen (SharedConfiguration.android.kt:57)");
        }
        ProvidableCompositionLocal<Configuration> localConfiguration = AndroidCompositionLocals_androidKt.getLocalConfiguration();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object consume = composer.consume(localConfiguration);
        ComposerKt.sourceInformationMarkerEnd(composer);
        float f = ((Configuration) consume).screenWidthDp;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return f;
    }

    public static /* synthetic */ void shareImageAndText$default(String str, String str2, Object obj, int i, Object obj2) {
        if ((i & 4) != 0) {
            obj = null;
        }
        shareImageAndText(str, str2, obj);
    }

    public static final void shareImageAndText(String imagePath, String text, Object obj) {
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        Intrinsics.checkNotNullParameter(text, "text");
        if (obj instanceof Context) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new SharedConfiguration_androidKt$shareImageAndText$1(imagePath, obj, text, null), 3, null);
            return;
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    public static final Object downloadImage(Context context, String str, Continuation<? super File> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new SharedConfiguration_androidKt$downloadImage$2(str, context, null), continuation);
    }

    public static final void showPermissionApp(Object obj) {
        if (!(obj instanceof Context)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        Context context = (Context) obj;
        intent.setData(Uri.fromParts("package", context.getPackageName(), null));
        intent.addFlags(268435456);
        context.startActivity(intent);
    }

    public static final void clearCache(Object obj) {
        if (!(obj instanceof Context)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        File cacheDir = ((Context) obj).getCacheDir();
        if (cacheDir != null) {
            FilesKt.deleteRecursively(cacheDir);
        }
    }

    public static final void openDialer(String number, Object obj) {
        Intrinsics.checkNotNullParameter(number, "number");
        if (!(obj instanceof Context)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        Intent intent = new Intent("android.intent.action.DIAL");
        intent.setData(Uri.parse("tel:" + number));
        intent.addFlags(268435456);
        ((Context) obj).startActivity(intent);
    }

    public static final String convertFileToBase64(String fileUri, Object obj) {
        byte[] readBytes;
        Intrinsics.checkNotNullParameter(fileUri, "fileUri");
        if (!(obj instanceof Context)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        InputStream openInputStream = ((Context) obj).getContentResolver().openInputStream(Uri.parse(fileUri));
        if (openInputStream == null || (readBytes = ByteStreamsKt.readBytes(openInputStream)) == null) {
            throw new Exception(Strings.mensaje_error_leer_file);
        }
        String encodeToString = Base64.encodeToString(readBytes, 2);
        Intrinsics.checkNotNullExpressionValue(encodeToString, "encodeToString(...)");
        return encodeToString;
    }

    public static final void OpenFileSelector(final Function1<? super String, Unit> onFileSelected, final Modifier modifier, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(onFileSelected, "onFileSelected");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Composer startRestartGroup = composer.startRestartGroup(-1033045940);
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(onFileSelected) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(modifier) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1033045940, i2, -1, "com.grupopakar.zapateriaspakarapp.OpenFileSelector (SharedConfiguration.android.kt:147)");
            }
            ActivityResultContracts.GetContent getContent = new ActivityResultContracts.GetContent();
            boolean z = (i2 & 14) == 4;
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (z || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.SharedConfiguration_androidKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit OpenFileSelector$lambda$4$lambda$3;
                        OpenFileSelector$lambda$4$lambda$3 = SharedConfiguration_androidKt.OpenFileSelector$lambda$4$lambda$3(Function1.this, (Uri) obj);
                        return OpenFileSelector$lambda$4$lambda$3;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            final ManagedActivityResultLauncher rememberLauncherForActivityResult = ActivityResultRegistryKt.rememberLauncherForActivityResult(getContent, (Function1) rememberedValue, startRestartGroup, 0);
            long m8373getBlackPrimary0d7_KjU = ColorsApp.INSTANCE.m8373getBlackPrimary0d7_KjU();
            long m8385getWhite0d7_KjU = ColorsApp.INSTANCE.m8385getWhite0d7_KjU();
            boolean changedInstance = startRestartGroup.changedInstance(rememberLauncherForActivityResult);
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.SharedConfiguration_androidKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit OpenFileSelector$lambda$6$lambda$5;
                        OpenFileSelector$lambda$6$lambda$5 = SharedConfiguration_androidKt.OpenFileSelector$lambda$6$lambda$5(ManagedActivityResultLauncher.this);
                        return OpenFileSelector$lambda$6$lambda$5;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            composer2 = startRestartGroup;
            ComponentsKt.m8431ButtonAppQPuc2h0(Strings.accion_subir_cedula, null, null, false, false, modifier, m8373getBlackPrimary0d7_KjU, m8385getWhite0d7_KjU, 8, 12, (Function0) rememberedValue2, composer2, ((i2 << 12) & 458752) | 920125446, 0, 30);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.SharedConfiguration_androidKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit OpenFileSelector$lambda$7;
                    OpenFileSelector$lambda$7 = SharedConfiguration_androidKt.OpenFileSelector$lambda$7(Function1.this, modifier, i, (Composer) obj, ((Integer) obj2).intValue());
                    return OpenFileSelector$lambda$7;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OpenFileSelector$lambda$4$lambda$3(Function1 function1, Uri uri) {
        if (uri != null) {
            String uri2 = uri.toString();
            Intrinsics.checkNotNullExpressionValue(uri2, "toString(...)");
            function1.invoke(uri2);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OpenFileSelector$lambda$6$lambda$5(ManagedActivityResultLauncher managedActivityResultLauncher) {
        managedActivityResultLauncher.launch("application/pdf");
        return Unit.INSTANCE;
    }

    public static final Object requestNotificationPermission(Object obj, Continuation<? super Boolean> continuation) {
        ActivityResultRegistry activityResultRegistry;
        if (!(obj instanceof Context)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (Build.VERSION.SDK_INT < 33) {
            return Boxing.boxBoolean(true);
        }
        final ActivityResultLauncher activityResultLauncher = null;
        Activity activity = obj instanceof Activity ? (Activity) obj : null;
        if (activity == null) {
            return Boxing.boxBoolean(false);
        }
        if (ContextCompat.checkSelfPermission((Context) obj, "android.permission.POST_NOTIFICATIONS") == 0) {
            return Boxing.boxBoolean(true);
        }
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        ComponentActivity componentActivity = activity instanceof ComponentActivity ? (ComponentActivity) activity : null;
        if (componentActivity != null && (activityResultRegistry = componentActivity.getActivityResultRegistry()) != null) {
            activityResultLauncher = activityResultRegistry.register("requestNotifications", new ActivityResultContracts.RequestPermission(), new ActivityResultCallback() { // from class: com.grupopakar.zapateriaspakarapp.SharedConfiguration_androidKt$requestNotificationPermission$2$launcher$1
                @Override // androidx.activity.result.ActivityResultCallback
                public /* bridge */ /* synthetic */ void onActivityResult(Object obj2) {
                    onActivityResult(((Boolean) obj2).booleanValue());
                }

                public final void onActivityResult(boolean z) {
                    if (Ref.BooleanRef.this.element) {
                        return;
                    }
                    Ref.BooleanRef.this.element = true;
                    CancellableContinuation<Boolean> cancellableContinuation = cancellableContinuationImpl2;
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuation.resumeWith(Result.m8769constructorimpl(Boolean.valueOf(z)));
                }
            });
        }
        if (activityResultLauncher != null) {
            activityResultLauncher.launch("android.permission.POST_NOTIFICATIONS");
        }
        cancellableContinuationImpl2.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: com.grupopakar.zapateriaspakarapp.SharedConfiguration_androidKt$requestNotificationPermission$2$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                invoke2(th);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th) {
                ActivityResultLauncher<String> activityResultLauncher2 = activityResultLauncher;
                if (activityResultLauncher2 != null) {
                    activityResultLauncher2.unregister();
                }
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(2:3|(8:5|6|7|(1:(1:(1:(1:(4:13|14|15|16)(2:18|19))(8:20|21|22|23|24|(1:26)|15|16))(8:27|28|29|30|31|32|33|(2:35|(1:37)(6:38|23|24|(0)|15|16))(5:39|24|(0)|15|16)))(3:43|44|45))(2:54|(2:56|(1:58)(1:59))(2:60|61))|46|47|48|(1:50)(6:51|30|31|32|33|(0)(0))))|66|6|7|(0)(0)|46|47|48|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00ec, code lost:
    
        r6 = r3;
        r3 = r7;
        r7 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x01af, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x01b0, code lost:
    
        java.lang.System.out.println((java.lang.Object) ("FCM: Error retrieving FCM token: " + r0.getMessage()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0195, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0196, code lost:
    
        java.lang.System.out.println((java.lang.Object) ("FCM: Unexpected error: " + r0.getMessage()));
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0194 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00fb A[Catch: Exception -> 0x0195, IOException -> 0x01af, TryCatch #4 {IOException -> 0x01af, Exception -> 0x0195, blocks: (B:14:0x0045, B:21:0x0064, B:24:0x0165, B:29:0x0079, B:30:0x00e8, B:33:0x00f5, B:35:0x00fb, B:44:0x0088, B:46:0x00c0, B:48:0x00c2, B:56:0x009a), top: B:7:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object subscripeTopicFirebase(DataStoreManager dataStoreManager, Object obj, String str, Continuation<? super Unit> continuation) {
        SharedConfiguration_androidKt$subscripeTopicFirebase$1 sharedConfiguration_androidKt$subscripeTopicFirebase$1;
        Object coroutine_suspended;
        int i;
        Object obj2;
        DataStoreManager dataStoreManager2;
        Object obj3;
        String str2;
        String str3;
        String str4;
        Object obj4;
        Object first;
        String str5;
        String str6;
        String str7;
        Object obj5;
        DataStoreManager dataStoreManager3;
        Object obj6;
        Object obj7;
        DataStoreManager dataStoreManager4;
        String str8;
        String str9;
        SharedConfiguration_androidKt$subscripeTopicFirebase$2 sharedConfiguration_androidKt$subscripeTopicFirebase$2;
        if (continuation instanceof SharedConfiguration_androidKt$subscripeTopicFirebase$1) {
            sharedConfiguration_androidKt$subscripeTopicFirebase$1 = (SharedConfiguration_androidKt$subscripeTopicFirebase$1) continuation;
            if ((sharedConfiguration_androidKt$subscripeTopicFirebase$1.label & Integer.MIN_VALUE) != 0) {
                sharedConfiguration_androidKt$subscripeTopicFirebase$1.label -= Integer.MIN_VALUE;
                Object obj8 = sharedConfiguration_androidKt$subscripeTopicFirebase$1.result;
                coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = sharedConfiguration_androidKt$subscripeTopicFirebase$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj8);
                    obj2 = obj;
                    if (!(obj2 instanceof Context)) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                    Task<String> token = FirebaseMessaging.getInstance().getToken();
                    Intrinsics.checkNotNullExpressionValue(token, "getToken(...)");
                    dataStoreManager2 = dataStoreManager;
                    sharedConfiguration_androidKt$subscripeTopicFirebase$1.L$0 = dataStoreManager2;
                    sharedConfiguration_androidKt$subscripeTopicFirebase$1.L$1 = SpillingKt.nullOutSpilledVariable(obj);
                    sharedConfiguration_androidKt$subscripeTopicFirebase$1.L$2 = str;
                    sharedConfiguration_androidKt$subscripeTopicFirebase$1.label = 1;
                    Object await = TasksKt.await(token, sharedConfiguration_androidKt$subscripeTopicFirebase$1);
                    if (await == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj3 = await;
                    str2 = str;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                Object obj9 = sharedConfiguration_androidKt$subscripeTopicFirebase$1.L$1;
                                ResultKt.throwOnFailure(obj8);
                                return Unit.INSTANCE;
                            }
                            String str10 = (String) sharedConfiguration_androidKt$subscripeTopicFirebase$1.L$4;
                            str9 = (String) sharedConfiguration_androidKt$subscripeTopicFirebase$1.L$3;
                            str8 = (String) sharedConfiguration_androidKt$subscripeTopicFirebase$1.L$2;
                            obj7 = sharedConfiguration_androidKt$subscripeTopicFirebase$1.L$1;
                            dataStoreManager4 = (DataStoreManager) sharedConfiguration_androidKt$subscripeTopicFirebase$1.L$0;
                            ResultKt.throwOnFailure(obj8);
                            str6 = str10;
                            obj6 = coroutine_suspended;
                            str5 = str9;
                            str7 = str8;
                            obj5 = obj7;
                            dataStoreManager3 = dataStoreManager4;
                            sharedConfiguration_androidKt$subscripeTopicFirebase$2 = new SharedConfiguration_androidKt$subscripeTopicFirebase$2(dataStoreManager3, str6, str7, null);
                            sharedConfiguration_androidKt$subscripeTopicFirebase$1.L$0 = SpillingKt.nullOutSpilledVariable(dataStoreManager3);
                            sharedConfiguration_androidKt$subscripeTopicFirebase$1.L$1 = SpillingKt.nullOutSpilledVariable(obj5);
                            sharedConfiguration_androidKt$subscripeTopicFirebase$1.L$2 = SpillingKt.nullOutSpilledVariable(str7);
                            sharedConfiguration_androidKt$subscripeTopicFirebase$1.L$3 = SpillingKt.nullOutSpilledVariable(str5);
                            sharedConfiguration_androidKt$subscripeTopicFirebase$1.L$4 = SpillingKt.nullOutSpilledVariable(str6);
                            sharedConfiguration_androidKt$subscripeTopicFirebase$1.label = 4;
                            if (CoroutineScopeKt.coroutineScope(sharedConfiguration_androidKt$subscripeTopicFirebase$2, sharedConfiguration_androidKt$subscripeTopicFirebase$1) == obj6) {
                                return obj6;
                            }
                            return Unit.INSTANCE;
                        }
                        str4 = (String) sharedConfiguration_androidKt$subscripeTopicFirebase$1.L$3;
                        str3 = (String) sharedConfiguration_androidKt$subscripeTopicFirebase$1.L$2;
                        obj4 = sharedConfiguration_androidKt$subscripeTopicFirebase$1.L$1;
                        dataStoreManager2 = (DataStoreManager) sharedConfiguration_androidKt$subscripeTopicFirebase$1.L$0;
                        try {
                            ResultKt.throwOnFailure(obj8);
                            str6 = (String) obj8;
                            str5 = str4;
                        } catch (FileNotFoundException unused) {
                            str5 = str4;
                            str6 = "";
                            str7 = str3;
                            obj5 = obj4;
                            dataStoreManager3 = dataStoreManager2;
                            if (Intrinsics.areEqual(str5, str6)) {
                            }
                        }
                        str7 = str3;
                        obj5 = obj4;
                        dataStoreManager3 = dataStoreManager2;
                        if (Intrinsics.areEqual(str5, str6)) {
                            sharedConfiguration_androidKt$subscripeTopicFirebase$1.L$0 = dataStoreManager3;
                            sharedConfiguration_androidKt$subscripeTopicFirebase$1.L$1 = SpillingKt.nullOutSpilledVariable(obj5);
                            sharedConfiguration_androidKt$subscripeTopicFirebase$1.L$2 = str7;
                            sharedConfiguration_androidKt$subscripeTopicFirebase$1.L$3 = SpillingKt.nullOutSpilledVariable(str5);
                            sharedConfiguration_androidKt$subscripeTopicFirebase$1.L$4 = str6;
                            sharedConfiguration_androidKt$subscripeTopicFirebase$1.label = 3;
                            String str11 = str5;
                            obj6 = coroutine_suspended;
                            if (DataStoreManager.setDataStore$default(dataStoreManager3, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, str11, null, null, sharedConfiguration_androidKt$subscripeTopicFirebase$1, 14680063, null) == obj6) {
                                return obj6;
                            }
                            obj7 = obj5;
                            dataStoreManager4 = dataStoreManager3;
                            str8 = str7;
                            str9 = str11;
                            str5 = str9;
                            str7 = str8;
                            obj5 = obj7;
                            dataStoreManager3 = dataStoreManager4;
                            sharedConfiguration_androidKt$subscripeTopicFirebase$2 = new SharedConfiguration_androidKt$subscripeTopicFirebase$2(dataStoreManager3, str6, str7, null);
                            sharedConfiguration_androidKt$subscripeTopicFirebase$1.L$0 = SpillingKt.nullOutSpilledVariable(dataStoreManager3);
                            sharedConfiguration_androidKt$subscripeTopicFirebase$1.L$1 = SpillingKt.nullOutSpilledVariable(obj5);
                            sharedConfiguration_androidKt$subscripeTopicFirebase$1.L$2 = SpillingKt.nullOutSpilledVariable(str7);
                            sharedConfiguration_androidKt$subscripeTopicFirebase$1.L$3 = SpillingKt.nullOutSpilledVariable(str5);
                            sharedConfiguration_androidKt$subscripeTopicFirebase$1.L$4 = SpillingKt.nullOutSpilledVariable(str6);
                            sharedConfiguration_androidKt$subscripeTopicFirebase$1.label = 4;
                            if (CoroutineScopeKt.coroutineScope(sharedConfiguration_androidKt$subscripeTopicFirebase$2, sharedConfiguration_androidKt$subscripeTopicFirebase$1) == obj6) {
                            }
                            return Unit.INSTANCE;
                        }
                        obj6 = coroutine_suspended;
                        sharedConfiguration_androidKt$subscripeTopicFirebase$2 = new SharedConfiguration_androidKt$subscripeTopicFirebase$2(dataStoreManager3, str6, str7, null);
                        sharedConfiguration_androidKt$subscripeTopicFirebase$1.L$0 = SpillingKt.nullOutSpilledVariable(dataStoreManager3);
                        sharedConfiguration_androidKt$subscripeTopicFirebase$1.L$1 = SpillingKt.nullOutSpilledVariable(obj5);
                        sharedConfiguration_androidKt$subscripeTopicFirebase$1.L$2 = SpillingKt.nullOutSpilledVariable(str7);
                        sharedConfiguration_androidKt$subscripeTopicFirebase$1.L$3 = SpillingKt.nullOutSpilledVariable(str5);
                        sharedConfiguration_androidKt$subscripeTopicFirebase$1.L$4 = SpillingKt.nullOutSpilledVariable(str6);
                        sharedConfiguration_androidKt$subscripeTopicFirebase$1.label = 4;
                        if (CoroutineScopeKt.coroutineScope(sharedConfiguration_androidKt$subscripeTopicFirebase$2, sharedConfiguration_androidKt$subscripeTopicFirebase$1) == obj6) {
                        }
                        return Unit.INSTANCE;
                    }
                    str2 = (String) sharedConfiguration_androidKt$subscripeTopicFirebase$1.L$2;
                    Object obj10 = sharedConfiguration_androidKt$subscripeTopicFirebase$1.L$1;
                    dataStoreManager2 = (DataStoreManager) sharedConfiguration_androidKt$subscripeTopicFirebase$1.L$0;
                    ResultKt.throwOnFailure(obj8);
                    obj3 = obj8;
                    obj2 = obj10;
                }
                String str12 = (String) obj3;
                Flow dataUser = dataStoreManager2.getDataUser(DataStoreManager.INSTANCE.getTOKEN_FIREBASE(), "");
                sharedConfiguration_androidKt$subscripeTopicFirebase$1.L$0 = dataStoreManager2;
                sharedConfiguration_androidKt$subscripeTopicFirebase$1.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
                sharedConfiguration_androidKt$subscripeTopicFirebase$1.L$2 = str2;
                sharedConfiguration_androidKt$subscripeTopicFirebase$1.L$3 = str12;
                sharedConfiguration_androidKt$subscripeTopicFirebase$1.label = 2;
                first = FlowKt.first(dataUser, sharedConfiguration_androidKt$subscripeTopicFirebase$1);
                if (first != coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj4 = obj2;
                obj8 = first;
                str3 = str2;
                str4 = str12;
                str6 = (String) obj8;
                str5 = str4;
                str7 = str3;
                obj5 = obj4;
                dataStoreManager3 = dataStoreManager2;
                if (Intrinsics.areEqual(str5, str6)) {
                }
            }
        }
        sharedConfiguration_androidKt$subscripeTopicFirebase$1 = new SharedConfiguration_androidKt$subscripeTopicFirebase$1(continuation);
        Object obj82 = sharedConfiguration_androidKt$subscripeTopicFirebase$1.result;
        coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = sharedConfiguration_androidKt$subscripeTopicFirebase$1.label;
        if (i != 0) {
        }
        String str122 = (String) obj3;
        Flow dataUser2 = dataStoreManager2.getDataUser(DataStoreManager.INSTANCE.getTOKEN_FIREBASE(), "");
        sharedConfiguration_androidKt$subscripeTopicFirebase$1.L$0 = dataStoreManager2;
        sharedConfiguration_androidKt$subscripeTopicFirebase$1.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
        sharedConfiguration_androidKt$subscripeTopicFirebase$1.L$2 = str2;
        sharedConfiguration_androidKt$subscripeTopicFirebase$1.L$3 = str122;
        sharedConfiguration_androidKt$subscripeTopicFirebase$1.label = 2;
        first = FlowKt.first(dataUser2, sharedConfiguration_androidKt$subscripeTopicFirebase$1);
        if (first != coroutine_suspended) {
        }
    }

    public static final Object requestCameraPermission(Object obj, Continuation<? super Boolean> continuation) {
        ActivityResultRegistry activityResultRegistry;
        if (!(obj instanceof Context)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        ActivityResultLauncher activityResultLauncher = null;
        Activity activity = obj instanceof Activity ? (Activity) obj : null;
        if (activity == null) {
            return Boxing.boxBoolean(false);
        }
        if (Build.VERSION.SDK_INT < 33 || ContextCompat.checkSelfPermission((Context) obj, "android.permission.CAMERA") == 0) {
            return Boxing.boxBoolean(true);
        }
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        ComponentActivity componentActivity = activity instanceof ComponentActivity ? (ComponentActivity) activity : null;
        if (componentActivity != null && (activityResultRegistry = componentActivity.getActivityResultRegistry()) != null) {
            activityResultLauncher = activityResultRegistry.register("requestCameraPermission", new ActivityResultContracts.RequestPermission(), new ActivityResultCallback() { // from class: com.grupopakar.zapateriaspakarapp.SharedConfiguration_androidKt$requestCameraPermission$2$laucher$1
                @Override // androidx.activity.result.ActivityResultCallback
                public /* bridge */ /* synthetic */ void onActivityResult(Object obj2) {
                    onActivityResult(((Boolean) obj2).booleanValue());
                }

                public final void onActivityResult(boolean z) {
                    CancellableContinuation<Boolean> cancellableContinuation = cancellableContinuationImpl2;
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuation.resumeWith(Result.m8769constructorimpl(Boolean.valueOf(z)));
                }
            });
        }
        if (activityResultLauncher != null) {
            activityResultLauncher.launch("android.permission.CAMERA");
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public static final Object getCoordinateCP(String str, Object obj, Continuation<? super Pair<Double, Double>> continuation) {
        if (!(obj instanceof Context)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (Build.VERSION.SDK_INT < 33) {
            return BuildersKt.withContext(Dispatchers.getIO(), new SharedConfiguration_androidKt$getCoordinateCP$3(obj, str, null), continuation);
        }
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        new Geocoder((Context) obj, Locale.getDefault()).getFromLocationName(str, 1, new Geocoder.GeocodeListener() { // from class: com.grupopakar.zapateriaspakarapp.SharedConfiguration_androidKt$getCoordinateCP$2$1
            @Override // android.location.Geocoder.GeocodeListener
            public void onGeocode(List<Address> addresses) {
                Intrinsics.checkNotNullParameter(addresses, "addresses");
                if (!addresses.isEmpty()) {
                    Address address = addresses.get(0);
                    CancellableContinuation<Pair<Double, Double>> cancellableContinuation = cancellableContinuationImpl2;
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuation.resumeWith(Result.m8769constructorimpl(new Pair(Double.valueOf(address.getLatitude()), Double.valueOf(address.getLongitude()))));
                    return;
                }
                CancellableContinuation<Pair<Double, Double>> cancellableContinuation2 = cancellableContinuationImpl2;
                Result.Companion companion2 = Result.INSTANCE;
                cancellableContinuation2.resumeWith(Result.m8769constructorimpl(null));
            }

            @Override // android.location.Geocoder.GeocodeListener
            public void onError(String errorMessage) {
                CancellableContinuation<Pair<Double, Double>> cancellableContinuation = cancellableContinuationImpl2;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m8769constructorimpl(null));
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public static final Flow<Boolean> ConnectivityMonitor(Object obj) {
        return FlowKt.distinctUntilChanged(FlowKt.callbackFlow(new SharedConfiguration_androidKt$ConnectivityMonitor$1(obj, null)));
    }

    public static /* synthetic */ byte[] generateBarcode$default(String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 600;
        }
        if ((i3 & 4) != 0) {
            i2 = 300;
        }
        return generateBarcode(str, i, i2);
    }

    public static final byte[] generateBarcode(String content, int i, int i2) {
        Intrinsics.checkNotNullParameter(content, "content");
        BitMatrix encode = new Code128Writer().encode(content, BarcodeFormat.CODE_128, i, i2);
        Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
        for (int i3 = 0; i3 < i; i3++) {
            for (int i4 = 0; i4 < i2; i4++) {
                createBitmap.setPixel(i3, i4, encode.get(i3, i4) ? -16777216 : -1);
            }
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        createBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }
}
