package com.grupopakar.zapateriaspakarapp.screens;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.RowKt;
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
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import com.grupopakar.zapateriaspakarapp.ui.UtilComposeKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import com.grupopakar.zapateriaspakarapp.viewmodel.NavigationViewModel;
import com.grupopakar.zapateriaspakarapp.viewmodel.UserViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: LoginScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.screens.LoginScreenKt$LoginScreen$8$1", f = "LoginScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class LoginScreenKt$LoginScreen$8$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<String> $email$delegate;
    final /* synthetic */ NavigationViewModel $navigationViewModel;
    final /* synthetic */ MutableState<String> $pass$delegate;
    final /* synthetic */ MutableState<String> $passConfirm$delegate;
    final /* synthetic */ MutableState<Boolean> $showRecoveryPass$delegate;
    final /* synthetic */ MutableState<Boolean> $tokenExist$delegate;
    final /* synthetic */ MutableState<String> $tokenRecovery$delegate;
    final /* synthetic */ UserViewModel $userViewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LoginScreenKt$LoginScreen$8$1(NavigationViewModel navigationViewModel, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, UserViewModel userViewModel, MutableState<String> mutableState3, MutableState<String> mutableState4, MutableState<String> mutableState5, MutableState<String> mutableState6, Continuation<? super LoginScreenKt$LoginScreen$8$1> continuation) {
        super(2, continuation);
        this.$navigationViewModel = navigationViewModel;
        this.$showRecoveryPass$delegate = mutableState;
        this.$tokenExist$delegate = mutableState2;
        this.$userViewModel = userViewModel;
        this.$tokenRecovery$delegate = mutableState3;
        this.$email$delegate = mutableState4;
        this.$pass$delegate = mutableState5;
        this.$passConfirm$delegate = mutableState6;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoginScreenKt$LoginScreen$8$1(this.$navigationViewModel, this.$showRecoveryPass$delegate, this.$tokenExist$delegate, this.$userViewModel, this.$tokenRecovery$delegate, this.$email$delegate, this.$pass$delegate, this.$passConfirm$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LoginScreenKt$LoginScreen$8$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean LoginScreen$lambda$14;
        boolean LoginScreen$lambda$40;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            LoginScreen$lambda$14 = LoginScreenKt.LoginScreen$lambda$14(this.$showRecoveryPass$delegate);
            if (LoginScreen$lambda$14) {
                NavigationViewModel navigationViewModel = this.$navigationViewModel;
                LoginScreen$lambda$40 = LoginScreenKt.LoginScreen$lambda$40(this.$tokenExist$delegate);
                String str = LoginScreen$lambda$40 ? Strings.titulo_recupera_password : Strings.titulo_solicita_token;
                final UserViewModel userViewModel = this.$userViewModel;
                final NavigationViewModel navigationViewModel2 = this.$navigationViewModel;
                final MutableState<Boolean> mutableState = this.$tokenExist$delegate;
                final MutableState<String> mutableState2 = this.$tokenRecovery$delegate;
                final MutableState<String> mutableState3 = this.$email$delegate;
                final MutableState<String> mutableState4 = this.$pass$delegate;
                final MutableState<String> mutableState5 = this.$passConfirm$delegate;
                final MutableState<Boolean> mutableState6 = this.$showRecoveryPass$delegate;
                Function0 function0 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.LoginScreenKt$LoginScreen$8$1$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit invokeSuspend$lambda$0;
                        invokeSuspend$lambda$0 = LoginScreenKt$LoginScreen$8$1.invokeSuspend$lambda$0(UserViewModel.this, navigationViewModel2, mutableState, mutableState2, mutableState3, mutableState4, mutableState5, mutableState6);
                        return invokeSuspend$lambda$0;
                    }
                };
                final NavigationViewModel navigationViewModel3 = this.$navigationViewModel;
                final MutableState<Boolean> mutableState7 = this.$showRecoveryPass$delegate;
                Function0 function02 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.LoginScreenKt$LoginScreen$8$1$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit invokeSuspend$lambda$1;
                        invokeSuspend$lambda$1 = LoginScreenKt$LoginScreen$8$1.invokeSuspend$lambda$1(NavigationViewModel.this, mutableState7);
                        return invokeSuspend$lambda$1;
                    }
                };
                final MutableState<String> mutableState8 = this.$email$delegate;
                final MutableState<Boolean> mutableState9 = this.$tokenExist$delegate;
                final MutableState<String> mutableState10 = this.$tokenRecovery$delegate;
                final MutableState<String> mutableState11 = this.$pass$delegate;
                final MutableState<String> mutableState12 = this.$passConfirm$delegate;
                NavigationViewModel.showDialog$default(navigationViewModel, str, false, false, false, function0, function02, ComposableLambdaKt.composableLambdaInstance(2070783842, true, new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.LoginScreenKt$LoginScreen$8$1$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        Unit invokeSuspend$lambda$13;
                        invokeSuspend$lambda$13 = LoginScreenKt$LoginScreen$8$1.invokeSuspend$lambda$13(MutableState.this, mutableState9, mutableState10, mutableState11, mutableState12, (Composer) obj2, ((Integer) obj3).intValue());
                        return invokeSuspend$lambda$13;
                    }
                }), 14, null);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(UserViewModel userViewModel, NavigationViewModel navigationViewModel, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, MutableState mutableState6) {
        boolean LoginScreen$lambda$40;
        String LoginScreen$lambda$25;
        String LoginScreen$lambda$37;
        String LoginScreen$lambda$252;
        String LoginScreen$lambda$31;
        String LoginScreen$lambda$34;
        LoginScreen$lambda$40 = LoginScreenKt.LoginScreen$lambda$40(mutableState);
        if (LoginScreen$lambda$40) {
            LoginScreen$lambda$37 = LoginScreenKt.LoginScreen$lambda$37(mutableState2);
            LoginScreen$lambda$252 = LoginScreenKt.LoginScreen$lambda$25(mutableState3);
            LoginScreen$lambda$31 = LoginScreenKt.LoginScreen$lambda$31(mutableState4);
            LoginScreen$lambda$34 = LoginScreenKt.LoginScreen$lambda$34(mutableState5);
            userViewModel.validateRecoveryPass(navigationViewModel, LoginScreen$lambda$37, LoginScreen$lambda$252, LoginScreen$lambda$31, LoginScreen$lambda$34);
        } else {
            LoginScreen$lambda$25 = LoginScreenKt.LoginScreen$lambda$25(mutableState3);
            userViewModel.recoverPassword(navigationViewModel, LoginScreen$lambda$25);
        }
        LoginScreenKt.LoginScreen$lambda$15(mutableState6, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$1(NavigationViewModel navigationViewModel, MutableState mutableState) {
        navigationViewModel.hideDialog();
        LoginScreenKt.LoginScreen$lambda$15(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$13(final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, final MutableState mutableState4, final MutableState mutableState5, Composer composer, int i) {
        String LoginScreen$lambda$25;
        boolean LoginScreen$lambda$40;
        boolean LoginScreen$lambda$402;
        String LoginScreen$lambda$37;
        String LoginScreen$lambda$31;
        String LoginScreen$lambda$34;
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2070783842, i, -1, "com.grupopakar.zapateriaspakarapp.screens.LoginScreen.<anonymous>.<anonymous>.<anonymous> (LoginScreen.kt:492)");
            }
            LoginScreen$lambda$25 = LoginScreenKt.LoginScreen$lambda$25(mutableState);
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.LoginScreenKt$LoginScreen$8$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit invokeSuspend$lambda$13$lambda$3$lambda$2;
                        invokeSuspend$lambda$13$lambda$3$lambda$2 = LoginScreenKt$LoginScreen$8$1.invokeSuspend$lambda$13$lambda$3$lambda$2(MutableState.this, (String) obj);
                        return invokeSuspend$lambda$13$lambda$3$lambda$2;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComponentsKt.m8437InputTxOutline3o8ze2Q(false, LoginScreen$lambda$25, (Function1) rememberedValue, Strings.lb_correo, null, KeyboardType.INSTANCE.m7001getTextPjHm6EE(), false, false, false, null, false, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0, false, 0, null, null, composer, 200064, 48, 128977);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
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
            LoginScreen$lambda$40 = LoginScreenKt.LoginScreen$lambda$40(mutableState2);
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.LoginScreenKt$LoginScreen$8$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit invokeSuspend$lambda$13$lambda$6$lambda$5$lambda$4;
                        invokeSuspend$lambda$13$lambda$6$lambda$5$lambda$4 = LoginScreenKt$LoginScreen$8$1.invokeSuspend$lambda$13$lambda$6$lambda$5$lambda$4(MutableState.this, ((Boolean) obj).booleanValue());
                        return invokeSuspend$lambda$13$lambda$6$lambda$5$lambda$4;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            CheckboxKt.Checkbox(LoginScreen$lambda$40, (Function1) rememberedValue2, null, false, UtilComposeKt.checkboxColors(composer, 0), null, composer, 48, 44);
            TextKt.m2803Text4IGK_g(Strings.lb_tengo_token, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 6, 0, 131070);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            LoginScreen$lambda$402 = LoginScreenKt.LoginScreen$lambda$40(mutableState2);
            if (LoginScreen$lambda$402) {
                composer.startReplaceGroup(2106895215);
                LoginScreen$lambda$37 = LoginScreenKt.LoginScreen$lambda$37(mutableState3);
                Object rememberedValue3 = composer.rememberedValue();
                if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.LoginScreenKt$LoginScreen$8$1$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit invokeSuspend$lambda$13$lambda$8$lambda$7;
                            invokeSuspend$lambda$13$lambda$8$lambda$7 = LoginScreenKt$LoginScreen$8$1.invokeSuspend$lambda$13$lambda$8$lambda$7(MutableState.this, (String) obj);
                            return invokeSuspend$lambda$13$lambda$8$lambda$7;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue3);
                }
                ComponentsKt.m8437InputTxOutline3o8ze2Q(false, LoginScreen$lambda$37, (Function1) rememberedValue3, Strings.lb_token, null, KeyboardType.INSTANCE.m7001getTextPjHm6EE(), false, false, false, null, false, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0, false, 0, null, null, composer, 200064, 48, 128977);
                LoginScreen$lambda$31 = LoginScreenKt.LoginScreen$lambda$31(mutableState4);
                int m6999getPasswordPjHm6EE = KeyboardType.INSTANCE.m6999getPasswordPjHm6EE();
                Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Object rememberedValue4 = composer.rememberedValue();
                if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue4 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.LoginScreenKt$LoginScreen$8$1$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit invokeSuspend$lambda$13$lambda$10$lambda$9;
                            invokeSuspend$lambda$13$lambda$10$lambda$9 = LoginScreenKt$LoginScreen$8$1.invokeSuspend$lambda$13$lambda$10$lambda$9(MutableState.this, (String) obj);
                            return invokeSuspend$lambda$13$lambda$10$lambda$9;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue4);
                }
                ComponentsKt.m8437InputTxOutline3o8ze2Q(false, LoginScreen$lambda$31, (Function1) rememberedValue4, Strings.lb_password, ComposableSingletons$LoginScreenKt.INSTANCE.getLambda$1262811129$composeApp_release(), m6999getPasswordPjHm6EE, true, false, false, null, true, fillMaxWidth$default, 0, false, 0, null, null, composer, 1797504, 54, 127873);
                LoginScreen$lambda$34 = LoginScreenKt.LoginScreen$lambda$34(mutableState5);
                int m6999getPasswordPjHm6EE2 = KeyboardType.INSTANCE.m6999getPasswordPjHm6EE();
                Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Object rememberedValue5 = composer.rememberedValue();
                if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue5 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.LoginScreenKt$LoginScreen$8$1$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit invokeSuspend$lambda$13$lambda$12$lambda$11;
                            invokeSuspend$lambda$13$lambda$12$lambda$11 = LoginScreenKt$LoginScreen$8$1.invokeSuspend$lambda$13$lambda$12$lambda$11(MutableState.this, (String) obj);
                            return invokeSuspend$lambda$13$lambda$12$lambda$11;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue5);
                }
                ComponentsKt.m8437InputTxOutline3o8ze2Q(false, LoginScreen$lambda$34, (Function1) rememberedValue5, "Confirma contraseña", ComposableSingletons$LoginScreenKt.INSTANCE.getLambda$804175610$composeApp_release(), m6999getPasswordPjHm6EE2, true, false, false, null, true, fillMaxWidth$default2, 0, false, 0, null, null, composer, 1797504, 54, 127873);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(2081920096);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$13$lambda$3$lambda$2(MutableState mutableState, String str) {
        mutableState.setValue(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$13$lambda$6$lambda$5$lambda$4(MutableState mutableState, boolean z) {
        LoginScreenKt.LoginScreen$lambda$41(mutableState, z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$13$lambda$8$lambda$7(MutableState mutableState, String str) {
        mutableState.setValue(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$13$lambda$10$lambda$9(MutableState mutableState, String str) {
        mutableState.setValue(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$13$lambda$12$lambda$11(MutableState mutableState, String str) {
        mutableState.setValue(str);
        return Unit.INSTANCE;
    }
}
