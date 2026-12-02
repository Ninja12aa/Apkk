package y0;

import O3.y;
import android.os.Bundle;
import android.text.Editable;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import io.sentry.hints.j;
import java.nio.ByteBuffer;
import n.AbstractC1433n;
import u2.l;
import w0.C1863i;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: y0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1914b extends InputConnectionWrapper {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC1433n f14099a;

    /* renamed from: b, reason: collision with root package name */
    public final j f14100b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1914b(AbstractC1433n abstractC1433n, InputConnection inputConnection, EditorInfo editorInfo) {
        super(inputConnection, false);
        int i6;
        j jVar = new j(19);
        this.f14099a = abstractC1433n;
        this.f14100b = jVar;
        if (C1863i.f13881k != null) {
            C1863i a6 = C1863i.a();
            if (a6.b() != 1 || editorInfo == null) {
                return;
            }
            if (editorInfo.extras == null) {
                editorInfo.extras = new Bundle();
            }
            l lVar = a6.f13886e;
            lVar.getClass();
            Bundle bundle = editorInfo.extras;
            x0.b bVar = (x0.b) ((y) lVar.f13538c).f3284H;
            int a7 = bVar.a(4);
            if (a7 != 0) {
                i6 = ((ByteBuffer) bVar.f12100Q).getInt(a7 + bVar.f12097H);
            } else {
                i6 = 0;
            }
            bundle.putInt("android.support.text.emoji.emojiCompat_metadataVersion", i6);
            editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", false);
        }
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i6, int i7) {
        Editable editableText = this.f14099a.getEditableText();
        this.f14100b.getClass();
        if (!j.h(this, editableText, i6, i7, false) && !super.deleteSurroundingText(i6, i7)) {
            return false;
        }
        return true;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i6, int i7) {
        Editable editableText = this.f14099a.getEditableText();
        this.f14100b.getClass();
        if (j.h(this, editableText, i6, i7, true) || super.deleteSurroundingTextInCodePoints(i6, i7)) {
            return true;
        }
        return false;
    }
}
