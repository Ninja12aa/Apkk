package E0;

import android.os.Build;
import android.os.Bundle;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import androidx.annotation.NonNull;
import com.citymarket.nuevaapp.R;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: E0.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AccessibilityDelegateCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class C0580a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final View.AccessibilityDelegate f1523c = new View.AccessibilityDelegate();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View.AccessibilityDelegate f1524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0021a f1525b;

    /* JADX INFO: renamed from: E0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AccessibilityDelegateCompat.java */
    public static final class C0021a extends View.AccessibilityDelegate {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C0580a f1526a;

        public C0021a(C0580a c0580a) {
            this.f1526a = c0580a;
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            return this.f1526a.a(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public final AccessibilityNodeProvider getAccessibilityNodeProvider(View view) {
            F0.i iVarB = this.f1526a.b(view);
            if (iVarB != null) {
                return (AccessibilityNodeProvider) iVarB.f1959a;
            }
            return null;
        }

        @Override // android.view.View.AccessibilityDelegate
        public final void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f1526a.c(view, accessibilityEvent);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.AccessibilityDelegate
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            F0.h hVarM = F0.h.m(accessibilityNodeInfo);
            WeakHashMap<View, V> weakHashMap = L.f1469a;
            Boolean boolC = new H(R.id.tag_screen_reader_focusable, Boolean.class, 28).c(view);
            boolean z10 = (boolC == null || !boolC.booleanValue()) ? 0 : 1;
            int i10 = Build.VERSION.SDK_INT;
            AccessibilityNodeInfo accessibilityNodeInfo2 = hVarM.f1943a;
            if (i10 >= 28) {
                accessibilityNodeInfo2.setScreenReaderFocusable(z10);
            } else {
                Bundle extras = accessibilityNodeInfo2.getExtras();
                if (extras != null) {
                    extras.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", z10 | (extras.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (-2)));
                }
            }
            Boolean boolC2 = new K(R.id.tag_accessibility_heading, Boolean.class, 28).c(view);
            boolean z11 = boolC2 != null && boolC2.booleanValue();
            if (i10 >= 28) {
                accessibilityNodeInfo2.setHeading(z11);
            } else {
                Bundle extras2 = accessibilityNodeInfo2.getExtras();
                if (extras2 != null) {
                    extras2.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", (z11 ? 2 : 0) | (extras2.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (-3)));
                }
            }
            CharSequence charSequenceD = L.d(view);
            if (i10 >= 28) {
                accessibilityNodeInfo2.setPaneTitle(charSequenceD);
            } else {
                accessibilityNodeInfo2.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequenceD);
            }
            CharSequence charSequenceC = new J(R.id.tag_state_description, CharSequence.class, 64, 30).c(view);
            if (i10 >= 30) {
                F0.h.b.c(accessibilityNodeInfo2, charSequenceC);
            } else {
                accessibilityNodeInfo2.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", charSequenceC);
            }
            this.f1526a.d(view, hVarM);
            accessibilityNodeInfo.getText();
            List listEmptyList = (List) view.getTag(R.id.tag_accessibility_actions);
            if (listEmptyList == null) {
                listEmptyList = Collections.emptyList();
            }
            for (int i11 = 0; i11 < listEmptyList.size(); i11++) {
                hVarM.b((F0.h.a) listEmptyList.get(i11));
            }
        }

        @Override // android.view.View.AccessibilityDelegate
        public final void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f1526a.e(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            return this.f1526a.f(viewGroup, view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean performAccessibilityAction(View view, int i10, Bundle bundle) {
            return this.f1526a.g(view, i10, bundle);
        }

        @Override // android.view.View.AccessibilityDelegate
        public final void sendAccessibilityEvent(View view, int i10) {
            this.f1526a.h(view, i10);
        }

        @Override // android.view.View.AccessibilityDelegate
        public final void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
            this.f1526a.i(view, accessibilityEvent);
        }
    }

    public C0580a() {
        this(f1523c);
    }

    public C0580a(@NonNull View.AccessibilityDelegate accessibilityDelegate) {
        this.f1524a = accessibilityDelegate;
        this.f1525b = new C0021a(this);
    }

    public boolean a(@NonNull View view, @NonNull AccessibilityEvent accessibilityEvent) {
        return this.f1524a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public F0.i b(@NonNull View view) {
        AccessibilityNodeProvider accessibilityNodeProvider = this.f1524a.getAccessibilityNodeProvider(view);
        if (accessibilityNodeProvider != null) {
            return new F0.i(accessibilityNodeProvider);
        }
        return null;
    }

    public void c(@NonNull View view, @NonNull AccessibilityEvent accessibilityEvent) {
        this.f1524a.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    public void d(@NonNull View view, @NonNull F0.h hVar) {
        this.f1524a.onInitializeAccessibilityNodeInfo(view, hVar.f1943a);
    }

    public void e(@NonNull View view, @NonNull AccessibilityEvent accessibilityEvent) {
        this.f1524a.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public boolean f(@NonNull ViewGroup viewGroup, @NonNull View view, @NonNull AccessibilityEvent accessibilityEvent) {
        return this.f1524a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    public boolean g(@NonNull View view, int i10, Bundle bundle) {
        boolean zPerformAccessibilityAction;
        WeakReference weakReference;
        ClickableSpan clickableSpan;
        List listEmptyList = (List) view.getTag(R.id.tag_accessibility_actions);
        if (listEmptyList == null) {
            listEmptyList = Collections.emptyList();
        }
        boolean z10 = false;
        int i11 = 0;
        while (true) {
            if (i11 < listEmptyList.size()) {
                F0.h.a aVar = (F0.h.a) listEmptyList.get(i11);
                if (aVar.a() == i10) {
                    F0.j jVar = aVar.f1956d;
                    if (jVar != null) {
                        Class<? extends F0.j.a> cls = aVar.f1955c;
                        if (cls != null) {
                            try {
                                cls.getDeclaredConstructor(null).newInstance(null).getClass();
                            } catch (Exception e10) {
                                Log.e("A11yActionCompat", "Failed to execute command with argument class ViewCommandArgument: ".concat(cls.getName()), e10);
                            }
                        }
                        zPerformAccessibilityAction = jVar.a(view);
                        break;
                    }
                } else {
                    i11++;
                }
            }
            zPerformAccessibilityAction = false;
            break;
        }
        if (!zPerformAccessibilityAction) {
            zPerformAccessibilityAction = this.f1524a.performAccessibilityAction(view, i10, bundle);
        }
        if (zPerformAccessibilityAction || i10 != R.id.accessibility_action_clickable_span || bundle == null) {
            return zPerformAccessibilityAction;
        }
        int i12 = bundle.getInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", -1);
        SparseArray sparseArray = (SparseArray) view.getTag(R.id.tag_accessibility_clickable_spans);
        if (sparseArray != null && (weakReference = (WeakReference) sparseArray.get(i12)) != null && (clickableSpan = (ClickableSpan) weakReference.get()) != null) {
            CharSequence text = view.createAccessibilityNodeInfo().getText();
            ClickableSpan[] clickableSpanArr = text instanceof Spanned ? (ClickableSpan[]) ((Spanned) text).getSpans(0, text.length(), ClickableSpan.class) : null;
            for (int i13 = 0; clickableSpanArr != null && i13 < clickableSpanArr.length; i13++) {
                if (clickableSpan.equals(clickableSpanArr[i13])) {
                    clickableSpan.onClick(view);
                    z10 = true;
                    break;
                }
            }
        }
        return z10;
    }

    public void h(@NonNull View view, int i10) {
        this.f1524a.sendAccessibilityEvent(view, i10);
    }

    public void i(@NonNull View view, @NonNull AccessibilityEvent accessibilityEvent) {
        this.f1524a.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }
}
