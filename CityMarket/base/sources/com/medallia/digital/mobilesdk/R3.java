package com.medallia.digital.mobilesdk;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes3.dex */
class R3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static R3 f24284a;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f24285a;

        static {
            int[] iArr = new int[MDAppearanceMode.values().length];
            f24285a = iArr;
            try {
                iArr[MDAppearanceMode.dark.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24285a[MDAppearanceMode.light.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static R3 c() {
        if (f24284a == null) {
            f24284a = new R3();
        }
        return f24284a;
    }

    public int a(MDAppearanceMode mDAppearanceMode, MDAppearanceMode mDAppearanceMode2) {
        if (mDAppearanceMode != null && mDAppearanceMode != MDAppearanceMode.unknown) {
            int i10 = a.f24285a[mDAppearanceMode.ordinal()];
            if (i10 == 1) {
                return R.style.MedalliaInvitationDarkDialog;
            }
            if (i10 == 2) {
                return R.style.MedalliaInvitationLightDialog;
            }
        } else if (mDAppearanceMode2 != null) {
            int i11 = a.f24285a[mDAppearanceMode2.ordinal()];
            if (i11 == 1) {
                return R.style.MedalliaInvitationDarkDialog;
            }
            if (i11 == 2) {
                return R.style.MedalliaInvitationLightDialog;
            }
        }
        return R.style.MedalliaInvitationLightDialog;
    }

    public androidx.appcompat.app.e.a a(boolean z10, String str, String str2, String str3, String str4, String str5, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2, DialogInterface.OnClickListener onClickListener3, DialogInterface.OnCancelListener onCancelListener, boolean z11, MDAppearanceMode mDAppearanceMode) {
        int iA = R.style.MedalliaInvitationLightDialog;
        if (z11 && mDAppearanceMode != null) {
            iA = a(mDAppearanceMode, null);
        } else if (z10) {
            iA = a(b(), d());
        }
        return new C2629y(S1.c().d(), iA, str, str2, str3, str4, str5, onClickListener, onClickListener2, onClickListener3, onCancelListener);
    }

    public MDAppearanceMode a() {
        try {
            return (b() == MDAppearanceMode.unknown || b() == d()) ? d() : b();
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return MDAppearanceMode.light;
        }
    }

    public O2 a(String str) {
        try {
            P3 p3B = b(str);
            if (p3B == null) {
                return null;
            }
            int i10 = a.f24285a[a().ordinal()];
            if (i10 == 1) {
                return p3B.a().a().a();
            }
            if (i10 != 2) {
                return null;
            }
            return p3B.a().b().a();
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return null;
        }
    }

    public boolean a(MDAppearanceMode mDAppearanceMode) {
        MDAppearanceMode mDAppearanceModeB = b();
        if (mDAppearanceMode == null || mDAppearanceModeB == null) {
            return false;
        }
        return !mDAppearanceMode.toString().equals(mDAppearanceModeB.toString());
    }

    public MDAppearanceMode b() {
        String strA = C2638z3.b().a(C2638z3.a.CUSTOM_APPEARANCE, (String) null);
        if (strA != null) {
            try {
                if (!strA.isEmpty()) {
                    int i10 = a.f24285a[MDAppearanceMode.fromString(strA).ordinal()];
                    if (i10 == 1) {
                        return MDAppearanceMode.dark;
                    }
                    if (i10 == 2) {
                        return MDAppearanceMode.light;
                    }
                }
            } catch (Exception e10) {
                J1.c(e10.getMessage());
            }
        }
        return MDAppearanceMode.unknown;
    }

    public P3 b(String str) {
        if (V.c().a().getPropertyConfiguration() == null || V.c().a().getPropertyConfiguration().getThemes() == null) {
            return null;
        }
        return V.c().a().getPropertyConfiguration().getThemes().get(str);
    }

    public void b(MDAppearanceMode mDAppearanceMode) {
        if (mDAppearanceMode == null) {
            C2638z3.b().b(C2638z3.a.CUSTOM_APPEARANCE, MDAppearanceMode.unknown.toString());
        } else {
            C2638z3.b().b(C2638z3.a.CUSTOM_APPEARANCE, mDAppearanceMode.toString());
        }
    }

    public MDAppearanceMode d() {
        int i10 = S1.c().b().getResources().getConfiguration().uiMode & 48;
        if (i10 == 16) {
            J1.b("OS Appearance is: Light");
            return MDAppearanceMode.light;
        }
        if (i10 != 32) {
            return MDAppearanceMode.light;
        }
        J1.b("OS Appearance is: Dark");
        return MDAppearanceMode.dark;
    }

    public void e() {
        int i10 = S1.c().b().getResources().getConfiguration().uiMode & 48;
        if (i10 == 16) {
            J1.b("OS Appearance is: Light");
            C2638z3.b().b(C2638z3.a.OS_APPEARANCE, MDAppearanceMode.light.toString());
        } else if (i10 != 32) {
            return;
        }
        J1.b("OS Appearance is: Dark");
        C2638z3.b().b(C2638z3.a.OS_APPEARANCE, MDAppearanceMode.dark.toString());
    }
}
