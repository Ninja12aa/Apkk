package com.maxkeppeler.sheets.core.utils;

import android.content.Context;
import com.maxkeppeler.sheets.R;
import com.maxkeppeler.sheets.core.SheetStyle;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Theme.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0087\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/maxkeppeler/sheets/core/utils/Theme;", "", "styleRes", "", "(Ljava/lang/String;II)V", "getStyleRes", "()I", "BOTTOM_SHEET_DAY", "BOTTOM_SHEET_NIGHT", "DIALOG_SHEET_DAY", "DIALOG_SHEET_NIGHT", "Companion", "core"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes5.dex */
public enum Theme {
    BOTTOM_SHEET_DAY(R.style.BottomSheet_Base_Light),
    BOTTOM_SHEET_NIGHT(R.style.BottomSheet_Base_Dark),
    DIALOG_SHEET_DAY(R.style.DialogSheet_Base_Light),
    DIALOG_SHEET_NIGHT(R.style.DialogSheet_Base_Dark);


    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int styleRes;

    Theme(int i) {
        this.styleRes = i;
    }

    public final int getStyleRes() {
        return this.styleRes;
    }

    /* compiled from: Theme.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lcom/maxkeppeler/sheets/core/utils/Theme$Companion;", "", "()V", "inferTheme", "Lcom/maxkeppeler/sheets/core/utils/Theme;", "ctx", "Landroid/content/Context;", "sheetStyle", "Lcom/maxkeppeler/sheets/core/SheetStyle;", "core"}, k = 1, mv = {1, 4, 2})
    /* loaded from: classes5.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Theme inferTheme(Context ctx, SheetStyle sheetStyle) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            Intrinsics.checkNotNullParameter(sheetStyle, "sheetStyle");
            boolean isColorDark$default = ThemeExtKt.isColorDark$default(ThemeExtKt.getTextColor(ctx), 0.0d, 1, null);
            boolean z = sheetStyle == SheetStyle.BOTTOM_SHEET;
            return isColorDark$default ? z ? Theme.BOTTOM_SHEET_DAY : Theme.DIALOG_SHEET_DAY : z ? Theme.BOTTOM_SHEET_NIGHT : Theme.DIALOG_SHEET_NIGHT;
        }
    }
}
