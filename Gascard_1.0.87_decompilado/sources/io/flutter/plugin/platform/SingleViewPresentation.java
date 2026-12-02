package io.flutter.plugin.platform;

import android.app.Presentation;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import io.flutter.plugins.googlemaps.C1081j;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class SingleViewPresentation extends Presentation {
    private static final String TAG = "PlatformViewsController";
    private final C1055a accessibilityEventsDelegate;
    private FrameLayout container;
    private final View.OnFocusChangeListener focusChangeListener;
    private final Context outerContext;
    private w rootView;
    private boolean startFocused;
    private final z state;
    private int viewId;

    /* JADX WARN: Type inference failed for: r3v1, types: [io.flutter.plugin.platform.z, java.lang.Object] */
    public SingleViewPresentation(Context context, Display display, j jVar, C1055a c1055a, int i6, View.OnFocusChangeListener onFocusChangeListener) {
        super(new x(context, null), display);
        this.startFocused = false;
        this.accessibilityEventsDelegate = c1055a;
        this.viewId = i6;
        this.focusChangeListener = onFocusChangeListener;
        this.outerContext = context;
        ?? obj = new Object();
        this.state = obj;
        obj.f7993a = jVar;
        getWindow().setFlags(8, 8);
        getWindow().setType(2030);
    }

    public z detachState() {
        FrameLayout frameLayout = this.container;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        w wVar = this.rootView;
        if (wVar != null) {
            wVar.removeAllViews();
        }
        return this.state;
    }

    public j getView() {
        return this.state.f7993a;
    }

    /* JADX WARN: Type inference failed for: r1v16, types: [io.flutter.plugin.platform.A, io.flutter.plugin.platform.H] */
    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        z zVar = this.state;
        if (zVar.f7995c == null) {
            zVar.f7995c = new v(getContext());
        }
        if (this.state.f7994b == null) {
            WindowManager windowManager = (WindowManager) getContext().getSystemService("window");
            z zVar2 = this.state;
            zVar2.f7994b = new A(windowManager, zVar2.f7995c);
        }
        this.container = new FrameLayout(getContext());
        y yVar = new y(getContext(), this.state.f7994b, this.outerContext);
        U2.f fVar = ((C1081j) this.state.f7993a).f8175X;
        if (fVar.getContext() instanceof MutableContextWrapper) {
            ((MutableContextWrapper) fVar.getContext()).setBaseContext(yVar);
        } else {
            Log.w(TAG, "Unexpected platform view context for view ID " + this.viewId + "; some functionality may not work correctly. When constructing a platform view in the factory, ensure that the view returned from PlatformViewFactory#create returns the provided context from getContext(). If you are unable to associate the view with that context, consider using Hybrid Composition instead.");
        }
        this.container.addView(fVar);
        w wVar = new w(getContext(), this.accessibilityEventsDelegate, fVar);
        this.rootView = wVar;
        wVar.addView(this.container);
        this.rootView.addView(this.state.f7995c);
        fVar.setOnFocusChangeListener(this.focusChangeListener);
        this.rootView.setFocusableInTouchMode(true);
        if (this.startFocused) {
            fVar.requestFocus();
        } else {
            this.rootView.requestFocus();
        }
        setContentView(this.rootView);
    }

    public SingleViewPresentation(Context context, Display display, C1055a c1055a, z zVar, View.OnFocusChangeListener onFocusChangeListener, boolean z3) {
        super(new x(context, null), display);
        this.startFocused = false;
        this.accessibilityEventsDelegate = c1055a;
        this.state = zVar;
        this.focusChangeListener = onFocusChangeListener;
        this.outerContext = context;
        getWindow().setFlags(8, 8);
        this.startFocused = z3;
    }
}
