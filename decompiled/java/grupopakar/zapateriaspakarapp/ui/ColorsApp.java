package com.grupopakar.zapateriaspakarapp.ui;

import androidx.compose.material3.DatePickerColors;
import androidx.compose.material3.DatePickerDefaults;
import androidx.compose.material3.TextFieldDefaults;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.ColorKt;
import androidx.profileinstaller.ProfileVerifier;
import kotlin.Metadata;

/* compiled from: ColorsApp.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010#\u001a\u00020$H\u0007¢\u0006\u0002\u0010%R\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\t\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\n\u0010\u0007R\u0013\u0010\u000b\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\f\u0010\u0007R\u0013\u0010\r\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u000e\u0010\u0007R\u0013\u0010\u000f\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0010\u0010\u0007R\u0013\u0010\u0011\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0012\u0010\u0007R\u0013\u0010\u0013\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0014\u0010\u0007R\u0013\u0010\u0015\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0016\u0010\u0007R\u0013\u0010\u0017\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0018\u0010\u0007R\u0013\u0010\u0019\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u001a\u0010\u0007R\u0013\u0010\u001b\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u001c\u0010\u0007R\u0013\u0010\u001d\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u001e\u0010\u0007R\u0013\u0010\u001f\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b \u0010\u0007R\u0013\u0010!\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\"\u0010\u0007¨\u0006&"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/ui/ColorsApp;", "", "<init>", "()V", "AmarilloPakar", "Landroidx/compose/ui/graphics/Color;", "getAmarilloPakar-0d7_KjU", "()J", "J", "BluePrimary", "getBluePrimary-0d7_KjU", "Blue900", "getBlue900-0d7_KjU", "BlackPrimary", "getBlackPrimary-0d7_KjU", "Gray3", "getGray3-0d7_KjU", "Gray2", "getGray2-0d7_KjU", "Gray1", "getGray1-0d7_KjU", "Gray0", "getGray0-0d7_KjU", "Gris", "getGris-0d7_KjU", "White", "getWhite-0d7_KjU", "Green", "getGreen-0d7_KjU", "Red", "getRed-0d7_KjU", "Orange", "getOrange-0d7_KjU", "ChatRespuesta", "getChatRespuesta-0d7_KjU", "getDatePickerColors", "Landroidx/compose/material3/DatePickerColors;", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/DatePickerColors;", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ColorsApp {
    public static final int $stable = 0;
    public static final ColorsApp INSTANCE = new ColorsApp();
    private static final long AmarilloPakar = ColorKt.Color(4294952448L);
    private static final long BluePrimary = ColorKt.Color(4280191205L);
    private static final long Blue900 = ColorKt.Color(4279060385L);
    private static final long BlackPrimary = ColorKt.Color(4278190080L);
    private static final long Gray3 = ColorKt.Color(4282994775L);
    private static final long Gray2 = ColorKt.Color(4285298045L);
    private static final long Gray1 = ColorKt.Color(4289574333L);
    private static final long Gray0 = ColorKt.Color(4293980917L);
    private static final long Gris = ColorKt.Color(4290427578L);
    private static final long White = ColorKt.Color(4294967295L);
    private static final long Green = ColorKt.Color(4281378828L);
    private static final long Red = ColorKt.Color(4289922835L);
    private static final long Orange = ColorKt.Color(4293553920L);
    private static final long ChatRespuesta = ColorKt.Color(4294956339L);

    private ColorsApp() {
    }

    /* renamed from: getAmarilloPakar-0d7_KjU, reason: not valid java name */
    public final long m8372getAmarilloPakar0d7_KjU() {
        return AmarilloPakar;
    }

    /* renamed from: getBluePrimary-0d7_KjU, reason: not valid java name */
    public final long m8375getBluePrimary0d7_KjU() {
        return BluePrimary;
    }

    /* renamed from: getBlue900-0d7_KjU, reason: not valid java name */
    public final long m8374getBlue9000d7_KjU() {
        return Blue900;
    }

    /* renamed from: getBlackPrimary-0d7_KjU, reason: not valid java name */
    public final long m8373getBlackPrimary0d7_KjU() {
        return BlackPrimary;
    }

    /* renamed from: getGray3-0d7_KjU, reason: not valid java name */
    public final long m8380getGray30d7_KjU() {
        return Gray3;
    }

    /* renamed from: getGray2-0d7_KjU, reason: not valid java name */
    public final long m8379getGray20d7_KjU() {
        return Gray2;
    }

    /* renamed from: getGray1-0d7_KjU, reason: not valid java name */
    public final long m8378getGray10d7_KjU() {
        return Gray1;
    }

    /* renamed from: getGray0-0d7_KjU, reason: not valid java name */
    public final long m8377getGray00d7_KjU() {
        return Gray0;
    }

    /* renamed from: getGris-0d7_KjU, reason: not valid java name */
    public final long m8382getGris0d7_KjU() {
        return Gris;
    }

    /* renamed from: getWhite-0d7_KjU, reason: not valid java name */
    public final long m8385getWhite0d7_KjU() {
        return White;
    }

    /* renamed from: getGreen-0d7_KjU, reason: not valid java name */
    public final long m8381getGreen0d7_KjU() {
        return Green;
    }

    /* renamed from: getRed-0d7_KjU, reason: not valid java name */
    public final long m8384getRed0d7_KjU() {
        return Red;
    }

    /* renamed from: getOrange-0d7_KjU, reason: not valid java name */
    public final long m8383getOrange0d7_KjU() {
        return Orange;
    }

    /* renamed from: getChatRespuesta-0d7_KjU, reason: not valid java name */
    public final long m8376getChatRespuesta0d7_KjU() {
        return ChatRespuesta;
    }

    public final DatePickerColors getDatePickerColors(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(932018117, i, -1, "com.grupopakar.zapateriaspakarapp.ui.ColorsApp.getDatePickerColors (ColorsApp.kt:28)");
        }
        DatePickerDefaults datePickerDefaults = DatePickerDefaults.INSTANCE;
        long j = White;
        long j2 = Gray3;
        long j3 = BluePrimary;
        long j4 = Gray1;
        DatePickerColors m2132colorsbSRYm20 = datePickerDefaults.m2132colorsbSRYm20(j, j2, j2, j2, j2, j2, j2, j4, 0L, j, 0L, j3, 0L, j2, j4, j, 0L, j3, 0L, j3, j3, 0L, 0L, j4, TextFieldDefaults.INSTANCE.m2784colors0hiis_0(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, null, j3, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer, 0, 0, 0, 0, 3072, 2147481599, 4095), composer, 0, 0, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 6624512);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return m2132colorsbSRYm20;
    }
}
