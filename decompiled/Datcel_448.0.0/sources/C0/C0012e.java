package C0;

import android.content.Context;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import java.io.Serializable;
import org.apache.tika.fork.ContentHandlerProxy;
import q.C1100a;
import v0.C1361d;
import w0.C1403b;
import y0.C1524s;
import y0.C1525t;

/* renamed from: C0.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0012e {

    /* renamed from: a, reason: collision with root package name */
    public final w4.h f839a;

    /* renamed from: b, reason: collision with root package name */
    public final Handler f840b;

    /* renamed from: c, reason: collision with root package name */
    public V f841c;

    /* renamed from: d, reason: collision with root package name */
    public C1361d f842d;

    /* renamed from: e, reason: collision with root package name */
    public int f843e;

    /* renamed from: f, reason: collision with root package name */
    public int f844f;

    /* renamed from: g, reason: collision with root package name */
    public float f845g = 1.0f;

    /* renamed from: h, reason: collision with root package name */
    public C1403b f846h;

    public C0012e(Context context, Looper looper, V v9) {
        C0011d c0011d = new C0011d(context, 0);
        this.f839a = c0011d instanceof Serializable ? new w4.i(c0011d) : new w4.j(c0011d);
        this.f841c = v9;
        this.f840b = new Handler(looper);
        this.f843e = 0;
    }

    public final void a() {
        int i9 = this.f843e;
        if (i9 == 1 || i9 == 0 || this.f846h == null) {
            return;
        }
        AudioManager audioManager = (AudioManager) this.f839a.get();
        C1403b c1403b = this.f846h;
        if (Build.VERSION.SDK_INT < 26) {
            audioManager.abandonAudioFocus(c1403b.f17227b);
            return;
        }
        Object obj = c1403b.f17231f;
        obj.getClass();
        audioManager.abandonAudioFocusRequest(org.apache.tika.io.b.b(obj));
    }

    public final void b(int i9) {
        V v9 = this.f841c;
        if (v9 != null) {
            C1525t c1525t = v9.f773u;
            c1525t.getClass();
            C1524s b9 = C1525t.b();
            b9.f17724a = c1525t.f17726a.obtainMessage(33, i9, 0);
            b9.b();
        }
    }

    public final void c(int i9) {
        if (this.f843e == i9) {
            return;
        }
        this.f843e = i9;
        float f9 = i9 == 4 ? 0.2f : 1.0f;
        if (this.f845g == f9) {
            return;
        }
        this.f845g = f9;
        V v9 = this.f841c;
        if (v9 != null) {
            v9.f773u.e(34);
        }
    }

    public final int d(int i9, boolean z8) {
        int i10;
        int requestAudioFocus;
        C1100a c1100a;
        int i11 = 0;
        if (i9 == 1 || (i10 = this.f844f) != 1) {
            a();
            c(0);
            return 1;
        }
        if (!z8) {
            int i12 = this.f843e;
            if (i12 == 1) {
                return -1;
            }
            if (i12 == 3) {
                return 0;
            }
        } else if (this.f843e != 2) {
            C1403b c1403b = this.f846h;
            if (c1403b == null) {
                if (c1403b == null) {
                    c1100a = new C1100a();
                    c1100a.f15241c = C1361d.f16874e;
                    c1100a.f15239a = i10;
                } else {
                    C1100a c1100a2 = new C1100a();
                    c1100a2.f15239a = c1403b.f17226a;
                    c1100a2.f15241c = c1403b.f17229d;
                    c1100a2.f15240b = c1403b.f17230e;
                    c1100a = c1100a2;
                }
                C1361d c1361d = this.f842d;
                boolean z9 = c1361d != null && c1361d.f16875a == 1;
                c1361d.getClass();
                c1100a.f15241c = c1361d;
                c1100a.f15240b = z9;
                B6.c cVar = new B6.c(this, 1);
                Handler handler = this.f840b;
                handler.getClass();
                this.f846h = new C1403b(c1100a.f15239a, cVar, handler, (C1361d) c1100a.f15241c, c1100a.f15240b);
            }
            AudioManager audioManager = (AudioManager) this.f839a.get();
            C1403b c1403b2 = this.f846h;
            if (Build.VERSION.SDK_INT >= 26) {
                Object obj = c1403b2.f17231f;
                obj.getClass();
                requestAudioFocus = audioManager.requestAudioFocus(org.apache.tika.io.b.b(obj));
            } else {
                AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = c1403b2.f17227b;
                C1361d c1361d2 = c1403b2.f17229d;
                if ((c1361d2.f16876b & 1) != 1) {
                    switch (c1361d2.f16877c) {
                        case 2:
                            break;
                        case 3:
                            i11 = 8;
                            break;
                        case 4:
                            i11 = 4;
                            break;
                        case 5:
                        case 7:
                        case 8:
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                        case 10:
                            i11 = 5;
                            break;
                        case 6:
                            i11 = 2;
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            i11 = 10;
                            break;
                        case 12:
                        default:
                            i11 = 3;
                            break;
                        case 13:
                            break;
                    }
                    requestAudioFocus = audioManager.requestAudioFocus(onAudioFocusChangeListener, i11, c1403b2.f17226a);
                }
                i11 = 1;
                requestAudioFocus = audioManager.requestAudioFocus(onAudioFocusChangeListener, i11, c1403b2.f17226a);
            }
            if (requestAudioFocus == 1) {
                c(2);
                return 1;
            }
            c(1);
            return -1;
        }
        return 1;
    }
}
