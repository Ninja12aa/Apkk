package com.medallia.digital.mobilesdk;

import android.content.DialogInterface;
import androidx.appcompat.app.c;
import com.medallia.digital.mobilesdk.c7;

/* loaded from: classes3.dex */
class u7 {

    /* renamed from: a, reason: collision with root package name */
    private static u7 f24475a;

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f24476a;

        static {
            int[] iArr = new int[MDAppearanceMode.values().length];
            f24476a = iArr;
            try {
                iArr[MDAppearanceMode.dark.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24476a[MDAppearanceMode.light.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    protected u7() {
    }

    public static u7 c() {
        if (f24475a == null) {
            f24475a = new u7();
        }
        return f24475a;
    }

    protected int a(MDAppearanceMode mDAppearanceMode, MDAppearanceMode mDAppearanceMode2) {
        if (mDAppearanceMode != null && mDAppearanceMode != MDAppearanceMode.unknown) {
            int i10 = a.f24476a[mDAppearanceMode.ordinal()];
            if (i10 == 1) {
                return R.style.MedalliaInvitationDarkDialog;
            }
            if (i10 == 2) {
                return R.style.MedalliaInvitationLightDialog;
            }
        } else if (mDAppearanceMode2 != null) {
            int i11 = a.f24476a[mDAppearanceMode2.ordinal()];
            if (i11 == 1) {
                return R.style.MedalliaInvitationDarkDialog;
            }
            if (i11 == 2) {
                return R.style.MedalliaInvitationLightDialog;
            }
        }
        return R.style.MedalliaInvitationLightDialog;
    }

    protected MDAppearanceMode b() {
        String a10 = c7.b().a(c7.a.CUSTOM_APPEARANCE, (String) null);
        if (a10 != null) {
            try {
                if (!a10.isEmpty()) {
                    int i10 = a.f24476a[MDAppearanceMode.fromString(a10).ordinal()];
                    if (i10 == 1) {
                        return MDAppearanceMode.dark;
                    }
                    if (i10 == 2) {
                        return MDAppearanceMode.light;
                    }
                }
            } catch (Exception e10) {
                z3.c(e10.getMessage());
            }
        }
        return MDAppearanceMode.unknown;
    }

    protected MDAppearanceMode d() {
        int i10 = g4.c().b().getResources().getConfiguration().uiMode & 48;
        if (i10 == 16) {
            z3.b("OS Appearance is: Light");
            return MDAppearanceMode.light;
        }
        if (i10 != 32) {
            return MDAppearanceMode.light;
        }
        z3.b("OS Appearance is: Dark");
        return MDAppearanceMode.dark;
    }

    protected void e() {
        int i10 = g4.c().b().getResources().getConfiguration().uiMode & 48;
        if (i10 == 16) {
            z3.b("OS Appearance is: Light");
            c7.b().b(c7.a.OS_APPEARANCE, MDAppearanceMode.light.toString());
        } else if (i10 != 32) {
            return;
        }
        z3.b("OS Appearance is: Dark");
        c7.b().b(c7.a.OS_APPEARANCE, MDAppearanceMode.dark.toString());
    }

    protected c.a a(boolean z10, String str, String str2, String str3, String str4, String str5, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2, DialogInterface.OnClickListener onClickListener3, DialogInterface.OnCancelListener onCancelListener, boolean z11, MDAppearanceMode mDAppearanceMode) {
        MDAppearanceMode d10;
        MDAppearanceMode mDAppearanceMode2 = mDAppearanceMode;
        int i10 = R.style.MedalliaInvitationLightDialog;
        if (!z11 || mDAppearanceMode2 == null) {
            if (z10) {
                mDAppearanceMode2 = b();
                d10 = d();
            }
            return new z(g4.c().d(), i10, str, str2, str3, str4, str5, onClickListener, onClickListener2, onClickListener3, onCancelListener);
        }
        d10 = null;
        i10 = a(mDAppearanceMode2, d10);
        return new z(g4.c().d(), i10, str, str2, str3, str4, str5, onClickListener, onClickListener2, onClickListener3, onCancelListener);
    }

    protected s7 b(String str) {
        if (t0.c().a().getPropertyConfiguration() == null || t0.c().a().getPropertyConfiguration().getThemes() == null) {
            return null;
        }
        return t0.c().a().getPropertyConfiguration().getThemes().get(str);
    }

    protected MDAppearanceMode a() {
        try {
            return (b() == MDAppearanceMode.unknown || b() == d()) ? d() : b();
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return MDAppearanceMode.light;
        }
    }

    protected void b(MDAppearanceMode mDAppearanceMode) {
        if (mDAppearanceMode == null) {
            c7.b().b(c7.a.CUSTOM_APPEARANCE, MDAppearanceMode.unknown.toString());
        } else {
            c7.b().b(c7.a.CUSTOM_APPEARANCE, mDAppearanceMode.toString());
        }
    }

    protected t5 a(String str) {
        try {
            s7 b10 = b(str);
            if (b10 == null) {
                return null;
            }
            int i10 = a.f24476a[a().ordinal()];
            if (i10 == 1) {
                return b10.a().a().a();
            }
            if (i10 != 2) {
                return null;
            }
            return b10.a().b().a();
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return null;
        }
    }

    protected boolean a(MDAppearanceMode mDAppearanceMode) {
        MDAppearanceMode b10 = b();
        if (mDAppearanceMode == null || b10 == null) {
            return false;
        }
        return !mDAppearanceMode.toString().equals(b10.toString());
    }
}
