package O6;

import android.os.Bundle;

/* renamed from: O6.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0209j {

    /* renamed from: a, reason: collision with root package name */
    public final String f5103a;

    /* renamed from: b, reason: collision with root package name */
    public String f5104b = "main";

    /* renamed from: c, reason: collision with root package name */
    public String f5105c = "/";

    /* renamed from: d, reason: collision with root package name */
    public boolean f5106d = false;

    /* renamed from: e, reason: collision with root package name */
    public int f5107e = 1;

    /* renamed from: f, reason: collision with root package name */
    public int f5108f = 2;

    /* renamed from: g, reason: collision with root package name */
    public boolean f5109g = false;

    /* renamed from: h, reason: collision with root package name */
    public boolean f5110h = false;

    public C0209j(String str) {
        this.f5103a = str;
    }

    public final Bundle a() {
        Bundle bundle = new Bundle();
        bundle.putString("cached_engine_group_id", this.f5103a);
        bundle.putString("dart_entrypoint", this.f5104b);
        bundle.putString("initial_route", this.f5105c);
        bundle.putBoolean("handle_deeplinking", this.f5106d);
        int i9 = this.f5107e;
        bundle.putString("flutterview_render_mode", i9 != 0 ? B2.v.r(i9) : "surface");
        int i10 = this.f5108f;
        bundle.putString("flutterview_transparency_mode", i10 != 0 ? B2.v.s(i10) : "transparent");
        bundle.putBoolean("should_attach_engine_to_activity", true);
        bundle.putBoolean("destroy_engine_with_fragment", true);
        bundle.putBoolean("should_automatically_handle_on_back_pressed", this.f5109g);
        bundle.putBoolean("should_delay_first_android_view_draw", this.f5110h);
        return bundle;
    }
}
