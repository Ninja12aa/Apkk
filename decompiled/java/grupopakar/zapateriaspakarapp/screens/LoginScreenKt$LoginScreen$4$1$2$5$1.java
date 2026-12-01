package com.grupopakar.zapateriaspakarapp.screens;

import android.content.Context;
import androidx.compose.runtime.State;
import com.grupopakar.zapateriaspakarapp.SharedConfiguration_androidKt;
import com.grupopakar.zapateriaspakarapp.dto.NotificationTokenDTO;
import com.grupopakar.zapateriaspakarapp.dto.UserDTO;
import com.grupopakar.zapateriaspakarapp.enums.ColorsEnum;
import com.grupopakar.zapateriaspakarapp.enums.OriginToken;
import com.grupopakar.zapateriaspakarapp.models.UserModel;
import com.grupopakar.zapateriaspakarapp.utils.DataStoreManager;
import com.grupopakar.zapateriaspakarapp.utils.Util;
import com.grupopakar.zapateriaspakarapp.viewmodel.LoginState;
import com.grupopakar.zapateriaspakarapp.viewmodel.LoginViewModel;
import com.grupopakar.zapateriaspakarapp.viewmodel.NavigationViewModel;
import com.grupopakar.zapateriaspakarapp.viewmodel.UserViewModel;
import io.ktor.sse.ServerSentEventKt;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: LoginScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.screens.LoginScreenKt$LoginScreen$4$1$2$5$1", f = "LoginScreen.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3}, l = {235, 243, 262, 264}, m = "invokeSuspend", n = {"$this$invokeSuspend_u24lambda_u241", "color", "inicial", "$i$a$-apply-LoginScreenKt$LoginScreen$4$1$2$5$1$1", "$this$invokeSuspend_u24lambda_u241", "color", "inicial", "$i$a$-apply-LoginScreenKt$LoginScreen$4$1$2$5$1$1", "$this$invokeSuspend_u24lambda_u241", "color", "inicial", "$i$a$-apply-LoginScreenKt$LoginScreen$4$1$2$5$1$1", "$this$invokeSuspend_u24lambda_u241", "$i$a$-apply-LoginScreenKt$LoginScreen$4$1$2$5$1$1"}, s = {"L$7", "L$8", "L$9", "I$0", "L$5", "L$6", "L$7", "I$0", "L$1", "L$2", "L$3", "I$0", "L$1", "I$0"})
/* loaded from: classes3.dex */
final class LoginScreenKt$LoginScreen$4$1$2$5$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ DataStoreManager $dataUser;
    final /* synthetic */ State<Integer> $idOrigin$delegate;
    final /* synthetic */ LoginViewModel $loginViewModel;
    final /* synthetic */ NavigationViewModel $navigationViewModel;
    final /* synthetic */ State<LoginState> $state$delegate;
    final /* synthetic */ State<String> $tokenFirebase$delegate;
    final /* synthetic */ UserViewModel $userViewModel;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LoginScreenKt$LoginScreen$4$1$2$5$1(State<LoginState> state, UserViewModel userViewModel, NavigationViewModel navigationViewModel, DataStoreManager dataStoreManager, Context context, LoginViewModel loginViewModel, State<String> state2, State<Integer> state3, Continuation<? super LoginScreenKt$LoginScreen$4$1$2$5$1> continuation) {
        super(2, continuation);
        this.$state$delegate = state;
        this.$userViewModel = userViewModel;
        this.$navigationViewModel = navigationViewModel;
        this.$dataUser = dataStoreManager;
        this.$context = context;
        this.$loginViewModel = loginViewModel;
        this.$tokenFirebase$delegate = state2;
        this.$idOrigin$delegate = state3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoginScreenKt$LoginScreen$4$1$2$5$1(this.$state$delegate, this.$userViewModel, this.$navigationViewModel, this.$dataUser, this.$context, this.$loginViewModel, this.$tokenFirebase$delegate, this.$idOrigin$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LoginScreenKt$LoginScreen$4$1$2$5$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x02ad A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x025a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x025b  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        LoginState LoginScreen$lambda$10;
        LoginState LoginScreen$lambda$102;
        LoginState LoginScreen$lambda$103;
        LoginState LoginScreen$lambda$104;
        LoginState LoginScreen$lambda$105;
        String str;
        LoginState LoginScreen$lambda$106;
        String idCliente;
        LoginState LoginScreen$lambda$107;
        String correo;
        LoginState LoginScreen$lambda$108;
        String nombre;
        LoginState LoginScreen$lambda$109;
        String codigoPostal;
        String str2;
        Boolean boxBoolean;
        Object obj2;
        int i;
        Character ch;
        String str3;
        State<Integer> state;
        State<String> state2;
        State<LoginState> state3;
        LoginViewModel loginViewModel;
        Context context;
        DataStoreManager dataStoreManager;
        UserDTO userDTO;
        UserDTO userDTO2;
        LoginState LoginScreen$lambda$1010;
        LoginState LoginScreen$lambda$1011;
        LoginState LoginScreen$lambda$1012;
        LoginState LoginScreen$lambda$1013;
        LoginState LoginScreen$lambda$1014;
        String idCliente2;
        LoginScreenKt$LoginScreen$4$1$2$5$1 loginScreenKt$LoginScreen$4$1$2$5$1;
        Object obj3;
        String LoginScreen$lambda$17;
        int LoginScreen$lambda$16;
        Object obj4;
        LoginState LoginScreen$lambda$1015;
        String LoginScreen$lambda$172;
        int LoginScreen$lambda$162;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            LoginScreen$lambda$10 = LoginScreenKt.LoginScreen$lambda$10(this.$state$delegate);
            UserDTO sesion = LoginScreen$lambda$10.getSesion();
            UserViewModel userViewModel = this.$userViewModel;
            NavigationViewModel navigationViewModel = this.$navigationViewModel;
            DataStoreManager dataStoreManager2 = this.$dataUser;
            Context context2 = this.$context;
            LoginViewModel loginViewModel2 = this.$loginViewModel;
            State<LoginState> state4 = this.$state$delegate;
            State<String> state5 = this.$tokenFirebase$delegate;
            State<Integer> state6 = this.$idOrigin$delegate;
            LoginScreen$lambda$102 = LoginScreenKt.LoginScreen$lambda$10(state4);
            if (LoginScreen$lambda$102.getSesion() != null) {
                LoginScreen$lambda$103 = LoginScreenKt.LoginScreen$lambda$10(state4);
                UserDTO sesion2 = LoginScreen$lambda$103.getSesion();
                Intrinsics.checkNotNull(sesion2);
                String str4 = (String) CollectionsKt.firstOrNull(StringsKt.split$default((CharSequence) sesion2.getNombre(), new String[]{ServerSentEventKt.SPACE}, false, 0, 6, (Object) null));
                Character firstOrNull = str4 != null ? StringsKt.firstOrNull(str4) : null;
                if (UserModel.INSTANCE.getToken().length() > 0) {
                    LoginScreen$lambda$1012 = LoginScreenKt.LoginScreen$lambda$10(state4);
                    UserDTO sesion3 = LoginScreen$lambda$1012.getSesion();
                    Intrinsics.checkNotNull(sesion3);
                    userViewModel.replicaFavorites(sesion3.getIdCliente(), UserModel.INSTANCE.getToken());
                    LoginScreen$lambda$1013 = LoginScreenKt.LoginScreen$lambda$10(state4);
                    UserDTO sesion4 = LoginScreen$lambda$1013.getSesion();
                    Intrinsics.checkNotNull(sesion4);
                    userViewModel.replicaBag(sesion4.getIdCliente(), UserModel.INSTANCE.getToken());
                }
                String colorRamdom = ColorsEnum.INSTANCE.getColorRamdom();
                LoginScreen$lambda$104 = LoginScreenKt.LoginScreen$lambda$10(state4);
                UserDTO sesion5 = LoginScreen$lambda$104.getSesion();
                Intrinsics.checkNotNull(sesion5);
                String idCliente3 = sesion5.getIdCliente();
                LoginScreen$lambda$105 = LoginScreenKt.LoginScreen$lambda$10(state4);
                if (LoginScreen$lambda$105.getSesion() != null) {
                    LoginScreen$lambda$1010 = LoginScreenKt.LoginScreen$lambda$10(state4);
                    UserDTO sesion6 = LoginScreen$lambda$1010.getSesion();
                    Intrinsics.checkNotNull(sesion6);
                    String colorFavorito = sesion6.getColorFavorito();
                    if (colorFavorito != null && colorFavorito.length() != 0) {
                        LoginScreen$lambda$1011 = LoginScreenKt.LoginScreen$lambda$10(state4);
                        UserDTO sesion7 = LoginScreen$lambda$1011.getSesion();
                        Intrinsics.checkNotNull(sesion7);
                        String colorFavorito2 = sesion7.getColorFavorito();
                        Intrinsics.checkNotNull(colorFavorito2);
                        str = colorFavorito2;
                        userViewModel.setColorFavorite(navigationViewModel, dataStoreManager2, idCliente3, str, String.valueOf(firstOrNull), false);
                        LoginScreen$lambda$106 = LoginScreenKt.LoginScreen$lambda$10(state4);
                        UserDTO sesion8 = LoginScreen$lambda$106.getSesion();
                        Intrinsics.checkNotNull(sesion8);
                        idCliente = sesion8.getIdCliente();
                        LoginScreen$lambda$107 = LoginScreenKt.LoginScreen$lambda$10(state4);
                        UserDTO sesion9 = LoginScreen$lambda$107.getSesion();
                        Intrinsics.checkNotNull(sesion9);
                        correo = sesion9.getCorreo();
                        LoginScreen$lambda$108 = LoginScreenKt.LoginScreen$lambda$10(state4);
                        UserDTO sesion10 = LoginScreen$lambda$108.getSesion();
                        Intrinsics.checkNotNull(sesion10);
                        nombre = sesion10.getNombre();
                        LoginScreen$lambda$109 = LoginScreenKt.LoginScreen$lambda$10(state4);
                        UserDTO sesion11 = LoginScreen$lambda$109.getSesion();
                        Intrinsics.checkNotNull(sesion11);
                        codigoPostal = sesion11.getCodigoPostal();
                        if (codigoPostal == null) {
                            codigoPostal = "";
                        }
                        str2 = codigoPostal;
                        boxBoolean = Boxing.boxBoolean(true);
                        this.L$0 = sesion;
                        this.L$1 = dataStoreManager2;
                        this.L$2 = context2;
                        this.L$3 = loginViewModel2;
                        this.L$4 = state4;
                        this.L$5 = state5;
                        this.L$6 = state6;
                        this.L$7 = SpillingKt.nullOutSpilledVariable(sesion);
                        this.L$8 = SpillingKt.nullOutSpilledVariable(colorRamdom);
                        this.L$9 = SpillingKt.nullOutSpilledVariable(firstOrNull);
                        this.I$0 = 0;
                        this.label = 1;
                        obj2 = coroutine_suspended;
                        if (DataStoreManager.setDataStore$default(dataStoreManager2, "", idCliente, nombre, correo, null, null, null, null, boxBoolean, str2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, this, 16776432, null) != obj2) {
                            return obj2;
                        }
                        i = 0;
                        ch = firstOrNull;
                        str3 = colorRamdom;
                        state = state6;
                        state2 = state5;
                        state3 = state4;
                        loginViewModel = loginViewModel2;
                        context = context2;
                        dataStoreManager = dataStoreManager2;
                        userDTO = sesion;
                        userDTO2 = userDTO;
                        LoginScreen$lambda$1014 = LoginScreenKt.LoginScreen$lambda$10(state3);
                        UserDTO sesion12 = LoginScreen$lambda$1014.getSesion();
                        Intrinsics.checkNotNull(sesion12);
                        idCliente2 = sesion12.getIdCliente();
                        loginScreenKt$LoginScreen$4$1$2$5$1 = this;
                        loginScreenKt$LoginScreen$4$1$2$5$1.L$0 = userDTO2;
                        loginScreenKt$LoginScreen$4$1$2$5$1.L$1 = loginViewModel;
                        loginScreenKt$LoginScreen$4$1$2$5$1.L$2 = state3;
                        loginScreenKt$LoginScreen$4$1$2$5$1.L$3 = state2;
                        loginScreenKt$LoginScreen$4$1$2$5$1.L$4 = state;
                        loginScreenKt$LoginScreen$4$1$2$5$1.L$5 = SpillingKt.nullOutSpilledVariable(userDTO);
                        loginScreenKt$LoginScreen$4$1$2$5$1.L$6 = SpillingKt.nullOutSpilledVariable(str3);
                        loginScreenKt$LoginScreen$4$1$2$5$1.L$7 = SpillingKt.nullOutSpilledVariable(ch);
                        obj3 = null;
                        loginScreenKt$LoginScreen$4$1$2$5$1.L$8 = null;
                        loginScreenKt$LoginScreen$4$1$2$5$1.L$9 = null;
                        loginScreenKt$LoginScreen$4$1$2$5$1.I$0 = i;
                        loginScreenKt$LoginScreen$4$1$2$5$1.label = 2;
                        if (SharedConfiguration_androidKt.subscripeTopicFirebase(dataStoreManager, context, idCliente2, loginScreenKt$LoginScreen$4$1$2$5$1) == obj2) {
                        }
                    }
                }
                str = colorRamdom;
                userViewModel.setColorFavorite(navigationViewModel, dataStoreManager2, idCliente3, str, String.valueOf(firstOrNull), false);
                LoginScreen$lambda$106 = LoginScreenKt.LoginScreen$lambda$10(state4);
                UserDTO sesion82 = LoginScreen$lambda$106.getSesion();
                Intrinsics.checkNotNull(sesion82);
                idCliente = sesion82.getIdCliente();
                LoginScreen$lambda$107 = LoginScreenKt.LoginScreen$lambda$10(state4);
                UserDTO sesion92 = LoginScreen$lambda$107.getSesion();
                Intrinsics.checkNotNull(sesion92);
                correo = sesion92.getCorreo();
                LoginScreen$lambda$108 = LoginScreenKt.LoginScreen$lambda$10(state4);
                UserDTO sesion102 = LoginScreen$lambda$108.getSesion();
                Intrinsics.checkNotNull(sesion102);
                nombre = sesion102.getNombre();
                LoginScreen$lambda$109 = LoginScreenKt.LoginScreen$lambda$10(state4);
                UserDTO sesion112 = LoginScreen$lambda$109.getSesion();
                Intrinsics.checkNotNull(sesion112);
                codigoPostal = sesion112.getCodigoPostal();
                if (codigoPostal == null) {
                }
                str2 = codigoPostal;
                boxBoolean = Boxing.boxBoolean(true);
                this.L$0 = sesion;
                this.L$1 = dataStoreManager2;
                this.L$2 = context2;
                this.L$3 = loginViewModel2;
                this.L$4 = state4;
                this.L$5 = state5;
                this.L$6 = state6;
                this.L$7 = SpillingKt.nullOutSpilledVariable(sesion);
                this.L$8 = SpillingKt.nullOutSpilledVariable(colorRamdom);
                this.L$9 = SpillingKt.nullOutSpilledVariable(firstOrNull);
                this.I$0 = 0;
                this.label = 1;
                obj2 = coroutine_suspended;
                if (DataStoreManager.setDataStore$default(dataStoreManager2, "", idCliente, nombre, correo, null, null, null, null, boxBoolean, str2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, this, 16776432, null) != obj2) {
                }
            } else {
                Boolean boxBoolean2 = Boxing.boxBoolean(false);
                this.L$0 = sesion;
                this.L$1 = SpillingKt.nullOutSpilledVariable(sesion);
                this.I$0 = 0;
                this.label = 4;
                if (DataStoreManager.setDataStore$default(dataStoreManager2, null, "", null, "", null, null, null, null, boxBoolean2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, this, 16776949, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
        } else if (i2 == 1) {
            i = this.I$0;
            ch = (Character) this.L$9;
            String str5 = (String) this.L$8;
            UserDTO userDTO3 = (UserDTO) this.L$7;
            State<Integer> state7 = (State) this.L$6;
            State<String> state8 = (State) this.L$5;
            State<LoginState> state9 = (State) this.L$4;
            LoginViewModel loginViewModel3 = (LoginViewModel) this.L$3;
            context = (Context) this.L$2;
            dataStoreManager = (DataStoreManager) this.L$1;
            UserDTO userDTO4 = (UserDTO) this.L$0;
            ResultKt.throwOnFailure(obj);
            obj2 = coroutine_suspended;
            str3 = str5;
            userDTO = userDTO3;
            state = state7;
            state2 = state8;
            state3 = state9;
            loginViewModel = loginViewModel3;
            userDTO2 = userDTO4;
            LoginScreen$lambda$1014 = LoginScreenKt.LoginScreen$lambda$10(state3);
            UserDTO sesion122 = LoginScreen$lambda$1014.getSesion();
            Intrinsics.checkNotNull(sesion122);
            idCliente2 = sesion122.getIdCliente();
            loginScreenKt$LoginScreen$4$1$2$5$1 = this;
            loginScreenKt$LoginScreen$4$1$2$5$1.L$0 = userDTO2;
            loginScreenKt$LoginScreen$4$1$2$5$1.L$1 = loginViewModel;
            loginScreenKt$LoginScreen$4$1$2$5$1.L$2 = state3;
            loginScreenKt$LoginScreen$4$1$2$5$1.L$3 = state2;
            loginScreenKt$LoginScreen$4$1$2$5$1.L$4 = state;
            loginScreenKt$LoginScreen$4$1$2$5$1.L$5 = SpillingKt.nullOutSpilledVariable(userDTO);
            loginScreenKt$LoginScreen$4$1$2$5$1.L$6 = SpillingKt.nullOutSpilledVariable(str3);
            loginScreenKt$LoginScreen$4$1$2$5$1.L$7 = SpillingKt.nullOutSpilledVariable(ch);
            obj3 = null;
            loginScreenKt$LoginScreen$4$1$2$5$1.L$8 = null;
            loginScreenKt$LoginScreen$4$1$2$5$1.L$9 = null;
            loginScreenKt$LoginScreen$4$1$2$5$1.I$0 = i;
            loginScreenKt$LoginScreen$4$1$2$5$1.label = 2;
            if (SharedConfiguration_androidKt.subscripeTopicFirebase(dataStoreManager, context, idCliente2, loginScreenKt$LoginScreen$4$1$2$5$1) == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                Unit unit = Unit.INSTANCE;
                return Unit.INSTANCE;
            }
            i = this.I$0;
            ch = (Character) this.L$7;
            str3 = (String) this.L$6;
            userDTO = (UserDTO) this.L$5;
            state = (State) this.L$4;
            state2 = (State) this.L$3;
            state3 = (State) this.L$2;
            loginViewModel = (LoginViewModel) this.L$1;
            userDTO2 = (UserDTO) this.L$0;
            ResultKt.throwOnFailure(obj);
            obj2 = coroutine_suspended;
            loginScreenKt$LoginScreen$4$1$2$5$1 = this;
            obj3 = null;
        }
        LoginScreen$lambda$17 = LoginScreenKt.LoginScreen$lambda$17(state2);
        if (LoginScreen$lambda$17.length() > 0) {
            LoginScreen$lambda$16 = LoginScreenKt.LoginScreen$lambda$16(state);
            if (LoginScreen$lambda$16 > 0) {
                Iterator<E> it = OriginToken.getEntries().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj4 = obj3;
                        break;
                    }
                    obj4 = it.next();
                    int idToken = ((OriginToken) obj4).getIdToken();
                    LoginScreen$lambda$162 = LoginScreenKt.LoginScreen$lambda$16(state);
                    if (idToken == LoginScreen$lambda$162) {
                        break;
                    }
                }
                OriginToken originToken = (OriginToken) obj4;
                if (originToken == null) {
                    originToken = OriginToken.NO_ACTIVO;
                }
                LoginScreen$lambda$1015 = LoginScreenKt.LoginScreen$lambda$10(state3);
                UserDTO sesion13 = LoginScreen$lambda$1015.getSesion();
                Intrinsics.checkNotNull(sesion13);
                String idCliente4 = sesion13.getIdCliente();
                LoginScreen$lambda$172 = LoginScreenKt.LoginScreen$lambda$17(state2);
                NotificationTokenDTO notificationTokenDTO = new NotificationTokenDTO(idCliente4, LoginScreen$lambda$172, Util.INSTANCE.getDateTime(), 5, originToken.getIdToken());
                System.out.println(notificationTokenDTO);
                loginViewModel.setTokenNotification(notificationTokenDTO);
            }
        }
        loginScreenKt$LoginScreen$4$1$2$5$1.L$0 = userDTO2;
        loginScreenKt$LoginScreen$4$1$2$5$1.L$1 = SpillingKt.nullOutSpilledVariable(userDTO);
        loginScreenKt$LoginScreen$4$1$2$5$1.L$2 = SpillingKt.nullOutSpilledVariable(str3);
        loginScreenKt$LoginScreen$4$1$2$5$1.L$3 = SpillingKt.nullOutSpilledVariable(ch);
        loginScreenKt$LoginScreen$4$1$2$5$1.L$4 = obj3;
        loginScreenKt$LoginScreen$4$1$2$5$1.L$5 = obj3;
        loginScreenKt$LoginScreen$4$1$2$5$1.L$6 = obj3;
        loginScreenKt$LoginScreen$4$1$2$5$1.L$7 = obj3;
        loginScreenKt$LoginScreen$4$1$2$5$1.I$0 = i;
        loginScreenKt$LoginScreen$4$1$2$5$1.label = 3;
        if (loginViewModel.showProgressBar(loginScreenKt$LoginScreen$4$1$2$5$1) == obj2) {
            return obj2;
        }
        Unit unit2 = Unit.INSTANCE;
        return Unit.INSTANCE;
    }
}
