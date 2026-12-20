package m5;

import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes.dex */
public class b extends ArrayList {

    /* renamed from: a, reason: collision with root package name */
    private Float f31077a;

    /* renamed from: b, reason: collision with root package name */
    private Float f31078b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f31079c;

    private void l() {
        if (size() <= 0 || this.f31079c) {
            return;
        }
        Float[] fArr = (Float[]) toArray(new Float[size()]);
        Arrays.sort(fArr);
        this.f31077a = fArr[0];
        this.f31078b = fArr[fArr.length - 1];
        this.f31079c = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Float m() {
        return (Float) get(size() - 1);
    }

    public Float o() {
        l();
        return this.f31078b;
    }

    public Float q() {
        l();
        return this.f31077a;
    }
}
