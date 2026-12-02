package com.stripe.android.ui.core.elements;

import android.util.Log;
import androidx.compose.foundation.DarkThemeKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.KeyboardActionScope;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material.ContentAlphaKt;
import androidx.compose.material.ContentColorKt;
import androidx.compose.material.MaterialTheme;
import androidx.compose.material.TextFieldDefaults;
import androidx.compose.material.TextFieldImplKt;
import androidx.compose.material.TextFieldKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusChangedModifierKt;
import androidx.compose.ui.focus.FocusDirection;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusState;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.input.ImeAction;
import com.stripe.android.ui.core.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TextFieldUI.kt */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\u0010\b\u001a\u001a\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0000ø\u0001\u0000¢\u0006\u0002\u0010\r\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, d2 = {TextFieldImplKt.TextFieldId, "", "textFieldController", "Lcom/stripe/android/ui/core/elements/TextFieldController;", "modifier", "Landroidx/compose/ui/Modifier;", "enabled", "", "(Lcom/stripe/android/ui/core/elements/TextFieldController;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/Composer;II)V", "imeAction", "Landroidx/compose/ui/text/input/ImeAction;", "nextFocusRequester", "Landroidx/compose/ui/focus/FocusRequester;", "(Landroidx/compose/ui/focus/FocusRequester;)I", "payments-ui-core_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class TextFieldUIKt {
    public static final int imeAction(FocusRequester focusRequester) {
        ImeAction m3220boximpl = focusRequester == null ? null : ImeAction.m3220boximpl(ImeAction.INSTANCE.m3230getNexteUduSuo());
        if (m3220boximpl != null) {
            return m3220boximpl.getValue();
        }
        return ImeAction.INSTANCE.m3228getDoneeUduSuo();
    }

    public static final void TextField(final TextFieldController textFieldController, Modifier modifier, final boolean z, Composer composer, final int i, final int i2) {
        long m4698getTextColor0d7_KjU;
        Intrinsics.checkNotNullParameter(textFieldController, "textFieldController");
        Composer startRestartGroup = composer.startRestartGroup(-1673360368);
        Modifier modifier2 = (i2 & 2) != 0 ? Modifier.INSTANCE : modifier;
        Log.d("Construct", Intrinsics.stringPlus("SimpleTextFieldElement ", textFieldController.getDebugLabel()));
        ProvidableCompositionLocal<FocusManager> localFocusManager = CompositionLocalsKt.getLocalFocusManager();
        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
        Object consume = startRestartGroup.consume(localFocusManager);
        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
        final FocusManager focusManager = (FocusManager) consume;
        State collectAsState = SnapshotStateKt.collectAsState(textFieldController.getFieldValue(), "", null, startRestartGroup, 56, 2);
        State collectAsState2 = SnapshotStateKt.collectAsState(textFieldController.getVisibleError(), false, null, startRestartGroup, 56, 2);
        final MutableState mutableState = (MutableState) RememberSaveableKt.m1130rememberSaveable(new Object[0], (Saver) null, (String) null, (Function0) new Function0<MutableState<Boolean>>() { // from class: com.stripe.android.ui.core.elements.TextFieldUIKt$TextField$hasFocus$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableState<Boolean> invoke() {
                MutableState<Boolean> mutableStateOf$default;
                mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                return mutableStateOf$default;
            }
        }, startRestartGroup, 3080, 6);
        boolean isSystemInDarkTheme = DarkThemeKt.isSystemInDarkTheme(startRestartGroup, 0);
        ProvidableCompositionLocal<Color> localContentColor = ContentColorKt.getLocalContentColor();
        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
        Object consume2 = startRestartGroup.consume(localContentColor);
        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
        long m1479unboximpl = ((Color) consume2).m1479unboximpl();
        ProvidableCompositionLocal<Float> localContentAlpha = ContentAlphaKt.getLocalContentAlpha();
        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
        Object consume3 = startRestartGroup.consume(localContentAlpha);
        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
        TextFieldColors textFieldColors = new TextFieldColors(isSystemInDarkTheme, Color.m1468copywmQWz5c$default(m1479unboximpl, ((Number) consume3).floatValue(), 0.0f, 0.0f, 0.0f, 14, null), 0L, 0L, 0L, 0L, 0L, 0L, 252, null);
        TextFieldDefaults textFieldDefaults = TextFieldDefaults.INSTANCE;
        startRestartGroup.startReplaceableGroup(-1673359682);
        if (m4703TextField$lambda2(collectAsState2)) {
            m4698getTextColor0d7_KjU = MaterialTheme.INSTANCE.getColors(startRestartGroup, 8).m811getError0d7_KjU();
        } else {
            m4698getTextColor0d7_KjU = textFieldColors.m4698getTextColor0d7_KjU();
        }
        startRestartGroup.endReplaceableGroup();
        final Modifier modifier3 = modifier2;
        androidx.compose.material.TextFieldColors m1055textFieldColorsdx8h9Zs = textFieldDefaults.m1055textFieldColorsdx8h9Zs(m4698getTextColor0d7_KjU, 0L, textFieldColors.m4694getBackgroundColor0d7_KjU(), 0L, 0L, textFieldColors.m4696getFocusedIndicatorColor0d7_KjU(), textFieldColors.m4699getUnfocusedIndicatorColor0d7_KjU(), textFieldColors.m4695getDisabledIndicatorColor0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, textFieldColors.m4697getPlaceholderColor0d7_KjU(), 0L, startRestartGroup, 0, 0, 64, 1572634);
        String m4702TextField$lambda1 = m4702TextField$lambda1(collectAsState);
        boolean m4703TextField$lambda2 = m4703TextField$lambda2(collectAsState2);
        TextFieldKt.TextField(m4702TextField$lambda1, (Function1<? super String, Unit>) new Function1<String, Unit>() { // from class: com.stripe.android.ui.core.elements.TextFieldUIKt$TextField$3
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                TextFieldController.this.onValueChange(it);
            }
        }, FocusChangedModifierKt.onFocusChanged(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null), new Function1<FocusState, Unit>() { // from class: com.stripe.android.ui.core.elements.TextFieldUIKt$TextField$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(FocusState focusState) {
                invoke2(focusState);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(FocusState it) {
                boolean m4704TextField$lambda3;
                Intrinsics.checkNotNullParameter(it, "it");
                m4704TextField$lambda3 = TextFieldUIKt.m4704TextField$lambda3(mutableState);
                if (m4704TextField$lambda3 != it.isFocused()) {
                    TextFieldController.this.onFocusChange(it.isFocused());
                }
                TextFieldUIKt.m4705TextField$lambda4(mutableState, it.isFocused());
            }
        }), z, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.composableLambda(startRestartGroup, -819894081, true, new Function2<Composer, Integer, Unit>() { // from class: com.stripe.android.ui.core.elements.TextFieldUIKt$TextField$4
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                invoke(composer2, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer2, int i3) {
                String stringResource;
                if (((i3 & 11) ^ 2) != 0 || !composer2.getSkipping()) {
                    if (TextFieldController.this.getShowOptionalLabel()) {
                        composer2.startReplaceableGroup(-342679382);
                        stringResource = StringResources_androidKt.stringResource(R.string.form_label_optional, new Object[]{StringResources_androidKt.stringResource(TextFieldController.this.getLabel(), composer2, 0)}, composer2, 64);
                        composer2.endReplaceableGroup();
                    } else {
                        composer2.startReplaceableGroup(-342679179);
                        stringResource = StringResources_androidKt.stringResource(TextFieldController.this.getLabel(), composer2, 0);
                        composer2.endReplaceableGroup();
                    }
                    TextKt.m1077TextfLXpl1I(stringResource, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer2, 0, 0, 65534);
                    return;
                }
                composer2.skipToGroupEnd();
            }
        }), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, m4703TextField$lambda2, textFieldController.getVisualTransformation(), new KeyboardOptions(textFieldController.getCapitalization(), false, textFieldController.getKeyboardType(), ImeAction.INSTANCE.m3230getNexteUduSuo(), 2, null), new KeyboardActions(null, null, new Function1<KeyboardActionScope, Unit>() { // from class: com.stripe.android.ui.core.elements.TextFieldUIKt$TextField$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(KeyboardActionScope keyboardActionScope) {
                invoke2(keyboardActionScope);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(KeyboardActionScope $receiver) {
                Intrinsics.checkNotNullParameter($receiver, "$this$$receiver");
                if (FocusManager.this.mo1173moveFocus3ESFkO8(FocusDirection.INSTANCE.m1165getDowndhqQ8s())) {
                    return;
                }
                FocusManager.this.clearFocus(true);
            }
        }, null, null, null, 59, null), true, 1, (MutableInteractionSource) null, (Shape) null, m1055textFieldColorsdx8h9Zs, startRestartGroup, ((i << 3) & 7168) | 1572864, (KeyboardActions.$stable << 9) | 221184, 197552);
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
            return;
        }
        endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.stripe.android.ui.core.elements.TextFieldUIKt$TextField$5
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                invoke(composer2, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer2, int i3) {
                TextFieldUIKt.TextField(TextFieldController.this, modifier3, z, composer2, i | 1, i2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: TextField$lambda-3, reason: not valid java name */
    public static final boolean m4704TextField$lambda3(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: TextField$lambda-4, reason: not valid java name */
    public static final void m4705TextField$lambda4(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* renamed from: TextField$lambda-1, reason: not valid java name */
    private static final String m4702TextField$lambda1(State<String> state) {
        return state.getValue();
    }

    /* renamed from: TextField$lambda-2, reason: not valid java name */
    private static final boolean m4703TextField$lambda2(State<Boolean> state) {
        return state.getValue().booleanValue();
    }
}
