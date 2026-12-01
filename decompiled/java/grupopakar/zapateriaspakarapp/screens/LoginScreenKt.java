package com.grupopakar.zapateriaspakarapp.screens;

import android.content.Context;
import androidx.autofill.HintConstants;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MenuKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.ShadowKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.ImeAction;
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
import androidx.navigation.NavHostController;
import com.google.android.gms.common.internal.ImagesContract;
import com.grupopakar.zapateriaspakarapp.dto.UserDTO;
import com.grupopakar.zapateriaspakarapp.dto.UserRegistrationDTO;
import com.grupopakar.zapateriaspakarapp.ui.ColorsApp;
import com.grupopakar.zapateriaspakarapp.ui.UtilComposeKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ScreenContainerKt;
import com.grupopakar.zapateriaspakarapp.utils.DataStoreManager;
import com.grupopakar.zapateriaspakarapp.utils.PhoneFormat;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import com.grupopakar.zapateriaspakarapp.utils.Util;
import com.grupopakar.zapateriaspakarapp.viewmodel.AppUiState;
import com.grupopakar.zapateriaspakarapp.viewmodel.LoginState;
import com.grupopakar.zapateriaspakarapp.viewmodel.LoginViewModel;
import com.grupopakar.zapateriaspakarapp.viewmodel.NavigationViewModel;
import com.grupopakar.zapateriaspakarapp.viewmodel.UserState;
import com.grupopakar.zapateriaspakarapp.viewmodel.UserViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.compose.resources.ImageResourcesKt;
import zapateriaspakarapp.composeapp.generated.resources.Drawable0_commonMainKt;
import zapateriaspakarapp.composeapp.generated.resources.Res;

/* compiled from: LoginScreen.kt */
@Metadata(d1 = {"\u0000^\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\u001at\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u000f2!\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u00010\u0011H\u0007¢\u0006\u0002\u0010\u0016¨\u0006\u0017²\u0006\n\u0010\u0018\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010\u0019\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010\u001a\u001a\u00020\u001bX\u008a\u0084\u0002²\u0006\n\u0010\u001c\u001a\u00020\u001dX\u008a\u0084\u0002²\u0006\n\u0010\u001e\u001a\u00020\u001fX\u008a\u0084\u0002²\u0006\n\u0010 \u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010!\u001a\u00020\"X\u008a\u0084\u0002²\u0006\n\u0010#\u001a\u00020\u0012X\u008a\u0084\u0002²\u0006\n\u0010\u0014\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010$\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010%\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010&\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010'\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010(\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010)\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010*\u001a\u00020\tX\u008a\u008e\u0002"}, d2 = {"LoginScreen", "", "navigationViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;", "loginViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/LoginViewModel;", "userViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/UserViewModel;", "conexion", "", "navController", "Landroidx/navigation/NavHostController;", "dataUser", "Lcom/grupopakar/zapateriaspakarapp/utils/DataStoreManager;", "navigateHome", "Lkotlin/Function0;", "navigateWebView", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", ImagesContract.URL, "(Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;Lcom/grupopakar/zapateriaspakarapp/viewmodel/LoginViewModel;Lcom/grupopakar/zapateriaspakarapp/viewmodel/UserViewModel;ZLandroidx/navigation/NavHostController;Lcom/grupopakar/zapateriaspakarapp/utils/DataStoreManager;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "composeApp_release", "correo", HintConstants.AUTOFILL_HINT_PASSWORD, "state", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/LoginState;", "stateUser", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/UserState;", "stateNav", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/AppUiState;", "showRecoveryPass", "idOrigin", "", "tokenFirebase", "lastName", "email", HintConstants.AUTOFILL_HINT_PHONE, "pass", "passConfirm", "tokenRecovery", "tokenExist"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class LoginScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LoginScreen$lambda$94(NavigationViewModel navigationViewModel, LoginViewModel loginViewModel, UserViewModel userViewModel, boolean z, NavHostController navHostController, DataStoreManager dataStoreManager, Function0 function0, Function1 function1, int i, int i2, Composer composer, int i3) {
        LoginScreen(navigationViewModel, loginViewModel, userViewModel, z, navHostController, dataStoreManager, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LoginViewModel LoginScreen$lambda$1$lambda$0(CreationExtras viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        return new LoginViewModel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UserViewModel LoginScreen$lambda$3$lambda$2(CreationExtras viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        return new UserViewModel();
    }

    public static final void LoginScreen(final NavigationViewModel navigationViewModel, LoginViewModel loginViewModel, UserViewModel userViewModel, boolean z, final NavHostController navController, final DataStoreManager dataUser, final Function0<Unit> navigateHome, final Function1<? super String, Unit> navigateWebView, Composer composer, final int i, final int i2) {
        int i3;
        final LoginViewModel loginViewModel2;
        UserViewModel userViewModel2;
        boolean z2;
        Composer composer2;
        final UserViewModel userViewModel3;
        final boolean z3;
        int i4;
        int i5;
        LoginViewModel loginViewModel3;
        int i6;
        UserViewModel userViewModel4;
        boolean z4;
        LoginViewModel loginViewModel4;
        CreationExtras.Empty empty;
        CreationExtras.Empty empty2;
        int i7;
        int i8;
        SnapshotMutationPolicy snapshotMutationPolicy;
        int i9;
        MutableState mutableState;
        UserViewModel userViewModel5;
        LoginViewModel loginViewModel5;
        State state;
        int i10;
        int i11;
        Continuation continuation;
        MutableState mutableState2;
        LoginScreenKt$LoginScreen$7$1 loginScreenKt$LoginScreen$7$1;
        UserViewModel userViewModel6;
        Boolean bool;
        NavigationViewModel navigationViewModel2;
        MutableState mutableState3;
        final LoginViewModel loginViewModel6;
        int i12;
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(navController, "navController");
        Intrinsics.checkNotNullParameter(dataUser, "dataUser");
        Intrinsics.checkNotNullParameter(navigateHome, "navigateHome");
        Intrinsics.checkNotNullParameter(navigateWebView, "navigateWebView");
        Composer startRestartGroup = composer.startRestartGroup(-1620975998);
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(navigationViewModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                loginViewModel2 = loginViewModel;
                if (startRestartGroup.changedInstance(loginViewModel2)) {
                    i12 = 32;
                    i3 |= i12;
                }
            } else {
                loginViewModel2 = loginViewModel;
            }
            i12 = 16;
            i3 |= i12;
        } else {
            loginViewModel2 = loginViewModel;
        }
        if ((i & 384) == 0) {
            userViewModel2 = userViewModel;
            i3 |= ((i2 & 4) == 0 && startRestartGroup.changedInstance(userViewModel2)) ? 256 : 128;
        } else {
            userViewModel2 = userViewModel;
        }
        int i13 = i2 & 8;
        if (i13 != 0) {
            i3 |= 3072;
            z2 = z;
        } else {
            z2 = z;
            if ((i & 3072) == 0) {
                i3 |= startRestartGroup.changed(z2) ? 2048 : 1024;
            }
        }
        if ((i & 24576) == 0) {
            i3 |= startRestartGroup.changedInstance(navController) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= startRestartGroup.changedInstance(dataUser) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i3 |= startRestartGroup.changedInstance(navigateHome) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i3 |= startRestartGroup.changedInstance(navigateWebView) ? 8388608 : 4194304;
        }
        int i14 = i3;
        if (startRestartGroup.shouldExecute((i14 & 4793491) != 4793490, i14 & 1)) {
            startRestartGroup.startDefaults();
            if ((i & 1) == 0 || startRestartGroup.getDefaultsInvalid()) {
                if ((i2 & 2) != 0) {
                    Object rememberedValue = startRestartGroup.rememberedValue();
                    if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.LoginScreenKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                LoginViewModel LoginScreen$lambda$1$lambda$0;
                                LoginScreen$lambda$1$lambda$0 = LoginScreenKt.LoginScreen$lambda$1$lambda$0((CreationExtras) obj);
                                return LoginScreen$lambda$1$lambda$0;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue);
                    }
                    Function1 function1 = (Function1) rememberedValue;
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 419377738, "CC(viewModel)P(2,1)127@5933L7,133@6121L328:ViewModel.kt#3tja67");
                    ViewModelStoreOwner current = LocalViewModelStoreOwner.INSTANCE.getCurrent(startRestartGroup, 6);
                    if (current == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                    }
                    KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(LoginViewModel.class);
                    InitializerViewModelFactoryBuilder initializerViewModelFactoryBuilder = new InitializerViewModelFactoryBuilder();
                    initializerViewModelFactoryBuilder.addInitializer(Reflection.getOrCreateKotlinClass(LoginViewModel.class), function1);
                    ViewModelProvider.Factory build = initializerViewModelFactoryBuilder.build();
                    if (current instanceof HasDefaultViewModelProviderFactory) {
                        empty2 = ((HasDefaultViewModelProviderFactory) current).getDefaultViewModelCreationExtras();
                    } else {
                        empty2 = CreationExtras.Empty.INSTANCE;
                    }
                    i4 = 419377738;
                    ViewModel viewModel = ViewModelKt.viewModel((KClass<ViewModel>) orCreateKotlinClass, current, (String) null, build, empty2, startRestartGroup, 0, 0);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    i5 = i14 & (-113);
                    loginViewModel3 = (LoginViewModel) viewModel;
                } else {
                    i4 = 419377738;
                    i5 = i14;
                    loginViewModel3 = loginViewModel2;
                }
                if ((i2 & 4) != 0) {
                    Object rememberedValue2 = startRestartGroup.rememberedValue();
                    if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue2 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.LoginScreenKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                UserViewModel LoginScreen$lambda$3$lambda$2;
                                LoginScreen$lambda$3$lambda$2 = LoginScreenKt.LoginScreen$lambda$3$lambda$2((CreationExtras) obj);
                                return LoginScreen$lambda$3$lambda$2;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue2);
                    }
                    Function1 function12 = (Function1) rememberedValue2;
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, i4, "CC(viewModel)P(2,1)127@5933L7,133@6121L328:ViewModel.kt#3tja67");
                    ViewModelStoreOwner current2 = LocalViewModelStoreOwner.INSTANCE.getCurrent(startRestartGroup, 6);
                    if (current2 == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                    }
                    KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(UserViewModel.class);
                    InitializerViewModelFactoryBuilder initializerViewModelFactoryBuilder2 = new InitializerViewModelFactoryBuilder();
                    initializerViewModelFactoryBuilder2.addInitializer(Reflection.getOrCreateKotlinClass(UserViewModel.class), function12);
                    ViewModelProvider.Factory build2 = initializerViewModelFactoryBuilder2.build();
                    if (current2 instanceof HasDefaultViewModelProviderFactory) {
                        empty = ((HasDefaultViewModelProviderFactory) current2).getDefaultViewModelCreationExtras();
                    } else {
                        empty = CreationExtras.Empty.INSTANCE;
                    }
                    ViewModel viewModel2 = ViewModelKt.viewModel((KClass<ViewModel>) orCreateKotlinClass2, current2, (String) null, build2, empty, startRestartGroup, 0, 0);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    userViewModel4 = (UserViewModel) viewModel2;
                    i6 = i5 & (-897);
                } else {
                    i6 = i5;
                    userViewModel4 = userViewModel;
                }
                if (i13 != 0) {
                    userViewModel2 = userViewModel4;
                    loginViewModel4 = loginViewModel3;
                    z4 = true;
                } else {
                    z4 = z;
                    userViewModel2 = userViewModel4;
                    loginViewModel4 = loginViewModel3;
                }
            } else {
                startRestartGroup.skipToGroupEnd();
                if ((i2 & 2) != 0) {
                    i14 &= -113;
                }
                int i15 = i14;
                if ((i2 & 4) != 0) {
                    i15 &= -897;
                }
                i6 = i15;
                loginViewModel4 = loginViewModel2;
                z4 = z2;
            }
            startRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1620975998, i6, -1, "com.grupopakar.zapateriaspakarapp.screens.LoginScreen (LoginScreen.kt:86)");
            }
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                i7 = 2;
                rememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue3);
            } else {
                i7 = 2;
            }
            final MutableState mutableState4 = (MutableState) rememberedValue3;
            Object rememberedValue4 = startRestartGroup.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, i7, null);
                startRestartGroup.updateRememberedValue(rememberedValue4);
            }
            final MutableState mutableState5 = (MutableState) rememberedValue4;
            final State collectAsState = SnapshotStateKt.collectAsState(loginViewModel4.getState(), null, startRestartGroup, 0, 1);
            State collectAsState2 = SnapshotStateKt.collectAsState(userViewModel2.getState(), null, startRestartGroup, 0, 1);
            State collectAsState3 = SnapshotStateKt.collectAsState(navigationViewModel.getState(), null, startRestartGroup, 0, 1);
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final Context context = (Context) consume;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 773894976, "CC(rememberCoroutineScope)558@25470L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -954203484, "CC(remember):Effects.kt#9igjgp");
            Object rememberedValue5 = startRestartGroup.rememberedValue();
            if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, startRestartGroup);
                startRestartGroup.updateRememberedValue(rememberedValue5);
            }
            CoroutineScope coroutineScope = (CoroutineScope) rememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Object rememberedValue6 = startRestartGroup.rememberedValue();
            if (rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                rememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue6);
            }
            final MutableState mutableState6 = (MutableState) rememberedValue6;
            int i16 = i6;
            final State collectAsState4 = SnapshotStateKt.collectAsState(dataUser.getDataUser(DataStoreManager.INSTANCE.getID_ORIGEN(), 0), 0, null, startRestartGroup, 48, 2);
            final State collectAsState5 = SnapshotStateKt.collectAsState(dataUser.getDataUser(DataStoreManager.INSTANCE.getTOKEN_FIREBASE(), ""), "", null, startRestartGroup, 48, 2);
            final float top = WindowInsetsKt.asPaddingValues(WindowInsets_androidKt.getStatusBars(WindowInsets.INSTANCE, startRestartGroup, 6), startRestartGroup, 0).getTop();
            Object rememberedValue7 = startRestartGroup.rememberedValue();
            if (rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                i8 = 2;
                snapshotMutationPolicy = null;
                rememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue7);
            } else {
                i8 = 2;
                snapshotMutationPolicy = null;
            }
            final MutableState mutableState7 = (MutableState) rememberedValue7;
            Object rememberedValue8 = startRestartGroup.rememberedValue();
            if (rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                rememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", snapshotMutationPolicy, i8, snapshotMutationPolicy);
                startRestartGroup.updateRememberedValue(rememberedValue8);
            }
            final MutableState mutableState8 = (MutableState) rememberedValue8;
            Object rememberedValue9 = startRestartGroup.rememberedValue();
            if (rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                rememberedValue9 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", snapshotMutationPolicy, i8, snapshotMutationPolicy);
                startRestartGroup.updateRememberedValue(rememberedValue9);
            }
            final MutableState mutableState9 = (MutableState) rememberedValue9;
            Object rememberedValue10 = startRestartGroup.rememberedValue();
            if (rememberedValue10 == Composer.INSTANCE.getEmpty()) {
                rememberedValue10 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", snapshotMutationPolicy, i8, snapshotMutationPolicy);
                startRestartGroup.updateRememberedValue(rememberedValue10);
            }
            final MutableState mutableState10 = (MutableState) rememberedValue10;
            Object rememberedValue11 = startRestartGroup.rememberedValue();
            if (rememberedValue11 == Composer.INSTANCE.getEmpty()) {
                rememberedValue11 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", snapshotMutationPolicy, i8, snapshotMutationPolicy);
                startRestartGroup.updateRememberedValue(rememberedValue11);
            }
            final MutableState mutableState11 = (MutableState) rememberedValue11;
            Object rememberedValue12 = startRestartGroup.rememberedValue();
            if (rememberedValue12 == Composer.INSTANCE.getEmpty()) {
                rememberedValue12 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", snapshotMutationPolicy, i8, snapshotMutationPolicy);
                startRestartGroup.updateRememberedValue(rememberedValue12);
            }
            final MutableState mutableState12 = (MutableState) rememberedValue12;
            Object rememberedValue13 = startRestartGroup.rememberedValue();
            if (rememberedValue13 == Composer.INSTANCE.getEmpty()) {
                rememberedValue13 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", snapshotMutationPolicy, i8, snapshotMutationPolicy);
                startRestartGroup.updateRememberedValue(rememberedValue13);
            }
            MutableState mutableState13 = (MutableState) rememberedValue13;
            Object rememberedValue14 = startRestartGroup.rememberedValue();
            if (rememberedValue14 == Composer.INSTANCE.getEmpty()) {
                rememberedValue14 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, snapshotMutationPolicy, i8, snapshotMutationPolicy);
                startRestartGroup.updateRememberedValue(rememberedValue14);
            }
            MutableState mutableState14 = (MutableState) rememberedValue14;
            if (LoginScreen$lambda$10(collectAsState).getProgressBar()) {
                i9 = 2112485728;
                mutableState = mutableState14;
                userViewModel5 = userViewModel2;
                loginViewModel5 = loginViewModel4;
                state = collectAsState2;
                i10 = i16;
                composer2 = startRestartGroup;
                i11 = 1;
                composer2.startReplaceGroup(2112485728);
                composer2.endReplaceGroup();
            } else {
                startRestartGroup.startReplaceGroup(2118371760);
                Modifier backgroundModifier = UtilComposeKt.getBackgroundModifier();
                Object rememberedValue15 = startRestartGroup.rememberedValue();
                if (rememberedValue15 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue15 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.LoginScreenKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit unit;
                            unit = Unit.INSTANCE;
                            return unit;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue15);
                }
                i10 = i16;
                final LoginViewModel loginViewModel7 = loginViewModel4;
                mutableState = mutableState14;
                final UserViewModel userViewModel7 = userViewModel2;
                userViewModel5 = userViewModel2;
                loginViewModel5 = loginViewModel4;
                state = collectAsState2;
                composer2 = startRestartGroup;
                i11 = 1;
                ScreenContainerKt.ScreenContainer(backgroundModifier, z4, false, (Function0) rememberedValue15, ComposableLambdaKt.rememberComposableLambda(1803392785, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.LoginScreenKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit LoginScreen$lambda$83;
                        LoginScreen$lambda$83 = LoginScreenKt.LoginScreen$lambda$83(top, navController, navigateWebView, loginViewModel7, collectAsState, userViewModel7, navigationViewModel, dataUser, context, collectAsState5, collectAsState4, mutableState4, mutableState5, mutableState7, mutableState8, mutableState11, mutableState10, mutableState9, mutableState12, mutableState6, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        return LoginScreen$lambda$83;
                    }
                }, composer2, 54), composer2, ((i10 >> 6) & 112) | 27654, 4);
                composer2.endReplaceGroup();
                i9 = 2112485728;
            }
            if (!LoginScreen$lambda$10(collectAsState).getProgressBar()) {
                continuation = null;
                composer2.startReplaceGroup(i9);
            } else {
                composer2.startReplaceGroup(1315782069);
                continuation = null;
                ComponentsKt.ProgressBar(BackgroundKt.m553backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, i11, null), ColorsApp.INSTANCE.m8372getAmarilloPakar0d7_KjU(), null, 2, null), Strings.lb_iniciando_sesion, 60, composer2, 438, 0);
                int i17 = (i10 & 3670016) == 1048576 ? i11 : 0;
                LoginScreenKt$LoginScreen$5$1 rememberedValue16 = composer2.rememberedValue();
                if (i17 != 0 || rememberedValue16 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue16 = new LoginScreenKt$LoginScreen$5$1(navigateHome, null);
                    composer2.updateRememberedValue(rememberedValue16);
                }
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, (Function2) rememberedValue16, 3, null);
            }
            composer2.endReplaceGroup();
            Boolean valueOf = Boolean.valueOf(LoginScreen$lambda$12(collectAsState3).getShowDialog());
            boolean changed = composer2.changed(collectAsState3);
            LoginScreenKt$LoginScreen$6$1 rememberedValue17 = composer2.rememberedValue();
            if (changed || rememberedValue17 == Composer.INSTANCE.getEmpty()) {
                rememberedValue17 = new LoginScreenKt$LoginScreen$6$1(collectAsState3, mutableState7, mutableState8, mutableState9, mutableState11, mutableState12, mutableState10, mutableState, mutableState13, null);
                composer2.updateRememberedValue(rememberedValue17);
            }
            EffectsKt.LaunchedEffect(valueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue17, composer2, 0);
            String error = LoginScreen$lambda$10(collectAsState).getError();
            boolean changed2 = composer2.changed(collectAsState) | composer2.changedInstance(navigationViewModel);
            Object rememberedValue18 = composer2.rememberedValue();
            if (changed2 || rememberedValue18 == Composer.INSTANCE.getEmpty()) {
                mutableState2 = mutableState6;
                loginScreenKt$LoginScreen$7$1 = new LoginScreenKt$LoginScreen$7$1(navigationViewModel, collectAsState, mutableState2, continuation);
                composer2.updateRememberedValue(loginScreenKt$LoginScreen$7$1);
            } else {
                loginScreenKt$LoginScreen$7$1 = rememberedValue18;
                mutableState2 = mutableState6;
            }
            EffectsKt.LaunchedEffect(error, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) loginScreenKt$LoginScreen$7$1, composer2, 0);
            Boolean valueOf2 = Boolean.valueOf(LoginScreen$lambda$14(mutableState2));
            UserViewModel userViewModel8 = userViewModel5;
            boolean changedInstance = composer2.changedInstance(navigationViewModel) | composer2.changedInstance(userViewModel8);
            LoginScreenKt$LoginScreen$8$1 rememberedValue19 = composer2.rememberedValue();
            if (changedInstance || rememberedValue19 == Composer.INSTANCE.getEmpty()) {
                userViewModel6 = userViewModel8;
                bool = valueOf2;
                navigationViewModel2 = navigationViewModel;
                rememberedValue19 = new LoginScreenKt$LoginScreen$8$1(navigationViewModel, mutableState2, mutableState, userViewModel8, mutableState13, mutableState9, mutableState11, mutableState12, null);
                composer2.updateRememberedValue(rememberedValue19);
            } else {
                userViewModel6 = userViewModel8;
                bool = valueOf2;
                navigationViewModel2 = navigationViewModel;
            }
            EffectsKt.LaunchedEffect(bool, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue19, composer2, 0);
            String successRevocery = LoginScreen$lambda$11(state).getSuccessRevocery();
            State state2 = state;
            boolean changed3 = composer2.changed(state2) | composer2.changedInstance(navigationViewModel2);
            LoginScreenKt$LoginScreen$9$1 rememberedValue20 = composer2.rememberedValue();
            if (changed3 || rememberedValue20 == Composer.INSTANCE.getEmpty()) {
                mutableState3 = mutableState;
                rememberedValue20 = new LoginScreenKt$LoginScreen$9$1(navigationViewModel2, state2, mutableState3, null);
                composer2.updateRememberedValue(rememberedValue20);
            } else {
                mutableState3 = mutableState;
            }
            EffectsKt.LaunchedEffect(successRevocery, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue20, composer2, 0);
            String success = LoginScreen$lambda$11(state2).getSuccess();
            boolean changed4 = composer2.changed(state2) | composer2.changedInstance(navigationViewModel2);
            LoginScreenKt$LoginScreen$10$1 rememberedValue21 = composer2.rememberedValue();
            if (changed4 || rememberedValue21 == Composer.INSTANCE.getEmpty()) {
                rememberedValue21 = new LoginScreenKt$LoginScreen$10$1(navigationViewModel, state2, mutableState13, mutableState9, mutableState11, mutableState12, mutableState3, null);
                composer2.updateRememberedValue(rememberedValue21);
            }
            EffectsKt.LaunchedEffect(success, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue21, composer2, 0);
            if (!LoginScreen$lambda$10(collectAsState).getShowDatePicker()) {
                loginViewModel6 = loginViewModel5;
                composer2.startReplaceGroup(2112485728);
            } else {
                composer2.startReplaceGroup(2140020300);
                boolean showDatePicker = LoginScreen$lambda$10(collectAsState).getShowDatePicker();
                String dd = LoginScreen$lambda$10(collectAsState).getDd();
                String mm = LoginScreen$lambda$10(collectAsState).getMm();
                String aaaa = LoginScreen$lambda$10(collectAsState).getAaaa();
                loginViewModel6 = loginViewModel5;
                boolean changedInstance2 = composer2.changedInstance(loginViewModel6);
                Object rememberedValue22 = composer2.rememberedValue();
                if (changedInstance2 || rememberedValue22 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue22 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.LoginScreenKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit LoginScreen$lambda$91$lambda$90;
                            LoginScreen$lambda$91$lambda$90 = LoginScreenKt.LoginScreen$lambda$91$lambda$90(LoginViewModel.this);
                            return LoginScreen$lambda$91$lambda$90;
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue22);
                }
                Function0 function0 = (Function0) rememberedValue22;
                boolean changedInstance3 = composer2.changedInstance(loginViewModel6);
                Object rememberedValue23 = composer2.rememberedValue();
                if (changedInstance3 || rememberedValue23 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue23 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.LoginScreenKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit LoginScreen$lambda$93$lambda$92;
                            LoginScreen$lambda$93$lambda$92 = LoginScreenKt.LoginScreen$lambda$93$lambda$92(LoginViewModel.this, (Long) obj);
                            return LoginScreen$lambda$93$lambda$92;
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue23);
                }
                ComponentsKt.CalendarField(showDatePicker, dd, mm, aaaa, function0, (Function1) rememberedValue23, composer2, 0);
            }
            composer2.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            loginViewModel2 = loginViewModel6;
            userViewModel3 = userViewModel6;
            z3 = z4;
        } else {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
            userViewModel3 = userViewModel;
            z3 = z;
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.LoginScreenKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit LoginScreen$lambda$94;
                    LoginScreen$lambda$94 = LoginScreenKt.LoginScreen$lambda$94(NavigationViewModel.this, loginViewModel2, userViewModel3, z3, navController, dataUser, navigateHome, navigateWebView, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return LoginScreen$lambda$94;
                }
            });
        }
    }

    private static final String LoginScreen$lambda$5(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String LoginScreen$lambda$8(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean LoginScreen$lambda$14(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void LoginScreen$lambda$15(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String LoginScreen$lambda$19(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String LoginScreen$lambda$22(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String LoginScreen$lambda$25(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String LoginScreen$lambda$28(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String LoginScreen$lambda$31(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String LoginScreen$lambda$34(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String LoginScreen$lambda$37(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean LoginScreen$lambda$40(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void LoginScreen$lambda$41(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LoginScreen$lambda$83(float f, final NavHostController navHostController, final Function1 function1, final LoginViewModel loginViewModel, final State state, UserViewModel userViewModel, final NavigationViewModel navigationViewModel, DataStoreManager dataStoreManager, Context context, State state2, State state3, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, final MutableState mutableState4, final MutableState mutableState5, final MutableState mutableState6, final MutableState mutableState7, final MutableState mutableState8, final MutableState mutableState9, ColumnScope ScreenContainer, Composer composer, int i) {
        int i2;
        int i3;
        Composer composer2;
        String str;
        float f2;
        int i4;
        Intrinsics.checkNotNullParameter(ScreenContainer, "$this$ScreenContainer");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(ScreenContainer) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1803392785, i2, -1, "com.grupopakar.zapateriaspakarapp.screens.LoginScreen.<anonymous> (LoginScreen.kt:114)");
            }
            Modifier weight$default = ColumnScope.weight$default(ScreenContainer, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, weight$default);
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
            Updater.m3799setimpl(m3792constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3799setimpl(m3792constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m3792constructorimpl.getInserting() || !Intrinsics.areEqual(m3792constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                m3792constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                m3792constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3799setimpl(m3792constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            Modifier m1048paddingqDBjuR0$default = PaddingKt.m1048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, f, 0.0f, 0.0f, 13, null);
            long m8373getBlackPrimary0d7_KjU = ColorsApp.INSTANCE.m8373getBlackPrimary0d7_KjU();
            boolean changedInstance = composer.changedInstance(navHostController);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.LoginScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit LoginScreen$lambda$83$lambda$82$lambda$45$lambda$44;
                        LoginScreen$lambda$83$lambda$82$lambda$45$lambda$44 = LoginScreenKt.LoginScreen$lambda$83$lambda$82$lambda$45$lambda$44(NavHostController.this);
                        return LoginScreen$lambda$83$lambda$82$lambda$45$lambda$44;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComponentsKt.m8432ButtonBack3IgeMak(m1048paddingqDBjuR0$default, m8373getBlackPrimary0d7_KjU, (Function0) rememberedValue, composer, 48, 0);
            Modifier align = boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenter());
            float f3 = 30;
            Modifier m1045paddingVpY3zN4 = PaddingKt.m1045paddingVpY3zN4(align, Dp.m7297constructorimpl(f3), Dp.m7297constructorimpl(20));
            float f4 = 24;
            float f5 = 8;
            Modifier m1044padding3ABfNKs = PaddingKt.m1044padding3ABfNKs(BackgroundKt.m553backgroundbw27NRU$default(ClipKt.clip(ShadowKt.m3985shadows4CzXII$default(m1045paddingVpY3zN4, Dp.m7297constructorimpl(f4), RoundedCornerShapeKt.m1338RoundedCornerShape0680j_4(Dp.m7297constructorimpl(f5)), false, 0L, 0L, 28, null), RoundedCornerShapeKt.m1338RoundedCornerShape0680j_4(Dp.m7297constructorimpl(f4))), ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), null, 2, null), Dp.m7297constructorimpl(f4));
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)87@4442L61,88@4508L133:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, m1044padding3ABfNKs);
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
            Updater.m3799setimpl(m3792constructorimpl2, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3799setimpl(m3792constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m3792constructorimpl2.getInserting() || !Intrinsics.areEqual(m3792constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                m3792constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                m3792constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3799setimpl(m3792constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -384672921, "C89@4556L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ImageKt.Image(ImageResourcesKt.painterResource(Drawable0_commonMainKt.getLogo_toolbar(Res.drawable.INSTANCE), composer, 0), Strings.desc_logo, PaddingKt.m1046paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7297constructorimpl(f3), 1, null), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer, 432, MenuKt.InTransitionDuration);
            String LoginScreen$lambda$5 = LoginScreen$lambda$5(mutableState);
            int m6943getNexteUduSuo = ImeAction.INSTANCE.m6943getNexteUduSuo();
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.LoginScreenKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit LoginScreen$lambda$83$lambda$82$lambda$81$lambda$47$lambda$46;
                        LoginScreen$lambda$83$lambda$82$lambda$81$lambda$47$lambda$46 = LoginScreenKt.LoginScreen$lambda$83$lambda$82$lambda$81$lambda$47$lambda$46(MutableState.this, (String) obj);
                        return LoginScreen$lambda$83$lambda$82$lambda$81$lambda$47$lambda$46;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComponentsKt.m8437InputTxOutline3o8ze2Q(false, LoginScreen$lambda$5, (Function1) rememberedValue2, Strings.lb_correo, ComposableSingletons$LoginScreenKt.INSTANCE.m8264getLambda$224018414$composeApp_release(), 0, false, false, false, null, true, fillMaxWidth$default, 0, false, m6943getNexteUduSuo, null, null, composer, 28032, 24630, 111585);
            SpacerKt.Spacer(SizeKt.m1077height3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f5)), composer, 6);
            String LoginScreen$lambda$8 = LoginScreen$lambda$8(mutableState2);
            int m6999getPasswordPjHm6EE = KeyboardType.INSTANCE.m6999getPasswordPjHm6EE();
            int m6941getDoneeUduSuo = ImeAction.INSTANCE.m6941getDoneeUduSuo();
            Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.LoginScreenKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit LoginScreen$lambda$83$lambda$82$lambda$81$lambda$49$lambda$48;
                        LoginScreen$lambda$83$lambda$82$lambda$81$lambda$49$lambda$48 = LoginScreenKt.LoginScreen$lambda$83$lambda$82$lambda$81$lambda$49$lambda$48(MutableState.this, (String) obj);
                        return LoginScreen$lambda$83$lambda$82$lambda$81$lambda$49$lambda$48;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComponentsKt.m8437InputTxOutline3o8ze2Q(false, LoginScreen$lambda$8, (Function1) rememberedValue3, Strings.lb_password, ComposableSingletons$LoginScreenKt.INSTANCE.getLambda$1226854473$composeApp_release(), m6999getPasswordPjHm6EE, true, false, false, null, true, fillMaxWidth$default2, 0, false, m6941getDoneeUduSuo, null, null, composer, 1797504, 24630, 111489);
            if (LoginScreen$lambda$10(state).getError() == null) {
                i3 = 2033229461;
                composer.startReplaceGroup(2033229461);
            } else {
                composer.startReplaceGroup(2041453730);
                String error = LoginScreen$lambda$10(state).getError();
                Intrinsics.checkNotNull(error);
                i3 = 2033229461;
                TextKt.m2803Text4IGK_g(error, (Modifier) null, ColorsApp.INSTANCE.m8384getRed0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3456, 0, 131058);
            }
            composer.endReplaceGroup();
            if (LoginScreen$lambda$10(state).getWarning() == null) {
                composer.startReplaceGroup(i3);
            } else {
                composer.startReplaceGroup(2041615581);
                String warning = LoginScreen$lambda$10(state).getWarning();
                Intrinsics.checkNotNull(warning);
                TextKt.m2803Text4IGK_g(warning, (Modifier) null, ColorsApp.INSTANCE.m8383getOrange0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3456, 0, 131058);
            }
            composer.endReplaceGroup();
            long sp = TextUnitKt.getSp(10);
            long m4380getGray0d7_KjU = Color.INSTANCE.m4380getGray0d7_KjU();
            Util util = Util.INSTANCE;
            Modifier fillMaxWidth$default3 = SizeKt.fillMaxWidth$default(PaddingKt.m1046paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m7297constructorimpl(f5), 1, null), 0.0f, 1, null);
            boolean changed = composer.changed(function1);
            Object rememberedValue4 = composer.rememberedValue();
            if (changed || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.LoginScreenKt$$ExternalSyntheticLambda18
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit LoginScreen$lambda$83$lambda$82$lambda$81$lambda$51$lambda$50;
                        LoginScreen$lambda$83$lambda$82$lambda$81$lambda$51$lambda$50 = LoginScreenKt.LoginScreen$lambda$83$lambda$82$lambda$81$lambda$51$lambda$50(Function1.this);
                        return LoginScreen$lambda$83$lambda$82$lambda$81$lambda$51$lambda$50;
                    }
                };
                composer.updateRememberedValue(rememberedValue4);
            }
            TextKt.m2803Text4IGK_g(Strings.mensaje_politicas, util.onClick(fillMaxWidth$default3, null, (Function0) rememberedValue4, composer, 3078, 1), m4380getGray0d7_KjU, sp, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7174boximpl(TextAlign.INSTANCE.m7181getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3462, 0, 130544);
            float f6 = 16;
            SpacerKt.Spacer(SizeKt.m1077height3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f6)), composer, 6);
            long m8375getBluePrimary0d7_KjU = ColorsApp.INSTANCE.m8375getBluePrimary0d7_KjU();
            long m8385getWhite0d7_KjU = ColorsApp.INSTANCE.m8385getWhite0d7_KjU();
            Modifier fillMaxWidth$default4 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            boolean changedInstance2 = composer.changedInstance(loginViewModel);
            Object rememberedValue5 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.LoginScreenKt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit LoginScreen$lambda$83$lambda$82$lambda$81$lambda$53$lambda$52;
                        LoginScreen$lambda$83$lambda$82$lambda$81$lambda$53$lambda$52 = LoginScreenKt.LoginScreen$lambda$83$lambda$82$lambda$81$lambda$53$lambda$52(LoginViewModel.this, mutableState2, mutableState);
                        return LoginScreen$lambda$83$lambda$82$lambda$81$lambda$53$lambda$52;
                    }
                };
                composer.updateRememberedValue(rememberedValue5);
            }
            ComponentsKt.m8431ButtonAppQPuc2h0(Strings.accion_inicio_sesion, null, null, false, false, fillMaxWidth$default4, m8375getBluePrimary0d7_KjU, m8385getWhite0d7_KjU, 16, 0, (Function0) rememberedValue5, composer, 115015686, 0, 542);
            UserDTO sesion = LoginScreen$lambda$10(state).getSesion();
            boolean changed2 = composer.changed(state) | composer.changedInstance(userViewModel) | composer.changedInstance(navigationViewModel) | composer.changedInstance(dataStoreManager) | composer.changedInstance(context) | composer.changed(state2) | composer.changed(state3) | composer.changedInstance(loginViewModel);
            LoginScreenKt$LoginScreen$4$1$2$5$1 rememberedValue6 = composer.rememberedValue();
            if (changed2 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                composer2 = composer;
                str = "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh";
                f2 = f6;
                i4 = 0;
                rememberedValue6 = new LoginScreenKt$LoginScreen$4$1$2$5$1(state, userViewModel, navigationViewModel, dataStoreManager, context, loginViewModel, state2, state3, null);
                composer2.updateRememberedValue(rememberedValue6);
            } else {
                str = "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh";
                composer2 = composer;
                f2 = f6;
                i4 = 0;
            }
            EffectsKt.LaunchedEffect(sesion, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue6, composer2, i4);
            SpacerKt.Spacer(SizeKt.m1077height3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f2)), composer2, 6);
            Modifier fillMaxWidth$default5 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer2, i4);
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, str);
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer2, i4);
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer2, fillMaxWidth$default5);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer2.createNode(constructor3);
            } else {
                composer.useNode();
            }
            Composer m3792constructorimpl3 = Updater.m3792constructorimpl(composer);
            Updater.m3799setimpl(m3792constructorimpl3, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3799setimpl(m3792constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m3792constructorimpl3.getInserting() || !Intrinsics.areEqual(m3792constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                m3792constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                m3792constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            Updater.m3799setimpl(m3792constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, -407735110, "C101@5232L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            Util util2 = Util.INSTANCE;
            Modifier.Companion companion = Modifier.INSTANCE;
            boolean changedInstance3 = composer2.changedInstance(navigationViewModel) | composer2.changed(state) | composer2.changedInstance(loginViewModel);
            Object rememberedValue7 = composer.rememberedValue();
            if (changedInstance3 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                Function0 function0 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.LoginScreenKt$$ExternalSyntheticLambda20
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$77$lambda$76;
                        LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$77$lambda$76 = LoginScreenKt.LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$77$lambda$76(NavigationViewModel.this, loginViewModel, mutableState3, mutableState4, mutableState5, mutableState6, state, mutableState7, mutableState8);
                        return LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$77$lambda$76;
                    }
                };
                composer2.updateRememberedValue(function0);
                rememberedValue7 = function0;
            }
            TextKt.m2803Text4IGK_g(Strings.mensaje_no_cuenta, RowScope.weight$default(rowScopeInstance, PaddingKt.m1044padding3ABfNKs(util2.onClick(companion, null, (Function0) rememberedValue7, composer, 3078, 1), Dp.m7297constructorimpl(f2)), 1.0f, false, 2, null), 0L, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7174boximpl(TextAlign.INSTANCE.m7181getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3078, 0, 130548);
            Util util3 = Util.INSTANCE;
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Object rememberedValue8 = composer.rememberedValue();
            if (rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                rememberedValue8 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.LoginScreenKt$$ExternalSyntheticLambda21
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$78;
                        LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$78 = LoginScreenKt.LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$78(MutableState.this);
                        return LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$78;
                    }
                };
                composer.updateRememberedValue(rememberedValue8);
            }
            TextKt.m2803Text4IGK_g(Strings.mensaje_olvidaste_password, RowScope.weight$default(rowScopeInstance, PaddingKt.m1044padding3ABfNKs(util3.onClick(companion2, null, (Function0) rememberedValue8, composer, 3462, 1), Dp.m7297constructorimpl(f2)), 1.0f, false, 2, null), 0L, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7174boximpl(TextAlign.INSTANCE.m7181getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3078, 0, 130548);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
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
    public static final Unit LoginScreen$lambda$83$lambda$82$lambda$45$lambda$44(NavHostController navHostController) {
        if (navHostController.getPreviousBackStackEntry() != null) {
            navHostController.popBackStack();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LoginScreen$lambda$83$lambda$82$lambda$81$lambda$47$lambda$46(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LoginScreen$lambda$83$lambda$82$lambda$81$lambda$49$lambda$48(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LoginScreen$lambda$83$lambda$82$lambda$81$lambda$51$lambda$50(Function1 function1) {
        function1.invoke(Strings.accion_url_policy_general);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LoginScreen$lambda$83$lambda$82$lambda$81$lambda$53$lambda$52(LoginViewModel loginViewModel, MutableState mutableState, MutableState mutableState2) {
        LoginViewModel.login$default(loginViewModel, new UserRegistrationDTO("", "", LoginScreen$lambda$8(mutableState), LoginScreen$lambda$5(mutableState2), (String) null, (String) null, (String) null, false, 240, (DefaultConstructorMarker) null), null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$77$lambda$76(final NavigationViewModel navigationViewModel, final LoginViewModel loginViewModel, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, final MutableState mutableState4, final State state, final MutableState mutableState5, final MutableState mutableState6) {
        NavigationViewModel.showDialog$default(navigationViewModel, Strings.titulo_crea_usuario, false, false, false, new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.LoginScreenKt$$ExternalSyntheticLambda22
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$77$lambda$76$lambda$55;
                LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$77$lambda$76$lambda$55 = LoginScreenKt.LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$77$lambda$76$lambda$55(LoginViewModel.this, navigationViewModel, mutableState, mutableState2, mutableState3, mutableState4, state, mutableState5, mutableState6);
                return LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$77$lambda$76$lambda$55;
            }
        }, null, ComposableLambdaKt.composableLambdaInstance(-1813427376, true, new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.LoginScreenKt$$ExternalSyntheticLambda23
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$77$lambda$76$lambda$75;
                LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$77$lambda$76$lambda$75 = LoginScreenKt.LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$77$lambda$76$lambda$75(LoginViewModel.this, mutableState, mutableState2, mutableState5, mutableState4, state, mutableState3, mutableState6, (Composer) obj, ((Integer) obj2).intValue());
                return LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$77$lambda$76$lambda$75;
            }
        }), 46, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$77$lambda$76$lambda$55(LoginViewModel loginViewModel, NavigationViewModel navigationViewModel, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, State state, MutableState mutableState5, MutableState mutableState6) {
        loginViewModel.registerUser(navigationViewModel, new UserRegistrationDTO(StringsKt.trim((CharSequence) LoginScreen$lambda$19(mutableState)).toString(), StringsKt.trim((CharSequence) LoginScreen$lambda$22(mutableState2)).toString(), StringsKt.trim((CharSequence) LoginScreen$lambda$31(mutableState3)).toString(), StringsKt.trim((CharSequence) LoginScreen$lambda$25(mutableState5)).toString(), StringsKt.trim((CharSequence) LoginScreen$lambda$28(mutableState4)).toString(), (String) null, LoginScreen$lambda$10(state).getAaaa() + "-" + LoginScreen$lambda$10(state).getMm() + "-" + LoginScreen$lambda$10(state).getDd(), false, 160, (DefaultConstructorMarker) null), LoginScreen$lambda$34(mutableState6));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$77$lambda$76$lambda$75(final LoginViewModel loginViewModel, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, final MutableState mutableState4, State state, final MutableState mutableState5, final MutableState mutableState6, Composer composer, int i) {
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1813427376, i, -1, "com.grupopakar.zapateriaspakarapp.screens.LoginScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LoginScreen.kt:298)");
            }
            String LoginScreen$lambda$19 = LoginScreen$lambda$19(mutableState);
            int m7001getTextPjHm6EE = KeyboardType.INSTANCE.m7001getTextPjHm6EE();
            int m6943getNexteUduSuo = ImeAction.INSTANCE.m6943getNexteUduSuo();
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.LoginScreenKt$$ExternalSyntheticLambda24
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$77$lambda$76$lambda$75$lambda$57$lambda$56;
                        LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$77$lambda$76$lambda$75$lambda$57$lambda$56 = LoginScreenKt.LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$77$lambda$76$lambda$75$lambda$57$lambda$56(MutableState.this, (String) obj);
                        return LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$77$lambda$76$lambda$75$lambda$57$lambda$56;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComponentsKt.m8437InputTxOutline3o8ze2Q(false, LoginScreen$lambda$19, (Function1) rememberedValue, Strings.lb_nombres, null, m7001getTextPjHm6EE, false, false, false, null, false, fillMaxWidth$default, 0, false, m6943getNexteUduSuo, null, null, composer, 200064, 24624, 112593);
            String LoginScreen$lambda$22 = LoginScreen$lambda$22(mutableState2);
            int m7001getTextPjHm6EE2 = KeyboardType.INSTANCE.m7001getTextPjHm6EE();
            int m6943getNexteUduSuo2 = ImeAction.INSTANCE.m6943getNexteUduSuo();
            Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.LoginScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$77$lambda$76$lambda$75$lambda$59$lambda$58;
                        LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$77$lambda$76$lambda$75$lambda$59$lambda$58 = LoginScreenKt.LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$77$lambda$76$lambda$75$lambda$59$lambda$58(MutableState.this, (String) obj);
                        return LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$77$lambda$76$lambda$75$lambda$59$lambda$58;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComponentsKt.m8437InputTxOutline3o8ze2Q(false, LoginScreen$lambda$22, (Function1) rememberedValue2, Strings.lb_apellidos, null, m7001getTextPjHm6EE2, false, false, false, null, false, fillMaxWidth$default2, 0, false, m6943getNexteUduSuo2, null, null, composer, 200064, 24624, 112593);
            String LoginScreen$lambda$25 = LoginScreen$lambda$25(mutableState3);
            int m6996getEmailPjHm6EE = KeyboardType.INSTANCE.m6996getEmailPjHm6EE();
            int m6943getNexteUduSuo3 = ImeAction.INSTANCE.m6943getNexteUduSuo();
            Modifier fillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.LoginScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$77$lambda$76$lambda$75$lambda$61$lambda$60;
                        LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$77$lambda$76$lambda$75$lambda$61$lambda$60 = LoginScreenKt.LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$77$lambda$76$lambda$75$lambda$61$lambda$60(MutableState.this, (String) obj);
                        return LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$77$lambda$76$lambda$75$lambda$61$lambda$60;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComponentsKt.m8437InputTxOutline3o8ze2Q(false, LoginScreen$lambda$25, (Function1) rememberedValue3, Strings.lb_correo, null, m6996getEmailPjHm6EE, false, false, false, null, false, fillMaxWidth$default3, 0, false, m6943getNexteUduSuo3, null, null, composer, 200064, 24624, 112593);
            String LoginScreen$lambda$28 = LoginScreen$lambda$28(mutableState4);
            int m6997getNumberPjHm6EE = KeyboardType.INSTANCE.m6997getNumberPjHm6EE();
            int m6943getNexteUduSuo4 = ImeAction.INSTANCE.m6943getNexteUduSuo();
            Modifier fillMaxWidth$default4 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            PhoneFormat phoneFormat = new PhoneFormat();
            Object rememberedValue4 = composer.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.LoginScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$77$lambda$76$lambda$75$lambda$63$lambda$62;
                        LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$77$lambda$76$lambda$75$lambda$63$lambda$62 = LoginScreenKt.LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$77$lambda$76$lambda$75$lambda$63$lambda$62(MutableState.this, (String) obj);
                        return LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$77$lambda$76$lambda$75$lambda$63$lambda$62;
                    }
                };
                composer.updateRememberedValue(rememberedValue4);
            }
            ComponentsKt.m8437InputTxOutline3o8ze2Q(false, LoginScreen$lambda$28, (Function1) rememberedValue4, Strings.lb_telefono, null, m6997getNumberPjHm6EE, false, false, false, null, false, fillMaxWidth$default4, 10, false, m6943getNexteUduSuo4, null, phoneFormat, composer, 200064, 25008, 42961);
            Modifier fillMaxWidth$default5 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            boolean changedInstance = composer.changedInstance(loginViewModel);
            Object rememberedValue5 = composer.rememberedValue();
            if (changedInstance || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.LoginScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$77$lambda$76$lambda$75$lambda$65$lambda$64;
                        LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$77$lambda$76$lambda$75$lambda$65$lambda$64 = LoginScreenKt.LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$77$lambda$76$lambda$75$lambda$65$lambda$64(LoginViewModel.this);
                        return LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$77$lambda$76$lambda$75$lambda$65$lambda$64;
                    }
                };
                composer.updateRememberedValue(rememberedValue5);
            }
            Modifier m587clickableXHw0xAI$default = ClickableKt.m587clickableXHw0xAI$default(fillMaxWidth$default5, false, null, null, (Function0) rememberedValue5, 7, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m587clickableXHw0xAI$default);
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
            Updater.m3799setimpl(m3792constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3799setimpl(m3792constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m3792constructorimpl.getInserting() || !Intrinsics.areEqual(m3792constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                m3792constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                m3792constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3799setimpl(m3792constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -407735110, "C101@5232L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            String str = LoginScreen$lambda$10(state).getDd() + "/" + LoginScreen$lambda$10(state).getMm() + "/" + LoginScreen$lambda$10(state).getAaaa();
            Modifier weight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            Object rememberedValue6 = composer.rememberedValue();
            if (rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                rememberedValue6 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.LoginScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$77$lambda$76$lambda$75$lambda$70$lambda$67$lambda$66;
                        LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$77$lambda$76$lambda$75$lambda$70$lambda$67$lambda$66 = LoginScreenKt.LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$77$lambda$76$lambda$75$lambda$70$lambda$67$lambda$66((String) obj);
                        return LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$77$lambda$76$lambda$75$lambda$70$lambda$67$lambda$66;
                    }
                };
                composer.updateRememberedValue(rememberedValue6);
            }
            ComponentsKt.m8437InputTxOutline3o8ze2Q(false, str, (Function1) rememberedValue6, Strings.lb_selecciona_fecha_nac, null, 0, false, true, false, null, false, weight$default, 0, false, 0, null, null, composer, 12586374, 0, 128880);
            Painter painterResource = ImageResourcesKt.painterResource(Drawable0_commonMainKt.getIcon_calendar(Res.drawable.INSTANCE), composer, 0);
            Util util = Util.INSTANCE;
            Modifier m553backgroundbw27NRU$default = BackgroundKt.m553backgroundbw27NRU$default(ClipKt.clip(PaddingKt.m1044padding3ABfNKs(SizeKt.m1091size3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(48)), Dp.m7297constructorimpl(4)), RoundedCornerShapeKt.RoundedCornerShape(50)), ColorsApp.INSTANCE.m8377getGray00d7_KjU(), null, 2, null);
            boolean changedInstance2 = composer.changedInstance(loginViewModel);
            Object rememberedValue7 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                rememberedValue7 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.LoginScreenKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$77$lambda$76$lambda$75$lambda$70$lambda$69$lambda$68;
                        LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$77$lambda$76$lambda$75$lambda$70$lambda$69$lambda$68 = LoginScreenKt.LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$77$lambda$76$lambda$75$lambda$70$lambda$69$lambda$68(LoginViewModel.this);
                        return LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$77$lambda$76$lambda$75$lambda$70$lambda$69$lambda$68;
                    }
                };
                composer.updateRememberedValue(rememberedValue7);
            }
            IconKt.m2259Iconww6aTOc(painterResource, (String) null, PaddingKt.m1044padding3ABfNKs(util.onClick(m553backgroundbw27NRU$default, null, (Function0) rememberedValue7, composer, 3072, 1), Dp.m7297constructorimpl(8)), 0L, composer, 48, 8);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            String LoginScreen$lambda$31 = LoginScreen$lambda$31(mutableState5);
            int m6999getPasswordPjHm6EE = KeyboardType.INSTANCE.m6999getPasswordPjHm6EE();
            int m6941getDoneeUduSuo = ImeAction.INSTANCE.m6941getDoneeUduSuo();
            Modifier fillMaxWidth$default6 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Object rememberedValue8 = composer.rememberedValue();
            if (rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                rememberedValue8 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.LoginScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$77$lambda$76$lambda$75$lambda$72$lambda$71;
                        LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$77$lambda$76$lambda$75$lambda$72$lambda$71 = LoginScreenKt.LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$77$lambda$76$lambda$75$lambda$72$lambda$71(MutableState.this, (String) obj);
                        return LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$77$lambda$76$lambda$75$lambda$72$lambda$71;
                    }
                };
                composer.updateRememberedValue(rememberedValue8);
            }
            ComponentsKt.m8437InputTxOutline3o8ze2Q(false, LoginScreen$lambda$31, (Function1) rememberedValue8, Strings.lb_password, ComposableSingletons$LoginScreenKt.INSTANCE.m8263getLambda$169375729$composeApp_release(), m6999getPasswordPjHm6EE, true, false, false, null, true, fillMaxWidth$default6, 0, false, m6941getDoneeUduSuo, null, null, composer, 1797504, 24630, 111489);
            String LoginScreen$lambda$34 = LoginScreen$lambda$34(mutableState6);
            int m6999getPasswordPjHm6EE2 = KeyboardType.INSTANCE.m6999getPasswordPjHm6EE();
            Modifier fillMaxWidth$default7 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            int m6941getDoneeUduSuo2 = ImeAction.INSTANCE.m6941getDoneeUduSuo();
            Object rememberedValue9 = composer.rememberedValue();
            if (rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                rememberedValue9 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.LoginScreenKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$77$lambda$76$lambda$75$lambda$74$lambda$73;
                        LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$77$lambda$76$lambda$75$lambda$74$lambda$73 = LoginScreenKt.LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$77$lambda$76$lambda$75$lambda$74$lambda$73(MutableState.this, (String) obj);
                        return LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$77$lambda$76$lambda$75$lambda$74$lambda$73;
                    }
                };
                composer.updateRememberedValue(rememberedValue9);
            }
            ComponentsKt.m8437InputTxOutline3o8ze2Q(false, LoginScreen$lambda$34, (Function1) rememberedValue9, "Confirma contraseña", ComposableSingletons$LoginScreenKt.INSTANCE.getLambda$719587984$composeApp_release(), m6999getPasswordPjHm6EE2, true, false, false, null, true, fillMaxWidth$default7, 0, false, m6941getDoneeUduSuo2, null, null, composer, 1797504, 24630, 111489);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$77$lambda$76$lambda$75$lambda$57$lambda$56(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$77$lambda$76$lambda$75$lambda$59$lambda$58(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$77$lambda$76$lambda$75$lambda$61$lambda$60(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$77$lambda$76$lambda$75$lambda$63$lambda$62(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$77$lambda$76$lambda$75$lambda$65$lambda$64(LoginViewModel loginViewModel) {
        loginViewModel.showDatePicker(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$77$lambda$76$lambda$75$lambda$70$lambda$67$lambda$66(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$77$lambda$76$lambda$75$lambda$70$lambda$69$lambda$68(LoginViewModel loginViewModel) {
        loginViewModel.showDatePicker(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$77$lambda$76$lambda$75$lambda$72$lambda$71(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$77$lambda$76$lambda$75$lambda$74$lambda$73(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LoginScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$78(MutableState mutableState) {
        LoginScreen$lambda$15(mutableState, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LoginScreen$lambda$91$lambda$90(LoginViewModel loginViewModel) {
        loginViewModel.showDatePicker(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LoginScreen$lambda$93$lambda$92(LoginViewModel loginViewModel, Long l) {
        loginViewModel.onDateSelected(l);
        loginViewModel.showDatePicker(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LoginState LoginScreen$lambda$10(State<LoginState> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UserState LoginScreen$lambda$11(State<UserState> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AppUiState LoginScreen$lambda$12(State<AppUiState> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int LoginScreen$lambda$16(State<Integer> state) {
        return state.getValue().intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String LoginScreen$lambda$17(State<String> state) {
        return state.getValue();
    }
}
