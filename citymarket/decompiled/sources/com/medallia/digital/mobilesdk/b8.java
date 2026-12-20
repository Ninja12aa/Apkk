package com.medallia.digital.mobilesdk;

/* loaded from: classes3.dex */
enum b8 {
    Fade("fade"),
    SlideDown("slideDown"),
    SlideUp("slideUp"),
    SlideLeft("slideLeft"),
    SlideRight("slideRight"),
    None("none");


    /* renamed from: a, reason: collision with root package name */
    private final String f23094a;

    b8(String str) {
        this.f23094a = str;
    }

    protected static b8 a(String str) {
        if (str == null) {
            return Fade;
        }
        for (b8 b8Var : values()) {
            if (b8Var.a().equals(str)) {
                return b8Var;
            }
        }
        z3.f("Unsupported transition type");
        return Fade;
    }

    protected String a() {
        return this.f23094a;
    }
}
