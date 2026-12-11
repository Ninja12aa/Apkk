package io.flutter.plugins.webviewflutter;

import android.os.Build;
import android.view.View;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.List;
import w0.AbstractC1813B;
import w0.I;
import w0.InterfaceC1831p;
import w0.L;
import w0.N;
import w0.O;
import w0.P;
import w0.Q;
import w0.S;
import w0.T;
import w0.U;
import w0.g0;

/* loaded from: classes.dex */
public class ViewProxyApi extends PigeonApiView {

    /* renamed from: io.flutter.plugins.webviewflutter.ViewProxyApi$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$flutter$plugins$webviewflutter$OverScrollMode;
        static final /* synthetic */ int[] $SwitchMap$io$flutter$plugins$webviewflutter$WindowInsetsType;

        static {
            int[] iArr = new int[WindowInsetsType.values().length];
            $SwitchMap$io$flutter$plugins$webviewflutter$WindowInsetsType = iArr;
            try {
                iArr[WindowInsetsType.SYSTEM_BARS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$flutter$plugins$webviewflutter$WindowInsetsType[WindowInsetsType.DISPLAY_CUTOUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$flutter$plugins$webviewflutter$WindowInsetsType[WindowInsetsType.CAPTION_BAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$io$flutter$plugins$webviewflutter$WindowInsetsType[WindowInsetsType.IME.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$io$flutter$plugins$webviewflutter$WindowInsetsType[WindowInsetsType.MANDATORY_SYSTEM_GESTURES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$io$flutter$plugins$webviewflutter$WindowInsetsType[WindowInsetsType.NAVIGATION_BARS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$io$flutter$plugins$webviewflutter$WindowInsetsType[WindowInsetsType.STATUS_BARS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$io$flutter$plugins$webviewflutter$WindowInsetsType[WindowInsetsType.SYSTEM_GESTURES.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$io$flutter$plugins$webviewflutter$WindowInsetsType[WindowInsetsType.TAPPABLE_ELEMENT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            int[] iArr2 = new int[OverScrollMode.values().length];
            $SwitchMap$io$flutter$plugins$webviewflutter$OverScrollMode = iArr2;
            try {
                iArr2[OverScrollMode.ALWAYS.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$io$flutter$plugins$webviewflutter$OverScrollMode[OverScrollMode.IF_CONTENT_SCROLLS.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$io$flutter$plugins$webviewflutter$OverScrollMode[OverScrollMode.NEVER.ordinal()] = 3;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$io$flutter$plugins$webviewflutter$OverScrollMode[OverScrollMode.UNKNOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    public ViewProxyApi(ProxyApiRegistrar proxyApiRegistrar) {
        super(proxyApiRegistrar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static g0 lambda$setInsetListenerToSetInsetsToZero$1(int i5, View view, g0 g0Var) {
        int i6 = Build.VERSION.SDK_INT;
        U t3 = i6 >= 36 ? new T(g0Var) : i6 >= 35 ? new S(g0Var) : i6 >= 34 ? new Q(g0Var) : i6 >= 31 ? new P(g0Var) : i6 >= 30 ? new O(g0Var) : i6 >= 29 ? new N(g0Var) : new L(g0Var);
        t3.d(i5, o0.b.f11395e);
        return t3.b();
    }

    @Override // io.flutter.plugins.webviewflutter.PigeonApiView
    public WebViewPoint getScrollPosition(View view) {
        return new WebViewPoint(view.getScrollX(), view.getScrollY());
    }

    @Override // io.flutter.plugins.webviewflutter.PigeonApiView
    public void scrollBy(View view, long j, long j6) {
        view.scrollBy((int) j, (int) j6);
    }

    @Override // io.flutter.plugins.webviewflutter.PigeonApiView
    public void scrollTo(View view, long j, long j6) {
        view.scrollTo((int) j, (int) j6);
    }

    @Override // io.flutter.plugins.webviewflutter.PigeonApiView
    public void setHorizontalScrollBarEnabled(View view, boolean z2) {
        view.setHorizontalScrollBarEnabled(z2);
    }

    @Override // io.flutter.plugins.webviewflutter.PigeonApiView
    public void setInsetListenerToSetInsetsToZero(View view, List<? extends WindowInsetsType> list) {
        if (list.isEmpty()) {
            B b2 = new B();
            Field field = I.f12291a;
            AbstractC1813B.c(view, b2);
            return;
        }
        Iterator<? extends WindowInsetsType> it = list.iterator();
        final int i5 = 0;
        while (it.hasNext()) {
            switch (AnonymousClass1.$SwitchMap$io$flutter$plugins$webviewflutter$WindowInsetsType[it.next().ordinal()]) {
                case 1:
                    i5 |= 519;
                    break;
                case 2:
                    i5 |= 128;
                    break;
                case 3:
                    i5 |= 4;
                    break;
                case 4:
                    i5 |= 8;
                    break;
                case 5:
                    i5 |= 32;
                    break;
                case 6:
                    i5 |= 2;
                    break;
                case 7:
                    i5 |= 1;
                    break;
                case 8:
                    i5 |= 16;
                    break;
                case 9:
                    i5 |= 64;
                    break;
            }
        }
        InterfaceC1831p interfaceC1831p = new InterfaceC1831p() { // from class: io.flutter.plugins.webviewflutter.C
            @Override // w0.InterfaceC1831p
            public final g0 a(View view2, g0 g0Var) {
                g0 lambda$setInsetListenerToSetInsetsToZero$1;
                lambda$setInsetListenerToSetInsetsToZero$1 = ViewProxyApi.lambda$setInsetListenerToSetInsetsToZero$1(i5, view2, g0Var);
                return lambda$setInsetListenerToSetInsetsToZero$1;
            }
        };
        Field field2 = I.f12291a;
        AbstractC1813B.c(view, interfaceC1831p);
    }

    @Override // io.flutter.plugins.webviewflutter.PigeonApiView
    public void setOverScrollMode(View view, OverScrollMode overScrollMode) {
        int i5 = AnonymousClass1.$SwitchMap$io$flutter$plugins$webviewflutter$OverScrollMode[overScrollMode.ordinal()];
        if (i5 == 1) {
            view.setOverScrollMode(0);
            return;
        }
        if (i5 == 2) {
            view.setOverScrollMode(1);
        } else if (i5 == 3) {
            view.setOverScrollMode(2);
        } else if (i5 == 4) {
            throw getPigeonRegistrar().createUnknownEnumException(OverScrollMode.UNKNOWN);
        }
    }

    @Override // io.flutter.plugins.webviewflutter.PigeonApiView
    public void setVerticalScrollBarEnabled(View view, boolean z2) {
        view.setVerticalScrollBarEnabled(z2);
    }

    @Override // io.flutter.plugins.webviewflutter.PigeonApiView
    public ProxyApiRegistrar getPigeonRegistrar() {
        return (ProxyApiRegistrar) super.getPigeonRegistrar();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ g0 lambda$setInsetListenerToSetInsetsToZero$0(View view, g0 g0Var) {
        return g0Var;
    }
}
