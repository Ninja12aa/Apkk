package androidx.compose.foundation.text;

import androidx.compose.foundation.MagnifierKt;
import androidx.compose.foundation.MagnifierStyle;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.unit.Density;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TextFieldMagnifier.android.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000¨\u0006\u0004"}, d2 = {"textFieldMagnifier", "Landroidx/compose/ui/Modifier;", "manager", "Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;", "foundation_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes.dex */
public final class TextFieldMagnifier_androidKt {
    public static final Modifier textFieldMagnifier(Modifier modifier, TextFieldSelectionManager manager) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(manager, "manager");
        if (!MagnifierStyle.INSTANCE.getTextDefault().isSupported()) {
            return Modifier.INSTANCE;
        }
        return TextFieldMagnifierKt.textFieldMagnifierAndroidImpl$default(modifier, manager, new Function1<Function0<? extends Offset>, Modifier>() { // from class: androidx.compose.foundation.text.TextFieldMagnifier_androidKt$textFieldMagnifier$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Modifier invoke(Function0<? extends Offset> function0) {
                return invoke2((Function0<Offset>) function0);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Modifier invoke2(final Function0<Offset> center) {
                Intrinsics.checkNotNullParameter(center, "center");
                return MagnifierKt.magnifier$default(Modifier.INSTANCE, new Function1<Density, Offset>() { // from class: androidx.compose.foundation.text.TextFieldMagnifier_androidKt$textFieldMagnifier$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Offset invoke(Density density) {
                        return Offset.m1205boximpl(m654invoketuRUvjQ(density));
                    }

                    /* renamed from: invoke-tuRUvjQ, reason: not valid java name */
                    public final long m654invoketuRUvjQ(Density magnifier) {
                        Intrinsics.checkNotNullParameter(magnifier, "$this$magnifier");
                        return center.invoke().getPackedValue();
                    }
                }, null, 0.0f, MagnifierStyle.INSTANCE.getTextDefault(), 6, null);
            }
        }, false, 4, null);
    }
}
