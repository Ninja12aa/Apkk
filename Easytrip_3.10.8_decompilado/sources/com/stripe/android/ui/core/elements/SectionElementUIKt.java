package com.stripe.android.ui.core.elements;

import androidx.compose.foundation.DarkThemeKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.material.DividerKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.res.StringResources_androidKt;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SectionElementUI.kt */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u001a+\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0007¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"SectionElementUI", "", "enabled", "", "element", "Lcom/stripe/android/ui/core/elements/SectionElement;", "hiddenIdentifiers", "", "Lcom/stripe/android/ui/core/elements/IdentifierSpec;", "(ZLcom/stripe/android/ui/core/elements/SectionElement;Ljava/util/List;Landroidx/compose/runtime/Composer;I)V", "payments-ui-core_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class SectionElementUIKt {
    public static final void SectionElementUI(final boolean z, final SectionElement element, final List<? extends IdentifierSpec> hiddenIdentifiers, Composer composer, final int i) {
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(hiddenIdentifiers, "hiddenIdentifiers");
        Composer startRestartGroup = composer.startRestartGroup(1964617241);
        ComposerKt.sourceInformation(startRestartGroup, "C(SectionElementUI)P(1)");
        if (!hiddenIdentifiers.contains(element.getIdentifier())) {
            SectionController controller = element.getController();
            FieldError m4666SectionElementUI$lambda0 = m4666SectionElementUI$lambda0(SnapshotStateKt.collectAsState(controller.getError(), null, null, startRestartGroup, 56, 2));
            startRestartGroup.startReplaceableGroup(1964617566);
            if (m4666SectionElementUI$lambda0 != null) {
                Object[] formatArgs = m4666SectionElementUI$lambda0.getFormatArgs();
                startRestartGroup.startReplaceableGroup(1964617599);
                r2 = formatArgs != null ? StringResources_androidKt.stringResource(m4666SectionElementUI$lambda0.getErrorMessage(), Arrays.copyOf(formatArgs, formatArgs.length), startRestartGroup, 64) : null;
                startRestartGroup.endReplaceableGroup();
                if (r2 == null) {
                    r2 = StringResources_androidKt.stringResource(m4666SectionElementUI$lambda0.getErrorMessage(), startRestartGroup, 0);
                }
            }
            startRestartGroup.endReplaceableGroup();
            SectionUIKt.Section(controller.getLabel(), r2, ComposableLambdaKt.composableLambda(startRestartGroup, -819895612, true, new Function2<Composer, Integer, Unit>() { // from class: com.stripe.android.ui.core.elements.SectionElementUIKt$SectionElementUI$1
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

                public final void invoke(Composer composer2, int i2) {
                    if (((i2 & 11) ^ 2) != 0 || !composer2.getSkipping()) {
                        List<SectionFieldElement> fields = SectionElement.this.getFields();
                        boolean z2 = z;
                        int i3 = i;
                        SectionElement sectionElement = SectionElement.this;
                        int i4 = 0;
                        for (Object obj : fields) {
                            int i5 = i4 + 1;
                            if (i4 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            SectionFieldElementUIKt.SectionFieldElementUI(z2, (SectionFieldElement) obj, null, composer2, i3 & 14, 4);
                            if (i4 != sectionElement.getFields().size() - 1) {
                                CardStyle cardStyle = new CardStyle(DarkThemeKt.isSystemInDarkTheme(composer2, 0), 0L, 0.0f, 0.0f, 0L, 30, null);
                                DividerKt.m857DivideroMI9zvI(PaddingKt.m415paddingVpY3zN4$default(Modifier.INSTANCE, cardStyle.m4653getCardBorderWidthD9Ej5fM(), 0.0f, 2, null), cardStyle.m4652getCardBorderColor0d7_KjU(), cardStyle.m4653getCardBorderWidthD9Ej5fM(), 0.0f, composer2, 0, 8);
                            }
                            i4 = i5;
                        }
                        return;
                    }
                    composer2.skipToGroupEnd();
                }
            }), startRestartGroup, 384);
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
            return;
        }
        endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.stripe.android.ui.core.elements.SectionElementUIKt$SectionElementUI$2
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                invoke(composer2, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer2, int i2) {
                SectionElementUIKt.SectionElementUI(z, element, hiddenIdentifiers, composer2, i | 1);
            }
        });
    }

    /* renamed from: SectionElementUI$lambda-0, reason: not valid java name */
    private static final FieldError m4666SectionElementUI$lambda0(State<FieldError> state) {
        return state.getValue();
    }
}
