package p253q;

import D0.f;
import W0.a;
import W0.c;
import W0.e;
import W0.g;
import android.content.res.TypedArray;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.emoji2.text.d;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: renamed from: q.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppCompatEmojiEditTextHelper.java */
/* JADX INFO: loaded from: classes.dex */
public class C3167l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final EditText f34804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final a f34805b;

    public C3167l(@NonNull EditText editText) {
        this.f34804a = editText;
        this.f34805b = new a(editText, false);
    }

    public final KeyListener a(KeyListener keyListener) {
        if (keyListener instanceof NumberKeyListener) {
            return keyListener;
        }
        this.f34805b.f8720a.getClass();
        if (keyListener instanceof e) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new e(keyListener);
    }

    public final void b(AttributeSet attributeSet, int i10) {
        TypedArray typedArrayObtainStyledAttributes = this.f34804a.getContext().obtainStyledAttributes(attributeSet, p142j.a.f30495i, i10, 0);
        try {
            boolean z10 = typedArrayObtainStyledAttributes.hasValue(14) ? typedArrayObtainStyledAttributes.getBoolean(14, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            d(z10);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final c c(InputConnection inputConnection, @NonNull EditorInfo editorInfo) {
        a aVar = this.f34805b;
        if (inputConnection == null) {
            aVar.getClass();
            inputConnection = null;
        } else {
            a.C0117a c0117a = aVar.f8720a;
            c0117a.getClass();
            if (!(inputConnection instanceof c)) {
                inputConnection = new c(c0117a.f8721a, inputConnection, editorInfo);
            }
        }
        return (c) inputConnection;
    }

    public final void d(boolean z10) {
        g gVar = this.f34805b.f8720a.f8722b;
        if (gVar.f8742d != z10) {
            if (gVar.f8741c != null) {
                d dVarA = d.a();
                g.a aVar = gVar.f8741c;
                dVarA.getClass();
                f.f(aVar, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = dVarA.f14846a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    dVarA.f14847b.remove(aVar);
                    reentrantReadWriteLock.writeLock().unlock();
                } catch (Throwable th) {
                    reentrantReadWriteLock.writeLock().unlock();
                    throw th;
                }
            }
            gVar.f8742d = z10;
            if (z10) {
                g.a(gVar.f8739a, d.a().b());
            }
        }
    }
}
