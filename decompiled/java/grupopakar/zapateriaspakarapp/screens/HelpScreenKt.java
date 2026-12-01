package com.grupopakar.zapateriaspakarapp.screens;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Modifier;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.InitializerViewModelFactoryBuilder;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import androidx.lifecycle.viewmodel.compose.ViewModelKt;
import com.grupopakar.zapateriaspakarapp.models.UserModel;
import com.grupopakar.zapateriaspakarapp.ui.components.ChatComponentsKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ScreenContainerKt;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import com.grupopakar.zapateriaspakarapp.viewmodel.NavigationViewModel;
import com.grupopakar.zapateriaspakarapp.viewmodel.UserState;
import com.grupopakar.zapateriaspakarapp.viewmodel.UserViewModel;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: HelpScreen.kt */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001a3\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tH\u0007¢\u0006\u0002\u0010\n¨\u0006\u000b²\u0006\n\u0010\f\u001a\u00020\rX\u008a\u0084\u0002²\u0006\n\u0010\u000e\u001a\u00020\u000fX\u008a\u008e\u0002²\u0006\n\u0010\u0010\u001a\u00020\u0011X\u008a\u008e\u0002²\u0006\n\u0010\u0012\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\n\u0010\u0013\u001a\u00020\u000fX\u008a\u0084\u0002²\u0006\n\u0010\u0014\u001a\u00020\u000fX\u008a\u0084\u0002"}, d2 = {"HelpScreen", "", "navigationViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;", "userViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/UserViewModel;", "conexion", "", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;Lcom/grupopakar/zapateriaspakarapp/viewmodel/UserViewModel;ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "composeApp_release", "state", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/UserState;", "input", "", "numeroPregunta", "", "showWriting", "initial", "color"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class HelpScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HelpScreen$lambda$34(NavigationViewModel navigationViewModel, UserViewModel userViewModel, boolean z, Modifier modifier, int i, int i2, Composer composer, int i3) {
        HelpScreen(navigationViewModel, userViewModel, z, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UserViewModel HelpScreen$lambda$1$lambda$0(CreationExtras viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        return new UserViewModel();
    }

    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v3, types: [boolean, int] */
    public static final void HelpScreen(final NavigationViewModel navigationViewModel, UserViewModel userViewModel, boolean z, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        final UserViewModel userViewModel2;
        boolean z2;
        Modifier modifier2;
        final Modifier modifier3;
        final boolean z3;
        boolean z4;
        UserViewModel userViewModel3;
        Modifier modifier4;
        UserViewModel userViewModel4;
        boolean z5;
        CreationExtras.Empty empty;
        ?? r9;
        int i4;
        int i5;
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Composer startRestartGroup = composer.startRestartGroup(2014592418);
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
        int i6 = i2 & 4;
        if (i6 != 0) {
            i3 |= 384;
            z2 = z;
        } else {
            z2 = z;
            if ((i & 384) == 0) {
                i3 |= startRestartGroup.changed(z2) ? 256 : 128;
            }
        }
        int i7 = i2 & 8;
        if (i7 != 0) {
            i3 |= 3072;
            modifier2 = modifier;
        } else {
            modifier2 = modifier;
            if ((i & 3072) == 0) {
                i3 |= startRestartGroup.changed(modifier2) ? 2048 : 1024;
            }
        }
        int i8 = i3;
        if (startRestartGroup.shouldExecute((i8 & 1171) != 1170, i8 & 1)) {
            startRestartGroup.startDefaults();
            if ((i & 1) == 0 || startRestartGroup.getDefaultsInvalid()) {
                if ((i2 & 2) != 0) {
                    Object rememberedValue = startRestartGroup.rememberedValue();
                    if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.HelpScreenKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                UserViewModel HelpScreen$lambda$1$lambda$0;
                                HelpScreen$lambda$1$lambda$0 = HelpScreenKt.HelpScreen$lambda$1$lambda$0((CreationExtras) obj);
                                return HelpScreen$lambda$1$lambda$0;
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
                    KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(UserViewModel.class);
                    InitializerViewModelFactoryBuilder initializerViewModelFactoryBuilder = new InitializerViewModelFactoryBuilder();
                    initializerViewModelFactoryBuilder.addInitializer(Reflection.getOrCreateKotlinClass(UserViewModel.class), function1);
                    ViewModelProvider.Factory build = initializerViewModelFactoryBuilder.build();
                    if (current instanceof HasDefaultViewModelProviderFactory) {
                        empty = ((HasDefaultViewModelProviderFactory) current).getDefaultViewModelCreationExtras();
                    } else {
                        empty = CreationExtras.Empty.INSTANCE;
                    }
                    z4 = false;
                    ViewModel viewModel = ViewModelKt.viewModel((KClass<ViewModel>) orCreateKotlinClass, current, (String) null, build, empty, startRestartGroup, 0, 0);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    userViewModel3 = (UserViewModel) viewModel;
                    i8 &= -113;
                } else {
                    z4 = false;
                    userViewModel3 = userViewModel2;
                }
                if (i6 != 0) {
                    z2 = true;
                }
                if (i7 != 0) {
                    userViewModel4 = userViewModel3;
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier;
                    userViewModel4 = userViewModel3;
                }
                z5 = z2;
                r9 = z4;
            } else {
                startRestartGroup.skipToGroupEnd();
                if ((i2 & 2) != 0) {
                    i8 &= -113;
                }
                userViewModel4 = userViewModel2;
                modifier4 = modifier2;
                z5 = z2;
                r9 = 0;
            }
            int i9 = i8;
            startRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2014592418, i9, -1, "com.grupopakar.zapateriaspakarapp.screens.HelpScreen (HelpScreen.kt:36)");
            }
            final State collectAsState = SnapshotStateKt.collectAsState(userViewModel4.getState(), null, startRestartGroup, r9, 1);
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            final MutableState mutableState = (MutableState) rememberedValue2;
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = SnapshotStateKt.mutableStateListOf();
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            final SnapshotStateList snapshotStateList = (SnapshotStateList) rememberedValue3;
            Object rememberedValue4 = startRestartGroup.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                i4 = 2;
                rememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Integer.valueOf((int) r9), null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue4);
            } else {
                i4 = 2;
            }
            final MutableState mutableState2 = (MutableState) rememberedValue4;
            Object rememberedValue5 = startRestartGroup.rememberedValue();
            if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf((boolean) r9), null, i4, null);
                startRestartGroup.updateRememberedValue(rememberedValue5);
            }
            final MutableState mutableState3 = (MutableState) rememberedValue5;
            Object rememberedValue6 = startRestartGroup.rememberedValue();
            if (rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                rememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(UserModel.INSTANCE.getNameInitial(), null, i4, null);
                startRestartGroup.updateRememberedValue(rememberedValue6);
            }
            final MutableState mutableState4 = (MutableState) rememberedValue6;
            Object rememberedValue7 = startRestartGroup.rememberedValue();
            if (rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                rememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(UserModel.INSTANCE.getColorFav(), null, i4, null);
                startRestartGroup.updateRememberedValue(rememberedValue7);
            }
            final MutableState mutableState5 = (MutableState) rememberedValue7;
            final LazyListState rememberLazyListState = LazyListStateKt.rememberLazyListState(r9, r9, startRestartGroup, r9, 3);
            final List<Pair<Integer, String>> question = Strings.INSTANCE.getQuestion();
            StringBuilder sb = new StringBuilder(Strings.mensaje_primer_msj_chat);
            Iterator<T> it = question.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                sb.append(((Number) pair.component1()).intValue() + ". " + ((String) pair.component2()) + "\n");
            }
            String sb2 = sb.toString();
            Unit unit = Unit.INSTANCE;
            boolean changed = startRestartGroup.changed(sb2);
            HelpScreenKt$HelpScreen$2$1 rememberedValue8 = startRestartGroup.rememberedValue();
            if (changed || rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                rememberedValue8 = new HelpScreenKt$HelpScreen$2$1(snapshotStateList, sb2, null);
                startRestartGroup.updateRememberedValue(rememberedValue8);
            }
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue8, startRestartGroup, 6);
            Object rememberedValue9 = startRestartGroup.rememberedValue();
            if (rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                rememberedValue9 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.HelpScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit2;
                        unit2 = Unit.INSTANCE;
                        return unit2;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue9);
            }
            final UserViewModel userViewModel5 = userViewModel4;
            ScreenContainerKt.ScreenContainer(modifier4, z5, false, (Function0) rememberedValue9, ComposableLambdaKt.rememberComposableLambda(-422851880, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.HelpScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit HelpScreen$lambda$33;
                    HelpScreen$lambda$33 = HelpScreenKt.HelpScreen$lambda$33(LazyListState.this, snapshotStateList, question, userViewModel5, navigationViewModel, collectAsState, mutableState4, mutableState5, mutableState3, mutableState, mutableState2, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return HelpScreen$lambda$33;
                }
            }, startRestartGroup, 54), startRestartGroup, ((i9 >> 9) & 14) | 27648 | ((i9 >> 3) & 112), 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            userViewModel2 = userViewModel4;
            z3 = z5;
            modifier3 = modifier4;
        } else {
            startRestartGroup.skipToGroupEnd();
            modifier3 = modifier;
            z3 = z2;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.HelpScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit HelpScreen$lambda$34;
                    HelpScreen$lambda$34 = HelpScreenKt.HelpScreen$lambda$34(NavigationViewModel.this, userViewModel2, z3, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return HelpScreen$lambda$34;
                }
            });
        }
    }

    private static final String HelpScreen$lambda$4(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int HelpScreen$lambda$8(MutableState<Integer> mutableState) {
        return mutableState.getValue().intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void HelpScreen$lambda$9(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    private static final boolean HelpScreen$lambda$11(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void HelpScreen$lambda$12(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String HelpScreen$lambda$14(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String HelpScreen$lambda$16(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HelpScreen$lambda$33(LazyListState lazyListState, final SnapshotStateList snapshotStateList, final List list, final UserViewModel userViewModel, final NavigationViewModel navigationViewModel, State state, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, final MutableState mutableState4, final MutableState mutableState5, ColumnScope ScreenContainer, Composer composer, int i) {
        int i2;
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
                ComposerKt.traceEventStart(-422851880, i2, -1, "com.grupopakar.zapateriaspakarapp.screens.HelpScreen.<anonymous> (HelpScreen.kt:65)");
            }
            Modifier weight$default = ColumnScope.weight$default(ScreenContainer, Modifier.INSTANCE, 1.0f, false, 2, null);
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.HelpScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit HelpScreen$lambda$33$lambda$24$lambda$23;
                        HelpScreen$lambda$33$lambda$24$lambda$23 = HelpScreenKt.HelpScreen$lambda$33$lambda$24$lambda$23(SnapshotStateList.this, mutableState, mutableState2, (LazyListScope) obj);
                        return HelpScreen$lambda$33$lambda$24$lambda$23;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            LazyDslKt.LazyColumn(weight$default, lazyListState, null, false, null, null, null, false, null, (Function1) rememberedValue, composer, 805306368, 508);
            Integer valueOf = Integer.valueOf(snapshotStateList.size());
            boolean changed = composer.changed(lazyListState);
            HelpScreenKt$HelpScreen$4$2$1 rememberedValue2 = composer.rememberedValue();
            if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new HelpScreenKt$HelpScreen$4$2$1(lazyListState, snapshotStateList, null);
                composer.updateRememberedValue(rememberedValue2);
            }
            EffectsKt.LaunchedEffect(valueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue2, composer, 0);
            if (!HelpScreen$lambda$11(mutableState3)) {
                composer.startReplaceGroup(-43872982);
            } else {
                composer.startReplaceGroup(-40725645);
                ComponentsKt.AnimatedTypingDots(HelpScreen$lambda$11(mutableState3), composer, 0);
            }
            composer.endReplaceGroup();
            String HelpScreen$lambda$4 = HelpScreen$lambda$4(mutableState4);
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.HelpScreenKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit HelpScreen$lambda$33$lambda$27$lambda$26;
                        HelpScreen$lambda$33$lambda$27$lambda$26 = HelpScreenKt.HelpScreen$lambda$33$lambda$27$lambda$26(MutableState.this, (String) obj);
                        return HelpScreen$lambda$33$lambda$27$lambda$26;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            Function1 function1 = (Function1) rememberedValue3;
            boolean changedInstance = composer.changedInstance(list) | composer.changedInstance(userViewModel) | composer.changedInstance(navigationViewModel);
            Object rememberedValue4 = composer.rememberedValue();
            if (changedInstance || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                Function1 function12 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.HelpScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit HelpScreen$lambda$33$lambda$30$lambda$29;
                        HelpScreen$lambda$33$lambda$30$lambda$29 = HelpScreenKt.HelpScreen$lambda$33$lambda$30$lambda$29(list, snapshotStateList, userViewModel, navigationViewModel, mutableState5, mutableState3, mutableState4, (String) obj);
                        return HelpScreen$lambda$33$lambda$30$lambda$29;
                    }
                };
                composer.updateRememberedValue(function12);
                rememberedValue4 = function12;
            }
            ChatComponentsKt.InputChat(HelpScreen$lambda$4, function1, (Function1) rememberedValue4, composer, 48);
            Integer valueOf2 = Integer.valueOf(HelpScreen$lambda$8(mutableState5));
            HelpScreenKt$HelpScreen$4$5$1 rememberedValue5 = composer.rememberedValue();
            if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new HelpScreenKt$HelpScreen$4$5$1(snapshotStateList, mutableState5, mutableState3, null);
                composer.updateRememberedValue(rememberedValue5);
            }
            EffectsKt.LaunchedEffect(valueOf2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue5, composer, 0);
            String responseChat = HelpScreen$lambda$2(state).getResponseChat();
            boolean changed2 = composer.changed(state);
            HelpScreenKt$HelpScreen$4$6$1 rememberedValue6 = composer.rememberedValue();
            if (changed2 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                rememberedValue6 = new HelpScreenKt$HelpScreen$4$6$1(snapshotStateList, state, mutableState3, null);
                composer.updateRememberedValue(rememberedValue6);
            }
            EffectsKt.LaunchedEffect(responseChat, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue6, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HelpScreen$lambda$33$lambda$24$lambda$23(final SnapshotStateList snapshotStateList, final MutableState mutableState, final MutableState mutableState2, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.items$default(LazyColumn, snapshotStateList.size(), null, null, ComposableLambdaKt.composableLambdaInstance(1378242298, true, new Function4() { // from class: com.grupopakar.zapateriaspakarapp.screens.HelpScreenKt$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit HelpScreen$lambda$33$lambda$24$lambda$23$lambda$22;
                HelpScreen$lambda$33$lambda$24$lambda$23$lambda$22 = HelpScreenKt.HelpScreen$lambda$33$lambda$24$lambda$23$lambda$22(SnapshotStateList.this, mutableState, mutableState2, (LazyItemScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                return HelpScreen$lambda$33$lambda$24$lambda$23$lambda$22;
            }
        }), 6, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HelpScreen$lambda$33$lambda$24$lambda$23$lambda$22(SnapshotStateList snapshotStateList, MutableState mutableState, MutableState mutableState2, LazyItemScope items, int i, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(items, "$this$items");
        if ((i2 & 48) == 0) {
            i2 |= composer.changed(i) ? 32 : 16;
        }
        if (!composer.shouldExecute((i2 & 145) != 144, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1378242298, i2, -1, "com.grupopakar.zapateriaspakarapp.screens.HelpScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HelpScreen.kt:67)");
            }
            Pair pair = (Pair) snapshotStateList.get(i);
            boolean booleanValue = ((Boolean) pair.component1()).booleanValue();
            String str = (String) pair.component2();
            if (booleanValue) {
                composer.startReplaceGroup(-670940827);
                ChatComponentsKt.ItemChatQuestion(str, HelpScreen$lambda$14(mutableState), HelpScreen$lambda$16(mutableState2), composer, 0);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-670837721);
                ChatComponentsKt.ItemChatResponse(str, composer, 0);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HelpScreen$lambda$33$lambda$27$lambda$26(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HelpScreen$lambda$33$lambda$30$lambda$29(List list, SnapshotStateList snapshotStateList, UserViewModel userViewModel, NavigationViewModel navigationViewModel, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, String message) {
        Object obj;
        Intrinsics.checkNotNullParameter(message, "message");
        Integer intOrNull = StringsKt.toIntOrNull(message);
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            int intValue = ((Number) ((Pair) obj).getFirst()).intValue();
            if (intOrNull != null && intValue == intOrNull.intValue()) {
                break;
            }
        }
        Pair pair = (Pair) obj;
        String str = pair != null ? (String) pair.getSecond() : null;
        if (str != null) {
            Boolean.valueOf(snapshotStateList.add(TuplesKt.to(true, str)));
        } else {
            snapshotStateList.add(TuplesKt.to(true, message));
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new HelpScreenKt$HelpScreen$4$4$1$1(userViewModel, navigationViewModel, message, null), 3, null);
        }
        HelpScreen$lambda$9(mutableState, intOrNull != null ? intOrNull.intValue() : 0);
        HelpScreen$lambda$12(mutableState2, true);
        mutableState3.setValue("");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UserState HelpScreen$lambda$2(State<UserState> state) {
        return state.getValue();
    }
}
