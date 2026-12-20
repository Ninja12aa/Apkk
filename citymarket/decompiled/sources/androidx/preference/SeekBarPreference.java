package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;
import m0.c;
import m0.g;

/* loaded from: classes.dex */
public class SeekBarPreference extends Preference {
    int D;
    int E;
    private int F;
    private int G;
    boolean H;
    SeekBar I;
    private TextView J;
    boolean K;
    private boolean L;
    boolean M;
    private SeekBar.OnSeekBarChangeListener N;
    private View.OnKeyListener O;

    class a implements SeekBar.OnSeekBarChangeListener {
        a() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i10, boolean z10) {
            if (z10) {
                SeekBarPreference seekBarPreference = SeekBarPreference.this;
                if (seekBarPreference.M || !seekBarPreference.H) {
                    seekBarPreference.I(seekBar);
                    return;
                }
            }
            SeekBarPreference seekBarPreference2 = SeekBarPreference.this;
            seekBarPreference2.J(i10 + seekBarPreference2.E);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            SeekBarPreference.this.H = true;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            SeekBarPreference.this.H = false;
            int progress = seekBar.getProgress();
            SeekBarPreference seekBarPreference = SeekBarPreference.this;
            if (progress + seekBarPreference.E != seekBarPreference.D) {
                seekBarPreference.I(seekBar);
            }
        }
    }

    class b implements View.OnKeyListener {
        b() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i10, KeyEvent keyEvent) {
            if (keyEvent.getAction() != 0) {
                return false;
            }
            SeekBarPreference seekBarPreference = SeekBarPreference.this;
            if ((!seekBarPreference.K && (i10 == 21 || i10 == 22)) || i10 == 23 || i10 == 66) {
                return false;
            }
            SeekBar seekBar = seekBarPreference.I;
            if (seekBar != null) {
                return seekBar.onKeyDown(i10, keyEvent);
            }
            Log.e("SeekBarPreference", "SeekBar view is null and hence cannot be adjusted.");
            return false;
        }
    }

    public SeekBarPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, c.f30737h);
    }

    private void H(int i10, boolean z10) {
        int i11 = this.E;
        if (i10 < i11) {
            i10 = i11;
        }
        int i12 = this.F;
        if (i10 > i12) {
            i10 = i12;
        }
        if (i10 != this.D) {
            this.D = i10;
            J(i10);
            A(i10);
            if (z10) {
                r();
            }
        }
    }

    public final void F(int i10) {
        int i11 = this.E;
        if (i10 < i11) {
            i10 = i11;
        }
        if (i10 != this.F) {
            this.F = i10;
            r();
        }
    }

    public final void G(int i10) {
        if (i10 != this.G) {
            this.G = Math.min(this.F - this.E, Math.abs(i10));
            r();
        }
    }

    void I(SeekBar seekBar) {
        int progress = this.E + seekBar.getProgress();
        if (progress != this.D) {
            if (a(Integer.valueOf(progress))) {
                H(progress, false);
            } else {
                seekBar.setProgress(this.D - this.E);
                J(this.D);
            }
        }
    }

    void J(int i10) {
        TextView textView = this.J;
        if (textView != null) {
            textView.setText(String.valueOf(i10));
        }
    }

    @Override // androidx.preference.Preference
    protected Object v(TypedArray typedArray, int i10) {
        return Integer.valueOf(typedArray.getInt(i10, 0));
    }

    public SeekBarPreference(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public SeekBarPreference(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.N = new a();
        this.O = new b();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g.f30781m1, i10, i11);
        this.E = obtainStyledAttributes.getInt(g.f30790p1, 0);
        F(obtainStyledAttributes.getInt(g.f30784n1, 100));
        G(obtainStyledAttributes.getInt(g.f30793q1, 0));
        this.K = obtainStyledAttributes.getBoolean(g.f30787o1, true);
        this.L = obtainStyledAttributes.getBoolean(g.f30796r1, false);
        this.M = obtainStyledAttributes.getBoolean(g.f30799s1, false);
        obtainStyledAttributes.recycle();
    }
}
