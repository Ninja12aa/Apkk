package G2;

import android.content.Context;
import android.view.KeyCharacterMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class l implements c {

    /* renamed from: H, reason: collision with root package name */
    public int f1110H;

    @Override // G2.c
    public int a(Context context, String str, boolean z3) {
        return 0;
    }

    public Character b(int i6) {
        char c6 = (char) i6;
        if ((Integer.MIN_VALUE & i6) != 0) {
            int i7 = i6 & Integer.MAX_VALUE;
            int i8 = this.f1110H;
            if (i8 != 0) {
                this.f1110H = KeyCharacterMap.getDeadChar(i8, i7);
            } else {
                this.f1110H = i7;
            }
        } else {
            int i9 = this.f1110H;
            if (i9 != 0) {
                int deadChar = KeyCharacterMap.getDeadChar(i9, i6);
                if (deadChar > 0) {
                    c6 = (char) deadChar;
                }
                this.f1110H = 0;
            }
        }
        return Character.valueOf(c6);
    }

    @Override // G2.c
    public int d(Context context, String str) {
        return this.f1110H;
    }

    public l() {
        this.f1110H = 0;
    }
}
