package U4;

import android.content.Context;

/* loaded from: classes.dex */
public final /* synthetic */ class d implements B5.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6801a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f6802b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f6803c;

    public /* synthetic */ d(int i9, Context context, String str) {
        this.f6801a = i9;
        this.f6802b = context;
        this.f6803c = str;
    }

    @Override // B5.b
    public final Object get() {
        switch (this.f6801a) {
            case 0:
                return this.f6802b.getSharedPreferences(this.f6803c, 0);
            default:
                return new z5.g(this.f6802b, this.f6803c);
        }
    }
}
