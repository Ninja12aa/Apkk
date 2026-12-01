package com.grupopakar.zapateriaspakarapp.screens;

import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.PersonKt;
import androidx.compose.material.icons.filled.PhoneKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: AddressAddScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$AddressAddScreenKt {
    public static final ComposableSingletons$AddressAddScreenKt INSTANCE = new ComposableSingletons$AddressAddScreenKt();

    /* renamed from: lambda$-987178035, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f72lambda$987178035 = ComposableLambdaKt.composableLambdaInstance(-987178035, false, new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.ComposableSingletons$AddressAddScreenKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__987178035$lambda$0;
            lambda__987178035$lambda$0 = ComposableSingletons$AddressAddScreenKt.lambda__987178035$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__987178035$lambda$0;
        }
    });

    /* renamed from: lambda$-1816236668, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f71lambda$1816236668 = ComposableLambdaKt.composableLambdaInstance(-1816236668, false, new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.ComposableSingletons$AddressAddScreenKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1816236668$lambda$1;
            lambda__1816236668$lambda$1 = ComposableSingletons$AddressAddScreenKt.lambda__1816236668$lambda$1((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1816236668$lambda$1;
        }
    });

    /* renamed from: lambda$-1193677943, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f70lambda$1193677943 = ComposableLambdaKt.composableLambdaInstance(-1193677943, false, new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.ComposableSingletons$AddressAddScreenKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1193677943$lambda$2;
            lambda__1193677943$lambda$2 = ComposableSingletons$AddressAddScreenKt.lambda__1193677943$lambda$2((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1193677943$lambda$2;
        }
    });

    /* renamed from: getLambda$-1193677943$composeApp_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8251getLambda$1193677943$composeApp_release() {
        return f70lambda$1193677943;
    }

    /* renamed from: getLambda$-1816236668$composeApp_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8252getLambda$1816236668$composeApp_release() {
        return f71lambda$1816236668;
    }

    /* renamed from: getLambda$-987178035$composeApp_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8253getLambda$987178035$composeApp_release() {
        return f72lambda$987178035;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__987178035$lambda$0(Composer composer, int i) {
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-987178035, i, -1, "com.grupopakar.zapateriaspakarapp.screens.ComposableSingletons$AddressAddScreenKt.lambda$-987178035.<anonymous> (AddressAddScreen.kt:141)");
            }
            IconKt.m2260Iconww6aTOc(PersonKt.getPerson(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, 0L, composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1816236668$lambda$1(Composer composer, int i) {
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1816236668, i, -1, "com.grupopakar.zapateriaspakarapp.screens.ComposableSingletons$AddressAddScreenKt.lambda$-1816236668.<anonymous> (AddressAddScreen.kt:150)");
            }
            IconKt.m2260Iconww6aTOc(PhoneKt.getPhone(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, 0L, composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1193677943$lambda$2(Composer composer, int i) {
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1193677943, i, -1, "com.grupopakar.zapateriaspakarapp.screens.ComposableSingletons$AddressAddScreenKt.lambda$-1193677943.<anonymous> (AddressAddScreen.kt:361)");
            }
            TextKt.m2803Text4IGK_g(Strings.mensaje_elimina_direccion, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
