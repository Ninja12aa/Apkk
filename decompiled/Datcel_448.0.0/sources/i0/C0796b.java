package i0;

import a1.C0355g;
import android.os.Bundle;
import android.text.Editable;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.EditText;
import g0.C0733f;
import g0.C0736i;
import h0.C0778b;
import java.nio.ByteBuffer;

/* renamed from: i0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0796b extends InputConnectionWrapper {

    /* renamed from: a, reason: collision with root package name */
    public final EditText f12421a;

    /* renamed from: b, reason: collision with root package name */
    public final C0355g f12422b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0796b(EditText editText, InputConnection inputConnection, EditorInfo editorInfo) {
        super(inputConnection, false);
        C0355g c0355g = new C0355g(18);
        this.f12421a = editText;
        this.f12422b = c0355g;
        if (C0736i.f12053k != null) {
            C0736i a2 = C0736i.a();
            if (a2.b() != 1 || editorInfo == null) {
                return;
            }
            if (editorInfo.extras == null) {
                editorInfo.extras = new Bundle();
            }
            C0733f c0733f = a2.f12058e;
            c0733f.getClass();
            Bundle bundle = editorInfo.extras;
            C0778b c0778b = (C0778b) c0733f.f12051c.f3830b;
            int a4 = c0778b.a(4);
            bundle.putInt("android.support.text.emoji.emojiCompat_metadataVersion", a4 != 0 ? ((ByteBuffer) c0778b.f6616d).getInt(a4 + c0778b.f6613a) : 0);
            Bundle bundle2 = editorInfo.extras;
            c0733f.f12049a.getClass();
            bundle2.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", false);
        }
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i9, int i10) {
        Editable editableText = this.f12421a.getEditableText();
        this.f12422b.getClass();
        return C0355g.l(this, editableText, i9, i10, false) || super.deleteSurroundingText(i9, i10);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i9, int i10) {
        Editable editableText = this.f12421a.getEditableText();
        this.f12422b.getClass();
        return C0355g.l(this, editableText, i9, i10, true) || super.deleteSurroundingTextInCodePoints(i9, i10);
    }
}
