package com.grupopakar.zapateriaspakarapp.ui.components;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActionScope;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.SearchKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextFieldDefaults;
import androidx.compose.material3.TextFieldKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusChangedModifierKt;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.focus.FocusState;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.PlatformImeOptions;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.unit.Dp;
import androidx.profileinstaller.ProfileVerifier;
import com.google.android.gms.actions.SearchIntents;
import com.grupopakar.zapateriaspakarapp.ui.ColorsApp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SearchBar.kt */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a[\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\f\u001a\u00020\rH\u0007¢\u0006\u0002\u0010\u000e\u001a1\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\b\u001a\u00020\tH\u0007¢\u0006\u0002\u0010\u0010¨\u0006\u0011"}, d2 = {"SearchBar", "", SearchIntents.EXTRA_QUERY, "", "onQueryChange", "Lkotlin/Function1;", "onSearch", "Lkotlin/Function0;", "focusRequester", "Landroidx/compose/ui/focus/FocusRequester;", "onFocusChanged", "", "modifier", "Landroidx/compose/ui/Modifier;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/focus/FocusRequester;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "SearchBarStores", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/focus/FocusRequester;Landroidx/compose/runtime/Composer;I)V", "composeApp_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class SearchBarKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SearchBar$lambda$8(String str, Function1 function1, Function0 function0, FocusRequester focusRequester, Function1 function12, Modifier modifier, int i, Composer composer, int i2) {
        SearchBar(str, function1, function0, focusRequester, function12, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SearchBarStores$lambda$13(String str, Function1 function1, FocusRequester focusRequester, int i, Composer composer, int i2) {
        SearchBarStores(str, function1, focusRequester, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void SearchBar(final String query, final Function1<? super String, Unit> onQueryChange, final Function0<Unit> onSearch, final FocusRequester focusRequester, final Function1<? super Boolean, Unit> onFocusChanged, final Modifier modifier, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(onQueryChange, "onQueryChange");
        Intrinsics.checkNotNullParameter(onSearch, "onSearch");
        Intrinsics.checkNotNullParameter(focusRequester, "focusRequester");
        Intrinsics.checkNotNullParameter(onFocusChanged, "onFocusChanged");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Composer startRestartGroup = composer.startRestartGroup(1919022873);
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(query) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(onQueryChange) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(onSearch) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changed(focusRequester) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= startRestartGroup.changedInstance(onFocusChanged) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= startRestartGroup.changed(modifier) ? 131072 : 65536;
        }
        if (!startRestartGroup.shouldExecute((74899 & i2) != 74898, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1919022873, i2, -1, "com.grupopakar.zapateriaspakarapp.ui.components.SearchBar (SearchBar.kt:37)");
            }
            ProvidableCompositionLocal<FocusManager> localFocusManager = CompositionLocalsKt.getLocalFocusManager();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localFocusManager);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final FocusManager focusManager = (FocusManager) consume;
            Modifier focusRequester2 = FocusRequesterModifierKt.focusRequester(PaddingKt.m1044padding3ABfNKs(modifier, Dp.m7297constructorimpl(8)), focusRequester);
            boolean z = (57344 & i2) == 16384;
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (z || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.SearchBarKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit SearchBar$lambda$1$lambda$0;
                        SearchBar$lambda$1$lambda$0 = SearchBarKt.SearchBar$lambda$1$lambda$0(Function1.this, (FocusState) obj);
                        return SearchBar$lambda$1$lambda$0;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            Modifier onFocusChanged2 = FocusChangedModifierKt.onFocusChanged(focusRequester2, (Function1) rememberedValue);
            KeyboardOptions m1376copyINvB4aQ$default = KeyboardOptions.m1376copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, 0, ImeAction.INSTANCE.m6946getSearcheUduSuo(), (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 119, (Object) null);
            int i3 = i2 & 14;
            boolean changedInstance = (i3 == 4) | ((i2 & 896) == 256) | startRestartGroup.changedInstance(focusManager);
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.SearchBarKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit SearchBar$lambda$3$lambda$2;
                        SearchBar$lambda$3$lambda$2 = SearchBarKt.SearchBar$lambda$3$lambda$2(query, onSearch, focusManager, (KeyboardActionScope) obj);
                        return SearchBar$lambda$3$lambda$2;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            composer2 = startRestartGroup;
            TextFieldKt.TextField(query, onQueryChange, onFocusChanged2, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$SearchBarKt.INSTANCE.m8445getLambda$1876157036$composeApp_release(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-1367378222, true, new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.SearchBarKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SearchBar$lambda$7;
                    SearchBar$lambda$7 = SearchBarKt.SearchBar$lambda$7(query, onSearch, focusManager, (Composer) obj, ((Integer) obj2).intValue());
                    return SearchBar$lambda$7;
                }
            }, startRestartGroup, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, m1376copyINvB4aQ$default, new KeyboardActions(null, null, null, null, (Function1) rememberedValue2, null, 47, null), true, 0, 0, (MutableInteractionSource) null, (Shape) RoundedCornerShapeKt.m1338RoundedCornerShape0680j_4(Dp.m7297constructorimpl(24)), TextFieldDefaults.INSTANCE.m2784colors0hiis_0(ColorsApp.INSTANCE.m8380getGray30d7_KjU(), ColorsApp.INSTANCE.m8380getGray30d7_KjU(), ColorsApp.INSTANCE.m8380getGray30d7_KjU(), 0L, ColorsApp.INSTANCE.m8377getGray00d7_KjU(), ColorsApp.INSTANCE.m8377getGray00d7_KjU(), ColorsApp.INSTANCE.m8377getGray00d7_KjU(), 0L, ColorsApp.INSTANCE.m8379getGray20d7_KjU(), 0L, null, Color.INSTANCE.m4385getTransparent0d7_KjU(), Color.INSTANCE.m4385getTransparent0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, startRestartGroup, 102457782, 432, 0, 0, 3072, 2147477128, 4095), composer2, 817889280 | i3 | (i2 & 112), 12582912, 0, 1867128);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.SearchBarKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SearchBar$lambda$8;
                    SearchBar$lambda$8 = SearchBarKt.SearchBar$lambda$8(query, onQueryChange, onSearch, focusRequester, onFocusChanged, modifier, i, (Composer) obj, ((Integer) obj2).intValue());
                    return SearchBar$lambda$8;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SearchBar$lambda$1$lambda$0(Function1 function1, FocusState focusState) {
        Intrinsics.checkNotNullParameter(focusState, "focusState");
        function1.invoke(Boolean.valueOf(focusState.isFocused()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SearchBar$lambda$3$lambda$2(String str, Function0 function0, FocusManager focusManager, KeyboardActionScope KeyboardActions) {
        Intrinsics.checkNotNullParameter(KeyboardActions, "$this$KeyboardActions");
        if (str.length() > 0) {
            function0.invoke();
            FocusManager.clearFocus$default(focusManager, false, 1, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SearchBar$lambda$7$lambda$5$lambda$4(String str, Function0 function0, FocusManager focusManager) {
        if (str.length() > 0) {
            function0.invoke();
            FocusManager.clearFocus$default(focusManager, false, 1, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SearchBar$lambda$7$lambda$6(String str, Composer composer, int i) {
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(491288277, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.SearchBar.<anonymous>.<anonymous> (SearchBar.kt:77)");
            }
            IconKt.m2260Iconww6aTOc(SearchKt.getSearch(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, str.length() > 0 ? ColorsApp.INSTANCE.m8379getGray20d7_KjU() : ColorsApp.INSTANCE.m8378getGray10d7_KjU(), composer, 48, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void SearchBarStores(final String query, final Function1<? super String, Unit> onQueryChange, final FocusRequester focusRequester, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(onQueryChange, "onQueryChange");
        Intrinsics.checkNotNullParameter(focusRequester, "focusRequester");
        Composer startRestartGroup = composer.startRestartGroup(-1085756197);
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(query) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(onQueryChange) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changed(focusRequester) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1085756197, i2, -1, "com.grupopakar.zapateriaspakarapp.ui.components.SearchBarStores (SearchBar.kt:100)");
            }
            composer2 = startRestartGroup;
            TextFieldKt.TextField(query, onQueryChange, FocusRequesterModifierKt.focusRequester(PaddingKt.m1044padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7297constructorimpl(8)), focusRequester), false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$SearchBarKt.INSTANCE.m8444getLambda$1380748096$composeApp_release(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-954193598, true, new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.SearchBarKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SearchBarStores$lambda$12;
                    SearchBarStores$lambda$12 = SearchBarKt.SearchBarStores$lambda$12(query, (Composer) obj, ((Integer) obj2).intValue());
                    return SearchBarStores$lambda$12;
                }
            }, startRestartGroup, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, KeyboardOptions.m1376copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, 0, ImeAction.INSTANCE.m6946getSearcheUduSuo(), (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 119, (Object) null), (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) RoundedCornerShapeKt.m1338RoundedCornerShape0680j_4(Dp.m7297constructorimpl(24)), TextFieldDefaults.INSTANCE.m2784colors0hiis_0(ColorsApp.INSTANCE.m8380getGray30d7_KjU(), ColorsApp.INSTANCE.m8380getGray30d7_KjU(), ColorsApp.INSTANCE.m8380getGray30d7_KjU(), 0L, ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), 0L, ColorsApp.INSTANCE.m8379getGray20d7_KjU(), 0L, null, Color.INSTANCE.m4385getTransparent0d7_KjU(), Color.INSTANCE.m4385getTransparent0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, startRestartGroup, 102457782, 432, 0, 0, 3072, 2147477128, 4095), composer2, (i2 & 14) | 817889280 | (i2 & 112), 12582912, 0, 1932664);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.SearchBarKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SearchBarStores$lambda$13;
                    SearchBarStores$lambda$13 = SearchBarKt.SearchBarStores$lambda$13(query, onQueryChange, focusRequester, i, (Composer) obj, ((Integer) obj2).intValue());
                    return SearchBarStores$lambda$13;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SearchBarStores$lambda$12$lambda$11(String str, Composer composer, int i) {
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-372232033, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.SearchBarStores.<anonymous>.<anonymous> (SearchBar.kt:124)");
            }
            IconKt.m2260Iconww6aTOc(SearchKt.getSearch(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, str.length() > 0 ? ColorsApp.INSTANCE.m8379getGray20d7_KjU() : ColorsApp.INSTANCE.m8378getGray10d7_KjU(), composer, 48, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SearchBar$lambda$7(final String str, final Function0 function0, final FocusManager focusManager, Composer composer, int i) {
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1367378222, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.SearchBar.<anonymous> (SearchBar.kt:68)");
            }
            boolean changed = composer.changed(str) | composer.changed(function0) | composer.changedInstance(focusManager);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.SearchBarKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit SearchBar$lambda$7$lambda$5$lambda$4;
                        SearchBar$lambda$7$lambda$5$lambda$4 = SearchBarKt.SearchBar$lambda$7$lambda$5$lambda$4(str, function0, focusManager);
                        return SearchBar$lambda$7$lambda$5$lambda$4;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            IconButtonKt.IconButton((Function0) rememberedValue, null, str.length() > 0, null, null, ComposableLambdaKt.rememberComposableLambda(491288277, true, new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.SearchBarKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SearchBar$lambda$7$lambda$6;
                    SearchBar$lambda$7$lambda$6 = SearchBarKt.SearchBar$lambda$7$lambda$6(str, (Composer) obj, ((Integer) obj2).intValue());
                    return SearchBar$lambda$7$lambda$6;
                }
            }, composer, 54), composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 26);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SearchBarStores$lambda$12(final String str, Composer composer, int i) {
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-954193598, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.SearchBarStores.<anonymous> (SearchBar.kt:120)");
            }
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.SearchBarKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            IconButtonKt.IconButton((Function0) rememberedValue, null, false, null, null, ComposableLambdaKt.rememberComposableLambda(-372232033, true, new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.SearchBarKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SearchBarStores$lambda$12$lambda$11;
                    SearchBarStores$lambda$12$lambda$11 = SearchBarKt.SearchBarStores$lambda$12$lambda$11(str, (Composer) obj, ((Integer) obj2).intValue());
                    return SearchBarStores$lambda$12$lambda$11;
                }
            }, composer, 54), composer, 196998, 26);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
