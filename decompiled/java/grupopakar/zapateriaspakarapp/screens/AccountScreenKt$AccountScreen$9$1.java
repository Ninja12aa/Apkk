package com.grupopakar.zapateriaspakarapp.screens;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.grupopakar.zapateriaspakarapp.dto.UserGeneralDTO;
import com.grupopakar.zapateriaspakarapp.enums.UserGender;
import com.grupopakar.zapateriaspakarapp.viewmodel.UserState;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AccountScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.screens.AccountScreenKt$AccountScreen$9$1", f = "AccountScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class AccountScreenKt$AccountScreen$9$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<String> $aaaa$delegate;
    final /* synthetic */ MutableState<String> $apellidos$delegate;
    final /* synthetic */ MutableState<String> $correo$delegate;
    final /* synthetic */ MutableState<String> $cp$delegate;
    final /* synthetic */ MutableState<String> $dd$delegate;
    final /* synthetic */ MutableState<String> $genero$delegate;
    final /* synthetic */ MutableState<String> $mm$delegate;
    final /* synthetic */ MutableState<String> $nombre$delegate;
    final /* synthetic */ MutableState<String> $rfc$delegate;
    final /* synthetic */ State<UserState> $stateUser$delegate;
    final /* synthetic */ MutableState<String> $telefono$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AccountScreenKt$AccountScreen$9$1(State<UserState> state, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4, MutableState<String> mutableState5, MutableState<String> mutableState6, MutableState<String> mutableState7, MutableState<String> mutableState8, MutableState<String> mutableState9, MutableState<String> mutableState10, Continuation<? super AccountScreenKt$AccountScreen$9$1> continuation) {
        super(2, continuation);
        this.$stateUser$delegate = state;
        this.$nombre$delegate = mutableState;
        this.$apellidos$delegate = mutableState2;
        this.$dd$delegate = mutableState3;
        this.$mm$delegate = mutableState4;
        this.$aaaa$delegate = mutableState5;
        this.$telefono$delegate = mutableState6;
        this.$rfc$delegate = mutableState7;
        this.$correo$delegate = mutableState8;
        this.$genero$delegate = mutableState9;
        this.$cp$delegate = mutableState10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AccountScreenKt$AccountScreen$9$1(this.$stateUser$delegate, this.$nombre$delegate, this.$apellidos$delegate, this.$dd$delegate, this.$mm$delegate, this.$aaaa$delegate, this.$telefono$delegate, this.$rfc$delegate, this.$correo$delegate, this.$genero$delegate, this.$cp$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AccountScreenKt$AccountScreen$9$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        UserState AccountScreen$lambda$5;
        UserState AccountScreen$lambda$52;
        UserState AccountScreen$lambda$53;
        UserState AccountScreen$lambda$54;
        UserState AccountScreen$lambda$55;
        UserState AccountScreen$lambda$56;
        UserState AccountScreen$lambda$57;
        UserState AccountScreen$lambda$58;
        UserState AccountScreen$lambda$59;
        String codigoPostal;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            AccountScreen$lambda$5 = AccountScreenKt.AccountScreen$lambda$5(this.$stateUser$delegate);
            if (AccountScreen$lambda$5.getUserGeneral() != null) {
                MutableState<String> mutableState = this.$nombre$delegate;
                AccountScreen$lambda$52 = AccountScreenKt.AccountScreen$lambda$5(this.$stateUser$delegate);
                UserGeneralDTO userGeneral = AccountScreen$lambda$52.getUserGeneral();
                Intrinsics.checkNotNull(userGeneral);
                mutableState.setValue(userGeneral.getNombre());
                MutableState<String> mutableState2 = this.$apellidos$delegate;
                AccountScreen$lambda$53 = AccountScreenKt.AccountScreen$lambda$5(this.$stateUser$delegate);
                UserGeneralDTO userGeneral2 = AccountScreen$lambda$53.getUserGeneral();
                Intrinsics.checkNotNull(userGeneral2);
                mutableState2.setValue(userGeneral2.getApellido());
                AccountScreen$lambda$54 = AccountScreenKt.AccountScreen$lambda$5(this.$stateUser$delegate);
                UserGeneralDTO userGeneral3 = AccountScreen$lambda$54.getUserGeneral();
                Intrinsics.checkNotNull(userGeneral3);
                List split$default = StringsKt.split$default((CharSequence) userGeneral3.getFechaNacimiento(), new String[]{"/"}, false, 0, 6, (Object) null);
                MutableState<String> mutableState3 = this.$dd$delegate;
                String str = (String) CollectionsKt.getOrNull(split$default, 0);
                String str2 = "";
                if (str == null) {
                    str = "";
                }
                mutableState3.setValue(str);
                MutableState<String> mutableState4 = this.$mm$delegate;
                String str3 = (String) CollectionsKt.getOrNull(split$default, 1);
                if (str3 == null) {
                    str3 = "";
                }
                mutableState4.setValue(str3);
                MutableState<String> mutableState5 = this.$aaaa$delegate;
                String str4 = (String) CollectionsKt.getOrNull(split$default, 2);
                if (str4 == null) {
                    str4 = "";
                }
                mutableState5.setValue(str4);
                MutableState<String> mutableState6 = this.$telefono$delegate;
                AccountScreen$lambda$55 = AccountScreenKt.AccountScreen$lambda$5(this.$stateUser$delegate);
                UserGeneralDTO userGeneral4 = AccountScreen$lambda$55.getUserGeneral();
                Intrinsics.checkNotNull(userGeneral4);
                mutableState6.setValue(userGeneral4.getTelefonoPrincipal());
                MutableState<String> mutableState7 = this.$rfc$delegate;
                AccountScreen$lambda$56 = AccountScreenKt.AccountScreen$lambda$5(this.$stateUser$delegate);
                UserGeneralDTO userGeneral5 = AccountScreen$lambda$56.getUserGeneral();
                Intrinsics.checkNotNull(userGeneral5);
                mutableState7.setValue(userGeneral5.getRfc());
                MutableState<String> mutableState8 = this.$correo$delegate;
                AccountScreen$lambda$57 = AccountScreenKt.AccountScreen$lambda$5(this.$stateUser$delegate);
                UserGeneralDTO userGeneral6 = AccountScreen$lambda$57.getUserGeneral();
                Intrinsics.checkNotNull(userGeneral6);
                mutableState8.setValue(userGeneral6.getCorreo());
                MutableState<String> mutableState9 = this.$genero$delegate;
                UserGender.Companion companion = UserGender.INSTANCE;
                AccountScreen$lambda$58 = AccountScreenKt.AccountScreen$lambda$5(this.$stateUser$delegate);
                UserGeneralDTO userGeneral7 = AccountScreen$lambda$58.getUserGeneral();
                Intrinsics.checkNotNull(userGeneral7);
                mutableState9.setValue(companion.getValor(userGeneral7.getGenero()));
                MutableState<String> mutableState10 = this.$cp$delegate;
                AccountScreen$lambda$59 = AccountScreenKt.AccountScreen$lambda$5(this.$stateUser$delegate);
                UserGeneralDTO userGeneral8 = AccountScreen$lambda$59.getUserGeneral();
                if (userGeneral8 != null && (codigoPostal = userGeneral8.getCodigoPostal()) != null) {
                    str2 = codigoPostal;
                }
                mutableState10.setValue(str2);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
