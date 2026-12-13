package B6;

import C0.C0012e;
import android.media.AudioManager;
import u7.AbstractC1330t;
import v0.C1361d;

/* loaded from: classes.dex */
public final /* synthetic */ class c implements AudioManager.OnAudioFocusChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f441a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f442b;

    public /* synthetic */ c(Object obj, int i9) {
        this.f441a = i9;
        this.f442b = obj;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i9) {
        switch (this.f441a) {
            case 0:
                e eVar = (e) this.f442b;
                if (i9 == -1) {
                    eVar.a();
                }
                eVar.j("onAudioFocusChanged", Integer.valueOf(i9));
                break;
            default:
                C0012e c0012e = (C0012e) this.f442b;
                c0012e.getClass();
                if (i9 != -3 && i9 != -2) {
                    if (i9 == -1) {
                        c0012e.b(-1);
                        c0012e.a();
                        c0012e.c(1);
                        break;
                    } else if (i9 == 1) {
                        c0012e.c(2);
                        c0012e.b(1);
                        break;
                    } else {
                        AbstractC1330t.i("Unknown focus change type: ", i9, "AudioFocusManager");
                        break;
                    }
                } else {
                    if (i9 != -2) {
                        C1361d c1361d = c0012e.f842d;
                        if (!(c1361d != null && c1361d.f16875a == 1)) {
                            c0012e.c(4);
                            break;
                        }
                    }
                    c0012e.b(0);
                    c0012e.c(3);
                    break;
                }
                break;
        }
    }
}
