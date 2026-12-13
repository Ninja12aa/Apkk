package A0;

import java.io.IOException;

/* loaded from: classes.dex */
public class i extends IOException {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f32b = 0;

    /* renamed from: a, reason: collision with root package name */
    public final int f33a;

    public i(int i9) {
        this.f33a = i9;
    }

    public i(Exception exc, int i9) {
        super(exc);
        this.f33a = i9;
    }

    public i(String str, int i9) {
        super(str);
        this.f33a = i9;
    }

    public i(String str, Exception exc, int i9) {
        super(str, exc);
        this.f33a = i9;
    }
}
