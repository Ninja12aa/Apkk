package com.grupopakar.zapateriaspakarapp;

import androidx.navigation.NavController;
import androidx.navigation.NavHostController;
import androidx.navigation.NavOptions;
import androidx.navigation.Navigator;
import com.grupopakar.zapateriaspakarapp.enums.Screen;
import com.grupopakar.zapateriaspakarapp.utils.NavigationEventHandler;
import com.grupopakar.zapateriaspakarapp.utils.WebView;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* compiled from: App.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.AppKt$App$4$1", f = "App.kt", i = {0, 0, 0}, l = {159}, m = "invokeSuspend", n = {"actividad", "screenFind", "$i$a$-let-AppKt$App$4$1$1"}, s = {"L$1", "L$2", "I$0"})
/* loaded from: classes3.dex */
final class AppKt$App$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ NavHostController $navController;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AppKt$App$4$1(NavHostController navHostController, Continuation<? super AppKt$App$4$1> continuation) {
        super(2, continuation);
        this.$navController = navHostController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AppKt$App$4$1(this.$navController, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AppKt$App$4$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00cc  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        String navigateTo;
        NavHostController navHostController;
        Object obj2;
        Screen screen;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (NavigationEventHandler.INSTANCE.getNavigateTo() != null) {
                String navigateTo2 = NavigationEventHandler.INSTANCE.getNavigateTo();
                Intrinsics.checkNotNull(navigateTo2);
                if (navigateTo2.length() > 0 && (navigateTo = NavigationEventHandler.INSTANCE.getNavigateTo()) != null) {
                    navHostController = this.$navController;
                    Iterator<E> it = Screen.getEntries().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj2 = null;
                            break;
                        }
                        obj2 = it.next();
                        String upperCase = ((Screen) obj2).getTitle().toUpperCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                        String upperCase2 = navigateTo.toUpperCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
                        if (Intrinsics.areEqual(upperCase, upperCase2)) {
                            break;
                        }
                    }
                    Screen screen2 = (Screen) obj2;
                    if (screen2 != null) {
                        this.L$0 = navHostController;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(navigateTo);
                        this.L$2 = screen2;
                        this.I$0 = 0;
                        this.label = 1;
                        if (DelayKt.delay(500L, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        screen = screen2;
                    }
                    NavigationEventHandler.INSTANCE.setNavigateTo(null);
                }
            }
            if (NavigationEventHandler.INSTANCE.getUrl() != null) {
                String url = NavigationEventHandler.INSTANCE.getUrl();
                Intrinsics.checkNotNull(url);
                if (url.length() > 0) {
                    String url2 = NavigationEventHandler.INSTANCE.getUrl();
                    Intrinsics.checkNotNull(url2);
                    NavController.navigate$default(this.$navController, new WebView(url2), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
                    NavigationEventHandler.INSTANCE.setUrl(null);
                }
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        screen = (Screen) this.L$2;
        navHostController = (NavHostController) this.L$0;
        ResultKt.throwOnFailure(obj);
        if (screen.getRoute().getQualifiedName() != null) {
            String qualifiedName = screen.getRoute().getQualifiedName();
            Intrinsics.checkNotNull(qualifiedName);
            NavController.navigate$default((NavController) navHostController, qualifiedName, (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        }
        NavigationEventHandler.INSTANCE.setNavigateTo(null);
        if (NavigationEventHandler.INSTANCE.getUrl() != null) {
        }
        return Unit.INSTANCE;
    }
}
