package com.medallia.digital.mobilesdk;

/* loaded from: classes3.dex */
final class c8 {

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f23193a;

        static {
            int[] iArr = new int[b8.values().length];
            f23193a = iArr;
            try {
                iArr[b8.Fade.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f23193a[b8.SlideDown.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f23193a[b8.SlideUp.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f23193a[b8.SlideLeft.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f23193a[b8.SlideRight.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f23193a[b8.None.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    c8() {
    }

    protected static n2 a(b8 b8Var) {
        if (b8Var == null) {
            return new n2(R.anim.medallia_from_fade_in, R.anim.medallia_to_fade_out);
        }
        switch (a.f23193a[b8Var.ordinal()]) {
        }
        return new n2(R.anim.medallia_from_fade_in, R.anim.medallia_to_fade_out);
    }

    protected static n2 b(b8 b8Var) {
        if (b8Var == null) {
            return new n2(R.anim.medallia_from_fade_out, R.anim.medallia_to_fade_in);
        }
        switch (a.f23193a[b8Var.ordinal()]) {
        }
        return new n2(R.anim.medallia_from_fade_out, R.anim.medallia_to_fade_in);
    }
}
