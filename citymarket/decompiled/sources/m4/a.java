package m4;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.MediaController;
import i2.s;

/* loaded from: classes.dex */
public class a extends MediaController {

    /* renamed from: a, reason: collision with root package name */
    private ImageButton f31000a;

    /* renamed from: b, reason: collision with root package name */
    private final View.OnClickListener f31001b;

    /* renamed from: c, reason: collision with root package name */
    private final View.OnTouchListener f31002c;

    /* renamed from: d, reason: collision with root package name */
    private final int f31003d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f31004e;

    public a(Context context, View.OnClickListener onClickListener, View.OnTouchListener onTouchListener, int i10) {
        super(context);
        this.f31001b = onClickListener;
        this.f31002c = onTouchListener;
        this.f31003d = i10;
        this.f31004e = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f31004e) {
            this.f31004e = false;
            hide();
        }
    }

    @Override // android.widget.MediaController
    public void setAnchorView(View view) {
        super.setAnchorView(view);
        this.f31000a = new ImageButton(getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 8388613);
        layoutParams.rightMargin = this.f31003d;
        addView(this.f31000a, layoutParams);
        this.f31000a.setImageResource(s.J);
        this.f31000a.setOnClickListener(this.f31001b);
        this.f31000a.setOnTouchListener(this.f31002c);
    }
}
