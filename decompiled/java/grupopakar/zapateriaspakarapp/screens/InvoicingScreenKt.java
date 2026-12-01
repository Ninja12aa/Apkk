package com.grupopakar.zapateriaspakarapp.screens;

import android.content.Context;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.CheckboxKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.InitializerViewModelFactoryBuilder;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import androidx.lifecycle.viewmodel.compose.ViewModelKt;
import com.grupopakar.zapateriaspakarapp.SharedConfiguration_androidKt;
import com.grupopakar.zapateriaspakarapp.dto.InvoiceDTO;
import com.grupopakar.zapateriaspakarapp.ui.ColorsApp;
import com.grupopakar.zapateriaspakarapp.ui.UtilComposeKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ScreenContainerKt;
import com.grupopakar.zapateriaspakarapp.utils.PhoneFormat;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import com.grupopakar.zapateriaspakarapp.viewmodel.NavigationViewModel;
import com.grupopakar.zapateriaspakarapp.viewmodel.UserViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;

/* compiled from: InvoicingScreen.kt */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\u001a/\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007¢\u0006\u0002\u0010\n¨\u0006\u000b²\u0006\n\u0010\f\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u0010\u000e\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u0010\u000f\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u0010\u0010\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u0010\u0011\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u0010\u0012\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u0010\u0013\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u0010\u0014\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u0010\u0015\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u0010\u0016\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u0010\u0017\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u0010\u0018\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u0010\u0019\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u0010\u001a\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u0010\u001b\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\n\u0010\u001c\u001a\u00020\rX\u008a\u008e\u0002"}, d2 = {"InvoicingScreen", "", "navigationViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;", "userViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/UserViewModel;", "conexion", "", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;Lcom/grupopakar/zapateriaspakarapp/viewmodel/UserViewModel;ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "composeApp_release", "selectedCFDI", "", "selectedRF", "razonSocial", "rfc", "email", "contact", "nPurchase", "cedulaBase64", "calle", "numero", "cp", "colonia", "ciudad", "estado", "privacy", "fileName"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class InvoicingScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoicingScreen$lambda$90(NavigationViewModel navigationViewModel, UserViewModel userViewModel, boolean z, Modifier modifier, int i, int i2, Composer composer, int i3) {
        InvoicingScreen(navigationViewModel, userViewModel, z, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UserViewModel InvoicingScreen$lambda$1$lambda$0(CreationExtras viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        return new UserViewModel();
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void InvoicingScreen(final NavigationViewModel navigationViewModel, UserViewModel userViewModel, final boolean z, final Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        UserViewModel userViewModel2;
        Composer composer2;
        final UserViewModel userViewModel3;
        CreationExtras.Empty empty;
        boolean z2;
        int i4;
        UserViewModel userViewModel4;
        Object rememberedValue;
        Object rememberedValue2;
        Object rememberedValue3;
        int i5;
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Composer startRestartGroup = composer.startRestartGroup(-988351946);
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(navigationViewModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                userViewModel2 = userViewModel;
                if (startRestartGroup.changedInstance(userViewModel2)) {
                    i5 = 32;
                    i3 |= i5;
                }
            } else {
                userViewModel2 = userViewModel;
            }
            i5 = 16;
            i3 |= i5;
        } else {
            userViewModel2 = userViewModel;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changed(modifier) ? 2048 : 1024;
        }
        if (startRestartGroup.shouldExecute((i3 & 1171) != 1170, i3 & 1)) {
            startRestartGroup.startDefaults();
            if ((i & 1) != 0 && !startRestartGroup.getDefaultsInvalid()) {
                startRestartGroup.skipToGroupEnd();
                if ((i2 & 2) != 0) {
                    i4 = i3 & (-113);
                    userViewModel4 = userViewModel2;
                    z2 = true;
                    startRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    final List<String> listCFDI = Strings.INSTANCE.getListCFDI();
                    final List<String> listRF = Strings.INSTANCE.getListRF();
                    rememberedValue = startRestartGroup.rememberedValue();
                    if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    }
                    final MutableState mutableState = (MutableState) rememberedValue;
                    rememberedValue2 = startRestartGroup.rememberedValue();
                    if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    }
                    final MutableState mutableState2 = (MutableState) rememberedValue2;
                    ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object consume = startRestartGroup.consume(localContext);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    final Context context = (Context) consume;
                    rememberedValue3 = startRestartGroup.rememberedValue();
                    if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    }
                    final UserViewModel userViewModel5 = userViewModel4;
                    composer2 = startRestartGroup;
                    ScreenContainerKt.ScreenContainer(modifier, z, false, (Function0) rememberedValue3, ComposableLambdaKt.rememberComposableLambda(-641731604, z2, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.InvoicingScreenKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            Unit InvoicingScreen$lambda$89;
                            InvoicingScreen$lambda$89 = InvoicingScreenKt.InvoicingScreen$lambda$89(listCFDI, listRF, userViewModel5, navigationViewModel, mutableState, mutableState2, context, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            return InvoicingScreen$lambda$89;
                        }
                    }, composer2, 54), composer2, ((i4 >> 9) & 14) | 27648 | ((i4 >> 3) & 112), 4);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    userViewModel3 = userViewModel4;
                }
            } else if ((i2 & 2) != 0) {
                Object rememberedValue4 = startRestartGroup.rememberedValue();
                if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue4 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.InvoicingScreenKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            UserViewModel InvoicingScreen$lambda$1$lambda$0;
                            InvoicingScreen$lambda$1$lambda$0 = InvoicingScreenKt.InvoicingScreen$lambda$1$lambda$0((CreationExtras) obj);
                            return InvoicingScreen$lambda$1$lambda$0;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue4);
                }
                Function1 function1 = (Function1) rememberedValue4;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 419377738, "CC(viewModel)P(2,1)127@5933L7,133@6121L328:ViewModel.kt#3tja67");
                ViewModelStoreOwner current = LocalViewModelStoreOwner.INSTANCE.getCurrent(startRestartGroup, 6);
                if (current == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                }
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(UserViewModel.class);
                InitializerViewModelFactoryBuilder initializerViewModelFactoryBuilder = new InitializerViewModelFactoryBuilder();
                initializerViewModelFactoryBuilder.addInitializer(Reflection.getOrCreateKotlinClass(UserViewModel.class), function1);
                ViewModelProvider.Factory build = initializerViewModelFactoryBuilder.build();
                if (current instanceof HasDefaultViewModelProviderFactory) {
                    empty = ((HasDefaultViewModelProviderFactory) current).getDefaultViewModelCreationExtras();
                } else {
                    empty = CreationExtras.Empty.INSTANCE;
                }
                z2 = true;
                ViewModel viewModel = ViewModelKt.viewModel((KClass<ViewModel>) orCreateKotlinClass, current, (String) null, build, empty, startRestartGroup, 0, 0);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                userViewModel2 = (UserViewModel) viewModel;
                i3 &= -113;
                i4 = i3;
                userViewModel4 = userViewModel2;
                startRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-988351946, i4, -1, "com.grupopakar.zapateriaspakarapp.screens.InvoicingScreen (InvoicingScreen.kt:50)");
                }
                final List listCFDI2 = Strings.INSTANCE.getListCFDI();
                final List listRF2 = Strings.INSTANCE.getListRF();
                rememberedValue = startRestartGroup.rememberedValue();
                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                final MutableState mutableState3 = (MutableState) rememberedValue;
                rememberedValue2 = startRestartGroup.rememberedValue();
                if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                    startRestartGroup.updateRememberedValue(rememberedValue2);
                }
                final MutableState mutableState22 = (MutableState) rememberedValue2;
                ProvidableCompositionLocal<Context> localContext2 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume2 = startRestartGroup.consume(localContext2);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                final Context context2 = (Context) consume2;
                rememberedValue3 = startRestartGroup.rememberedValue();
                if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.InvoicingScreenKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit unit;
                            unit = Unit.INSTANCE;
                            return unit;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue3);
                }
                final UserViewModel userViewModel52 = userViewModel4;
                composer2 = startRestartGroup;
                ScreenContainerKt.ScreenContainer(modifier, z, false, (Function0) rememberedValue3, ComposableLambdaKt.rememberComposableLambda(-641731604, z2, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.InvoicingScreenKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit InvoicingScreen$lambda$89;
                        InvoicingScreen$lambda$89 = InvoicingScreenKt.InvoicingScreen$lambda$89(listCFDI2, listRF2, userViewModel52, navigationViewModel, mutableState3, mutableState22, context2, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        return InvoicingScreen$lambda$89;
                    }
                }, composer2, 54), composer2, ((i4 >> 9) & 14) | 27648 | ((i4 >> 3) & 112), 4);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                userViewModel3 = userViewModel4;
            }
            z2 = true;
            i4 = i3;
            userViewModel4 = userViewModel2;
            startRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
            }
            final List listCFDI22 = Strings.INSTANCE.getListCFDI();
            final List listRF22 = Strings.INSTANCE.getListRF();
            rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
            }
            final MutableState mutableState32 = (MutableState) rememberedValue;
            rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            }
            final MutableState mutableState222 = (MutableState) rememberedValue2;
            ProvidableCompositionLocal<Context> localContext22 = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume22 = startRestartGroup.consume(localContext22);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final Context context22 = (Context) consume22;
            rememberedValue3 = startRestartGroup.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
            }
            final UserViewModel userViewModel522 = userViewModel4;
            composer2 = startRestartGroup;
            ScreenContainerKt.ScreenContainer(modifier, z, false, (Function0) rememberedValue3, ComposableLambdaKt.rememberComposableLambda(-641731604, z2, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.InvoicingScreenKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit InvoicingScreen$lambda$89;
                    InvoicingScreen$lambda$89 = InvoicingScreenKt.InvoicingScreen$lambda$89(listCFDI22, listRF22, userViewModel522, navigationViewModel, mutableState32, mutableState222, context22, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return InvoicingScreen$lambda$89;
                }
            }, composer2, 54), composer2, ((i4 >> 9) & 14) | 27648 | ((i4 >> 3) & 112), 4);
            if (ComposerKt.isTraceInProgress()) {
            }
            userViewModel3 = userViewModel4;
        } else {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
            userViewModel3 = userViewModel2;
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.InvoicingScreenKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InvoicingScreen$lambda$90;
                    InvoicingScreen$lambda$90 = InvoicingScreenKt.InvoicingScreen$lambda$90(NavigationViewModel.this, userViewModel3, z, modifier, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return InvoicingScreen$lambda$90;
                }
            });
        }
    }

    private static final String InvoicingScreen$lambda$3(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String InvoicingScreen$lambda$6(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String InvoicingScreen$lambda$89$lambda$11(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String InvoicingScreen$lambda$89$lambda$14(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String InvoicingScreen$lambda$89$lambda$17(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String InvoicingScreen$lambda$89$lambda$20(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String InvoicingScreen$lambda$89$lambda$23(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String InvoicingScreen$lambda$89$lambda$26(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String InvoicingScreen$lambda$89$lambda$29(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String InvoicingScreen$lambda$89$lambda$32(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String InvoicingScreen$lambda$89$lambda$35(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String InvoicingScreen$lambda$89$lambda$38(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String InvoicingScreen$lambda$89$lambda$41(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String InvoicingScreen$lambda$89$lambda$44(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean InvoicingScreen$lambda$89$lambda$47(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void InvoicingScreen$lambda$89$lambda$48(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String InvoicingScreen$lambda$89$lambda$50(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoicingScreen$lambda$89$lambda$88(List list, List list2, final UserViewModel userViewModel, final NavigationViewModel navigationViewModel, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, final MutableState mutableState4, final MutableState mutableState5, final MutableState mutableState6, final MutableState mutableState7, final Context context, final MutableState mutableState8, final MutableState mutableState9, final MutableState mutableState10, final MutableState mutableState11, final MutableState mutableState12, final MutableState mutableState13, final MutableState mutableState14, final MutableState mutableState15, final MutableState mutableState16, BoxScope CardContainer, Composer composer, int i) {
        Composer composer2;
        long j;
        Intrinsics.checkNotNullParameter(CardContainer, "$this$CardContainer");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1445163232, i, -1, "com.grupopakar.zapateriaspakarapp.screens.InvoicingScreen.<anonymous>.<anonymous> (InvoicingScreen.kt:80)");
            }
            Modifier m1044padding3ABfNKs = PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(16));
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)87@4442L61,88@4508L133:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1044padding3ABfNKs);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer m3792constructorimpl = Updater.m3792constructorimpl(composer);
            Updater.m3799setimpl(m3792constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3799setimpl(m3792constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m3792constructorimpl.getInserting() || !Intrinsics.areEqual(m3792constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                m3792constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                m3792constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3799setimpl(m3792constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -384672921, "C89@4556L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            TextKt.m2803Text4IGK_g(Strings.titulo_facturacion, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0L, TextUnitKt.getSp(16), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7174boximpl(TextAlign.INSTANCE.m7181getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 199734, 0, 130516);
            TextKt.m2803Text4IGK_g(Strings.lb_facturacion_advertencia, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0L, TextUnitKt.getSp(12), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7174boximpl(TextAlign.INSTANCE.m7181getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 199734, 0, 130516);
            String InvoicingScreen$lambda$89$lambda$11 = InvoicingScreen$lambda$89$lambda$11(mutableState);
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.InvoicingScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$53$lambda$52;
                        InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$53$lambda$52 = InvoicingScreenKt.InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$53$lambda$52(MutableState.this, (String) obj);
                        return InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$53$lambda$52;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComponentsKt.m8437InputTxOutline3o8ze2Q(false, InvoicingScreen$lambda$89$lambda$11, (Function1) rememberedValue, Strings.lb_razon_social, null, 0, false, false, false, null, false, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0, false, 0, null, null, composer, 3456, 48, 129009);
            String InvoicingScreen$lambda$89$lambda$14 = InvoicingScreen$lambda$89$lambda$14(mutableState2);
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.InvoicingScreenKt$$ExternalSyntheticLambda18
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$55$lambda$54;
                        InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$55$lambda$54 = InvoicingScreenKt.InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$55$lambda$54(MutableState.this, (String) obj);
                        return InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$55$lambda$54;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            float f = 8;
            ComponentsKt.m8437InputTxOutline3o8ze2Q(false, InvoicingScreen$lambda$89$lambda$14, (Function1) rememberedValue2, Strings.lb_rfc, null, 0, false, false, false, null, false, PaddingKt.m1048paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, Dp.m7297constructorimpl(f), 7, null), 0, false, 0, null, null, composer, 3456, 48, 129009);
            String InvoicingScreen$lambda$3 = InvoicingScreen$lambda$3(mutableState3);
            Modifier m1048paddingqDBjuR0$default = PaddingKt.m1048paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, Dp.m7297constructorimpl(4), 7, null);
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.InvoicingScreenKt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$57$lambda$56;
                        InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$57$lambda$56 = InvoicingScreenKt.InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$57$lambda$56(MutableState.this, (String) obj);
                        return InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$57$lambda$56;
                    }
                };
                composer2 = composer;
                composer2.updateRememberedValue(rememberedValue3);
            } else {
                composer2 = composer;
            }
            ComponentsKt.Spinner(list, InvoicingScreen$lambda$3, Strings.lb_uso_cfdi, m1048paddingqDBjuR0$default, (Function1) rememberedValue3, composer, 28032, 0);
            String InvoicingScreen$lambda$6 = InvoicingScreen$lambda$6(mutableState4);
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Object rememberedValue4 = composer.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.InvoicingScreenKt$$ExternalSyntheticLambda20
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$59$lambda$58;
                        InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$59$lambda$58 = InvoicingScreenKt.InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$59$lambda$58(MutableState.this, (String) obj);
                        return InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$59$lambda$58;
                    }
                };
                composer2.updateRememberedValue(rememberedValue4);
            }
            ComponentsKt.Spinner(list2, InvoicingScreen$lambda$6, Strings.lb_regimen_fiscal, fillMaxWidth$default, (Function1) rememberedValue4, composer, 28032, 0);
            String InvoicingScreen$lambda$89$lambda$17 = InvoicingScreen$lambda$89$lambda$17(mutableState5);
            Object rememberedValue5 = composer.rememberedValue();
            if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.InvoicingScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$61$lambda$60;
                        InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$61$lambda$60 = InvoicingScreenKt.InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$61$lambda$60(MutableState.this, (String) obj);
                        return InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$61$lambda$60;
                    }
                };
                composer2.updateRememberedValue(rememberedValue5);
            }
            ComponentsKt.m8437InputTxOutline3o8ze2Q(false, InvoicingScreen$lambda$89$lambda$17, (Function1) rememberedValue5, Strings.lb_correo, ComposableSingletons$InvoicingScreenKt.INSTANCE.getLambda$1490961869$composeApp_release(), 0, false, false, false, null, true, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0, false, 0, null, null, composer, 28032, 54, 127969);
            String InvoicingScreen$lambda$89$lambda$20 = InvoicingScreen$lambda$89$lambda$20(mutableState6);
            Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            int m6997getNumberPjHm6EE = KeyboardType.INSTANCE.m6997getNumberPjHm6EE();
            PhoneFormat phoneFormat = new PhoneFormat();
            Object rememberedValue6 = composer.rememberedValue();
            if (rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                rememberedValue6 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.InvoicingScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$63$lambda$62;
                        InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$63$lambda$62 = InvoicingScreenKt.InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$63$lambda$62(MutableState.this, (String) obj);
                        return InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$63$lambda$62;
                    }
                };
                composer.updateRememberedValue(rememberedValue6);
            }
            ComponentsKt.m8437InputTxOutline3o8ze2Q(false, InvoicingScreen$lambda$89$lambda$20, (Function1) rememberedValue6, Strings.lb_numero_contacto, ComposableSingletons$InvoicingScreenKt.INSTANCE.getLambda$372781356$composeApp_release(), m6997getNumberPjHm6EE, false, false, false, null, true, fillMaxWidth$default2, 10, false, 0, null, phoneFormat, composer, 224640, 438, 58305);
            String InvoicingScreen$lambda$89$lambda$23 = InvoicingScreen$lambda$89$lambda$23(mutableState7);
            Object rememberedValue7 = composer.rememberedValue();
            if (rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                rememberedValue7 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.InvoicingScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$65$lambda$64;
                        InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$65$lambda$64 = InvoicingScreenKt.InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$65$lambda$64(MutableState.this, (String) obj);
                        return InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$65$lambda$64;
                    }
                };
                composer.updateRememberedValue(rememberedValue7);
            }
            ComponentsKt.m8437InputTxOutline3o8ze2Q(false, InvoicingScreen$lambda$89$lambda$23, (Function1) rememberedValue7, Strings.lb_numero_pedido, ComposableSingletons$InvoicingScreenKt.INSTANCE.m8259getLambda$745399157$composeApp_release(), 0, false, false, false, null, true, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0, false, 0, null, null, composer, 28032, 54, 127969);
            TextKt.m2803Text4IGK_g(Strings.titulo_cedula_if, PaddingKt.m1044padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7297constructorimpl(f)), 0L, TextUnitKt.getSp(16), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7174boximpl(TextAlign.INSTANCE.m7181getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 199734, 0, 130516);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, companion);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor2);
            } else {
                composer.useNode();
            }
            Composer m3792constructorimpl2 = Updater.m3792constructorimpl(composer);
            Updater.m3799setimpl(m3792constructorimpl2, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3799setimpl(m3792constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m3792constructorimpl2.getInserting() || !Intrinsics.areEqual(m3792constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                m3792constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                m3792constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3799setimpl(m3792constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -407735110, "C101@5232L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            boolean changedInstance = composer.changedInstance(context);
            Object rememberedValue8 = composer.rememberedValue();
            if (changedInstance || rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                rememberedValue8 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.InvoicingScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$69$lambda$67$lambda$66;
                        InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$69$lambda$67$lambda$66 = InvoicingScreenKt.InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$69$lambda$67$lambda$66(context, mutableState8, mutableState9, (String) obj);
                        return InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$69$lambda$67$lambda$66;
                    }
                };
                composer.updateRememberedValue(rememberedValue8);
            }
            SharedConfiguration_androidKt.OpenFileSelector((Function1) rememberedValue8, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composer, 0);
            String InvoicingScreen$lambda$89$lambda$50 = InvoicingScreen$lambda$89$lambda$50(mutableState8);
            if (InvoicingScreen$lambda$89$lambda$50.length() == 0) {
                InvoicingScreen$lambda$89$lambda$50 = Strings.lb_ningun_archivo_cargado;
            }
            TextKt.m2803Text4IGK_g(InvoicingScreen$lambda$89$lambda$50, PaddingKt.m1046paddingVpY3zN4$default(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m7297constructorimpl(f), 0.0f, 2, null), ColorsApp.INSTANCE.m8379getGray20d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3456, 0, 131056);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            TextKt.m2803Text4IGK_g(Strings.titulo_cargar_CIF, PaddingKt.m1044padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7297constructorimpl(f)), 0L, TextUnitKt.getSp(16), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7174boximpl(TextAlign.INSTANCE.m7181getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 199734, 0, 130516);
            String InvoicingScreen$lambda$89$lambda$29 = InvoicingScreen$lambda$89$lambda$29(mutableState10);
            Object rememberedValue9 = composer.rememberedValue();
            if (rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                rememberedValue9 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.InvoicingScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$71$lambda$70;
                        InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$71$lambda$70 = InvoicingScreenKt.InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$71$lambda$70(MutableState.this, (String) obj);
                        return InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$71$lambda$70;
                    }
                };
                composer.updateRememberedValue(rememberedValue9);
            }
            ComponentsKt.m8437InputTxOutline3o8ze2Q(false, InvoicingScreen$lambda$89$lambda$29, (Function1) rememberedValue9, Strings.lb_calle, null, 0, false, false, false, null, false, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0, false, 0, null, null, composer, 3456, 48, 129009);
            String InvoicingScreen$lambda$89$lambda$32 = InvoicingScreen$lambda$89$lambda$32(mutableState11);
            Object rememberedValue10 = composer.rememberedValue();
            if (rememberedValue10 == Composer.INSTANCE.getEmpty()) {
                rememberedValue10 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.InvoicingScreenKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$73$lambda$72;
                        InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$73$lambda$72 = InvoicingScreenKt.InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$73$lambda$72(MutableState.this, (String) obj);
                        return InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$73$lambda$72;
                    }
                };
                composer.updateRememberedValue(rememberedValue10);
            }
            ComponentsKt.m8437InputTxOutline3o8ze2Q(false, InvoicingScreen$lambda$89$lambda$32, (Function1) rememberedValue10, Strings.lb_numero, null, 0, false, false, false, null, false, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0, false, 0, null, null, composer, 3456, 48, 129009);
            String InvoicingScreen$lambda$89$lambda$35 = InvoicingScreen$lambda$89$lambda$35(mutableState12);
            Object rememberedValue11 = composer.rememberedValue();
            if (rememberedValue11 == Composer.INSTANCE.getEmpty()) {
                rememberedValue11 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.InvoicingScreenKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$75$lambda$74;
                        InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$75$lambda$74 = InvoicingScreenKt.InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$75$lambda$74(MutableState.this, (String) obj);
                        return InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$75$lambda$74;
                    }
                };
                composer.updateRememberedValue(rememberedValue11);
            }
            ComponentsKt.m8437InputTxOutline3o8ze2Q(false, InvoicingScreen$lambda$89$lambda$35, (Function1) rememberedValue11, Strings.lb_codigo_postal, null, 0, false, false, false, null, false, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0, false, 0, null, null, composer, 3456, 48, 129009);
            String InvoicingScreen$lambda$89$lambda$38 = InvoicingScreen$lambda$89$lambda$38(mutableState13);
            Object rememberedValue12 = composer.rememberedValue();
            if (rememberedValue12 == Composer.INSTANCE.getEmpty()) {
                rememberedValue12 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.InvoicingScreenKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$77$lambda$76;
                        InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$77$lambda$76 = InvoicingScreenKt.InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$77$lambda$76(MutableState.this, (String) obj);
                        return InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$77$lambda$76;
                    }
                };
                composer.updateRememberedValue(rememberedValue12);
            }
            ComponentsKt.m8437InputTxOutline3o8ze2Q(false, InvoicingScreen$lambda$89$lambda$38, (Function1) rememberedValue12, Strings.lb_colonia, null, 0, false, false, false, null, false, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0, false, 0, null, null, composer, 3456, 48, 129009);
            String InvoicingScreen$lambda$89$lambda$41 = InvoicingScreen$lambda$89$lambda$41(mutableState14);
            Object rememberedValue13 = composer.rememberedValue();
            if (rememberedValue13 == Composer.INSTANCE.getEmpty()) {
                rememberedValue13 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.InvoicingScreenKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$79$lambda$78;
                        InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$79$lambda$78 = InvoicingScreenKt.InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$79$lambda$78(MutableState.this, (String) obj);
                        return InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$79$lambda$78;
                    }
                };
                composer.updateRememberedValue(rememberedValue13);
            }
            ComponentsKt.m8437InputTxOutline3o8ze2Q(false, InvoicingScreen$lambda$89$lambda$41, (Function1) rememberedValue13, Strings.lb_ciudad, null, 0, false, false, false, null, false, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0, false, 0, null, null, composer, 3456, 48, 129009);
            String InvoicingScreen$lambda$89$lambda$44 = InvoicingScreen$lambda$89$lambda$44(mutableState15);
            Object rememberedValue14 = composer.rememberedValue();
            if (rememberedValue14 == Composer.INSTANCE.getEmpty()) {
                rememberedValue14 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.InvoicingScreenKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$81$lambda$80;
                        InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$81$lambda$80 = InvoicingScreenKt.InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$81$lambda$80(MutableState.this, (String) obj);
                        return InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$81$lambda$80;
                    }
                };
                composer.updateRememberedValue(rememberedValue14);
            }
            ComponentsKt.m8437InputTxOutline3o8ze2Q(false, InvoicingScreen$lambda$89$lambda$44, (Function1) rememberedValue14, Strings.lb_estado, null, 0, false, false, false, null, false, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0, false, 0, null, null, composer, 3456, 48, 129009);
            TextKt.m2803Text4IGK_g(Strings.lb_advertencia_facturacion, PaddingKt.m1048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m7297constructorimpl(f), 0.0f, 0.0f, 13, null), ColorsApp.INSTANCE.m8379getGray20d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3510, 0, 131056);
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
            Modifier.Companion companion2 = Modifier.INSTANCE;
            MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer, companion2);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor3);
            } else {
                composer.useNode();
            }
            Composer m3792constructorimpl3 = Updater.m3792constructorimpl(composer);
            Updater.m3799setimpl(m3792constructorimpl3, rowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3799setimpl(m3792constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m3792constructorimpl3.getInserting() || !Intrinsics.areEqual(m3792constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                m3792constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                m3792constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            Updater.m3799setimpl(m3792constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -407735110, "C101@5232L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            boolean InvoicingScreen$lambda$89$lambda$47 = InvoicingScreen$lambda$89$lambda$47(mutableState16);
            Object rememberedValue15 = composer.rememberedValue();
            if (rememberedValue15 == Composer.INSTANCE.getEmpty()) {
                rememberedValue15 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.InvoicingScreenKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$84$lambda$83$lambda$82;
                        InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$84$lambda$83$lambda$82 = InvoicingScreenKt.InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$84$lambda$83$lambda$82(MutableState.this, ((Boolean) obj).booleanValue());
                        return InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$84$lambda$83$lambda$82;
                    }
                };
                composer.updateRememberedValue(rememberedValue15);
            }
            CheckboxKt.Checkbox(InvoicingScreen$lambda$89$lambda$47, (Function1) rememberedValue15, null, false, UtilComposeKt.checkboxColors(composer, 0), null, composer, 48, 44);
            TextKt.m2803Text4IGK_g(Strings.lb_acepta_terminos_Factura, (Modifier) Modifier.INSTANCE, 0L, TextUnitKt.getSp(10), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3126, 0, 131060);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier fillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            long m8373getBlackPrimary0d7_KjU = ColorsApp.INSTANCE.m8373getBlackPrimary0d7_KjU();
            long m8385getWhite0d7_KjU = ColorsApp.INSTANCE.m8385getWhite0d7_KjU();
            boolean changedInstance2 = composer.changedInstance(userViewModel) | composer.changedInstance(navigationViewModel);
            Object rememberedValue16 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue16 == Composer.INSTANCE.getEmpty()) {
                j = m8373getBlackPrimary0d7_KjU;
                Function0 function0 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.InvoicingScreenKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$86$lambda$85;
                        InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$86$lambda$85 = InvoicingScreenKt.InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$86$lambda$85(UserViewModel.this, navigationViewModel, mutableState, mutableState2, mutableState4, mutableState3, mutableState5, mutableState6, mutableState7, mutableState10, mutableState11, mutableState12, mutableState13, mutableState14, mutableState15, mutableState9, mutableState16);
                        return InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$86$lambda$85;
                    }
                };
                composer.updateRememberedValue(function0);
                rememberedValue16 = function0;
            } else {
                j = m8373getBlackPrimary0d7_KjU;
            }
            ComponentsKt.m8431ButtonAppQPuc2h0("Enviar", null, null, false, false, fillMaxWidth$default3, j, m8385getWhite0d7_KjU, 8, 12, (Function0) rememberedValue16, composer, 920322054, 0, 30);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$53$lambda$52(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$55$lambda$54(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$57$lambda$56(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$59$lambda$58(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$61$lambda$60(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$63$lambda$62(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$65$lambda$64(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$69$lambda$67$lambda$66(Context context, MutableState mutableState, MutableState mutableState2, String fileUri) {
        Intrinsics.checkNotNullParameter(fileUri, "fileUri");
        String substringAfterLast$default = StringsKt.substringAfterLast$default(fileUri, "/", (String) null, 2, (Object) null);
        if (substringAfterLast$default == null) {
            substringAfterLast$default = Strings.lb_file_invalid;
        }
        mutableState.setValue(substringAfterLast$default);
        mutableState2.setValue(SharedConfiguration_androidKt.convertFileToBase64(fileUri, context));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$71$lambda$70(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$73$lambda$72(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$75$lambda$74(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$77$lambda$76(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$79$lambda$78(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$81$lambda$80(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$84$lambda$83$lambda$82(MutableState mutableState, boolean z) {
        InvoicingScreen$lambda$89$lambda$48(mutableState, z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoicingScreen$lambda$89$lambda$88$lambda$87$lambda$86$lambda$85(UserViewModel userViewModel, NavigationViewModel navigationViewModel, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, MutableState mutableState6, MutableState mutableState7, MutableState mutableState8, MutableState mutableState9, MutableState mutableState10, MutableState mutableState11, MutableState mutableState12, MutableState mutableState13, MutableState mutableState14, MutableState mutableState15) {
        userViewModel.sendEmailInvoice(navigationViewModel, new InvoiceDTO(InvoicingScreen$lambda$89$lambda$11(mutableState), InvoicingScreen$lambda$89$lambda$14(mutableState2), InvoicingScreen$lambda$6(mutableState3), InvoicingScreen$lambda$3(mutableState4), InvoicingScreen$lambda$89$lambda$17(mutableState5), InvoicingScreen$lambda$89$lambda$20(mutableState6), InvoicingScreen$lambda$89$lambda$23(mutableState7), InvoicingScreen$lambda$89$lambda$29(mutableState8), InvoicingScreen$lambda$89$lambda$32(mutableState9), InvoicingScreen$lambda$89$lambda$35(mutableState10), InvoicingScreen$lambda$89$lambda$38(mutableState11), InvoicingScreen$lambda$89$lambda$41(mutableState12), InvoicingScreen$lambda$89$lambda$44(mutableState13), InvoicingScreen$lambda$89$lambda$26(mutableState14)), InvoicingScreen$lambda$89$lambda$47(mutableState15));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoicingScreen$lambda$89(final List list, final List list2, final UserViewModel userViewModel, final NavigationViewModel navigationViewModel, final MutableState mutableState, final MutableState mutableState2, final Context context, ColumnScope ScreenContainer, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ScreenContainer, "$this$ScreenContainer");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-641731604, i, -1, "com.grupopakar.zapateriaspakarapp.screens.InvoicingScreen.<anonymous> (InvoicingScreen.kt:62)");
            }
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composer.updateRememberedValue(rememberedValue);
            }
            final MutableState mutableState3 = (MutableState) rememberedValue;
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composer.updateRememberedValue(rememberedValue2);
            }
            final MutableState mutableState4 = (MutableState) rememberedValue2;
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composer.updateRememberedValue(rememberedValue3);
            }
            final MutableState mutableState5 = (MutableState) rememberedValue3;
            Object rememberedValue4 = composer.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composer.updateRememberedValue(rememberedValue4);
            }
            final MutableState mutableState6 = (MutableState) rememberedValue4;
            Object rememberedValue5 = composer.rememberedValue();
            if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composer.updateRememberedValue(rememberedValue5);
            }
            final MutableState mutableState7 = (MutableState) rememberedValue5;
            Object rememberedValue6 = composer.rememberedValue();
            if (rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                rememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composer.updateRememberedValue(rememberedValue6);
            }
            final MutableState mutableState8 = (MutableState) rememberedValue6;
            Object rememberedValue7 = composer.rememberedValue();
            if (rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                rememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composer.updateRememberedValue(rememberedValue7);
            }
            final MutableState mutableState9 = (MutableState) rememberedValue7;
            Object rememberedValue8 = composer.rememberedValue();
            if (rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                rememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composer.updateRememberedValue(rememberedValue8);
            }
            final MutableState mutableState10 = (MutableState) rememberedValue8;
            Object rememberedValue9 = composer.rememberedValue();
            if (rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                rememberedValue9 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composer.updateRememberedValue(rememberedValue9);
            }
            final MutableState mutableState11 = (MutableState) rememberedValue9;
            Object rememberedValue10 = composer.rememberedValue();
            if (rememberedValue10 == Composer.INSTANCE.getEmpty()) {
                rememberedValue10 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composer.updateRememberedValue(rememberedValue10);
            }
            final MutableState mutableState12 = (MutableState) rememberedValue10;
            Object rememberedValue11 = composer.rememberedValue();
            if (rememberedValue11 == Composer.INSTANCE.getEmpty()) {
                rememberedValue11 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composer.updateRememberedValue(rememberedValue11);
            }
            final MutableState mutableState13 = (MutableState) rememberedValue11;
            Object rememberedValue12 = composer.rememberedValue();
            if (rememberedValue12 == Composer.INSTANCE.getEmpty()) {
                rememberedValue12 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composer.updateRememberedValue(rememberedValue12);
            }
            final MutableState mutableState14 = (MutableState) rememberedValue12;
            Object rememberedValue13 = composer.rememberedValue();
            if (rememberedValue13 == Composer.INSTANCE.getEmpty()) {
                rememberedValue13 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composer.updateRememberedValue(rememberedValue13);
            }
            final MutableState mutableState15 = (MutableState) rememberedValue13;
            Object rememberedValue14 = composer.rememberedValue();
            if (rememberedValue14 == Composer.INSTANCE.getEmpty()) {
                rememberedValue14 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composer.updateRememberedValue(rememberedValue14);
            }
            final MutableState mutableState16 = (MutableState) rememberedValue14;
            float f = 8;
            TextKt.m2803Text4IGK_g(Strings.lb_facturacion_info, PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f)), ColorsApp.INSTANCE.m8380getGray30d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 438, 0, 131064);
            ComponentsKt.m8434CardContainercf5BqRc(PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f)), null, 0L, ComposableLambdaKt.rememberComposableLambda(1445163232, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.InvoicingScreenKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit InvoicingScreen$lambda$89$lambda$88;
                    InvoicingScreen$lambda$89$lambda$88 = InvoicingScreenKt.InvoicingScreen$lambda$89$lambda$88(list, list2, userViewModel, navigationViewModel, mutableState3, mutableState4, mutableState, mutableState2, mutableState5, mutableState6, mutableState7, context, mutableState16, mutableState8, mutableState9, mutableState10, mutableState11, mutableState12, mutableState13, mutableState14, mutableState15, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return InvoicingScreen$lambda$89$lambda$88;
                }
            }, composer, 54), composer, 3078, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
