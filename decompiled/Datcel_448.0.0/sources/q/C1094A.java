package q;

import android.R;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AbsSeekBar;
import android.widget.EditText;
import g0.C0736i;
import i0.C0796b;
import i0.C0799e;
import i0.C0802h;
import i0.C0803i;
import j.AbstractC0847a;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import o4.C1035e;
import org.apache.tika.pipes.PipesConfigBase;

/* renamed from: q.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1094A {

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f15104d = {R.attr.indeterminateDrawable, R.attr.progressDrawable};

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15105a = 2;

    /* renamed from: b, reason: collision with root package name */
    public View f15106b;

    /* renamed from: c, reason: collision with root package name */
    public Object f15107c;

    public /* synthetic */ C1094A() {
    }

    public KeyListener a(KeyListener keyListener) {
        if (keyListener instanceof NumberKeyListener) {
            return keyListener;
        }
        ((b5.m) ((androidx.lifecycle.G) this.f15107c).f9048b).getClass();
        if (keyListener instanceof C0799e) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new C0799e(keyListener);
    }

    public void b(AttributeSet attributeSet, int i9) {
        switch (this.f15105a) {
            case 0:
                AbsSeekBar absSeekBar = (AbsSeekBar) this.f15106b;
                C1035e z8 = C1035e.z(absSeekBar.getContext(), attributeSet, f15104d, i9);
                Drawable v9 = z8.v(0);
                if (v9 != null) {
                    if (v9 instanceof AnimationDrawable) {
                        AnimationDrawable animationDrawable = (AnimationDrawable) v9;
                        int numberOfFrames = animationDrawable.getNumberOfFrames();
                        AnimationDrawable animationDrawable2 = new AnimationDrawable();
                        animationDrawable2.setOneShot(animationDrawable.isOneShot());
                        for (int i10 = 0; i10 < numberOfFrames; i10++) {
                            Drawable e9 = e(animationDrawable.getFrame(i10), true);
                            e9.setLevel(PipesConfigBase.DEFAULT_MAX_FILES_PROCESSED_PER_PROCESS);
                            animationDrawable2.addFrame(e9, animationDrawable.getDuration(i10));
                        }
                        animationDrawable2.setLevel(PipesConfigBase.DEFAULT_MAX_FILES_PROCESSED_PER_PROCESS);
                        v9 = animationDrawable2;
                    }
                    absSeekBar.setIndeterminateDrawable(v9);
                }
                Drawable v10 = z8.v(1);
                if (v10 != null) {
                    absSeekBar.setProgressDrawable(e(v10, false));
                }
                z8.A();
                return;
            default:
                TypedArray obtainStyledAttributes = ((EditText) this.f15106b).getContext().obtainStyledAttributes(attributeSet, AbstractC0847a.f13284i, i9, 0);
                try {
                    boolean z9 = obtainStyledAttributes.hasValue(14) ? obtainStyledAttributes.getBoolean(14, true) : true;
                    obtainStyledAttributes.recycle();
                    d(z9);
                    return;
                } catch (Throwable th) {
                    obtainStyledAttributes.recycle();
                    throw th;
                }
        }
    }

    public C0796b c(InputConnection inputConnection, EditorInfo editorInfo) {
        androidx.lifecycle.G g2 = (androidx.lifecycle.G) this.f15107c;
        if (inputConnection == null) {
            g2.getClass();
            inputConnection = null;
        } else {
            b5.m mVar = (b5.m) g2.f9048b;
            mVar.getClass();
            if (!(inputConnection instanceof C0796b)) {
                inputConnection = new C0796b((EditText) mVar.f9451b, inputConnection, editorInfo);
            }
        }
        return (C0796b) inputConnection;
    }

    public void d(boolean z8) {
        C0803i c0803i = (C0803i) ((b5.m) ((androidx.lifecycle.G) this.f15107c).f9048b).f9452c;
        if (c0803i.f12437c != z8) {
            if (c0803i.f12436b != null) {
                C0736i a2 = C0736i.a();
                C0802h c0802h = c0803i.f12436b;
                a2.getClass();
                B2.x.e(c0802h, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = a2.f12054a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    a2.f12055b.remove(c0802h);
                } finally {
                    reentrantReadWriteLock.writeLock().unlock();
                }
            }
            c0803i.f12437c = z8;
            if (z8) {
                C0803i.a(c0803i.f12435a, C0736i.a().b());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Drawable e(Drawable drawable, boolean z8) {
        if (drawable instanceof M.d) {
            ((M.e) ((M.d) drawable)).getClass();
        } else {
            if (drawable instanceof LayerDrawable) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                int numberOfLayers = layerDrawable.getNumberOfLayers();
                Drawable[] drawableArr = new Drawable[numberOfLayers];
                for (int i9 = 0; i9 < numberOfLayers; i9++) {
                    int id = layerDrawable.getId(i9);
                    drawableArr[i9] = e(layerDrawable.getDrawable(i9), id == 16908301 || id == 16908303);
                }
                LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
                for (int i10 = 0; i10 < numberOfLayers; i10++) {
                    layerDrawable2.setId(i10, layerDrawable.getId(i10));
                    layerDrawable2.setLayerGravity(i10, layerDrawable.getLayerGravity(i10));
                    layerDrawable2.setLayerWidth(i10, layerDrawable.getLayerWidth(i10));
                    layerDrawable2.setLayerHeight(i10, layerDrawable.getLayerHeight(i10));
                    layerDrawable2.setLayerInsetLeft(i10, layerDrawable.getLayerInsetLeft(i10));
                    layerDrawable2.setLayerInsetRight(i10, layerDrawable.getLayerInsetRight(i10));
                    layerDrawable2.setLayerInsetTop(i10, layerDrawable.getLayerInsetTop(i10));
                    layerDrawable2.setLayerInsetBottom(i10, layerDrawable.getLayerInsetBottom(i10));
                    layerDrawable2.setLayerInsetStart(i10, layerDrawable.getLayerInsetStart(i10));
                    layerDrawable2.setLayerInsetEnd(i10, layerDrawable.getLayerInsetEnd(i10));
                }
                return layerDrawable2;
            }
            if (drawable instanceof BitmapDrawable) {
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                Bitmap bitmap = bitmapDrawable.getBitmap();
                if (((Bitmap) this.f15107c) == null) {
                    this.f15107c = bitmap;
                }
                ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null));
                shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
                shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
                return z8 ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
            }
        }
        return drawable;
    }

    public C1094A(AbsSeekBar absSeekBar) {
        this.f15106b = absSeekBar;
    }

    public C1094A(EditText editText) {
        this.f15106b = editText;
        this.f15107c = new androidx.lifecycle.G(editText);
    }
}
