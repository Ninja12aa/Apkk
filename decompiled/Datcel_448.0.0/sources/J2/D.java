package J2;

import android.view.KeyCharacterMap;

/* loaded from: classes.dex */
public final class D {

    /* renamed from: a, reason: collision with root package name */
    public int f3478a;

    public Character a(int i9) {
        char c3 = (char) i9;
        if ((Integer.MIN_VALUE & i9) != 0) {
            int i10 = i9 & com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
            int i11 = this.f3478a;
            if (i11 != 0) {
                this.f3478a = KeyCharacterMap.getDeadChar(i11, i10);
            } else {
                this.f3478a = i10;
            }
        } else {
            int i12 = this.f3478a;
            if (i12 != 0) {
                int deadChar = KeyCharacterMap.getDeadChar(i12, i9);
                if (deadChar > 0) {
                    c3 = (char) deadChar;
                }
                this.f3478a = 0;
            }
        }
        return Character.valueOf(c3);
    }

    public D() {
        this.f3478a = 0;
    }
}
