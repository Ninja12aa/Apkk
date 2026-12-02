package com.easytrip.user.ui;

import com.google.android.gms.common.moduleinstall.ModuleAvailabilityResponse;
import com.google.android.gms.common.moduleinstall.ModuleInstallClient;
import com.google.android.gms.common.moduleinstall.ModuleInstallRequest;
import com.google.android.gms.common.moduleinstall.ModuleInstallResponse;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.vision.codescanner.GmsBarcodeScanner;
import com.google.mlkit.vision.codescanner.GmsBarcodeScanning;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: EasyTripApp.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/google/android/gms/common/moduleinstall/ModuleAvailabilityResponse;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
final class EasyTripApp$onCreate$2 extends Lambda implements Function1<ModuleAvailabilityResponse, Unit> {
    final /* synthetic */ Ref.ObjectRef<ModuleInstallClient> $moduleInstallClient;
    final /* synthetic */ EasyTripApp this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EasyTripApp$onCreate$2(EasyTripApp easyTripApp, Ref.ObjectRef<ModuleInstallClient> objectRef) {
        super(1);
        this.this$0 = easyTripApp;
        this.$moduleInstallClient = objectRef;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ModuleAvailabilityResponse moduleAvailabilityResponse) {
        invoke2(moduleAvailabilityResponse);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(ModuleAvailabilityResponse moduleAvailabilityResponse) {
        if (moduleAvailabilityResponse.areModulesAvailable()) {
            return;
        }
        GmsBarcodeScanner client = GmsBarcodeScanning.getClient(this.this$0);
        Intrinsics.checkNotNullExpressionValue(client, "let(...)");
        ModuleInstallRequest build = ModuleInstallRequest.newBuilder().addApi(client).build();
        Intrinsics.checkNotNullExpressionValue(build, "let(...)");
        Task<ModuleInstallResponse> installModules = this.$moduleInstallClient.element.installModules(build);
        final EasyTripApp$onCreate$2$1$1 easyTripApp$onCreate$2$1$1 = new Function1<ModuleInstallResponse, Unit>() { // from class: com.easytrip.user.ui.EasyTripApp$onCreate$2$1$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ModuleInstallResponse moduleInstallResponse) {
                invoke2(moduleInstallResponse);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ModuleInstallResponse moduleInstallResponse) {
                moduleInstallResponse.areModulesAlreadyInstalled();
            }
        };
        installModules.addOnSuccessListener(new OnSuccessListener() { // from class: com.easytrip.user.ui.EasyTripApp$onCreate$2$$ExternalSyntheticLambda0
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                EasyTripApp$onCreate$2.invoke$lambda$4$lambda$2(Function1.this, obj);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: com.easytrip.user.ui.EasyTripApp$onCreate$2$$ExternalSyntheticLambda1
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                Intrinsics.checkNotNullParameter(exc, "it");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$4$lambda$2(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }
}
