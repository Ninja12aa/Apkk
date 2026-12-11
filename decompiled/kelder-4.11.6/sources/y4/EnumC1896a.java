package y4;

import w4.InterfaceC1844a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: y4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1896a implements InterfaceC1844a {

    /* renamed from: S, reason: collision with root package name */
    public static final EnumC1896a f12669S;

    /* renamed from: T, reason: collision with root package name */
    public static final /* synthetic */ EnumC1896a[] f12670T;

    static {
        EnumC1896a enumC1896a = new EnumC1896a("DISPOSED", 0);
        f12669S = enumC1896a;
        f12670T = new EnumC1896a[]{enumC1896a};
    }

    public static EnumC1896a valueOf(String str) {
        return (EnumC1896a) Enum.valueOf(EnumC1896a.class, str);
    }

    public static EnumC1896a[] values() {
        return (EnumC1896a[]) f12670T.clone();
    }

    @Override // w4.InterfaceC1844a
    public final void dispose() {
    }
}
