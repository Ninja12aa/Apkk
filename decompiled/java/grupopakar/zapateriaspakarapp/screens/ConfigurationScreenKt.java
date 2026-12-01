package com.grupopakar.zapateriaspakarapp.screens;

import android.content.Context;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.InfoKt;
import androidx.compose.material.icons.filled.PhoneKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import coil3.ImageLoader;
import coil3.disk.DiskCache;
import coil3.memory.MemoryCache;
import com.google.android.gms.common.internal.ImagesContract;
import com.grupopakar.zapateriaspakarapp.SharedConfiguration_androidKt;
import com.grupopakar.zapateriaspakarapp.enums.SnackbarType;
import com.grupopakar.zapateriaspakarapp.ui.ColorsApp;
import com.grupopakar.zapateriaspakarapp.ui.components.ItemsKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ScreenContainerKt;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import com.grupopakar.zapateriaspakarapp.viewmodel.NavigationViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.compose.resources.DrawableResource;
import zapateriaspakarapp.composeapp.generated.resources.Drawable0_commonMainKt;
import zapateriaspakarapp.composeapp.generated.resources.Res;

/* compiled from: ConfigurationScreen.kt */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aL\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00010\tH\u0007¢\u0006\u0002\u0010\u000e¨\u0006\u000f"}, d2 = {"ConfigurationScreen", "", "navigationViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;", "conexion", "", "modifier", "Landroidx/compose/ui/Modifier;", "navigateWeView", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", ImagesContract.URL, "(Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;ZLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "composeApp_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ConfigurationScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConfigurationScreen$lambda$13(NavigationViewModel navigationViewModel, boolean z, Modifier modifier, Function1 function1, int i, int i2, Composer composer, int i3) {
        ConfigurationScreen(navigationViewModel, z, modifier, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void ConfigurationScreen(final NavigationViewModel navigationViewModel, boolean z, Modifier modifier, final Function1<? super String, Unit> navigateWeView, Composer composer, final int i, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(navigateWeView, "navigateWeView");
        Composer startRestartGroup = composer.startRestartGroup(-1280142436);
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(navigationViewModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(z) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= startRestartGroup.changed(modifier) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changedInstance(navigateWeView) ? 2048 : 1024;
        }
        if (!startRestartGroup.shouldExecute((i3 & 1171) != 1170, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                z = true;
            }
            if (i5 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1280142436, i3, -1, "com.grupopakar.zapateriaspakarapp.screens.ConfigurationScreen (ConfigurationScreen.kt:29)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final Context context = (Context) consume;
            final ImageLoader build = new ImageLoader.Builder(context).build();
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.ConfigurationScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ScreenContainerKt.ScreenContainer(modifier, z, false, (Function0) rememberedValue, ComposableLambdaKt.rememberComposableLambda(1677183570, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.ConfigurationScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit ConfigurationScreen$lambda$12;
                    ConfigurationScreen$lambda$12 = ConfigurationScreenKt.ConfigurationScreen$lambda$12(context, navigateWeView, navigationViewModel, build, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return ConfigurationScreen$lambda$12;
                }
            }, startRestartGroup, 54), startRestartGroup, ((i3 >> 6) & 14) | 27648 | (i3 & 112), 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        final boolean z2 = z;
        final Modifier modifier2 = modifier;
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.ConfigurationScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ConfigurationScreen$lambda$13;
                    ConfigurationScreen$lambda$13 = ConfigurationScreenKt.ConfigurationScreen$lambda$13(NavigationViewModel.this, z2, modifier2, navigateWeView, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return ConfigurationScreen$lambda$13;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConfigurationScreen$lambda$12(final Context context, final Function1 function1, final NavigationViewModel navigationViewModel, final ImageLoader imageLoader, ColumnScope ScreenContainer, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ScreenContainer, "$this$ScreenContainer");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1677183570, i, -1, "com.grupopakar.zapateriaspakarapp.screens.ConfigurationScreen.<anonymous> (ConfigurationScreen.kt:38)");
            }
            long m8380getGray30d7_KjU = ColorsApp.INSTANCE.m8380getGray30d7_KjU();
            long m8385getWhite0d7_KjU = ColorsApp.INSTANCE.m8385getWhite0d7_KjU();
            ImageVector info = InfoKt.getInfo(Icons.INSTANCE.getDefault());
            boolean changedInstance = composer.changedInstance(context);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.ConfigurationScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit ConfigurationScreen$lambda$12$lambda$3$lambda$2;
                        ConfigurationScreen$lambda$12$lambda$3$lambda$2 = ConfigurationScreenKt.ConfigurationScreen$lambda$12$lambda$3$lambda$2(context);
                        return ConfigurationScreen$lambda$12$lambda$3$lambda$2;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ItemsKt.m8462OptionItem1Kfb2uI(m8380getGray30d7_KjU, m8385getWhite0d7_KjU, info, Strings.titulo_permisos, Strings.lb_permisos_desc, (Function0<Unit>) rememberedValue, composer, 27702, 0);
            ItemsKt.m8463OptionItem1Kfb2uI(ColorsApp.INSTANCE.m8380getGray30d7_KjU(), ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), Drawable0_commonMainKt.getLogo_pakar_noti(Res.drawable.INSTANCE), Strings.titulo_nombre_version, "1.2.20", (Function0<Unit>) null, composer, 27702, 32);
            long m8380getGray30d7_KjU2 = ColorsApp.INSTANCE.m8380getGray30d7_KjU();
            long m8385getWhite0d7_KjU2 = ColorsApp.INSTANCE.m8385getWhite0d7_KjU();
            ImageVector phone = PhoneKt.getPhone(Icons.INSTANCE.getDefault());
            boolean changedInstance2 = composer.changedInstance(context);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.ConfigurationScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit ConfigurationScreen$lambda$12$lambda$5$lambda$4;
                        ConfigurationScreen$lambda$12$lambda$5$lambda$4 = ConfigurationScreenKt.ConfigurationScreen$lambda$12$lambda$5$lambda$4(context);
                        return ConfigurationScreen$lambda$12$lambda$5$lambda$4;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ItemsKt.m8462OptionItem1Kfb2uI(m8380getGray30d7_KjU2, m8385getWhite0d7_KjU2, phone, Strings.titulo_contacto, Strings.lb_contacto_desc, (Function0<Unit>) rememberedValue2, composer, 27702, 0);
            long m8380getGray30d7_KjU3 = ColorsApp.INSTANCE.m8380getGray30d7_KjU();
            long m8385getWhite0d7_KjU3 = ColorsApp.INSTANCE.m8385getWhite0d7_KjU();
            DrawableResource icon_privacy_tip = Drawable0_commonMainKt.getIcon_privacy_tip(Res.drawable.INSTANCE);
            boolean changed = composer.changed(function1);
            Object rememberedValue3 = composer.rememberedValue();
            if (changed || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.ConfigurationScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit ConfigurationScreen$lambda$12$lambda$7$lambda$6;
                        ConfigurationScreen$lambda$12$lambda$7$lambda$6 = ConfigurationScreenKt.ConfigurationScreen$lambda$12$lambda$7$lambda$6(Function1.this);
                        return ConfigurationScreen$lambda$12$lambda$7$lambda$6;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ItemsKt.m8463OptionItem1Kfb2uI(m8380getGray30d7_KjU3, m8385getWhite0d7_KjU3, icon_privacy_tip, Strings.titulo_aviso_privacidad, Strings.lb_aviso_privacidad_desc, (Function0<Unit>) rememberedValue3, composer, 27702, 0);
            long m8380getGray30d7_KjU4 = ColorsApp.INSTANCE.m8380getGray30d7_KjU();
            long m8385getWhite0d7_KjU4 = ColorsApp.INSTANCE.m8385getWhite0d7_KjU();
            DrawableResource icon_cleaning = Drawable0_commonMainKt.getIcon_cleaning(Res.drawable.INSTANCE);
            boolean changedInstance3 = composer.changedInstance(context) | composer.changedInstance(navigationViewModel);
            Object rememberedValue4 = composer.rememberedValue();
            if (changedInstance3 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.ConfigurationScreenKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit ConfigurationScreen$lambda$12$lambda$9$lambda$8;
                        ConfigurationScreen$lambda$12$lambda$9$lambda$8 = ConfigurationScreenKt.ConfigurationScreen$lambda$12$lambda$9$lambda$8(context, navigationViewModel);
                        return ConfigurationScreen$lambda$12$lambda$9$lambda$8;
                    }
                };
                composer.updateRememberedValue(rememberedValue4);
            }
            ItemsKt.m8463OptionItem1Kfb2uI(m8380getGray30d7_KjU4, m8385getWhite0d7_KjU4, icon_cleaning, Strings.titulo_liberar_memoria, Strings.lb_limpia_memoria_desc, (Function0<Unit>) rememberedValue4, composer, 27702, 0);
            long m8380getGray30d7_KjU5 = ColorsApp.INSTANCE.m8380getGray30d7_KjU();
            long m8385getWhite0d7_KjU5 = ColorsApp.INSTANCE.m8385getWhite0d7_KjU();
            DrawableResource icon_cleaning2 = Drawable0_commonMainKt.getIcon_cleaning(Res.drawable.INSTANCE);
            boolean changedInstance4 = composer.changedInstance(imageLoader) | composer.changedInstance(navigationViewModel);
            Object rememberedValue5 = composer.rememberedValue();
            if (changedInstance4 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.ConfigurationScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit ConfigurationScreen$lambda$12$lambda$11$lambda$10;
                        ConfigurationScreen$lambda$12$lambda$11$lambda$10 = ConfigurationScreenKt.ConfigurationScreen$lambda$12$lambda$11$lambda$10(ImageLoader.this, navigationViewModel);
                        return ConfigurationScreen$lambda$12$lambda$11$lambda$10;
                    }
                };
                composer.updateRememberedValue(rememberedValue5);
            }
            ItemsKt.m8463OptionItem1Kfb2uI(m8380getGray30d7_KjU5, m8385getWhite0d7_KjU5, icon_cleaning2, Strings.titulo_limpia_cache, Strings.lb_borra_cache_imagenes, (Function0<Unit>) rememberedValue5, composer, 27702, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConfigurationScreen$lambda$12$lambda$3$lambda$2(Context context) {
        SharedConfiguration_androidKt.showPermissionApp(context);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConfigurationScreen$lambda$12$lambda$5$lambda$4(Context context) {
        SharedConfiguration_androidKt.openDialer(Strings.number_call_center, context);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConfigurationScreen$lambda$12$lambda$7$lambda$6(Function1 function1) {
        function1.invoke(Strings.accion_url_policy_general);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConfigurationScreen$lambda$12$lambda$9$lambda$8(Context context, NavigationViewModel navigationViewModel) {
        SharedConfiguration_androidKt.clearCache(context);
        navigationViewModel.showMessage(Strings.mensaje_memoria_liberada, SnackbarType.SUCCESS);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConfigurationScreen$lambda$12$lambda$11$lambda$10(ImageLoader imageLoader, NavigationViewModel navigationViewModel) {
        MemoryCache memoryCache = imageLoader.getMemoryCache();
        if (memoryCache != null) {
            memoryCache.clear();
        }
        DiskCache diskCache = imageLoader.getDiskCache();
        if (diskCache != null) {
            diskCache.clear();
        }
        navigationViewModel.showMessage(Strings.mensaje_cache_liberado, SnackbarType.SUCCESS);
        return Unit.INSTANCE;
    }
}
