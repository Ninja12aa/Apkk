package io.flutter.plugin.platform;

import f5.EnumC0990m;
import f5.EnumC0993p;
import f5.EnumC0996s;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.flutter.plugin.platform.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC1062h {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f7916a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int[] f7917b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int[] f7918c;

    static {
        int[] iArr = new int[EnumC0990m.values().length];
        f7918c = iArr;
        try {
            iArr[EnumC0990m.DARK.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f7918c[EnumC0990m.LIGHT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        int[] iArr2 = new int[EnumC0996s.values().length];
        f7917b = iArr2;
        try {
            iArr2[EnumC0996s.TOP_OVERLAYS.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f7917b[EnumC0996s.BOTTOM_OVERLAYS.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        int[] iArr3 = new int[EnumC0993p.values().length];
        f7916a = iArr3;
        try {
            iArr3[EnumC0993p.STANDARD.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f7916a[EnumC0993p.LIGHT_IMPACT.ordinal()] = 2;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            f7916a[EnumC0993p.MEDIUM_IMPACT.ordinal()] = 3;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            f7916a[EnumC0993p.HEAVY_IMPACT.ordinal()] = 4;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            f7916a[EnumC0993p.SELECTION_CLICK.ordinal()] = 5;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            f7916a[EnumC0993p.SUCCESS_NOTIFICATION.ordinal()] = 6;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            f7916a[EnumC0993p.WARNING_NOTIFICATION.ordinal()] = 7;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            f7916a[EnumC0993p.ERROR_NOTIFICATION.ordinal()] = 8;
        } catch (NoSuchFieldError unused12) {
        }
    }
}
