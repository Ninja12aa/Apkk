package com.grupopakar.zapateriaspakarapp.screens;

import androidx.compose.runtime.State;
import com.grupopakar.zapateriaspakarapp.enums.OriginToken;
import com.grupopakar.zapateriaspakarapp.viewmodel.ListProductViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: HomeScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.screens.HomeScreenKt$HomeScreen$4$1", f = "HomeScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class HomeScreenKt$HomeScreen$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ListProductViewModel $listProductViewModel;
    final /* synthetic */ State<Integer> $origen$delegate;
    int label;

    /* compiled from: HomeScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OriginToken.values().length];
            try {
                iArr[OriginToken.ANDROID.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OriginToken.IOS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HomeScreenKt$HomeScreen$4$1(ListProductViewModel listProductViewModel, State<Integer> state, Continuation<? super HomeScreenKt$HomeScreen$4$1> continuation) {
        super(2, continuation);
        this.$listProductViewModel = listProductViewModel;
        this.$origen$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HomeScreenKt$HomeScreen$4$1(this.$listProductViewModel, this.$origen$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((HomeScreenKt$HomeScreen$4$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int HomeScreen$lambda$12;
        int HomeScreen$lambda$122;
        int HomeScreen$lambda$123;
        int HomeScreen$lambda$124;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            HomeScreen$lambda$12 = HomeScreenKt.HomeScreen$lambda$12(this.$origen$delegate);
            if (HomeScreen$lambda$12 > 0) {
                OriginToken.Companion companion = OriginToken.INSTANCE;
                HomeScreen$lambda$122 = HomeScreenKt.HomeScreen$lambda$12(this.$origen$delegate);
                int i = WhenMappings.$EnumSwitchMapping$0[companion.getOrigin(HomeScreen$lambda$122).ordinal()];
                if (i == 1) {
                    ListProductViewModel listProductViewModel = this.$listProductViewModel;
                    HomeScreen$lambda$123 = HomeScreenKt.HomeScreen$lambda$12(this.$origen$delegate);
                    listProductViewModel.getValidaVersion("1.2.20", HomeScreen$lambda$123);
                } else if (i == 2) {
                    ListProductViewModel listProductViewModel2 = this.$listProductViewModel;
                    HomeScreen$lambda$124 = HomeScreenKt.HomeScreen$lambda$12(this.$origen$delegate);
                    listProductViewModel2.getValidaVersion("1.2.20", HomeScreen$lambda$124);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
