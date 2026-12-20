package com.medallia.digital.mobilesdk;

import com.huawei.hms.android.SystemUtils;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public enum MDFormComponentType {
    TEXT_AREA("textArea"),
    TEXT_INPUT("textInput"),
    RADIO_BUTTONS("radio"),
    CHECKBOXES("checkbox"),
    RATING_1_TO_7("grading1to7"),
    RATING_1_TO_10("grading1to10"),
    RATING_0_TO_10("grading0to10"),
    RATING("grading"),
    NPS(FormCommunicator.NPS),
    DROPDOWN("select"),
    MEDIA_CAPTURE("mediaCapture"),
    IMAGE("image"),
    EMAIL("emailInput"),
    TEXT("label"),
    UNKNOWN(SystemUtils.UNKNOWN);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f24000a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ p092fd.a f23999c = p092fd.b.a(a());

    @NotNull
    public static final a Companion = new a(null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final MDFormComponentType a(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            MDFormComponentType mDFormComponentType = MDFormComponentType.TEXT_AREA;
            if (Intrinsics.a(value, mDFormComponentType.getInternalName$MedalliaDigitalSDK_release())) {
                return mDFormComponentType;
            }
            MDFormComponentType mDFormComponentType2 = MDFormComponentType.TEXT_INPUT;
            if (Intrinsics.a(value, mDFormComponentType2.getInternalName$MedalliaDigitalSDK_release())) {
                return mDFormComponentType2;
            }
            MDFormComponentType mDFormComponentType3 = MDFormComponentType.RADIO_BUTTONS;
            if (Intrinsics.a(value, mDFormComponentType3.getInternalName$MedalliaDigitalSDK_release())) {
                return mDFormComponentType3;
            }
            MDFormComponentType mDFormComponentType4 = MDFormComponentType.CHECKBOXES;
            if (Intrinsics.a(value, mDFormComponentType4.getInternalName$MedalliaDigitalSDK_release())) {
                return mDFormComponentType4;
            }
            MDFormComponentType mDFormComponentType5 = MDFormComponentType.RATING_1_TO_7;
            if (Intrinsics.a(value, mDFormComponentType5.getInternalName$MedalliaDigitalSDK_release())) {
                return mDFormComponentType5;
            }
            MDFormComponentType mDFormComponentType6 = MDFormComponentType.RATING_1_TO_10;
            if (Intrinsics.a(value, mDFormComponentType6.getInternalName$MedalliaDigitalSDK_release())) {
                return mDFormComponentType6;
            }
            MDFormComponentType mDFormComponentType7 = MDFormComponentType.RATING_0_TO_10;
            if (Intrinsics.a(value, mDFormComponentType7.getInternalName$MedalliaDigitalSDK_release())) {
                return mDFormComponentType7;
            }
            MDFormComponentType mDFormComponentType8 = MDFormComponentType.RATING;
            if (Intrinsics.a(value, mDFormComponentType8.getInternalName$MedalliaDigitalSDK_release())) {
                return mDFormComponentType8;
            }
            MDFormComponentType mDFormComponentType9 = MDFormComponentType.NPS;
            if (Intrinsics.a(value, mDFormComponentType9.getInternalName$MedalliaDigitalSDK_release())) {
                return mDFormComponentType9;
            }
            MDFormComponentType mDFormComponentType10 = MDFormComponentType.DROPDOWN;
            if (Intrinsics.a(value, mDFormComponentType10.getInternalName$MedalliaDigitalSDK_release())) {
                return mDFormComponentType10;
            }
            MDFormComponentType mDFormComponentType11 = MDFormComponentType.MEDIA_CAPTURE;
            if (Intrinsics.a(value, mDFormComponentType11.getInternalName$MedalliaDigitalSDK_release())) {
                return mDFormComponentType11;
            }
            MDFormComponentType mDFormComponentType12 = MDFormComponentType.IMAGE;
            if (Intrinsics.a(value, mDFormComponentType12.getInternalName$MedalliaDigitalSDK_release())) {
                return mDFormComponentType12;
            }
            MDFormComponentType mDFormComponentType13 = MDFormComponentType.EMAIL;
            if (Intrinsics.a(value, mDFormComponentType13.getInternalName$MedalliaDigitalSDK_release())) {
                return mDFormComponentType13;
            }
            MDFormComponentType mDFormComponentType14 = MDFormComponentType.TEXT;
            return Intrinsics.a(value, mDFormComponentType14.getInternalName$MedalliaDigitalSDK_release()) ? mDFormComponentType14 : MDFormComponentType.UNKNOWN;
        }
    }

    MDFormComponentType(String str) {
        this.f24000a = str;
    }

    @NotNull
    public static p092fd.a<MDFormComponentType> getEntries() {
        return f23999c;
    }

    @NotNull
    public final String getInternalName$MedalliaDigitalSDK_release() {
        return this.f24000a;
    }
}
